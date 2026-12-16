# AUDITORÍA DE ANR — APLICATIVO ENAHO 2026

## Resumen Ejecutivo

El aplicativo ejecuta **100% de las operaciones de SQLite en el hilo principal (UI/Main Thread)**. No existe ningún mecanismo de threading (AsyncTask, HandlerThread, Loader, etc.) en la cadena Fragment → Service → DAO. Esto constituye la causa raíz de los ANR.

---

## HALLAZGOS CRÍTICOS — RIESGO DIRECTO EN MAIN THREAD

### ANR-001: FragmentFormWithoutXML.grabarOrThrow() en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** DNCE/src/gob/inei/dnce/components/FragmentFormWithoutXML.java
**Método:** grabarOrThrow()
**Línea:** ~138-151

**Problema:**
El método `grabar()` llama directamente a `grabarOrThrow()` en el Main Thread. Todos los Fragments concretos (Cap100, Cap200, Cap600, etc.) sobreescriben este método para ejecutar operaciones de SQLite.

**Evidencia:**
```java
public final boolean grabar() {
    try {
        boolean b = grabarOrThrow(); // ← MAIN THREAD
        ...
    }
}
```

**Flujo:**
```
Usuario presiona SIGUIENTE
  → Fragment.grabar()
    → grabarOrThrow()
      → Service.guardarCap100()
        → DAO.saveOrUpdate()
          → SQLiteDatabase.insertOrThrow() ← BLOQUEANTE
```

**Condición para que ocurra:** Cada vez que el usuario navega entre preguntas.
**Consecuencia:** Pantalla congelada, ANR si la BD tiene datos o está fragmentada.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-002: FragmentFormWithoutXML.cargarDatosOrThrow() en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** DNCE/src/gob/inei/dnce/components/FragmentFormWithoutXML.java
**Método:** cargarDatos()
**Línea:** ~155-166

**Problema:**
El método `cargarDatos()` llama a `cargarDatosOrThrow()` en el Main Thread. Cada Fragment carga sus datos desde SQLite al mostrarse.

**Evidencia:**
```java
public final void cargarDatos() {
    esCargaInicial = true;
    antesCargarDatos();
    try {
        cargarDatosOrThrow(); // ← MAIN THREAD
    }
    ...
}
```

**Flujo:**
```
Fragment se muestra
  → cargarDatos()
    → cargarDatosOrThrow()
      → Service.findCap100()
        → DAO.rawQuery() ← BLOQUEANTE
```

**Condición para que ocurra:** Cada vez que se muestra o recrea un Fragment.
**Consecuencia:** Pantalla en blanco durante carga, ANR si la consulta es compleja.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-003: Enaho01Service.corregirDataMiembro() — Loop de writes en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/Enaho01Service.java
**Método:** corregirDataMiembro()
**Línea:** ~597

**Problema:**
Itera through todos los miembros del hogar y ejecuta `getDao().updateCap200()` para CADA miembro individualmente. Si un hogar tiene 5 miembros, son 5 operaciones de escritura en loop.

**Evidencia:**
```java
for (Cap200Entity miembro : miembros) {
    getDao().updateCap200(miembro); // ← N writes en loop
}
```

**Condición para que ocurra:** Al insertar o eliminar un miembro del hogar.
**Consecuencia:** ANR con hogares que tengan varios miembros.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-004: Enaho01Service.corregirDataMiembroInsertar() — Loop de writes en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/Enaho01Service.java
**Método:** corregirDataMiembroInsertar()
**Línea:** ~637

**Problema:**
Mismo patrón que ANR-003 pero para inserciones. Itera y actualiza cada miembro.

**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-005: HogarService.generarCopiaBD() — File I/O en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / I/O
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/HogarService.java
**Método:** generarCopiaBD()
**Línea:** ~693

**Problema:**
Copia la base de datos completa a almacenamiento interno Y externo de forma síncrona. Esto es operación de E/S de archivo que puede tomar varios segundos.

**Flujo:**
```
eliminarHogar()
  → generarCopiaBD() ← COPIA COMPLETA DE BD
    → FileOutputStream.write()
  → getDao().eliminarHogar()
  → corregirNroOrdenHogares()
  → corregirNroHogares()
```

**Condición para que ocurra:** Al eliminar un hogar.
**Consecuencia:** ANR durante la copia de la base de datos.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-006: HogarService.corregirData() — Operación masiva en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/HogarService.java
**Método:** corregirData()
**Línea:** ~74

**Problema:**
Itera through TODOS los hogares y para cada uno ejecuta `corregirData(he)` que internamente hace 25+ operaciones de BD por hogar (4 reads + 1 write por miembro × N miembros).

**Evidencia:**
```java
for (HogarEntity he : hogares) {
    corregirData(he); // ← 25+ operaciones por hogar
}
```

**Condición para que ocurra:** En inicialización o corrección de datos.
**Consecuencia:** ANR masivo, pantalla congelada por minutos.
**Probabilidad:** MEDIA (depende de cuándo se invoca)
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### ANR-007: Enaho01Service.eliminarCap200() — Cascade de operaciones en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/Enaho01Service.java
**Método:** eliminarCap200()
**Línea:** ~523

**Problema:**
Ejecuta una cadena de operaciones: eliminar → corregir data → eliminar relaciones. Cada paso es una operación de BD.

**Flujo:**
```
eliminarCap200(r)
  → getDao().eliminarCap200(r)       // DELETE
  → corregirDataMiembro(r)           // N updates en loop
  → enaho01AService.eliminarCap200Relacionados()  // 2 DELETEs
```

**Condición para que ocurra:** Al eliminar un miembro del cap 200.
**Consecuencia:** ANR con múltiples operaciones en cascada.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-008: Preferencias.editor.commit() en Main Thread

**Severidad:** ALTA
**Categoría:** ANR / I/O
**Archivo:** ENAHO2017/src/gob/inei/enaho/context/Preferencias.java
**Método:** setSupervisionPersonaElegida(), setUser(), setModoLogueo(), setSubsistema()
**Líneas:** 47, 65, 78, 95, 107, 114

**Problema:**
Todos los métodos de escritura usan `editor.commit()` que es síncrono y bloquea el hilo hasta que la escritura en disco se complete. Deberían usar `editor.apply()`.

**Evidencia:**
```java
editor.commit(); // ← BLOQUEANTE en Main Thread
```

**Condición para que ocurra:** Cada preferencia guardada.
**Consecuencia:** Micro-ANR en cada guardado de preferencia.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1

---

### ANR-009: SyncHttpClient en Main Thread (EnahoWebService)

**Severidad:** CRÍTICA
**Categoría:** ANR / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Métodos:** invokeConsultaTotalMensajes1(), invokeConsultaListaMensajes1(), invokeConsultaUploadPlanRuta1(), consultaHoraServidor1()
**Líneas:** 757, 796, 1026, 1077

**Problema:**
Usan `SyncHttpClient` que ejecuta la petición HTTP de forma síncrona. Si se llama desde Main Thread, bloquea hasta que la red responda (timeout potencial de 30+ segundos).

**Evidencia:**
```java
SyncHttpClient client = new SyncHttpClient();
client.post(SERVICE_URL_MENSAJES, params, new JsonHttpResponseHandler() { ... });
```

**Condición para que ocurra:** Al consultar mensajes, plan de ruta, hora del servidor.
**Consecuencia:** ANR si la red es lenta o no disponible.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### ANR-010: FTP en Main Thread (EnahoUtil)

**Severidad:** ALTA
**Categoría:** ANR / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/common/EnahoUtil.java
**Método:** leerUltimoAPK()
**Línea:** ~1244

**Problema:**
Realiza conexión FTP que es operación de red bloqueante. No hay garantía de que se ejecute en background thread.

**Condición para que ocurra:** Al verificar actualizaciones de APK.
**Consecuencia:** ANR si la conexión FTP es lenta.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## HALLAZGOS DE RIESGO INDIRECTO

### ANR-011: Enaho01Service.actualizarP201P_p215_216() — 4 reads en cadena

**Severidad:** ALTA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/Enaho01Service.java
**Método:** actualizarP201P_p215_216()
**Línea:** ~181

**Problema:**
Cadena de 4 consultas de BD separadas:
1. hogarService.findPersonaPanel()
2. segmentacionService.findConglomeradoById()
3. hogarService.findHogarEntity()
4. viviendaService.findNroHogaresFromTablaVivienda()

**Condición para que ocurra:** Al crear/modificar jefe de hogar.
**Consecuencia:** 4 operaciones de lectura en secuencia.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1

---

### ANR-012: Enaho01Service.crearModificarJefeHogar() — 6+ operations in chain

**Severidad:** ALTA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/Enaho01Service.java
**Método:** crearModificarJefeHogar()
**Línea:** ~408

**Problema:**
Cadena: findJefeHogar → findHogarEntity → findConglomeradoById → actualizarP201P → guardarCap200. Total: 6+ operaciones de BD.

**Condición para que ocurra:** Al modificar el jefe de hogar.
**Consecuencia:** Múltiples operaciones de BD en cascada.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1

---

### ANR-013: HogarService.getFechaReferenciaParaRecuperaciones() — Business logic on Main Thread

**Severidad:** ALTA
**Categoría:** ANR / Lógica
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/HogarService.java
**Método:** getFechaReferenciaParaRecuperaciones()
**Línea:** ~901

**Problema:**
Múltiples reads de BD + iteración + parseo de fechas. Toda la lógica de negocio se ejecuta en Main Thread.

**Condición para que ocurra:** Al calcular fechas de referencia.
**Consecuencia:** Procesamiento pesado en UI thread.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1

---

### ANR-014: HogarService.puedeDiligenciarCuestionarios() — Validation chain

**Severidad:** ALTA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/HogarService.java
**Método:** puedeDiligenciarCuestionarios()
**Línea:** ~403

**Problema:**
Múltiples reads de BD para validar si el usuario puede diligenciar. Se ejecuta en cada navegación.

**Condición para que ocurra:** En cada cambio de fragment.
**Consecuencia:** Operación de validación bloqueante.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1

---

### ANR-015: Enaho01AService.corregirP500C_OtrosItem4() — Loop de writes

**Severidad:** ALTA
**Categoría:** ANR / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/Enaho01AService.java
**Método:** corregirP500C_OtrosItem4()
**Línea:** ~638

**Problema:**
Itera through todos los miembros y ejecuta `getDao().corregirP500C_Otros_Item4(m)` para cada uno.

**Condición para que ocurra:** Al limpiar datos del capítulo 500.
**Consecuencia:** N writes en loop.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## MAPA DE RIESGO ANR

### Riesgo Directo
| Método | Ubicación | Operación |
|--------|-----------|-----------|
| grabarOrThrow() | FragmentFormWithoutXML | SQLite write |
| cargarDatosOrThrow() | FragmentFormWithoutXML | SQLite read |
| editor.commit() | Preferencias (6 métodos) | File I/O |
| SyncHttpClient | EnahoWebService (4+ métodos) | Network I/O |
| leerUltimoAPK() | EnahoUtil | FTP I/O |

### Riesgo Indirecto
| Método | Cadena de llamadas | Operación final |
|--------|-------------------|-----------------|
| eliminarCap200() | Service → DAO → SQLite (cascade) | 4+ writes |
| corregirDataMiembro() | Service → DAO → SQLite (loop) | N writes |
| corregirDataMiembroInsertar() | Service → DAO → SQLite (loop) | N writes |
| crearModificarJefeHogar() | Service → 4 Services → DAO | 6+ reads/writes |
| getFechaReferenciaParaRecuperaciones() | Service → DAO → loop → parse | Multi-read |

### Riesgo de Ciclo
| Método | Iteración | Impacto |
|--------|-----------|---------|
| corregirData() | N hogares × M miembros × 4 operations | O(N×M) |
| corregirDataMiembro() | M miembros × 1 write | O(M) |
| corregirP500C_OtrosItem4() | M miembros × 1 write | O(M) |

---

## ESCENARIOS DE ANR CONFIRMADOS

### Escenario A: Navegación entre preguntas (CONFIRMADO POR CÓDIGO)
```
Usuario presiona SIGUIENTE
  ↓
Fragment.onRetrocederPagina()
  ↓
grabarSinValidar()
  ↓
grabarOrThrow()
  ↓
Service.guardarCap200()
  ↓
DAO.saveOrUpdate()
  ↓
SQLiteDatabase.insertOrThrow()
  ↓
ANR si BD está fragmentada o lenta
```

### Escenario B: Eliminación de miembro (CONFIRMADO POR CÓDIGO)
```
Usuario elimina miembro
  ↓
Enaho01Service.eliminarCap200()
  ↓
DAO.eliminarCap200()          [DELETE]
  ↓
corregirDataMiembro()         [N× UPDATE]
  ↓
enaho01AService.eliminarCap200Relacionados() [2× DELETE]
  ↓
UI congelada
  ↓
ANR
```

### Escenario C: Carga de fragment con muchos datos (CONFIRMADO POR CÓDIGO)
```
Fragment se muestra
  ↓
cargarDatos()
  ↓
cargarDatosOrThrow()
  ↓
Service.findCap100() + findCap200() + ...
  ↓
DAO.rawQuery() [varias consultas]
  ↓
Iteración sobre Cursor
  ↓
Construcción de UI
  ↓
ANR si datos son abundantes
```

### Escenario D: Eliminación de hogar con copia de BD (CONFIRMADO POR CÓDIGO)
```
Usuario elimina hogar
  ↓
HogarService.eliminarHogar()
  ↓
generarCopiaBD() ← COPIA COMPLETA DE BD
  ↓
FileOutputStream.write() [MB de datos]
  ↓
DAO.eliminarHogar()
  ↓
corregirNroOrdenHogares()
  ↓
corregirNroHogares()
  ↓
ANR durante copia
```

---

## PRUEBAS RECOMENDADAS PARA CONFIRMAR ANR

| ID | Escenario | Dispositivo | Condición | Duración esperada |
|----|-----------|-------------|-----------|-------------------|
| T-001 | Navegar siguiente/anterior 50 veces rápido | Dispositivo lento | BD con datos | >5s = riesgo |
| T-002 | Eliminar miembro de hogar con 8+ miembros | Cualquier dispositivo | Datos cargados | >3s = riesgo |
| T-003 | Eliminar hogar | Cualquier dispositivo | BD >10MB | >5s = riesgo |
| T-004 | Abrir fragment con datos de 20+ personas | Cualquier dispositivo | Datos cargados | >3s = riesgo |
| T-005 | Consultar mensajes sin Internet | Cualquier dispositivo | Sin red | >10s = ANR seguro |
| T-006 | Rotar dispositivo durante carga de datos | Cualquier dispositivo | Datos cargados | Crash o ANR |
