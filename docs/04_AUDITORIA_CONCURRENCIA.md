# AUDITORÍA DE CONCURRENCIA — APLICATIVO ENAHO 2026

## 1. Mecanismos de Threading Identificados

| Mecanismo | Cantidad | Estado |
|-----------|----------|--------|
| AsyncTask | 5 clases | DEPRECATED (API 30) |
| Timer/TimerTask | 1 uso (InfoGPS) | Activo |
| Thread.new() | 3+ usos | Sin pool |
| Handler | 1 uso (EnahoHttpClient) | Correcto |
| SyncHttpClient | 8+ usos | RIESGOSO |
| synchronized | 3 usos | Parcial |

---

## 2. HALLAZGOS CRÍTICOS

### CON-001: AsyncTask retiene referencia a Activity (MEMORY LEAK)

**Severidad:** CRÍTICA
**Categoría:** Concurrency / Memory Leak
**Archivos:**
- `ENAHO2017/src/gob/inei/enaho/background/Exportacion.java` (línea 49)
- `ENAHO2017/src/gob/inei/enaho/background/Importacion.java` (línea 72)
- `ENAHO2017/src/gob/inei/enaho/background/Inicializacion.java` (línea 24)
- `ENAHO2017/src/gob/inei/enaho/background/CopiaBDAutomatica.java` (línea 19)

**Problema:**
Cada clase AsyncTask mantiene un campo `Activity activity` que es una referencia fuerte al Activity. Si el Activity se destruye (rotación de pantalla, back press) mientras el AsyncTask corre, el Activity no puede ser garbage collected.

**Evidencia:**
```java
// Exportacion.java
public class Exportacion extends AsyncTask<String, String, String> {
    private Activity activity; // ← REFERENCIA FUERTE
    private ProgressDialog pDialog;
    
    public Exportacion(Activity activity, ...) {
        this.activity = activity; // ← Captura Activity
    }
}
```

**Cadena de leak:**
```
AsyncTask (vive en memoria)
  → activity (referencia fuerte)
    → Activity window
      → View hierarchy
        → Todas las Views
          → Context (Activity)
            → Todas las referencias del Activity
```

**Condición para que ocurra:** Rotación de pantalla mientras AsyncTask está corriendo.
**Consecuencia:** Memory leak completo del Activity y todas sus vistas.
**Probabilidad:** ALTA (rotación durante exportación/importación)
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### CON-002: ProgressDialog en Activity destruida (CRASH)

**Severidad:** CRÍTICA
**Categoría:** Concurrency / Crash
**Archivos:**
- Exportacion.java (líneas 93-103, 137-138)
- Importacion.java (líneas 114-123, 149-150)
- Inicializacion.java (líneas 70-77, 146-147)

**Problema:**
Los AsyncTask muestran un `ProgressDialog` en `onPreExecute()` y lo cierran en `onPostExecute()`. Si el Activity se destruye entre ambas llamadas, `pDialog.dismiss()` lanzará `WindowManager$BadTokenException`.

**Evidencia:**
```java
@Override
protected void onPreExecute() {
    pDialog = new ProgressDialog(activity); // ← Activity puede estar destruido
    pDialog.show();
}

@Override
protected void onPostExecute(String result) {
    pDialog.dismiss(); // ← CRASH si Activity fue destruido
}
```

**Condición para que ocurra:** Back press o rotación durante operación de red/larga.
**Consecuencia:** Crash de la aplicación.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### CON-003: UI update desde Background Thread (CRASH)

**Severidad:** CRÍTICA
**Categoría:** Concurrency / UI
**Archivo:** ENAHO2017/src/gob/inei/enaho/background/Importacion.java
**Método:** calcularPorcentajeProcesado()
**Línea:** ~533

**Problema:**
```java
private void calcularPorcentajeProcesado() {
    pDialog.incrementProgressBy(1); // ← ACTUALIZA UI DESDE BACKGROUND THREAD
    publishProgress(String.valueOf(cantidadCargado));
}
```

`pDialog.incrementProgressBy()` modifica un widget UI desde `doInBackground()` (background thread). Esto lanzará `CalledFromWrongThreadException`.

**Condición para que ocurra:** Durante importación de datos.
**Consecuencia:** Crash durante importación.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### CON-004: InfoGPS retiene referencia a Activity (MEMORY LEAK + CRASH)

**Severidad:** CRÍTICA
**Categoría:** Concurrency / Memory Leak
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/background/InfoGPS.java
**Línea:** 52, 301

**Problema:**
El Service `InfoGPS` mantiene una referencia directa al `CuestionarioFragmentActivity`:
```java
private CuestionarioFragmentActivity actividad; // Línea 52
```

Esta referencia se establece en el callback `onServiceConnected`:
```java
serviceGps.setData(CuestionarioFragmentActivity.this); // Línea 301
```

**Cadena de leak:**
```
Service (vive indefinidamente)
  → actividad (CuestionarioFragmentActivity)
    → Todas las referencias del Activity
```

**Condición para que ocurra:** Si el Service sigue corriendo después de destruir la Activity.
**Consecuencia:** Memory leak del Activity completo.
**Probabilidad:** ALTA
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### CON-005: TimerTask accede a UI desde Background Thread

**Severidad:** ALTA
**Categoría:** Concurrency / UI
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/background/InfoGPS.java
**Método:** TimerTask.run()
**Línea:** ~104-129

**Problema:**
```java
temporizador.scheduleAtFixedRate(new TimerTask() {
    public void run() {
        nrocaptura++;
        if(actividad != null) {
            actividad.setNro_captura(nrocaptura); // ← MODIFICA ESTADO DESDE THREAD
        }
        enahoWebService.invokeGpsUpload(InfoGPS.this); // ← NETWORK CALL
    }
}, 0, INTERVALO_ACTUALIZACION);
```

Problemas:
1. `actividad.setNro_captura()` modifica estado desde background thread
2. `nrocaptura++` no es atómico (race condition)
3. No se verifica si la Activity sigue activa antes de acceder a ella

**Condición para que ocurra:** Cada INTERVALO_ACTUALIZACION segundos.
**Consecuencia:** Race condition, posible crash si Activity fue destruida.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P1

---

### CON-006: Timer no se limpia correctamente

**Severidad:** ALTA
**Categoría:** Concurrency / Recursos
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/background/InfoGPS.java
**Método:** pararTracker()
**Línea:** ~288-291

**Problema:**
```java
private void pararTracker() {
    if (temporizador != null)
        temporizador.cancel(); // ← Solo cancela tareas futuras
}
```

Falta `temporizador.purge()` que elimina tareas ya programadas pero no ejecutadas. Sin `purge()`, las tareas pendientes pueden seguir ejecutándose después de `onDestroy()`.

**Consecuencia:** Tareas fantasma ejecutándose después de destruir el Service.
**Probabilidad:** MEDIA
**Impacto:** MEDIO
**Prioridad:** P2

---

### CON-007: SyncHttpClient con handler asíncrono (RACE CONDITION)

**Severidad:** ALTA
**Categoría:** Concurrency / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Métodos:** invokeConsultaInfo1(), consultaHoraServidor1(), invokeGpsUploadListPoints1()
**Líneas:** 849, 1077, 630

**Problema:**
```java
// invokeConsultaInfo1(), línea 849
public ConsultaInfo invokeConsultaInfo1(final Context context, String dni) throws Exception {
    SyncHttpClient client = new SyncHttpClient();
    client.post(SERVICE_URL_CONSULTA_INFO, params, new JsonHttpResponseHandler() {
        @Override
        public void onSuccess(...) {
            info.set...(); // ← Llena el objeto en callback
        }
    });
    return info; // ← RETORNA ANTES de que el callback se ejecute
}
```

El `SyncHttpClient` bloquea el thread de llamada, pero el handler es asíncrono. El objeto `info` se retorna vacío antes de que `onSuccess()` lo llene.

**Condición para que ocurra:** Cada llamada a estos métodos.
**Consecuencia:** Datos vacíos, NullPointerException posterior.
**Probabilidad:** ALTA (ocurre siempre)
**Impacto:** ALTO
**Prioridad:** P0

---

### CON-008:赫程 crear sin pool (UNMANAGED THREADS)

**Severidad:** MEDIA
**Categoría:** Concurrency / Threads
**Archivos:**
- EnahoHttpClient.java (líneas 329, 480)
- EnahoWebService.java (líneas 1406, 1568)

**Problema:**
```java
new Thread(new Runnable() { ... }).start(); // ← Sin pool, sin límite
```

Se crean threads crudos sin pool de threads. Bajo carga (GPS upload cada 10 min + exportación), se pueden crear muchos threads sin control.

**Consecuencia:** Posible agotamiento de threads o memoria.
**Probabilidad:** BAJA
**Impacto:** MEDIO
**Prioridad:** P2

---

### CON-009: Variable estática gpsUploadEjecutando sin volatile

**Severidad:** MEDIA
**Categoría:** Concurrency / Visibility
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Línea:** ~107

**Problema:**
```java
private static boolean gpsUploadEjecutando = false; // Sin volatile
```

Sin `volatile`, los cambios a esta variable pueden no ser visibles inmediatamente en otros threads. El bloque `synchronized` ayuda para las rutas protegidas, pero existe una ventana de race.

**Consecuencia:** Dos threads podrían iniciar subida de GPS simultáneamente.
**Probabilidad:** BAJA
**Impacto:** MEDIO
**Prioridad:** P2

---

### CON-010: SimpleDateFormat compartido como static final

**Severidad:** ALTA
**Categoría:** Concurrency / Thread Safety
**Archivo:** DNCE/src/gob/inei/dnce/util/Util.java
**Línea:** ~76

**Problema:**
```java
public static final SimpleDateFormat formatoFechaEnaho = new SimpleDateFormat("dd/MM/yyyy");
```

`SimpleDateFormat` NO es thread-safe. Compartir una instancia estática entre threads puede causar `ArrayIndexOutOfBoundsException` o fechas incorrectas.

**Consecuencia:** Parseo de fechas corrupto bajo concurrencia.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## 3. Matriz de Riesgo de Concurrencia

| Hallazgo | Thread A | Thread Riesgo | Recurso Compartido | Tipo |
|----------|----------|---------------|-------------------|------|
| CON-001 | AsyncTask (background) | Main Thread (UI) | Activity reference | Memory Leak |
| CON-002 | AsyncTask (background) | Main Thread (UI) | ProgressDialog | Crash |
| CON-003 | doInBackground | Main Thread | ProgressDialog widget | Crash |
| CON-004 | TimerTask | Main Thread | Activity reference | Memory Leak |
| CON-005 | TimerTask | Main Thread | Activity.nro_captura | Race |
| CON-007 | SyncHttpClient | Callback thread | ConsultaInfo object | Race |
| CON-010 | Thread A | Thread B | SimpleDateFormat | Race |

---

## 4. Escenarios de Race Condition

### Escenario 1: Rotación durante exportación
```
Main Thread                    AsyncTask (background)
    │                               │
    ├── Usuario inicia exportación  │
    │   └→ new Exportacion(this)    │
    │                               ├── doInbackground()
    ├── Rotación de pantalla        │   └→ Exporta datos...
    ├── Activity A destruido        │
    ├── Activity B creado           │
    │                               ├── onPostExecute()
    │                               │   └→ pDialog.dismiss() ← CRASH
    │                               │      (Activity A destruido)
```

### Escenario 2: Timer y destrucción de Activity
```
TimerTask Thread              Main Thread
    │                           │
    ├── nrocaptura++            │
    ├── actividad.setNro_captura│
    │   (¿Activity sigue vivo?)│
    │                           ├── onDestroy()
    │                           │   └→ stopService()
    ├── Accede a actividad      │
    │   (¿Null? ¿Destruido?)   │
    │   └→ Crash o leak         │
```

---

## 5. Recomendaciones (NO IMPLEMENTAR)

| # | Recomendación | Prioridad |
|---|---------------|-----------|
| 1 | Eliminar referencia a Activity en AsyncTask, usar WeakReference | P0 |
| 2 | No mostrar ProgressDialog directamente, usar lifecycle-aware components | P0 |
| 3 | Mover operaciones de BD a background thread con Handler o AsyncTask | P0 |
| 4 | Eliminar referencia directa a Activity en InfoGPS, usar WeakReference | P0 |
| 5 | Usar editor.apply() en lugar de editor.commit() | P1 |
| 6 | Sincronizar variable gpsUploadEjecutando con volatile | P2 |
| 7 | Usar SimpleDateFormat por thread o sincronizar | P1 |
| 8 | Usar thread pool en lugar de Thread.new() | P2 |
| 9 | Agregar temporizador.purge() después de cancel() | P2 |
