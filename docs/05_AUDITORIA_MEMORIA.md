# AUDITORÍA DE MEMORIA — APLICATIVO ENAHO 2026

## 1. Resumen de Memory Leaks

| # | Leak | Severidad | Ubicación | Impacto |
|---|------|-----------|-----------|---------|
| MEM-001 | DatabaseHelper.context (static) | CRÍTICO | DatabaseHelper.java:29 | Activity leak permanente |
| MEM-002 | AbstractCuestionarioFragmentActivity.baseContext (static) | CRÍTICO | AbstractCuestionarioFragmentActivity.java:110 | Application-level leak |
| MEM-003 | AsyncTask retiene Activity | CRÍTICO | Exportacion, Importacion, Inicializacion, CopiaBDAutomatica | Activity leak temporal |
| MEM-004 | InfoGPS.retains Activity | CRÍTICO | InfoGPS.java:52 | Service → Activity leak |
| MEM-005 | Filtros.hmFiltro (static HashMap<View>) | ALTO | Filtros.java:35 | View → Activity leak |
| MEM-006 | ProgressDialog sin lifecycle | ALTO | Múltiples archivos | Window leak |
| MEM-007 | ModelContext retiene todo el gráfico de objetos | MEDIO | ModelContext.java:56-78 | Retención global |
| MEM-008 | Anonymous inner classes en callbacks HTTP | ALTO | EnahoWebService.java:~17 ubicaciones | Activity leak por callback |

---

## 2. HALLAZGOS DETALLADOS

### MEM-001: DatabaseHelper.context — Static Context Reference

**Severidad:** CRÍTICA
**Categoría:** Memoria / Context Leak
**Archivo:** DNCE/src/gob/inei/dnce/dao/DatabaseHelper.java
**Línea:** 29, 35

**Problema:**
```java
protected static Context context; // Línea 29 — STATIC

public DatabaseHelper(Context ctx, String nombre, int version) {
    super(ctx, nombre, null, version);
    context = ctx; // Línea 35 — Asigna Context del Activity
}
```

**Mecanismo de leak:**
1. Activity A crea DatabaseHelper → `context = A`
2. Se capturan referencias a `context` en Toast, etc.
3. Activity A se destruye (rotación)
4. Activity B crea DatabaseHelper → `context = B`
5. Cualquier referencia residual a `context` anterior mantiene A vivo

**Evidencia de uso del context estático:**
- `DatabaseHelper.onCreate()` línea 54: `Toast.makeText(context, ...)`
- `DatabaseHelper.cargarXML()` línea 83: `context.getResources().openRawResource()`
- `SQLiteDAO.mostrarMensaje()` línea 50: `Toast.makeText(DatabaseHelper.context, ...)`

**Consecuencia:** El último Activity que creó el DatabaseHelper queda permanently referenciado.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### MEM-002: AbstractCuestionarioFragmentActivity.baseContext — Static Context

**Severidad:** CRÍTICA
**Categoría:** Memoria / Context Leak
**Archivo:** ENAHO2017/src/gob/inei/enaho/dnce/components/AbstractCuestionarioFragmentActivity.java
**Línea:** 110, 153

**Problema:**
```java
public static Context baseContext; // Línea 110 — STATIC

@Override
protected void onCreate(Bundle savedInstanceState) {
    baseContext = getApplicationContext(); // Línea 153
}
```

Aunque usa `getApplicationContext()` (que es seguro), el campo es público y estático, lo que permite que cualquier código lo sobreescriba con un Activity Context.

**Consecuencia:** Potencial leak si se asigna Activity Context.
**Probabilidad:** BAJA (actualmente usa ApplicationContext)
**Impacto:** MEDIO
**Prioridad:** P2

---

### MEM-003: AsyncTask retiene Activity reference

**Severidad:** CRÍTICA
**Categoría:** Memoria / AsyncTask Leak
**Archivos:**
- Exportacion.java: `private Activity activity;` (línea 49)
- Importacion.java: `private Activity activity;` (línea 72)
- Inicializacion.java: `private Activity activity;` (línea 24)
- CopiaBDAutomatica.java: `private Activity activity;` (línea 19)

**Problema:**
Cada AsyncTask captura una referencia fuerte al Activity en su constructor. El ciclo de vida del AsyncTask no está ligado al del Activity.

**Mecanismo:**
```
Activity.onCreate()
  └→ new Exportacion(this, ...) ← Captura Activity
      └→ doInBackground() ← Puede durar minutos
          └→ Activity se destruye (rotación)
              └→ AsyncTask sigue vivo
                  └→ Referencia a Activity destruido
                      └→ Activity no puede ser GC'd
```

**Consecuencia:** Memory leak del Activity y toda su jerarquía de vistas.
**Probabilidad:** ALTA (ocurre en rotación durante operación larga)
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### MEM-004: InfoGPS retiene CuestionarioFragmentActivity

**Severidad:** CRÍTICA
**Categoría:** Memoria / Service Leak
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/background/InfoGPS.java
**Línea:** 52, 301

**Problema:**
```java
private CuestionarioFragmentActivity actividad; // Línea 52

// En onServiceConnected:
serviceGps.setData(CuestionarioFragmentActivity.this); // Línea 301
```

El Service InfoGPS es un Android Service que puede vivir indefinidamente. Mantiene una referencia directa al Activity.

**Mecanismo:**
```
Service InfoGPS (vive indefinidamente)
  └→ actividad (CuestionarioFragmentActivity)
      └→ Todas las referencias del Activity
          └→ Views, adapters, listeners, etc.
```

**Consecuencia:** El Activity completo queda retenido en memoria mientras el Service esté corriendo.
**Probabilidad:** ALTA
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### MEM-005: Filtros.hmFiltro — Static HashMap de Views

**Severidad:** ALTA
**Categoría:** Memoria / View Leak
**Archivo:** DNCE/src/gob/inei/dnce/util/Filtros.java
**Línea:** 35

**Problema:**
```java
public static HashMap<View, String> hmFiltro;
```

Un HashMap estático que contiene referencias a Views. Las Views mantienen implícitamente una referencia al Activity Context. Si las Views no se eliminan del mapa cuando el Activity se destruye, el Activity queda retenido.

**Consecuencia:** Memory leak de Activities destruidos.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### MEM-006: ProgressDialog sin lifecycle management

**Severidad:** ALTA
**Categoría:** Memoria / Window Leak
**Archivos:** Exportacion.java, Importacion.java, Inicializacion.java, EnahoWebService.java

**Problema:**
```java
// En onPreExecute()
pDialog = new ProgressDialog(activity);
pDialog.show();

// En onPostExecute()
pDialog.dismiss(); // ← Si Activity fue destruido, esto falla
```

Si el Activity se destruye antes de `onPostExecute()`, el ProgressDialog queda huérfano y no puede ser dismissed, causando window leak.

**Consecuencia:** WindowManager leak + posible crash.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### MEM-007: ModelContext — Retención global de todo el gráfico de objetos

**Severidad:** MEDIA
**Categoría:** Memoria / Global State
**Archivo:** ENAHO2017/src/gob/inei/enaho/context/ModelContext.java
**Línea:** 56-78

**Problema:**
```java
// Todos los campos son final e instanciados en constructor
private final MyDatabaseHelper openHelper;
private final Enaho01Dao enaho01Dao;
private final HogarDao hogarDao;
// ... 18+ DAOs y Services
```

`ModelContext` es retenido por `AppContext` que es retenido por `Aplicacion` (Application). Todos los Services y DAOs viven por la vida completa de la aplicación, incluyendo referencias circulares entre Services.

**Consecuencia:** No hay posibilidad de liberar memoria de Services no utilizados.
**Probabilidad:** SIEMPRE
**Impacto:** BAJO (por ahora)
**Prioridad:** BAJA

---

### MEM-008: Anonymous inner classes en callbacks HTTP

**Severidad:** ALTA
**Categoría:** Memoria / Callback Leak
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Ubicaciones:** ~17 ubicaciones

**Problema:**
```java
public void invokeGpsUpload1(...) {
    SyncHttpClient client = new SyncHttpClient();
    client.post(url, params, new JsonHttpResponseHandler() {
        @Override
        public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
            // Captura implícita de:
            // - this (EnahoWebService)
            // - viviendaService
            // - activity/fragment (del scope exterior)
            viviendaService.updateLocationUser(...);
        }
    });
}
```

Las clases anónimas capturan implícitamente todas las variables del scope exterior. Si estos scopes incluyen Activity o Fragment, quedan referenciados.

**Consecuencia:** Activity leak mientras el callback esté en la cola de ejecución.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## 3. Diagrama de Referencias de Memory Leaks

```
Aplicacion (Application)
  └→ AppContext (static)
      └→ ModelContext
          └→ 18+ Services/DAOs
              └→ MyDatabaseHelper
                  └→ static Context ← LEAK (último Activity)

CuestionarioFragmentActivity
  ├→ InfoGPS (Service bound)
  │   └→ actividad (reference) ← LEAK
  ├→ AsyncTask instances
  │   └→ activity (reference) ← LEAK
  └→ ProgressDialog
      └→ activity context ← LEAK (si Activity destruido)

Filtros
  └→ static HashMap<View, String> ← LEAK (View → Activity)
```

---

## 4. Escenarios de Memory Leak

### Escenario A: Rotación durante exportación (CONFIRMADO)
```
1. Usuario inicia exportación
2. new Exportacion(this) ← Captura Activity
3. doInBackground() ejecutando...
4. Usuario rota pantalla
5. Activity A destruido
6. Activity B creado
7. onPostExecute() ejecuta pDialog.dismiss() en Activity A destruido
8. Activity A no puede ser GC'd por referencia de AsyncTask
```

### Escenario B: Uso prolongado del cuestionario (PROBABLE)
```
1. Usuario abre cuestionario
2. Navega por múltiples fragments
3. Cada fragment crea DAOs que acceden a MyDatabaseHelper
4. MyDatabaseHelper.context = último Activity
5. Cada rotación crea nuevo Activity
6. Referencias estáticas acumulan Activities anteriores
7. After several hours: OutOfMemoryError
```

### Escenario C: InfoGPS sin limpiar (CONFIRMADO)
```
1. Usuario abre CuestionarioFragmentActivity
2. onCreate() inicia InfoGPS service
3. onServiceConnected() → serviceGps.setData(this)
4. Usuario cierraActivity (back press)
5. InfoGPS sigue corriendo (bound service)
6. Referencia a Activity destruido
7. Activity leak permanente
```

---

## 5. Riesgo de OutOfMemoryError

| Escenario | Probabilidad | Condición |
|-----------|-------------|-----------|
| Uso prolongado (4+ horas) | MEDIA | Múltiples rotaciones, muchas navegaciones |
| Multipartes hogares | BAJA | Muchos miembros, muchas preguntas |
| Importación de datos grandes | MEDIA | Archivos XML grandes |
| Subida GPS con puntos Many | BAJA | Miles de puntos GPS acumulados |

---

## 6. Pruebas de Memory Leak

| ID | Escenario | Herramienta | Resultado esperado |
|----|-----------|-------------|-------------------|
| M-001 | Rotar dispositivo 10 veces durante cuestionario | MAT/LeakCanary | Activity leak por DatabaseHelper |
| M-002 | Iniciar y cancelar exportación 5 veces | MAT | Activity leak por AsyncTask |
| M-003 | Abrir y cerrar cuestionario 20 veces | Profiler | Incremento de heap sin liberación |
| M-004 | Dejar app en background 30 min, volver | Profiler | Actividad anterior retenida |
