# PLAN DE IMPLEMENTACIÓN — Permisos en Runtime para ENAHO2017

## Fecha
2026-09-17

## Objetivo

Implementar la solicitud de permisos en runtime para la aplicación ENAHO2026, cumpliendo con los requisitos de Android 6.0+ (API 23+) donde los permisos considerados "peligrosos" deben pedirse explícitamente al usuario.

## Restricciones del proyecto

- **Java 6** (sin lambdas, sin streams, sin Optional)
- **Proyecto Eclipse** (no Gradle, no Android Studio)
- **android-support-v4.jar de junio 2014** (revisión ~19.x, NO tiene `ActivityCompat.requestPermissions()`)
- **minSdkVersion="23"** (Android 6.0 Marshmallow)
- **targetSdkVersion="24"** (Android 7.0 Nougat)

## Enfoque

Usar la **API nativa de Android** `Activity.requestPermissions()` (disponible desde API 23). Como nuestro `minSdkVersion` es 23, no necesitamos actualizar el android-support-v4.jar ni usar `ActivityCompat`.

---

## PERMISOS A SOLICITAR

| Permiso | Categoría | Prioridad | Activity principal |
|---------|-----------|-----------|-------------------|
| `ACCESS_FINE_LOCATION` | Ubicación | **CRÍTICA** | LoginActivity, CuestionarioFragmentActivity |
| `ACCESS_COARSE_LOCATION` | Ubicación | **ALTA** | LoginActivity, CuestionarioFragmentActivity |
| `READ_PHONE_STATE` | Teléfono | **MEDIA** | LoginActivity |
| `CAMERA` | Cámara | **ALTA** | CameraClass |
| `WRITE_EXTERNAL_STORAGE` | Almacenamiento | **ALTA** | LoginActivity, CuestionarioFragmentActivity |
| `READ_EXTERNAL_STORAGE` | Almacenamiento | **ALTA** | LoginActivity, CuestionarioFragmentActivity |

---

## ARCHIVOS A CREAR

### 1. PermissionUtil.java (Clase utilitaria de permisos)

**Ruta:** `EnahoAndroidUtil/src/util/android/PermissionUtil.java`

**Paquete:** `util.android`

**Descripción:** Clase estática con métodos para verificar y solicitar permisos. Compatible con Java 6.

**Métodos a implementar:**

```java
package util.android;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

public class PermissionUtil {

    // Constante para identificar la solicitud de permisos
    public static final int REQUEST_PERMISSIONS = 1001;

    // Arrays de permisos por categoría
    public static final String[] PERMISOS_UBICACION = {
        "android.permission.ACCESS_FINE_LOCATION",
        "android.permission.ACCESS_COARSE_LOCATION"
    };

    public static final String[] PERMISOS_TELEFONO = {
        "android.permission.READ_PHONE_STATE"
    };

    public static final String[] PERMISOS_CAMARA = {
        "android.permission.CAMERA"
    };

    public static final String[] PERMISOS_ALMACENAMIENTO = {
        "android.permission.WRITE_EXTERNAL_STORAGE",
        "android.permission.READ_EXTERNAL_STORAGE"
    };

    // Todos los permisos necesarios
    public static final String[] PERMISOS_TODOS = {
        "android.permission.ACCESS_FINE_LOCATION",
        "android.permission.ACCESS_COARSE_LOCATION",
        "android.permission.READ_PHONE_STATE",
        "android.permission.CAMERA",
        "android.permission.WRITE_EXTERNAL_STORAGE",
        "android.permission.READ_EXTERNAL_STORAGE"
    };

    // Verifica si un permiso está concedido
    public static boolean tienePermiso(Context context, String permiso);

    // Verifica si todos los permisos del array están concedidos
    public static boolean tienePermisos(Context context, String[] permisos);

    // Retorna los permisos que NO están concedidos
    public static String[] getPermisosFaltantes(Context context, String[] permisos);

    // Solicita permisos que no están concedidos
    // Retorna true si se solicitaron, false si ya todos están concedidos
    public static boolean solicitarPermisosSiNecesario(Activity activity,
            String[] permisos, int requestCode);

    // Verifica el resultado de la solicitud
    // Retorna true si todos fueron concedidos
    public static boolean verificarResultadoPermisos(int[] grantResults);
}
```

**Dependencias:**
- `android.support.v4.app.ActivityCompat` (ya existe en android-support-v4.jar actual)
- `android.support.v4.content.ContextCompat` (ya existe en android-support-v4.jar actual)

**Nota:** Aunque el android-support-v4.jar es de 2014, `ContextCompat.checkSelfPermission()` y `ActivityCompat.requestPermissions()` están disponibles porque son wrappers de las APIs nativas de API 23.

---

## ARCHIVOS A MODIFICAR

### 2. LoginActivity.java

**Ruta:** `ENAHO2017/src/gob/inei/enaho2026/activity/LoginActivity.java`

**Cambios:**

#### 2.1 Agregar import
```java
import util.android.PermissionUtil;
```

#### 2.2 Agregar llamada en onCreate()
Después de `setContentView(R.layout.login_layout)`, agregar:
```java
// Solicitar permisos necesarios al inicio
solicitarPermisos();
```

#### 2.3 Agregar método solicitarPermisos()
```java
private void solicitarPermisos() {
    if (PermissionUtil.solicitarPermisosSiNecesario(this,
            PermissionUtil.PERMISOS_TODOS,
            PermissionUtil.REQUEST_PERMISSIONS)) {
        // Se solicitaron permisos, el resultado llegará en onRequestPermissionsResult
    }
    // Si no se solicitaron (todos ya concedidos), continúa normalmente
}
```

#### 2.4 Agregar onRequestPermissionsResult()
```java
@Override
public void onRequestPermissionsResult(int requestCode, String[] permissions,
        int[] grantResults) {
    if (requestCode == PermissionUtil.REQUEST_PERMISSIONS) {
        if (PermissionUtil.verificarResultadoPermisos(grantResults)) {
            Toast.makeText(this, "Permisos concedidos", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this,
                "Algunos permisos fueron denegados. La app puede no funcionar correctamente.",
                Toast.LENGTH_LONG).show();
        }
    }
}
```

**Import adicional:**
```java
import android.widget.Toast;
```

---

### 3. AbstractCuestionarioFragmentActivity.java

**Ruta:** `ENAHO2017/src/gob/inei/enaho2026/activity/AbstractCuestionarioFragmentActivity.java`

**Cambios:**

#### 3.1 Agregar import
```java
import util.android.PermissionUtil;
```

#### 3.2 Agregar verificación de permisos de ubicación
En `onCreate()`, antes de iniciar el servicio GPS, agregar:
```java
// Verificar permisos de ubicación antes de iniciar servicio GPS
solicitarPermisosUbicacion();
```

#### 3.3 Agregar método solicitarPermisosUbicacion()
```java
private void solicitarPermisosUbicacion() {
    PermissionUtil.solicitarPermisosSiNecesario(this,
        PermissionUtil.PERMISOS_UBICACION,
        PermissionUtil.REQUEST_PERMISSIONS);
}
```

#### 3.4 Agregar onRequestPermissionsResult()
```java
@Override
public void onRequestPermissionsResult(int requestCode, String[] permissions,
        int[] grantResults) {
    if (requestCode == PermissionUtil.REQUEST_PERMISSIONS) {
        if (!PermissionUtil.verificarResultadoPermisos(grantResults)) {
            // Al menos un permiso de ubicación denegado
            Toast.makeText(this,
                "Permiso de ubicación denegado. El servicio GPS puede no funcionar.",
                Toast.LENGTH_LONG).show();
        }
    }
}
```

---

### 4. CameraClass.java

**Ruta:** `DNCE/src/gob/inei/dnce/components/camera/CameraClass.java`

**Cambios:**

#### 4.1 Agregar import
```java
import util.android.PermissionUtil;
import android.widget.Toast;
```

#### 4.2 Agregar verificación antes de abrir cámara
En el método que abre la cámara (antes de `Camera.open()` o `startActivity(intent)`), agregar:
```java
// Verificar permiso de cámara antes de abrir
if (!PermissionUtil.tienePermiso(this, "android.permission.CAMERA")) {
    PermissionUtil.solicitarPermisosSiNecesario(this,
        PermissionUtil.PERMISOS_CAMARA,
        PermissionUtil.REQUEST_PERMISSIONS);
    Toast.makeText(this, "Permiso de cámara necesario", Toast.LENGTH_SHORT).show();
    return;
}
```

---

## FLUJO DE EJECUCIÓN

```
LoginActivity.onCreate()
  ↓
solicitarPermisos()
  ↓
PermissionUtil.solicitarPermisosSiNecesario(PERMISOS_TODOS)
  ↓
¿Todos concedidos?
  ├── SÍ → continúa normalmente
  └── NO → Activity.requestPermissions()
        ↓
onRequestPermissionsResult()
  ├── Todos concedidos → Toast "Permisos concedidos"
  └── Algunos denegados → Toast warning
```

---

## CLASES QUE USAN PERMISOS (Referencia)

| Clase | Permiso necesario | Uso |
|-------|------------------|-----|
| `InfoGPS.java` | `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION` | Servicio GPS en background |
| `CapturadorGPS.java` | `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION` | Captura de ubicación |
| `LoginActivity.java` | `READ_PHONE_STATE` | Verificación de SIM |
| `CameraClass.java` | `CAMERA` | Captura de fotos |
| `CopiaBDService.java` | `WRITE_EXTERNAL_STORAGE` | Copia de base de datos |
| `ExportacionFragment.java` | `WRITE_EXTERNAL_STORAGE` | Exportación de datos |
| `ImportacionFragment.java` | `READ_EXTERNAL_STORAGE` | Importación de datos |
| `EnahoWebService.java` | `ACCESS_FINE_LOCATION` | Envío GPS al servidor |

---

## RESUMEN DE CAMBIOS

| Archivo | Acción | Líneas aproximadas |
|---------|--------|-------------------|
| `EnahoAndroidUtil/src/util/android/PermissionUtil.java` | **CREAR** | ~80 líneas |
| `LoginActivity.java` | **MODIFICAR** | +20 líneas |
| `AbstractCuestionarioFragmentActivity.java` | **MODIFICAR** | +15 líneas |
| `CameraClass.java` | **MODIFICAR** | +10 líneas |

**Total:** 1 archivo nuevo + 3 archivos modificados

---

## COMPATIBILIDAD

| Aspecto | Compatibilidad |
|---------|---------------|
| Java 6 | ✅ Sin lambdas, sin streams |
| Eclipse | ✅ Sin dependencias de Gradle |
| android-support-v4.jar viejo | ✅ Usa API nativa de Android |
| API 23+ | ✅ minSdkVersion="23" |
| API 24 | ✅ targetSdkVersion="24" |

---

## RIESGOS

| Riesgo | Probabilidad | Impacto | Mitigación |
|--------|-------------|---------|------------|
| Usuario deniega todos los permisos | Baja | Alto | Mostrar Toast explicativo |
| android-support-v4.jar no tiene ActivityCompat | Baja | Medio | Verificar que existe antes de usar |
| Incompatibilidad con API nativa | Baja | Bajo | API nativa es estable desde API 23 |

---

## PRUEBAS RECOMENDADAS

1. **Instalación limpia:** Desinstalar → Instalar → Verificar que pide permisos
2. **Conceder todos:** Conceder todos → Verificar que funciona normalmente
3. **Denegar uno:** Denegar permiso de ubicación → Verificar que muestra warning
4. **Denegar todos:** Denegar todos → Verificar que la app no crashea
5. **Reinstalar:** Reinstalar → Verificar que vuelve a pedir permisos
6. **Probar funcionalidades:** GPS, cámara, exportación → Verificar que funcionan con permisos concedidos

---

## ORDEN DE IMPLEMENTACIÓN

1. **Crear** `PermissionUtil.java` (clase utilitaria)
2. **Modificar** `LoginActivity.java` (punto de entrada principal)
3. **Modificar** `AbstractCuestionarioFragmentActivity.java` (servicio GPS)
4. **Modificar** `CameraClass.java` (cámara)
5. **Probar** en dispositivo real

---

## ESTADO

PENDIENTE DE APROBACIÓN
