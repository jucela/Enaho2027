# AUDITORÍA DE NAVEGACIÓN — APLICATIVO ENAHO 2026

## 1. Arquitectura de Navegación

### 1.1 Estructura Principal
```
LoginActivity
    ↓
CuestionarioFragmentActivity (ViewPager + FragmentPagerAdapter)
    ↓
FragmentoEnaho.values() [enum con todos los fragments]
    ↓
Cada Fragment se gestiona via ViewPager
    ↓
Navegación: nextFragment() / irA() / previousFragment()
```

### 1.2 Components de Navegación
- `ViewPager` con `MyFragmentPagerAdapter`
- `NavigationClickListener` (botón SIGUIENTE/ANTERIOR)
- `CuestionarioSimpleOnPageChangeListener` (cambio de página)
- `FragmentoEnaho` (enum con ordinal de cada fragment)

---

## 2. HALLAZGOS CRÍTICOS

### NAV-001: finish() puede regresar al Activity principal inesperadamente

**Severidad:** CRÍTICA
**Categoría:** Navegación
**Archivo:** Múltiples Activities

**Problema:**
El manifiesto declara todas las Activities principales con `configChanges="orientation|screenSize"`, lo que previene recreación en rotación. Sin embargo, existen múltiples rutas que pueden causar que el usuario regrese al LoginActivity o se pierda el contexto:

1. `finish()` en Activities secundarias puede causar que el usuario vea la Activity anterior
2. Si `CuestionarioFragmentActivity` llama a `finish()`, el usuario regresa a la Activity que lo llamó (posiblemente LoginActivity)
3. Excepciones no controladas destruyen la Activity actual

**Consecuencia:** El usuario pierde el contexto de la encuesta.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### NAV-002: CuestionarioFragmentActivity.nextFragment() con validación condicional

**Severidad:** ALTA
**Categoría:** Navegación
**Archivo:** ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java
**Método:** nextFragment()
**Línea:** ~826-830

**Problema:**
```java
@Override
public void nextFragment(final int iFragment) {
    if(puedeContinuar(iFragment))
        super.nextFragment(iFragment);
}
```

El método `puedeContinuar()` puede fallar silenciosamente (retornar `false`) sin feedback al usuario, dejando al usuario "atrapado" en una pantalla sin entender por qué no puede avanzar.

**Condición para que ocurra:** Cuando `puedeContinuar()` retorna `false` por validación fallida.
**Consecuencia:** Usuario no puede avanzar, pierde tiempo.
**Probabilidad:** ALTA
**Impacto:** MEDIO
**Prioridad:** P1

---

### NAV-003: irA() puede causar navegación fuera del cuestionario

**Severidad:** ALTA
**Categoría:** Navegación
**Archivo:** ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java
**Método:** irAVisitas()
**Línea:** ~653-660

**Problema:**
```java
@Override
protected void irAVisitas() {
    if(hogar != null) {
        if(EnahoUtil.aplicarSubsistemaSupervision(getBaseContext()))
            irA(FragmentoEnaho.APERTURA_HOGAR0A.ordinal());
        else
            irA(FragmentoEnaho.APERTURA_HOGAR1.ordinal());
    }
}
```

Si `hogar` es `null`, la función no hace nada. Si se llama inesperadamente, puede redirigir al usuario a una pantalla no deseada.

**Consecuencia:** Navegación inesperada a apertura de hogar.
**Probabilidad:** BAJA
**Impacto:** MEDIO
**Prioridad:** P2

---

### NAV-004: ViewPager con todos los fragments precargados

**Severidad:** ALTA
**Categoría:** Navegación / Rendimiento
**Archivo:** DNCE/src/gob/inei/dnce/adapter/MyFragmentPagerAdapter.java

**Problema:**
El `FragmentPagerAdapter` por defecto mantiene los fragments en memoria. Si el cuestionario tiene muchos fragments (FragmentoEnaho tiene 40+ valores), todos se mantienen en memoria simultáneamente.

**Consecuencia:** Alto consumo de memoria, posible OutOfMemoryError.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### NAV-005: FragmentoEnaho enum con 40+ fragments

**Severidad:** MEDIA
**Categoría:** Navegación / Complejidad
**Archivo:** ENAHO2017/src/gob/inei/enaho2026/activity/FragmentoEnaho.java

**Problema:**
El enum `FragmentoEnaho` tiene 40+ valores, cada uno representando un fragment del cuestionario. El ordinal se usa para navegar:
```java
nextFragment(FragmentoEnaho.CAP100_1.ordinal());
```

Si se agrega o elimina un valor del enum, todos los ordinales cambian, causando navegación incorrecta.

**Consecuencia:** Navegación incorrecta si se modifica el enum.
**Probabilidad:** BAJA (solo en mantenimiento)
**Impacto:** ALTO
**Prioridad:** P2

---

### NAV-006: backButton puede causar pérdida de estado

**Severidad:** ALTA
**Categoría:** Navegación / Estado
**Archivo:** DNCE/src/gob/inei/dnce/components/FragmentFormWithoutXML.java
**Método:** onRetrocederPagina()
**Línea:** ~224-227

**Problema:**
```java
public final boolean onRetrocederPagina() throws Exception {
    grabarSinValidar(); // ← Guarda datos al retroceder
    return true;
}
```

Al retroceder, se intenta guardar. Si falla (excepción), el usuario retrocede pero los datos pueden estar en estado inconsistente.

**Consecuencia:** Pérdida de datos al presionar retroceder.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

### NAV-007: isPINValido() puede causar navegación bloqueada

**Severidad:** ALTA
**Categoría:** Navegación / Validación
**Archivo:** ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java
**Método:** isPINValido()
**Línea:** ~808-822

**Problema:**
```java
private boolean isPINValido() throws SQLException, JSONException {
    String conglome = hogar.getVivienda().getConglomerado().getCodigo();
    // ... lógica de validación de PIN
}
```

Si `hogar` es null o `getVivienda()` es null, lanzará NullPointerException, causando que el usuario no pueda continuar.

**Consecuencia:** Navegación bloqueada por exception.
**Probabilidad:** MEDIA
**Impacto:** ALTO
**Prioridad:** P1

---

## 3. Flujo de Navegación del Cuestionario

```
LoginActivity
    ↓ (login exitoso)
CuestionarioFragmentActivity.onCreate()
    ↓
createFragments() → Carga todos los FragmentoEnaho en ViewPager
    ↓
FragmentoEnaho.MARCO (seleccionar vivienda/hogar)
    ↓
irAperturarHogar() → FragmentoEnaho.APERTURA_HOGAR1
    ↓
Siguiente/Anterior ← → FragmentoEnaho.CAP100_1 ... CAP900
    ↓ (cada cambio)
grabarOrThrow() → guardar datos
    ↓
Validación → puedeContinuar()
    ↓
puedeContinuar() → true: nextFragment() / false: bloqueado
    ↓
FIN → FragmentoEnaho.FIN
```

---

## 4. Rutas que pueden causar pérdida de estado

| Ruta | Condición | Consecuencia |
|------|-----------|--------------|
| finish() desde sub-Activity | Activity secundaria llama finish() | Regresa a pantalla anterior |
| Excepción no controlada | Cualquier RuntimeException | Activity destruida, regresa a Login |
| Back press en CuestionarioFragmentActivity | Usuario presiona back | Pierde toda la encuesta |
| Rotación con configChanges | Manifiesto previene recreación | OK (pero si no estuviera, perdería estado) |
| System kill process | App en background por mucho tiempo | Proceso muere, estado perdido |
| nextFragment() falla | puedeContinuar() retorna false | Usuario atrapado |

---

## 5. Diagrama de Estado del Cuestionario

```
ESTADOS:
  INICIAL
    ↓ (seleccionar vivienda)
  APERTURA_HOGAR
    ↓ (abrir hogar)
  EN_CURSO
    ↓ (navegar)
  SIGUIENTE / ANTERIOR
    ↓ (finalizar)
  FIN
    ↓ (sincronizar)
  COMPLETADO

TRANSICIONES:
  EN_CURSO → APERTURA_HOGAR (si cambia de hogar)
  EN_CURSO → INICIAL (si error grave)
  EN_CURSO → FIN (si completa)
  FIN → EN_CURSO (si regresa a editar)
```

---

## 6. Pruebas de Navegación

| ID | Escenario | Resultado esperado |
|----|-----------|-------------------|
| N-001 | Presionar retroceder 20 veces rápido | No perder datos |
| N-002 | Cambiar de hogar y volver | Estado correcto |
| N-003 | Cerrar y reabrir aplicación | Estado restaurado |
| N-004 | Rotar dispositivo durante carga | No perder datos |
| N-005 | Navegar a último fragment y retroceder | Todos los datos intactos |
| N-006 | Intentar avanzar sin completar validación | Mensaje de error claro |
