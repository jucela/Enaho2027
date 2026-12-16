# RESUMEN EJECUTIVO DE AUDITORÍA — APLICATIVO ENAHO 2026

## Estado General del Aplicativo

El aplicativo es un sistema legacy de encuestas móviles desarrollado en Java 6 para Android. Presenta **problemas estructurales críticos** que explican los ANR y la inestabilidad reportada. El problema raíz es que **todas las operaciones de base de datos y red se ejecutan en el hilo principal (Main Thread)** sin ningún mecanismo de threading.

---

## 1. Principales Riesgos

| # | Riesgo | Severidad | Categoría |
|---|--------|-----------|-----------|
| 1 | Todas las operaciones SQLite en Main Thread | CRÍTICO | ANR |
| 2 | Context estático en DatabaseHelper (memory leak) | CRÍTICO | Memoria |
| 3 | AsyncTask retiene referencia a Activity | CRÍTICO | Memoria |
| 4 | SSL deshabilitado completamente | CRÍTICO | Seguridad |
| 5 | Credenciales hardcodeadas en código | CRÍTICO | Seguridad |
| 6 | SyncHttpClient en Main Thread | CRÍTICO | ANR/Red |
| 7 | Callbacks HTTP retornan antes de completarse | CRÍTICO | Concurrency |
| 8 | InfoGPS retiene Activity (memory leak) | CRÍTICO | Memoria |
| 9 | Operaciones de BD en loops sin transacciones | CRÍTICO | ANR |
| 10 | Copia de BD completa en Main Thread | CRÍTICO | ANR/I/O |

---

## 2. ¿Cuáles pueden explicar los ANR?

**SÍ, los siguientes problemas explican directamente los ANR:**

| Hallazgo | Evidencia | Certeza |
|----------|-----------|---------|
| grabarOrThrow() en Main Thread | FragmentFormWithoutXML.java:138 | CONFIRMADO |
| cargarDatosOrThrow() en Main Thread | FragmentFormWithoutXML.java:155 | CONFIRMADO |
| corregirDataMiembro() con N writes | Enaho01Service.java:597 | CONFIRMADO |
| eliminarCap200() con cascada | Enaho01Service.java:523 | CONFIRMADO |
| generarCopiaBD() en Main Thread | HogarService.java:693 | CONFIRMADO |
| SyncHttpClient en Main Thread | EnahoWebService.java:757+ | CONFIRMADO |
| editor.commit() en Main Thread | Preferencias.java (6 ubicaciones) | CONFIRMADO |

**Escenario más probable de ANR:**
```
Usuario presiona SIGUIENTE
  → grabarOrThrow() [Main Thread]
    → Service.guardarCap200() [Main Thread]
      → DAO.saveOrUpdate() [Main Thread]
        → SQLiteDatabase.insertOrThrow() [Main Thread]
          → Si BD fragmentada: ANR
```

---

## 3. ¿Cuáles pueden explicar que vuelva al Activity principal?

| Problema | Mecanismo | Certeza |
|----------|-----------|---------|
| Excepción no controlada | Activity destruida → regresa a anterior | PROBABLE |
| finish() desde Activity secundaria | Navegación hacia atrás | POSIBLE |
| OutOfMemoryError | Proceso terminado por Android | POSIBLE |
| SQLiteException | Crash → Activity destruida | PROBABLE |
| WindowManager$BadTokenException | Crash por ProgressDialog | CONFIRMADO |

---

## 4. ¿Cuáles pueden provocar pérdida de estado?

| Problema | Mecanismo | Certeza |
|----------|-----------|---------|
| Process death | Android mata proceso en background | PROBABLE |
| Activity recreation sin savedInstanceState | si configChanges no cubre todo | POSIBLE |
| Excepción en grabarOrThrow() | Datos no guardados | CONFIRMADO |
| Back press sin confirmación | Usuario cierra sin guardar | PROBABLE |
| rotación sin guardado previo | Estado temporal perdido | POSIBLE |

---

## 5. ¿Cuáles pueden provocar problemas SQLite?

| Problema | Impacto | Certeza |
|----------|---------|---------|
| Sin transacciones en services principales | Datos inconsistentes | CONFIRMADO |
| Context estático en DatabaseHelper | Connection leak | CONFIRMADO |
| Cursors potencialmente sin cerrar | Resource leak | PROBABLE |
| releaseMemory() después de cada operación | Degradación de rendimiento | CONFIRMADO |
| Operaciones en Main Thread | ANR | CONFIRMADO |
| Operaciones en loops sin transacciones | ANR | CONFIRMADO |

---

## 6. ¿Cuáles pueden provocar problemas de red?

| Problema | Impacto | Certeza |
|----------|---------|---------|
| SSL deshabilitado | Interceptación de datos | CONFIRMADO |
| Credenciales hardcodeadas | Robo de credenciales | CONFIRMADO |
| SyncHttpClient en Main Thread | ANR | CONFIRMADO |
| ProgressDialog no cancelable | Usuario atrapado | CONFIRMADO |
| Race conditions en callbacks | Datos vacíos, crash | CONFIRMADO |
| FTP sin cifrado | Interceptación | CONFIRMADO |

---

## 7. ¿Cuáles pueden provocar problemas GPS?

| Problema | Impacto | Certeza |
|----------|---------|---------|
| Service retiene Activity | Memory leak | CONFIRMADO |
| TimerTask accede a UI desde background | Race condition | CONFIRMADO |
| Doble bind en onResume | Service leak | CONFIRMADO |
| Timer no se limpia con purge() | Tareas fantasma | CONFIRMADO |
| Upload periódico sin Internet | Consumo de batería | CONFIRMADO |

---

## 8. ¿Cuáles requieren corrección inmediata?

| # | Hallazgo | Prioridad |
|---|----------|-----------|
| 1 | Mover operaciones SQLite a background thread | P0 |
| 2 | Eliminar Context estático en DatabaseHelper | P0 |
| 3 | Eliminar referencia a Activity en AsyncTask | P0 |
| 4 | Restaurar verificación SSL | P0 |
| 5 | Eliminar credenciales hardcodeadas | P0 |
| 6 | Eliminar SyncHttpClient en Main Thread | P0 |
| 7 | Corregir NPE en location.getLatitude() | P0 |
| 8 | Corregir race conditions en callbacks HTTP | P0 |
| 9 | Agregar transacciones en services | P1 |
| 10 | Eliminar ProgressDialog, usar alternativas | P0 |

---

## 9. ¿Cuáles requieren pruebas para confirmarse?

| Hallazgo | Prueba sugerida |
|----------|-----------------|
| ANR por grabarOrThrow() | Navegar 50 veces rápido en dispositivo lento |
| Memory leak por DatabaseHelper | MAT después de 10 rotaciones |
| Memory leak por AsyncTask | MAT después de exportación + rotación |
| Crash por ProgressDialog | Rotar durante exportación |
| Crash por_callbacks HTTP | Consultar mensajes sin Internet |
| ANR por corregirData() | Ejecutar con 10+ hogares |
| ANR por generarCopiaBD() | Eliminar hogar con BD >10MB |

---

## 10. ¿Cuál debería ser el orden de intervención?

```
FASE 1 (URGENTE) → ANR + Seguridad
  │
  ├── Mover SQLite a background thread
  ├── Eliminar Context estático
  ├── Restaurar SSL
  └── Eliminar credenciales
  │
FASE 2 (URGENTE) → SQLite + Concurrencia
  │
  ├── Agregar transacciones
  ├── Eliminar reference leaks
  └── Corregir race conditions
  │
FASE 3 (IMPORTANTE) → Navegación + Ciclo de vida
  │
  ├── AsyncTask → WeakReference
  ├── ProgressDialog → alternativas
  └── GPS Service lifecycle
  │
FASE 4 (IMPORTANTE) → Red + GPS
  │
  ├── SyncHttpClient → background
  ├── Corregir callbacks
  └── FTP → FTPS
  │
FASE 5 (MEJORA) → Optimización
  │
  ├── ViewPager offscreen limit
  ├── SQLite indexes
  └── Batch operations
  │
FASE 6 (VALIDACIÓN) → Pruebas de regresión
```

---

## Documentos Generados

```
docs/
├── 00_RESUMEN_AUDITORIA.md          ← Este documento
├── 01_AUDITORIA_ARQUITECTURA.md     ← Mapa de arquitectura
├── 02_AUDITORIA_ANR.md              ← Análisis de ANR
├── 03_AUDITORIA_SQLITE.md           ← Auditoría SQLite
├── 04_AUDITORIA_CONCURRENCIA.md     ← Auditoría concurrencia
├── 05_AUDITORIA_MEMORIA.md          ← Auditoría memoria
├── 06_AUDITORIA_NAVEGACION.md       ← Auditoría navegación
├── 07_AUDITORIA_RED_GPS.md          ← Auditoría red y GPS
├── 08_AUDITORIA_ERRORES.md          ← Auditoría excepciones
├── 09_PLAN_PRUEBAS.md               ← Plan de pruebas
└── 10_PLAN_CORRECCIONES.md          ← Plan de correcciones
```

---

## Tabla Resumen de Hallazgos

| ID | Severidad | Categoría | Archivo | Método | Problema | Prioridad |
|----|-----------|-----------|---------|--------|----------|-----------|
| ANR-001 | CRÍTICA | ANR | FragmentFormWithoutXML.java | grabarOrThrow() | SQLite en Main Thread | P0 |
| ANR-002 | CRÍTICA | ANR | FragmentFormWithoutXML.java | cargarDatosOrThrow() | SQLite en Main Thread | P0 |
| ANR-003 | CRÍTICA | ANR | Enaho01Service.java | corregirDataMiembro() | N writes en loop | P0 |
| ANR-005 | CRÍTICA | ANR | HogarService.java | generarCopiaBD() | File I/O en Main Thread | P0 |
| ANR-009 | CRÍTICA | ANR | EnahoWebService.java | SyncHttpClient métodos | Red en Main Thread | P0 |
| MEM-001 | CRÍTICA | Memoria | DatabaseHelper.java | constructor | Static Context | P0 |
| MEM-003 | CRÍTICA | Memoria | Exportacion/Importacion/etc | constructor | AsyncTask Activity ref | P0 |
| MEM-004 | CRÍTICA | Memoria | InfoGPS.java | setData() | Service Activity ref | P0 |
| RED-001 | CRÍTICA | Seguridad | MySSLSocketFactory.java | TrustManager | SSL deshabilitado | P0 |
| RED-002 | CRÍTICA | Seguridad | HttpConfig/EnahoWebService | setBasicAuth | Credenciales hardcodeadas | P0 |
| ERR-001 | ALTA | Excepción | EnahoWebService.java | invokeGpsUpload1() | NPE en location | P0 |
| ERR-005 | MEDIA | Excepción | FragmentForm.java | field init | getActivity() null | P2 |
| CON-007 | ALTA | Concurrency | EnahoWebService.java | invokeConsultaInfo1() | Race condition | P0 |
| SQL-004 | CRÍTICA | SQLite | Enaho01Service.java | corregirDataMiembro() | Sin transacciones | P0 |
