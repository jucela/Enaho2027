# AUDITORÍA DE SQLite — APLICATIVO ENAHO 2026

## 1. Arquitectura de Base de Datos

### 1.1 Configuración
- **Nombre BD:** `enaho2026_produccion.db`
- **Versión:** 57 (migraciones desde versión 2)
- **Helper:** MyDatabaseHelper → DatabaseHelper → SQLiteOpenHelper
- **Path:** `D:\PROYECTOS_ENAHO_A15\ENAHO030926\enaho2025\ENAHO2017\src\gob\inei\enaho\dao\MyDatabaseHelper.java`

### 1.2 Patrón de Conexión
```
MyDatabaseHelper (SQLiteOpenHelper)
    ↓
DatabaseHelper (DNCE library)
    ↓
SQLiteDAO (acceso directo a SQLiteDatabase)
```

**Problema fundamental:** La clase `DatabaseHelper` almacena el Context en un campo estático:
```java
// DatabaseHelper.java, línea 29
protected static Context context;  // ← LEAK DE MEMORIA
```

---

## 2. HALLAZGOS CRÍTICOS

### SQL-001: Context estático en DatabaseHelper (MEMORY LEAK)

**Severidad:** CRÍTICA
**Categoría:** Memoria / SQLite
**Archivo:** DNCE/src/gob/inei/dnce/dao/DatabaseHelper.java
**Línea:** 29, 35

**Problema:**
```java
protected static Context context; // Línea 29

public DatabaseHelper(Context ctx, String nombre, int version) {
    super(ctx, nombre, null, version);
    context = ctx; // Línea 35 — Asigna Activity Context a campo estático
}
```

El Context del Activity se almacena en un campo estático que nunca se libera. Cuando se rota la pantalla o se destruye la Activity, la nueva instancia sobreescribe el campo, pero cualquier referencia capturada antes (Toast, etc.) mantiene la referencia al Activity anterior.

**Evidencia de uso:**
- `DatabaseHelper.onCreate()` línea 54: `Toast.makeText(context, ...)`
- `DatabaseHelper.cargarXML()` línea 83: `context.getResources().openRawResource()`
- `SQLiteDAO.mostrarMensaje()` línea 50: `Toast.makeText(DatabaseHelper.context, ...)`

**Consecuencia:** Memory leak permanente del último Activity que creó el DatabaseHelper.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### SQL-002: Todas las operaciones en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / SQLite
**Archivo:** Múltiples (todos los Services y DAOs)

**Problema:**
No existe ningún mecanismo de threading para operaciones de SQLite. La cadena completa:
```
Fragment.grabarOrThrow() [Main Thread]
  → Service.guardar*() [Main Thread]
    → DAO.saveOrUpdate() [Main Thread]
      → SQLiteDatabase.insertOrThrow() [Main Thread]
```

**Detalle por operación:**

| Operación | Service | Método | Thread |
|-----------|---------|--------|--------|
| INSERT/UPDATE | Enaho01Service | guardarCap100(), guardarCap200(), etc. | Main |
| SELECT | Enaho01Service | find*() (80+ métodos) | Main |
| DELETE | Enaho01Service | eliminarCap200(), etc. | Main |
| INSERT/UPDATE | Enaho02Service | guardarCap2000(), etc. | Main |
| SELECT | Enaho02Service | find*() | Main |
| INSERT/UPDATE | HogarService | saveOrUpdate() | Main |
| SELECT | HogarService | findHogares(), findVisitas(), etc. | Main |

**Consecuencia:** Cada operación de BD puede bloquear la UI si la BD está fragmentada o tiene muchos datos.
**Probabilidad:** ALTA (ocurre en cada interacción)
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### SQL-003: Sin uso de transacciones en Services principales

**Severidad:** ALTA
**Categoría:** SQLite / Rendimiento
**Archivos:** Enaho01Service, Enaho01AService, Enaho02Service, Enaho04Service, HogarService

**Problema:**
Los servicios principales NO usan transacciones explícitas (`beginTransaction()` / `setTransactionSuccessful()` / `endTransaction()`). Cada `saveOrUpdate()` abre la BD, realiza la operación y cierra.

**Excepciones:**
- `MarcoService` SÍ usa transacciones (startTX/commitTX/endTX)
- `SegmentacionService` SÍ usa transacciones

**Impacto:** 
- Sin transacciones, cada operación individual tiene overhead de apertura/cierre
- Operaciones múltiples (insertar cap 200 + actualizar cap 100) no son atómicas
- Si falla a mitad de una operación en cascada, quedan datos inconsistentes

**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P1

---

### SQL-004: Operaciones de BD en loops (sin transacciones)

**Severidad:** CRÍTICA
**Categoría:** SQLite / Rendimiento
**Archivos:** Enaho01Service, Enaho01AService, HogarService

**Problema:**
Múltiples métodos ejecutan operaciones de BD en loops sin transacciones:

| Método | Operación | Cantidad |
|--------|-----------|----------|
| corregirDataMiembro() | UPDATE por miembro | N writes |
| corregirDataMiembroInsertar() | UPDATE por miembro | N writes |
| corregirP500C_OtrosItem4() | UPDATE por miembro | N writes |
| corregirData() | Lectura + update por hogar | N hogares × M miembros |

**Ejemplo:**
```java
// Enaho01Service.java, línea 597
for (Cap200Entity miembro : miembros) {
    getDao().updateCap200(miembro); // Sin transacción, N operaciones
}
```

**Consecuencia:** N operaciones de BD individuales en Main Thread = ANR garantizado.
**Probabilidad:** ALTA
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### SQL-005: Posible "Cannot perform this operation because the connection pool has been closed"

**Severidad:** ALTA
**Categoría:** SQLite / Conexión
**Archivo:** Múltiples

**Problema:**
El patrón de uso es:
1. `DatabaseHelper` crea la conexión
2. Se usa en Main Thread desde Fragments
3. Si se rota la pantalla, se crea nuevo DatabaseHelper
4. La referencia estática se sobreescribe
5. Pero algún callback de AsyncTask o Thread podría intentar usar la conexión antigua

**Escenario:**
```
1. Activity A crea DatabaseHelper → context = A
2. Se inicia AsyncTask con referencia a DAO
3. Activity A se destruye (rotación)
4. Activity B crea DatabaseHelper → context = B
5. AsyncTask termina y usa DAO con referencia a DB de A
6. DB de A puede estar cerrada → SQLiteException
```

**Consecuencia:** Crash o corrupción de datos.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### SQL-006: SQLiteDatabase.releaseMemory() después de cada operación

**Severidad:** MEDIA
**Categoría:** SQLite / Rendimiento
**Archivo:** DNCE/src/gob/inei/dnce/dao/SQLiteDAO
**Método:** saveOrUpdate(), y otros

**Problema:**
```java
// Después de cada saveOrUpdate
SQLiteDatabase.releaseMemory();
```

Esta llamada fuerza a SQLite a liberar memoria cacheada, lo cual:
- Es innecesario después de cada operación individual
- Fuerza re-lectura de páginas de la BD
- Aumenta I/O innecesariamente

**Consecuencia:** Degradación de rendimiento por I/O adicional.
**Probabilidad:** ALTA
**Impacto:** BAJO
**Prioridad:** P3

---

### SQL-007: Cursors sin cerrar explícitamente

**Severidad:** ALTA
**Categoría:** SQLite / Recursos
**Archivo:** Múltiples DAOs

**Problema:**
En el patrón de `SQLiteDAO`, los Cursors se devuelven a los Services que los iteran. No siempre se cierran explícitamente en un bloque `finally`.

**Ejemplo patrón típico:**
```java
Cursor cursor = db.rawQuery(sql, args);
// ... iterar cursor
// ¿Se cierra siempre?
```

Si ocurre una excepción durante la iteración, el Cursor queda abierto.

**Consecuencia:** Leak de Cursors → leak de memoria → posible corrupción de BD.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### SQL-008: queries con rawQuery sin límite de registros

**Severidad:** MEDIA
**Categoría:** SQLite / Rendimiento
**Archivo:** Múltiples DAOs

**Problema:**
Algunas consultas pueden devolver grandes cantidades de datos sin `LIMIT`:
```java
cursor = db.rawQuery("SELECT * FROM enaho01 WHERE conglome = ?", new String[]{conglome});
```

Si un conglomerado tiene miles de registros, esto carga todo en memoria.

**Consecuencia:** Posible OutOfMemoryError o lentitud.
**Probabilidad:** BAJA
**Impacto:** MEDIO
**Prioridad:** P2

---

### SQL-009: Operaciones de BD en callbacks de red

**Severidad:** ALTA
**Categoría:** SQLite / Concurrency
**Archivo:** EnahoWebService.java

**Problema:**
Dentro de callbacks HTTP (onSuccess), se ejecutan operaciones de BD:
```java
// invokeGpsUploadListPoints1(), línea ~660
client.post(SERVICE_URL_GPS_UPLOAD, params, new JsonHttpResponseHandler() {
    @Override
    public void onSuccess(...) {
        viviendaService.updateLocationUser(...); // DB operation in callback
    }
});
```

Si el callback se ejecuta en un thread diferente al Main Thread, hay acceso concurrente a SQLite sin sincronización.

**Consecuencia:** Posible corrupción de datos o SQLException.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### SQL-010: Backup de BD en operación síncrona

**Severidad:** ALTA
**Categoría:** SQLite / I/O
**Archivo:** HogarService.java
**Método:** generarCopiaBD()
**Línea:** ~693

**Problema:**
Copia la base de datos completa (potencialmente MB) a:
- Almacenamiento interno
- Almacenamiento externo (SD Card)

De forma síncrona, en Main Thread.

**Consecuencia:** ANR durante la copia. Si la BD es grande, puede tomar 10+ segundos.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

## 3. Resumen de Transacciones

| Service | Tiene startTX/commitTX | Lo usa en la práctica |
|---------|----------------------|---------------------|
| AbstractService | Sí (no-ops) | No |
| Enaho01Service | No (hereda no-ops) | **No** |
| Enaho01AService | No | **No** |
| Enaho01BService | No | **No** |
| Enaho02Service | No | **No** |
| Enaho04Service | No | **No** |
| HogarService | No | **No** |
| MarcoService | **Sí (real)** | **Sí** |
| SegmentacionService | **Sí (real)** | **Sí** |

**Conclusión:** Solo 2 de 9 services usan transacciones. Los 7 services principales que manejan datos de encuesta NO las usan.

---

## 4. Diagrama de Flujo de Datos

```
Usuario interactúa con Fragment
    ↓
Fragment.grabarOrThrow() [Main Thread]
    ↓
Service.guardar*() [Main Thread]
    ↓
DAO.saveOrUpdate() [Main Thread]
    ↓
SQLiteDatabase.insertOrThrow() [Main Thread]
    ↓
Release memory
    ↓
Retorna al Fragment
    ↓
Fragment.cargarDatos() [Main Thread]
    ↓
Service.find*() [Main Thread]
    ↓
DAO.rawQuery() [Main Thread]
    ↓
Cursor → Entity → UI [Main Thread]
```

**Toda esta cadena se ejecuta en el Main Thread.**
