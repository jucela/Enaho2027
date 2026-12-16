# PLAN DE CORRECCIONES — APLICATIVO ENAHO 2026

## FASE 1: Corregir Problemas Críticos de ANR y Seguridad

**Objetivo:** Eliminar las causas raíz de ANR y vulnerabilidades de seguridad.
**Riesgo:** MEDIO — Cambios en patrones fundamentales.
**Dependencias:** Ninguna.

### 1.1 Mover operaciones SQLite a Background Thread

**Archivos involucrados:**
- `DNCE/src/gob/inei/dnce/components/FragmentFormWithoutXML.java`
- `ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java`
- Todos los Fragments concretos

**Métodos afectados:**
- `grabarOrThrow()` → debe ejecutarse en background
- `cargarDatosOrThrow()` → debe ejecutarse en background
- `onRetrocederPagina()` → debe guardarse en background

**Riesgo:** ALTO — Cambia el patrón fundamental de la app.
**Pruebas necesarias:** Todas las pruebas PF-001 a PF-021, PE-001 a PE-011, PA-001 a PA-005.

**Propuesta:**
```java
// FragmentFormWithoutXML.java — Cambio mínimo
public final void cargarDatos() {
    new AsyncTask<Void, Void, Boolean>() {
        @Override
        protected Boolean doInBackground(Void... voids) {
            cargarDatosOrThrow(); // ← Ahora en background
            return true;
        }
        @Override
        protected void onPostExecute(Boolean result) {
            despuesCargarDatos(); // ← UI update en main thread
        }
    }.execute();
}
```

### 1.2 Eliminar credenciales hardcodeadas

**Archivos involucrados:**
- `ENAHO2017/src/gob/inei/enaho/http/HttpConfig.java`
- `ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java` (6 ubicaciones)
- `ENAHO2017/src/gob/inei/enaho/common/EnahoUtil.java`
- `ENAHO2017/src/gob/inei/enaho/context/Configuracion.java`

**Propuesta:** Mover credenciales a SharedPreferences encriptadas o usar Android KeyStore.

### 1.3 Restaurar verificación SSL

**Archivos involucrados:**
- `ENAHO2017/src/gob/inei/enaho/service/MySSLSocketFactory.java`

**Propuesta:** Usar TrustManager estándar con certificados del servidor.

### 1.4 Corregir NPE en location.getLatitude()

**Archivo:** `ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java` línea 452

**Propuesta:** Mover `location.getLatitude()` fuera del bloque `if (location == null)`.

---

## FASE 2: Corregir Problemas SQLite/Concurrencia

**Objetivo:** Eliminar memory leaks y mejorar rendimiento de SQLite.
**Riesgo:** MEDIO.
**Dependencias:** FASE 1 completada.

### 2.1 Eliminar Context estático en DatabaseHelper

**Archivo:** `DNCE/src/gob/inei/dnce/dao/DatabaseHelper.java`

**Propuesta:**
```java
// ANTES (línea 29)
protected static Context context;

// DESPUÉS — Eliminar campo estático
// Usar getWritableDatabase().getContext() o pasar Context explícitamente
```

**Métodos afectados:**
- `onCreate()` línea 54: Reemplazar `Toast.makeText(context, ...)` 
- `cargarXML()` línea 83: Reemplazar `context.getResources()`
- `SQLiteDAO.mostrarMensaje()` línea 50: Cambiar a pasar Context

### 2.2 Eliminar referencia estática en AbstractCuestionarioFragmentActivity

**Archivo:** `ENAHO2017/src/gob/inei/enaho/dnce/components/AbstractCuestionarioFragmentActivity.java` línea 110

**Propuesta:** Eliminar `public static Context baseContext` y usar `getApplicationContext()` directamente donde se necesite.

### 2.3 Agregar transacciones en Services principales

**Archivos:**
- `Enaho01Service.java`
- `Enaho01AService.java`
- `HogarService.java`

**Propuesta:** Envolver operaciones en cascada con transacciones:
```java
SQLiteDatabase db = getDao().getDatabase();
db.beginTransaction();
try {
    getDao().eliminarCap200(r);
    corregirDataMiembro(r);
    db.setTransactionSuccessful();
} finally {
    db.endTransaction();
}
```

### 2.4 Reemplazar editor.commit() por editor.apply()

**Archivo:** `ENAHO2017/src/gob/inei/enaho/context/Preferencias.java`

**Métodos:** Todas las escrituras (6 ubicaciones)

**Propuesta:**
```java
// ANTES
editor.commit();

// DESPUÉS
editor.apply(); // Asíncrono, no bloquea Main Thread
```

### 2.5 Sincronizar SimpleDateFormat

**Archivo:** `DNCE/src/gob/inei/dnce/util/Util.java` línea 76

**Propuesta:** Usar ThreadLocal o crear instancia por uso.

---

## FASE 3: Corregir Problemas de Navegación/Ciclo de Vida

**Objetivo:** Eliminar memory leaks por AsyncTask y Service.
**Riesgo:** MEDIO.
**Dependencias:** FASE 2 completada.

### 3.1 Eliminar referencia a Activity en AsyncTask

**Archivos:**
- `Exportacion.java` línea 49
- `Importacion.java` línea 72
- `Inicializacion.java` línea 24
- `CopiaBDAutomatica.java` línea 19

**Propuesta:**
```java
// ANTES
public class Exportacion extends AsyncTask<...> {
    private Activity activity;
}

// DESPUÉS — Usar WeakReference
public class Exportacion extends AsyncTask<...> {
    private WeakReference<Activity> activityRef;
}
```

### 3.2 Eliminar ProgressDialog, usar Toast o Snackbar

**Archivos:** Todos los AsyncTask

**Propuesta:** Reemplazar ProgressDialog por indicadores de progreso no bloqueantes.

### 3.3 Eliminar referencia a Activity en InfoGPS

**Archivo:** `ENAHO2017/src/gob/inei/enaho/service/background/InfoGPS.java` línea 52

**Propuesta:** Usar WeakReference o Communication pattern via Binder.

### 3.4 Corregir bind/unbind de GPS Service

**Archivo:** `CuestionarioFragmentActivity.java`

**Propuesta:**
```java
// ANTES — Doble bind en onResume
public void onResume() {
    super.onResume();
    iniciarGpsService(); // ← Problema
}

// DESPUÉS — Solo bind una vez
@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    iniciarGpsService();
}

// No bind en onResume, solo en onCreate
```

---

## FASE 4: Corregir Red/GPS/Sincronización

**Objetivo:** Eliminar ANR por operaciones de red en Main Thread.
**Riesgo:** BAJO.
**Dependencias:** FASE 1 completada.

### 4.1 Eliminar SyncHttpClient en Main Thread

**Archivo:** `EnahoWebService.java`

**Métodos afectados:**
- `invokeConsultaTotalMensajes1()` línea 757
- `invokeConsultaListaMensajes1()` línea 796
- `invokeConsultaUploadPlanRuta1()` línea 1026
- `consultaHoraServidor1()` línea 1077

**Propuesta:** Ejecutar en background thread:
```java
public void invokeConsultaTotalMensajes1(final Context context) {
    new Thread(new Runnable() {
        @Override
        public void run() {
            SyncHttpClient client = new SyncHttpClient();
            client.post(url, params, handler);
        }
    }).start();
}
```

### 4.2 Corregir race conditions en invokeConsultaInfo1()

**Archivo:** `EnahoWebService.java` línea 849

**Propuesta:** Usar callback sincronizado:
```java
public void invokeConsultaInfo1(String dni, final Callback callback) {
    client.post(url, params, new JsonHttpResponseHandler() {
        @Override
        public void onSuccess(...) {
            callback.onResult(info); // ← Ahora síncrono con el callback
        }
    });
}
```

### 4.3 Agregar purge() a Timer

**Archivo:** `InfoGPS.java` línea 288

**Propuesta:**
```java
private void pararTracker() {
    if (temporizador != null) {
        temporizador.cancel();
        temporizador.purge(); // ← AGREGAR
    }
}
```

### 4.4 FTP → FTPS o SFTP

**Archivo:** `EnahoUtil.java` línea 1219

**Propuesta:** Usar FTPS (FTP over TLS) o SFTP.

---

## FASE 5: Optimizar Rendimiento

**Objetivo:** Reducir tiempo de respuesta y consumo de memoria.
**Riesgo:** BAJO.
**Dependencias:** FASE 3 completada.

### 5.1 Usar ViewPager2 con offscreen limit

**Propuesta:** Limitar fragments en memoria:
```java
viewPager.setOffscreenPageLimit(3); // Solo 3 fragments en memoria
```

### 5.2 Eliminar releaseMemory() después de cada operación

**Archivo:** `DNCE/src/gob/inei/dnce/dao/SQLiteDAO.java`

**Propuesta:** Eliminar llamadas a `SQLiteDatabase.releaseMemory()` después de cada operación.

### 5.3 Agregar índices a tablas frecuentes

**Propuesta:** Analizar queries frecuentes y agregar índices en SQLite.

### 5.4 Optimizar corregirDataMiembro()

**Archivo:** `Enaho01Service.java` línea 597

**Propuesta:** Usar batch update en lugar de updates individuales:
```java
// ANTES — N updates individuales
for (Cap200Entity m : miembros) { dao.updateCap200(m); }

// DESPUÉS — Un solo batch
db.beginTransaction();
for (Cap200Entity m : miembros) { dao.updateCap200(m); }
db.setTransactionSuccessful();
db.endTransaction();
```

---

## FASE 6: Pruebas de Regresión

**Objetivo:** Verificar que los cambios no rompen funcionalidad existente.
**Riesgo:** BAJO.
**Dependencias:** FASES 1-5 completadas.

### Pruebas Obligatorias después de cada fase

| Fase | Pruebas Obligatorias |
|------|---------------------|
| FASE 1 | PF-001 a PF-021, PA-001 a PA-005 |
| FASE 2 | PF-001 a PF-010, PE-001 a PE-007 |
| FASE 3 | PF-001 a PF-010, PV-001 a PV-007 |
| FASE 4 | PC-001 a PC-006, PG-001 a PG-004 |
| FASE 5 | PE-001 a PE-011 |

---

## Resumen de Cambios por Fase

| Fase | Archivos | Riesgo | Dependencias |
|------|----------|--------|-------------|
| FASE 1 | FragmentFormWithoutXML, HttpConfig, EnahoWebService, MySSLSocketFactory | MEDIO | Ninguna |
| FASE 2 | DatabaseHelper, AbstractCuestionarioFragmentActivity, Enaho01Service, Preferencias, Util | MEDIO | FASE 1 |
| FASE 3 | Exportacion, Importacion, Inicializacion, CopiaBDAutomatica, InfoGPS, CuestionarioFragmentActivity | MEDIO | FASE 2 |
| FASE 4 | EnahoWebService (métodos de red), InfoGPS (Timer), EnahoUtil (FTP) | BAJO | FASE 1 |
| FASE 5 | SQLiteDAO, ViewPager config, SQL indexes | BAJO | FASE 3 |
| FASE 6 | Pruebas | BAJO | Todas |

---

## Orden de Intervención Recomendado

1. **FASE 1** — ANR y Seguridad (urgente)
2. **FASE 2** — SQLite y concurrencia (urgente)
3. **FASE 4** — Red/GPS (puede hacerse en paralelo con FASE 3)
4. **FASE 3** — Navegación/ciclo de vida (importante)
5. **FASE 5** — Optimización (mejora)
6. **FASE 6** — Pruebas (validación)

---

## Documentos Generados

| # | Documento | Descripción |
|---|-----------|-------------|
| 01 | 01_AUDITORIA_ARQUITECTURA.md | Mapa de arquitectura y componentes |
| 02 | 02_AUDITORIA_ANR.md | Análisis de ANR con escenarios |
| 03 | 03_AUDITORIA_SQLITE.md | Auditoría de SQLite |
| 04 | 04_AUDITORIA_CONCURRENCIA.md | Auditoría de concurrencia |
| 05 | 05_AUDITORIA_MEMORIA.md | Auditoría de memoria |
| 06 | 06_AUDITORIA_NAVEGACION.md | Auditoría de navegación |
| 07 | 07_AUDITORIA_RED_GPS.md | Auditoría de red y GPS |
| 08 | 08_AUDITORIA_ERRORES.md | Auditoría de excepciones |
| 09 | 09_PLAN_PRUEBAS.md | Plan de pruebas |
| 10 | 10_PLAN_CORRECCIONES.md | Plan de correcciones |
| 11 | 00_RESUMEN_AUDITORIA.md | Resumen ejecutivo |
