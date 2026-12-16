# AUDITORÍA DE RED Y GPS — APLICATIVO ENAHO 2026

## 1. Arquitectura de Red

### 1.1 Clientes HTTP
| Cliente | Tipo | Uso |
|---------|------|-----|
| EnahoHttpClient | Custom (HttpURLConnection) | Nuevo API |
| AsyncHttpClient (loopj) | Librería legacy | API legacy (métodos con sufijo "1") |
| SyncHttpClient (loopj) | Librería legacy | API legacy (métodos con sufijo "1") |
| MySSLSocketFactory | SSL custom | Deshabilita verificación SSL |

### 1.2 Endpoints
| Endpoint | Método | Descripción |
|----------|--------|-------------|
| /consultaHora | GET | Hora del servidor |
| /consultaInfo | POST | Información de usuario |
| /gpsUpload | POST | Subida de ubicación GPS |
| /exportar | POST | Exportación de datos |
| /importar | POST | Importación de datos |
| /mensajes | POST | Consulta de mensajes |
| /planRuta | POST | Plan de ruta |

---

## 2. HALLAZGOS CRÍTICOS

### RED-001: SSL/TLS deshabilitado completamente (MITM)

**Severidad:** CRÍTICA
**Categoría:** Seguridad / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/MySSLSocketFactory.java
**Línea:** 27-37

**Problema:**
```java
TrustManager tm = new X509TrustManager() {
    public void checkClientTrusted(X509Certificate[] chain, String authType) {}
    public void checkServerTrusted(X509Certificate[] chain, String authType) {}
    public X509Certificate[] getAcceptedIssuers() { return null; }
};
```

El `TrustManager` acepta CUALQUIER certificado, incluyendo:
- Certificados autofirmados
- Certificados expirados
- Certificados falsificados

**Consecuencia:** Un atacante en la misma red puede interceptar TODO el tráfico HTTPS, incluyendo credenciales y datos de encuesta.
**Probabilidad:** ALTA (en redes públicas)
**Impacto:** CRÍTICO (robo de datos)
**Prioridad:** P0

---

### RED-002: Credenciales hardcodeadas en código fuente

**Severidad:** CRÍTICA
**Categoría:** Seguridad / Credenciales
**Archivos:**
- `HttpConfig.java` (líneas 4-5): `USER = "Admin200786"`, `PASSWORD = "Admin200786"`
- `EnahoWebService.java` (6 ubicaciones): `setBasicAuth("Admin200786","Admin200786")`
- `EnahoUtil.java` (línea 1221): `ftp.login("ftp-enaho", "primavera")`
- `Configuracion.java` (líneas 100-101): `USUARIO_SIS = "SIS"`, `CLAVE_SIS = "123"`

**Problema:**
Las credenciales están en texto plano en el código fuente. Son extraíbles del APK con herramientas simples (jadx, apktool).

**Consecuencia:** Cualquier persona puede extraer las credenciales del APK.
**Probabilidad:** ALTA (fácil de hacer)
**Impacto:** CRÍTICO
**Prioridad:** P0

---

### RED-003: SyncHttpClient en Main Thread

**Severidad:** CRÍTICA
**Categoría:** ANR / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Métodos:** invokeConsultaTotalMensajes1(), invokeConsultaListaMensajes1(), invokeConsultaUploadPlanRuta1(), consultaHoraServidor1()
**Líneas:** 757, 796, 1026, 1077

**Problema:**
```java
SyncHttpClient client = new SyncHttpClient();
client.post(SERVICE_URL_MENSAJES, params, new JsonHttpResponseHandler() { ... });
```

`SyncHttpClient` ejecuta la petición de forma síncrona en el thread de llamada. Si se llama desde Main Thread:
- Bloquea la UI hasta que la red responda
- Timeout típico: 30 segundos
- Si no hay Internet: ANR seguro

**Condición para que ocurra:** Cualquier consulta de mensajes/plan de ruta/hora.
**Consecuencia:** ANR con pantalla congelada.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P0

---

### RED-004: ProgressDialog no dismissable con operación de red

**Severidad:** ALTA
**Categoría:** ANR / UI
**Archivo:** EnahoWebService.java
**Múltiples métodos

**Problema:**
```java
prgDialog = new ProgressDialog(activity);
prgDialog.setCancelable(false); // ← Usuario no puede cancelar
prgDialog.show();
// ... operación de red
prgDialog.dismiss();
```

Si la red falla o es lenta, el usuario queda atrapado con un diálogo que no puede cerrar.

**Consecuencia:** Usuario forzado a cerrar la aplicación.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P1

---

### RED-005: invokeConsultaInfo1() retorna antes del callback

**Severidad:** CRÍTICA
**Categoría:** Concurrency / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** invokeConsultaInfo1()
**Línea:** ~849-901

**Problema:**
```java
public ConsultaInfo invokeConsultaInfo1(...) {
    SyncHttpClient client = new SyncHttpClient();
    client.post(url, params, new JsonHttpResponseHandler() {
        @Override
        public void onSuccess(...) {
            info.setNombre(response.getString("nombre"));
            // ... llena info
        }
    });
    return info; // ← RETORNA ANTES de que onSuccess se ejecute
}
```

El objeto `info` se retorna vacío porque el callback asíncrono aún no se ha ejecutado.

**Consecuencia:** El receptor obtiene un objeto vacío → NullPointerException.
**Probabilidad:** ALTA (siempre ocurre)
**Impacto:** ALTO
**Prioridad:** P0

---

### RED-006: consultaHoraServidor1() — IndexOutOfBoundsException

**Severidad:** CRÍTICA
**Categoría:** Concurrency / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** consultaHoraServidor1()
**Línea:** ~1077-1116

**Problema:**
```java
public String consultaHoraServidor1(...) {
    List<String> hora = new ArrayList<>();
    SyncHttpClient client = new SyncHttpClient();
    client.get(url, new JsonHttpResponseHandler() {
        @Override
        public void onSuccess(...) {
            hora.add(response.getString("hora"));
        }
    });
    return hora.get(0); // ← Lista vacía → IndexOutOfBoundsException
}
```

La lista `hora` está vacía cuando se ejecuta `hora.get(0)` porque el callback aún no se ejecutó.

**Consecuencia:** RuntimeException que crashea la app.
**Probabilidad:** ALTA (siempre ocurre)
**Impacto:** ALTO
**Prioridad:** P0

---

### RED-007: FTP sin cifrado

**Severidad:** ALTA
**Categoría:** Seguridad / Red
**Archivo:** ENAHO2017/src/gob/inei/enaho/common/EnahoUtil.java
**Línea:** ~1219

**Problema:**
```java
ftp.connect("extranet.inei.gob.pe");
ftp.login("ftp-enaho", "primavera");
```

FTP (no FTPS/SFTP) transmite credenciales y datos en texto plano.

**Consecuencia:** Credenciales y datos visibles en la red.
**Probabilidad:** ALTA
**Impacto:** ALTO
**Prioridad:** P1

---

### RED-008: NPE en location.getLatitude()

**Severidad:** ALTA
**Categoría:** Exception / GPS
**Archivo:** ENAHO2017/src/gob/inei/enaho/service/EnahoWebService.java
**Método:** invokeGpsUpload1()
**Línea:** ~447-453

**Problema:**
```java
if (location == null) {
    params.put("latitud", "-99.9999999");
    params.put("longitud", "-99.9999999");
    System.out.println("JUCE_EWS: WS_LAT1:" + location.getLatitude()); // ← NPE
}
```

Se accede a `location.getLatitude()` DESPUÉS de verificar que `location` es null.

**Consecuencia:** NullPointerException.
**Probabilidad:** ALTA (cuando location es null)
**Impacto:** ALTO
**Prioridad:** P0

---

## 3. Auditoría GPS

### 3.1 Arquitectura GPS
```
InfoGPS (Service Android)
  ↓
CapturadorGPS (util.Archivo) → LocationManager
  ↓
TimerTask (cada INTERVALO_ACTUALIZACION ms)
  ↓
EnahoWebService.invokeGpsUpload() → HTTP POST
  ↓
Servidor
```

### 3.2 HALLAZGOS GPS

#### GPS-001: GPS Service se inicia y detiene en lifecycle del Activity

**Severidad:** ALTA
**Categoría:** GPS / Lifecycle
**Archivo:** CuestionarioFragmentActivity.java

**Problema:**
```java
@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    iniciarGpsService(); // ← bindService
}

public void onResume() {
    super.onResume();
    iniciarGpsService(); // ← bindService OTRA VEZ
}

protected void onPause() {
    super.onPause();
    detenerGpsService(); // ← unbindService
}

@Override
protected void onDestroy() {
    super.onDestroy();
    detenerGpsService(); // ← unbindService
}
```

**Problemas:**
1. `iniciarGpsService()` se llama en `onCreate()` Y `onResume()` — doble bind
2. `detenerGpsService()` puede fallar si no se hizo bind
3. Si `onResume()` se llama sin `onCreate()` (como después de `onPause()`), se hace bind pero sin reiniciar el servicio

**Consecuencia:** Service leak o crash por unbind sin bind previo.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

#### GPS-002: TimerTask ejecuta upload cada INTERVALO

**Severidad:** ALTA
**Categoría:** GPS / Red
**Archivo:** InfoGPS.java
**Línea:** ~104-129

**Problema:**
```java
temporizador.scheduleAtFixedRate(new TimerTask() {
    public void run() {
        nrocaptura++;
        enahoWebService.invokeGpsUpload(InfoGPS.this); // ← Network call
    }
}, 0, INTERVALO_ACTUALIZACION);
```

Cada intervalo se ejecuta una petición HTTP. Si el usuario está en zona sin Internet, esto genera múltiples intentos fallidos que pueden acumular memoria.

**Consecuencia:** Acumulación de peticiones fallidas, consumo de batería.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P2

---

#### GPS-003: CapturadorGPS comentado

**Severidad:** MEDIA
**Categoría:** GPS / Funcionalidad
**Archivo:** InfoGPS.java
**Línea:** ~262-286

**Problema:**
El método `capturarGPS()` está comentado. El GPS solo obtiene ubicación periódica pero no registra la ruta del encuestador.

**Consecuencia:** No se registra la ruta completa del encuestador.
**Probabilidad:** SIEMPRE
**Impacto:** BAJO
**Prioridad:** BAJA

---

## 4. Diagrama de Flujo de Red

```
UI (Fragment)
  ↓
Service (método de negocio)
  ↓
EnahoWebService
  ↓
SyncHttpClient / AsyncHttpClient / EnahoHttpClient
  ↓
MySSLSocketFactory (acepta cualquier certificado)
  ↓
HttpURLConnection
  ↓
Internet → Servidor
  ↓
Respuesta → callback → Service → UI
```

**Problema:** Toda esta cadena puede ejecutarse en Main Thread.

---

## 5. Resumen de Problemas de Red

| # | Problema | Severidad | Impacto |
|---|----------|-----------|---------|
| RED-001 | SSL deshabilitado | CRÍTICO | MITM |
| RED-002 | Credenciales hardcodeadas | CRÍTICO | Robo de datos |
| RED-003 | SyncHttpClient en Main Thread | CRÍTICO | ANR |
| RED-004 | ProgressDialog no cancelable | ALTO | Usuario atrapado |
| RED-005 | invokeConsultaInfo1 retorna vacío | CRÍTICO | Datos perdidos |
| RED-006 | consultaHoraServidor1 IndexOutOfBounds | CRÍTICO | Crash |
| RED-007 | FTP sin cifrado | ALTO | Interceptación |
| RED-008 | NPE en location.getLatitude() | ALTO | Crash |
| GPS-001 | Doble bind de GPS Service | ALTO | Service leak |
| GPS-002 | Upload periódico sin Internet | MEDIO | Batería |
| GPS-003 | CapturadorGPS comentado | BAJO | Sin ruta |

---

## 6. Pruebas de Red

| ID | Escenario | Resultado esperado |
|----|-----------|-------------------|
| R-001 | Conectar sin Internet | Mensaje de error, no ANR |
| R-002 | Conectar con red lenta (>5s) | Progress bar, no ANR |
| R-003 | Conectar con SSL inválido | Rechazar conexión (actualmente acepta) |
| R-004 | Subir GPS sin Internet | Cola de reintentos, no crash |
| R-005 | Exportar datos sin Internet | Mensaje de error |
| R-006 | Rotar durante operación de red | No perder datos |
