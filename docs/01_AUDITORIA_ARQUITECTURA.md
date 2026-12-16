# AUDITORÍA DE ARQUITECTURA — APLICATIVO ENAHO 2026

## 1. Mapa de Arquitectura

```
Application (Aplicacion.java)
    ↓
Context / Servicios Globales (AppContext.java, ModelContext.java)
    ↓
Activities (LoginActivity, CuestionarioFragmentActivity, etc.)
    ↓
Fragments (FragmentForm → FragmentFormWithoutXML → FragmentFormDNCE)
    ↓
Controllers (AbstractController → Cap200Controller, etc.)
    ↓
Services (Enaho01Service, Enaho01AService, HogarService, etc.)
    ↓
DAOs (Enaho01Dao, HogarDao, MyDatabaseHelper → DatabaseHelper)
    ↓
SQLite (SQLiteDatabase)
```

Flujo de datos:
```
UI (Fragment)
  ↓
Procesamiento de cuestionario (validación, relevancia, limpieza)
  ↓
Persistencia (Service → DAO → SQLite)
  ↓
Sincronización (EnahoWebService → HTTP → Servidor)
```

## 2. Estructura del Proyecto

### Proyecto Principal: ENAHO2017
- **Package:** `gob.inei.enaho2026`
- **Min SDK:** 23 (Android 6.0)
- **Target SDK:** 24 (Android 7.0)
- **Base de Datos:** SQLite (`enaho2026_produccion.db`, versión 57)
- **Librería:** DNCE (proyecto separado)

### Componentes Principales

| Capa | Componentes | Cantidad |
|------|-------------|----------|
| Activities | LoginActivity, CuestionarioFragmentActivity, ExportacionFragmentActivity, etc. | 15+ |
| Fragments | MarcoFragment, Enaho01Fragment, Enaho01AFragment, etc. | 40+ |
| Services | Enaho01Service, Enaho01AService, Enaho02Service, HogarService, etc. | 20 |
| DAOs | Enaho01Dao, HogarDao, ViviendaDao, etc. | 20+ |
| Controllers | AbstractController, Cap200Controller, etc. | 5 |
| HTTP | EnahoHttpClient, EnahoWebService | 2 |
| Background | Exportacion, Importacion, Inicializacion, CopiaBDAutomatica | 5 |

## 3. Patrones de Diseño Identificados

### 3.1 Patrón Singleton (AppContext → ModelContext)
```java
// AppContext.java
public static ModelContext getServices() {
    return Aplicacion.appContext.modelContext; // Referencia estática global
}
```
**Problema:** `appContext` es un campo estático en `Aplicacion` que nunca se libera. Todos los services viven por la vida de la aplicación.

### 3.2 Patrón de Herencia de Services
```
AbstractService<D extends SQLiteDAO>
    ↓
Enaho01Service, HogarService, etc.
```
Cada Service tiene un DAO inyectado. El DAO base (`SQLiteDAO`) gestiona la conexión SQLite.

### 3.3 Patrón de Herencia de Fragments
```
Fragment (Android)
    ↓
FragmentForm (DNCE) — Abstracto, gestiona UI
    ↓
FragmentFormWithoutXML (DNCE) — Carga/guarda datos
    ↓
FragmentFormDNCE (ENAHO) — Lógica específica ENAHO
    ↓
FragmentFormEnaho (ENAHO) — Implementación concreta
    ↓
Enaho01Fragment, Enaho01AFragment, etc.
```

## 4. Dependencias Circulares

### 4.1 Circularidad en Services (CONFIRMADO)
```
HogarService → ViviendaService
ViviendaService → HogarService
```
Ambos services se referencian mutuamente. Esto crea un acoplamiento circular.

### 4.2 Circularidad en Controllers
```
AbstractController → FragmentForm → Activity
Activity → Controller → FragmentForm
```

## 5. Clases con Demasiadas Responsabilidades

### 5.1 CuestionarioFragmentActivity (1043+ líneas)
- Gestión de GPS Service
- Navegación entre fragments
- Observaciones de encuesta
- Gestión de PIN
- Validación de usuario
- Control de visitas
- Menú de módulos

### 5.2 EnahoWebService (2076+ líneas)
- Consulta de hora servidor
- Consulta de información
- Mensajes
- Subida de GPS
- Exportación/Importación
- Subida de plan de ruta
- Autenticación

### 5.3 EnahoUtil (1650+ líneas)
- Utilidades de UI
- Operaciones FTP
- Validación de formularios
- Lógica de negocio
- Operaciones de base de datos
- Utilidades de pantalla

## 6. Riesgos Arquitectónicos

| # | Riesgo | Severidad | Descripción |
|---|--------|-----------|-------------|
| 1 | Referencia estática a Context en DatabaseHelper | CRÍTICO | `protected static Context context` causa memory leak |
| 2 | Referencia estática a Context en AbstractCuestionarioFragmentActivity | CRÍTICO | `public static Context baseContext` causa memory leak |
| 3 | Todas las operaciones SQLite en Main Thread | CRÍTICO | No existe threading para operaciones de BD |
| 4 | Services con referencias circulares | ALTO | Dificulta testing y lifecycle management |
| 5 | Clases God Object (EnahoWebService, EnahoUtil) | ALTO | Dificulta mantenimiento |
| 6 | Modelo de datos retenido globalmente | MEDIO | `ModelContext` mantiene todas las referencias |
| 7 | Formulario basado en reflexión | MEDIO | FragmentForm usa reflexión extensivamente |

## 7. Flujo de Navegación del Cuestionario

```
LoginActivity
    ↓ (login exitoso)
CuestionarioFragmentActivity
    ↓ (carga fragments)
MarcoFragment → Seleccionar Conglomerado/Vivienda/Hogar
    ↓
FragmentoEnaho.APERTURA_HOGAR1 (o APERTURA_HOGAR0A para supervisión)
    ↓
FragmentoEnaho.CAP100_1 ... FIN (ciclo de encuesta)
    ↓ (navegación por ViewPager)
Cada fragment → grabarOrThrow() → Service → DAO → SQLite
    ↓ (al retroceder)
onRetrocederPagina() → grabarSinValidar() → Service → DAO → SQLite
```

## 8. Configuración del Proyecto

| Propiedad | Valor | Riesgo |
|-----------|-------|--------|
| minSdkVersion | 23 | Aceptable |
| targetSdkVersion | 24 | BAJO - No aprovecha mejoras de SDK moderno |
| targetSdkVersion real | 24 | Problemas con Android 12+ |
| configChanges | orientation\|screenSize | Previene recreación en rotación |
| Permissions | INTERNET, GPS, CAMERA, STORAGE | Múltiples permisos peligrosos |
| WAKE_LOCK | Sí | Puede mantener CPU activa |
| BOOT_COMPLETED | Sí | Receiver se ejecuta al iniciar |
