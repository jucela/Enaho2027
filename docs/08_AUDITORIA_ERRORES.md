# AUDITORÍA DE ERRORES — APLICATIVO ENAHO 2026

## 1. Excepciones Potenciales Identificadas

### 1.1 NullPointerException (NPE)

| ID | Ubicación | Línea | Condición | Severidad |
|----|-----------|-------|-----------|-----------|
| ERR-001 | EnahoWebService.java | 452 | location == null | ALTA |
| ERR-002 | EnahoWebService.java | 1115 | hora.get(0) lista vacía | ALTA |
| ERR-003 | EnahoWebService.java | 900 | info vacío antes de callback | ALTA |
| ERR-004 | CuestionarioFragmentActivity.java | 809 | hogar == null en isPINValido | ALTA |
| ERR-005 | FragmentForm.java | 113 | getActivity() antes de attach | MEDIA |
| ERR-006 | InfoGPS.java | various | actividad == null después de destroy | ALTA |
| ERR-007 | EnahoUtil.java | 1325 | pDialog en Activity destruido | ALTA |

---

### ERR-001: NPE en location.getLatitude() cuando location es null

**Severidad:** ALTA
**Categoría:** Exception / GPS
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** invokeGpsUpload1()
**Línea:** 452

**Problema:**
```java
if (location == null) {
    params.put("latitud", "-99.9999999");
    params.put("longitud", "-99.9999999");
    System.out.println("JUCE_EWS: WS_LAT1:" + location.getLatitude()); // ← NPE
}
```

**Evidencia:** El acceso a `location.getLatitude()` está DENTRO del bloque `if (location == null)`.
**Consecuencia:** NullPointerException → Crash.
**Probabilidad:** ALTA (cuando GPS no tiene ubicación)
**Impacto:** ALTO
**Prioridad:** P0

---

### ERR-002: IndexOutOfBoundsException en consultaHoraServidor1()

**Severidad:** ALTA
**Categoría:** Exception / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** consultaHoraServidor1()
**Línea:** 1115

**Problema:**
```java
List<String> hora = new ArrayList<>();
// ... SyncHttpClient asíncrono
return hora.get(0); // ← Lista vacía
```

**Consecuencia:** IndexOutOfBoundsException → Crash.
**Probabilidad:** ALTA (siempre ocurre por race condition)
**Impacto:** ALTO
**Prioridad:** P0

---

### ERR-003: invokeConsultaInfo1() retorna objeto vacío

**Severidad:** ALTA
**Categoría:** Exception / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** invokeConsultaInfo1()
**Línea:** 900

**Problema:**
```java
ConsultaInfo info = new ConsultaInfo();
client.post(url, params, new JsonHttpResponseHandler() {
    @Override
    public void onSuccess(...) { info.setNombre(...); }
});
return info; // ← info vacío
```

**Consecuencia:** NullPointerException cuando el receptor acceda a campos de info.
**Probabilidad:** ALTA (siempre ocurre)
**Impacto:** ALTO
**Prioridad:** P0

---

### ERR-004: NPE en isPINValido() cuando hogar es null

**Severidad:** ALTA
**Categoría:** Exception / Navegación
**Archivo:** ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java
**Método:** isPINValido()
**Línea:** 809

**Problema:**
```java
private boolean isPINValido() throws SQLException, JSONException {
    String conglome = hogar.getVivienda().getConglomerado().getCodigo(); // ← NPE si hogar es null
    // ...
}
```

**Consecuencia:** NullPointerException si `hogar` no está inicializado.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### ERR-005: getActivity() retorna null antes de fragment attach

**Severidad:** MEDIA
**Categoría:** Exception / Fragment
**Archivo:** DNCE/src/gob/inei/dnce/components/FragmentForm.java
**Línea:** 113

**Problema:**
```java
protected Context dialog_context = this.getActivity(); // ← Siempre null en construcción
```

`getActivity()` retorna `null` antes de que el Fragment sea adjuntado a una Activity. Esta inicialización siempre produce `null`.

**Consecuencia:** `dialog_context` siempre es `null` hasta que se asigne manualmente.
**Probabilidad:** SIEMPRE
**Impacto:** MEDIO
**Prioridad:** P2

---

### ERR-006: ProgressDialog en Activity destruida

**Severidad:** ALTA
**Categoría:** Exception / UI
**Archivos:** Exportacion.java, Importacion.java, Inicializacion.java

**Problema:**
```java
// En onPostExecute() — Main Thread
pDialog.dismiss(); // ← Si Activity fue destruido: WindowManager$BadTokenException
```

**Consecuencia:** WindowManager$BadTokenException → Crash.
**Probabilidad:** ALTA (rotación durante operación larga)
**Impacto:** ALTO
**Prioridad:** P0

---

### ERR-007: CalledFromWrongThreadException en Importacion

**Severidad:** ALTA
**Categoría:** Exception / Threading
**Archivo:** ENAHO2017/src/gob/inei/enaho/background/Importacion.java
**Método:** calcularPorcentajeProcesado()
**Línea:** 533

**Problema:**
```java
private void calcularPorcentajeProcesado() {
    pDialog.incrementProgressBy(1); // ← UI update desde background thread
}
```

**Consecuencia:** CalledFromWrongThreadException → Crash.
**Probabilidad:** ALTA (durante importación)
**Impacto:** ALTO
**Prioridad:** P0

---

## 2. IllegalStateException

| ID | Ubicación | Condición | Severidad |
|----|-----------|-----------|-----------|
| ERR-008 | FragmentForm | Fragment not attached | MEDIA |
| ERR-009 | FragmentManager | commit después de onSaveInstanceState | ALTA |

### ERR-008: Fragment not attached to Activity

**Severidad:** MEDIA
**Categoría:** Exception / Fragment
**Archivo:** DNCE/src/gob/inei/dnce/components/FragmentForm.java

**Problema:**
Métodos como `getActivity()`, `getFragmentManager()`, etc. pueden ser llamados cuando el Fragment no está adjunto.

**Consecuencia:** IllegalStateException: Fragment not attached to Activity.
**Probabilidad:** MEDIA
**Impacto:** MEDIO
**Prioridad:** P2

---

### ERR-009: FragmentManager state loss

**Severidad:** ALTA
**Categoría:** Exception / Fragment
**Archivo:** Múltiples (CuestionarioFragmentActivity, Fragments)

**Problema:**
Si se ejecuta `fragmentTransaction.commit()` después de `onSaveInstanceState()`, el estado del Fragment se pierde.

**Consecuencia:** IllegalStateException: Can not perform this action after onSaveInstanceState.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## 3. SQLiteException

| ID | Ubicación | Condición | Severidad |
|----|-----------|-----------|-----------|
| ERR-010 | SQLiteDAO | Connection pool closed | ALTA |
| ERR-011 | MyDatabaseHelper | Upgrade script falla | ALTA |

### ERR-010: Cannot perform this operation because the connection pool has been closed

**Severidad:** ALTA
**Categoría:** Exception / SQLite
**Archivo:** Múltiples DAOs

**Problema:**
Si un Thread intenta usar una conexión SQLite que fue cerrada por otro Thread (por destrucción de Activity), se lanza esta excepción.

**Consecuencia:** Crash con mensaje "connection pool has been closed".
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### ERR-011: Error en script de upgrade de BD

**Severidad:** ALTA
**Categoría:** Exception / SQLite
**Archivo:** ENAHO2017/src/gob/inei/enaho/dao/MyDatabaseHelper.java
**Método:** onUpgrade()
**Línea:** 133-170

**Problema:**
El upgrade ejecuta scripts SQL desde archivos raw. Si alguno falla, la BD puede quedarse en versión intermedia.

**Evidencia:**
```java
for(int v=oldVersion+1; v<=newVersion; v++) {
    cargarXMLConExcepcion(db, upgrades[v-2], "SQLSTATEMENT");
}
```

**Consecuencia:** BD corrupta o en versión inconsistente.
**Probabilidad:** BAJA
**Impacto:** CRÍTICO
**Prioridad:** P1

---

## 4. OutOfMemoryError

| ID | Ubicación | Condición | Severidad |
|----|-----------|-----------|-----------|
| ERR-012 | EnahoWebService | Archivos grandes en memoria | MEDIA |
| ERR-013 | FragmentForm | Muchos datos en UI | MEDIA |

### ERR-012: OutOfMemoryError en descarga de archivos

**Severidad:** MEDIA
**Categoría:** Exception / Memoria
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** BinaryHttpResponseHandler callback
**Línea:** ~362

**Problema:**
```java
public void onSuccess(int statusCode, Header[] headers, byte[] binaryData) {
    FileOutputStream fos = new FileOutputStream(file);
    fos.write(binaryData); // ← Archivo completo en memoria
}
```

Si el archivo es grande, `binaryData` puede agotar la memoria.

**Consecuencia:** OutOfMemoryError → Crash.
**Probabilidad:** BAJA
**Impacto:** ALTO
**Prioridad:** P2

---

## 5. Window/Token Exceptions

| ID | Ubicación | Condición | Severidad |
|----|-----------|-----------|-----------|
| ERR-014 | ProgressDialog | Activity destruido | ALTA |
| ERR-015 | DialogFragment | Activity destruido | MEDIA |

---

## 6. SecurityException

| ID | Ubicación | Condición | Severidad |
|----|-----------|-----------|-----------|
| ERR-016 | GPS | Permisos no concedidos | MEDIA |
| ERR-017 | Camera | Permisos no concedidos | MEDIA |
| ERR-018 | Storage | Permisos no concedidos | ALTA |

### ERR-016-018: Permisos en runtime

**Severidad:** MEDIA
**Categoría:** Exception / Permisos
**Archivo:** Múltiples

**Problema:**
El app targeta SDK 24 pero los permisos peligrosos (GPS, Camera, Storage) se declaran en el manifiesto sin verificación en runtime. En Android 6.0+ se necesitan permisos en runtime.

**Consecuencia:** SecurityException si los permisos no están concedidos.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## 7. NetworkOnMainThreadException

**Severidad:** CRÍTICA
**Categoría:** Exception / Red
**Archivo:** EnahoWebService.java

**Problema:**
Si el StrictMode no estuviera deshabilitado, muchas llamadas de red lanzarían esta excepción. Actualmente se deshabilita:
```java
StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
StrictMode.setThreadPolicy(policy);
```

Esto OCULTA el problema en vez de resolverlo.

**Consecuencia:** El problema existe pero está oculto por StrictMode permitAll.
**Probabilidad:** SIEMPRE (pero oculto)
**Impacto:** CRÍTICO (causa ANR)
**Prioridad:** P0

---

## 8. Resumen de Excepciones

| Excepción | Cantidad | Severidad Promedio | Prioridad |
|-----------|----------|-------------------|-----------|
| NullPointerException | 7 | ALTA | P0-P1 |
| IndexOutOfBoundsException | 1 | ALTA | P0 |
| CalledFromWrongThreadException | 1 | ALTA | P0 |
| IllegalStateException (Fragment) | 2 | MEDIA-ALTA | P1-P2 |
| SQLiteException | 2 | ALTA | P1 |
| WindowManager$BadTokenException | 2 | ALTA | P0 |
| OutOfMemoryError | 2 | MEDIA | P2 |
| SecurityException | 3 | MEDIA | P1 |
| NetworkOnMainThreadException | 1 (oculto) | CRÍTICA | P0 |

---

## 9. Excepciones NO controladas

| Ubicación | Tipo de catch | Problema |
|-----------|---------------|----------|
| EnahoWebService.java | `catch (Exception e) { e.printStackTrace(); }` | Excepciones silenciadas |
| EnahoUtil.java | `catch (Exception e) { ... }` | Excepciones silenciadas |
| MyDatabaseHelper.java | `catch (Exception e) { e.printStackTrace(); }` | Error de upgrade silenciado |

**Problema:** Las excepciones se imprimen en consola pero no se informan al usuario ni se manejan adecuadamente.

**Consecuencia:** El usuario no sabe que algo falló silenciosamente.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1
