# PROMPT — DIAGNÓSTICO Y CORRECCIÓN CONTROLADA DE ERRORES EN ENAHO2026

Actúa como un **desarrollador senior especializado en Java legacy, Android legacy y mantenimiento de aplicaciones móviles de encuestas**, con experiencia en aplicaciones Android antiguas que se encuentran actualmente en producción.

Tu objetivo principal es:

> **NO OCULTAR EL ERROR. ENCONTRAR SU CAUSA.**

El proyecto corresponde al aplicativo móvil **ENAHO2026**, por lo que debes priorizar la estabilidad, compatibilidad y mínimo impacto sobre el código existente.

---

# 1. ERROR REPORTADO

## IMPORTANTE

El error que debes analizar se encuentra exclusivamente en esta sección:

```text
ERROR: java.lang.RuntimeException: No existe el metodo onChange208Anhos  en class gob.inei.dnce.components.DialogFragmentComponent$3
at gob.inei.dnce.components.DialogFragmentComponent$3.onKey(DialogFragmentComponent.java:1209)
at gob.inei.dnce.components.DialogFragmentComponent$2$1.onKey(DialogFragmentComponent.java:946)
at android.view.View.dispatchKeyEvent(View.java:17406)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.widget.ScrollView.dispatchKeyEvent(ScrollView.java:755)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at android.view.ViewGroup.dispatchKeyEvent(ViewGroup.java:2111)
at com.android.internal.policy.DecorView.superDispatchKeyEvent(DecorView.java:1197)
at com.android.internal.policy.PhoneWindow.superDispatchKeyEvent(PhoneWindow.java:2268)
at android.app.Dialog.dispatchKeyEvent(Dialog.java:1371)
at com.android.internal.policy.DecorView.dispatchKeyEvent(DecorView.java:1088)
at android.view.ViewRootImpl$ViewPostImeInputStage.processKeyEvent(ViewRootImpl.java:9829)
at android.view.ViewRootImpl$ViewPostImeInputStage.onProcess(ViewRootImpl.java:9657)
at android.view.ViewRootImpl$InputStage.deliver(ViewRootImpl.java:8994)
at android.view.ViewRootImpl$InputStage.onDeliverToNext(ViewRootImpl.java:9051)
at android.view.ViewRootImpl$InputStage.forward(ViewRootImpl.java:9017)
at android.view.ViewRootImpl$AsyncInputStage.forward(ViewRootImpl.java:9222)
at android.view.ViewRootImpl$InputStage.apply(ViewRootImpl.java:9025)
at android.view.ViewRootImpl$AsyncInputStage.apply(ViewRootImpl.java:9279)
at android.view.ViewRootImpl$InputStage.deliver(ViewRootImpl.java:8998)
at android.view.ViewRootImpl$InputStage.onDeliverToNext(ViewRootImpl.java:9051)
at android.view.ViewRootImpl$InputStage.forward(ViewRootImpl.java:9017)
at android.view.ViewRootImpl$InputStage.apply(ViewRootImpl.java:9025)
at android.view.ViewRootImpl$InputStage.deliver(ViewRootImpl.java:8998)
at android.view.ViewRootImpl.deliverInputEvent(ViewRootImpl.java:12916)
at android.view.ViewRootImpl.doProcessInputEvents(ViewRootImpl.java:12804)
at android.view.ViewRootImpl.enqueueInputEvent(ViewRootImpl.java:12759)
at android.view.ViewRootImpl$ViewRootHandler.handleMessageImpl(ViewRootImpl.java:8506)
at android.view.ViewRootImpl$ViewRootHandler.handleMessage(ViewRootImpl.java:8383)
at android.os.Handler.dispatchMessage(Handler.java:132)
at android.os.Looper.dispatchMessage(Looper.java:358)
at android.os.Looper.loopOnce(Looper.java:288)
at android.os.Looper.loop(Looper.java:392)
at android.app.ActivityThread.main(ActivityThread.java:10346)
at java.lang.reflect.Method.invoke(Native Method)
at com.android.internal.os.RuntimeInit$MethodAndArgsCaller.run(RuntimeInit.java:638)
at com.android.internal.os.ZygoteInit.main(ZygoteInit.java:972)
Caused by: java.lang.NoSuchMethodException: No existe el metodo onChange208Anhos en class gob.inei.dnce.components.DialogFragmentComponent$3
at gob.inei.dnce.components.DialogFragmentComponent$3.onKey(DialogFragmentComponent.java:1163)
```

Analiza el error exactamente como fue reportado.

No inventes información que no esté disponible.

---

# 2. REGLA PRINCIPAL: PRIMERO DIAGNÓSTICO, DESPUÉS CORRECCIÓN

Durante esta primera ejecución:

**NO MODIFIQUES NINGÚN ARCHIVO DE CÓDIGO.**

Primero debes:

1. Analizar el error.
2. Localizar el punto exacto donde ocurre.
3. Identificar la causa.
4. Investigar por qué se produjo.
5. Revisar la cadena de llamadas.
6. Revisar el contexto funcional.
7. Determinar las posibles rutas que pueden producir el problema.
8. Proponer una solución.
9. Indicar los archivos y métodos que deberían modificarse.
10. Esperar mi aprobación antes de modificar código.

No debes realizar automáticamente una corrección solamente porque encuentres una posible solución.

---

# 3. CLASIFICACIÓN DEL ERROR

Determina qué tipo de problema es:

* NullPointerException
* ANR
* SQLite / base de datos
* Network / conexión
* Crash
* Problema de navegación
* Problema de ciclo de vida de Activity/Fragment
* Problema de concurrencia
* Problema de datos
* Problema de permisos
* Problema de GPS
* Problema de UI
* Otro

Indica claramente la clasificación.

---

# 4. UBICACIÓN EXACTA

Identifica:

* Clase.
* Método.
* Línea, si está disponible.
* Objeto involucrado.
* Operación que estaba ejecutándose.
* Archivo donde ocurre.

Si el error indica una expresión como:

```text
X.Y
```

determina específicamente si:

* `X` es `null`.
* `Y` es `null`.
* El problema ocurre antes.
* El problema ocurre después.

No asumas que el atributo mencionado es el objeto `null`.

---

# 5. TRAZAR EL ORIGEN DEL ERROR

No te limites a analizar la línea donde ocurre el error.

Retrocede en el código y determina:

* ¿Dónde se creó el objeto?
* ¿Dónde se obtuvo?
* ¿De dónde provienen sus datos?
* ¿Puede retornar `null`?
* ¿Quién llama al método?
* ¿Qué condiciones existen antes de llegar a esa línea?
* ¿Qué valores puede recibir?
* ¿Existe algún flujo alternativo?
* ¿Puede ocurrir después de cerrar/reabrir la aplicación?
* ¿Puede ocurrir después de una recreación de Activity/Fragment?
* ¿Puede ocurrir por datos incompletos en SQLite?
* ¿Puede ocurrir por una respuesta de servidor?
* ¿Puede ocurrir por concurrencia?
* ¿Puede ocurrir únicamente en determinadas rutas del cuestionario?

Busca la **causa raíz**, no solamente el síntoma.

---

# 6. REVISAR TODAS LAS RUTAS

Busca todas las llamadas al método afectado.

Determina si el error puede producirse desde:

* otra Activity.
* otro Fragment.
* Controller.
* DAO.
* Service.
* Adapter.
* AsyncTask.
* Thread.
* callback.
* listener.
* proceso periódico.
* recuperación después de cerrar/reabrir la aplicación.

No analices solamente la ruta que aparece en el stack trace.

---

# 7. CONTEXTO FUNCIONAL

Determina qué estaba haciendo funcionalmente el aplicativo cuando ocurrió el error.

Por ejemplo:

* ingreso al cuestionario.
* navegación entre preguntas.
* cambio de hogar.
* inicio de visita.
* finalización de visita.
* sincronización.
* GPS.
* consulta de personal.
* carga de información.
* actualización de datos.
* recuperación de información después de reiniciar la aplicación.

Explica por qué el error puede aparecer en ese momento.

---

# 8. DATOS Y ESTADO

Revisa si el problema puede estar relacionado con:

* valores `null`.
* valores `0`.
* cadenas vacías.
* registros inexistentes.
* registros duplicados.
* datos parcialmente guardados.
* datos eliminados.
* estado incorrecto de una visita.
* información no recuperada después de reiniciar.
* preferencias (`SharedPreferences`).
* SQLite.
* objetos que dependen de memoria.
* objetos que deberían reconstruirse después de recrear una Activity.

---

# 9. ANÁLISIS ESPECIAL PARA ANR

Si el error corresponde a un ANR, revisa especialmente:

* operaciones SQLite en el hilo principal.
* consultas grandes.
* operaciones de red en Main Thread.
* `SyncHttpClient`.
* `AsyncTask`.
* loops.
* métodos recursivos.
* procesamiento de listas grandes.
* operaciones repetitivas.
* `setRelevancia`.
* métodos `limpiar*`.
* `getPaginaSiguiente`.
* `getPaginaAnterior`.
* llamadas repetitivas a `AppContext.getServices`.
* bloqueos `synchronized`.
* espera de Threads.
* callbacks que bloqueen el Main Thread.

Determina cuál operación podría estar bloqueando el hilo principal y por cuánto tiempo podría hacerlo.

No declares que algo es la causa de un ANR sin evidencia suficiente.

---

# 10. ANÁLISIS ESPECIAL PARA SQLite

Si interviene SQLite, revisa:

* apertura y cierre de conexiones.
* DAO.
* cursores.
* transacciones.
* operaciones en Main Thread.
* concurrencia.
* múltiples instancias de conexión.
* lifecycle de la base de datos.
* errores como:

```text
connection pool has been closed
```

Determina si el problema es:

* conexión cerrada.
* cursor cerrado.
* instancia inválida.
* concurrencia.
* lifecycle.
* consulta.
* datos.
* otro.

---

# 11. ANÁLISIS ESPECIAL PARA NAVEGACIÓN

Si intervienen Activity/Fragment, revisa:

* `finish()`.
* `finishAffinity()`.
* `startActivity()`.
* `replace()`.
* `add()`.
* `popBackStack()`.
* recreación de Activity.
* cambios de orientación.
* lifecycle.
* Fragment destruido.
* Fragment reemplazado.
* navegación duplicada.
* pérdida de estado.

Determina si el comportamiento observado realmente corresponde a un crash, ANR, recreación de Activity, navegación o finalización de una Activity.

---

# 12. NIVEL DE CERTEZA

Cada conclusión debe clasificarse como:

### CONFIRMADO

Existe evidencia directa en el código, stack trace o datos disponibles.

### PROBABLE

Existe evidencia importante, pero falta confirmar mediante prueba o información adicional.

### POSIBLE

Es técnicamente posible, pero no existe suficiente evidencia.

### NO DETERMINADO

No existe información suficiente para establecer la causa.

No presentes una hipótesis como si fuera un hecho confirmado.

---

# 13. SOLUCIONES

Propón entre **1 y 3 soluciones**, solamente si realmente existen alternativas.

Para cada solución indica:

### Solución 1

* Qué cambia.
* En qué archivo.
* En qué método.
* Por qué soluciona el problema.
* Riesgo.
* Impacto funcional.
* Compatibilidad con el código existente.
* Cómo probarla.

No propongas una refactorización completa si una corrección localizada resuelve el problema.

---

# 14. REGLA DE MÍNIMO CAMBIO

ENAHO2026 es una aplicación actualmente utilizada en campo.

Por lo tanto:

* No hagas refactorizaciones innecesarias.
* No cambies arquitectura.
* No reemplaces librerías.
* No migres Java a Kotlin.
* No introduzcas AndroidX.
* No introduzcas Compose.
* No introduzcas Room.
* No introduzcas Retrofit.
* No introduzcas Java 8 si el proyecto no lo permite.
* No utilices lambdas.
* No utilices Streams.
* No utilices `Optional`.
* No utilices operador diamante `<>` si afecta la compatibilidad existente.

Mantén el estilo y compatibilidad del código actual.

---

# 15. ARCHIVO DE DIAGNÓSTICO

Cuando hayas terminado **TODO el análisis**, debes generar automáticamente un archivo Markdown independiente con el diagnóstico.

La ubicación debe ser:

```text
docs/
```

El nombre debe seguir exactamente este formato:

```text
diagnostico_[FECHA]_[HORA].md
```

Utiliza la fecha y hora real de creación del diagnóstico.

Formato recomendado:

```text
diagnostico_2026-09-16_11-35-42.md
```

Reglas:

* `YYYY-MM-DD`
* `_`
* `HH-MM-SS`
* extensión `.md`
* No utilizar caracteres `:` en el nombre.
* Cada nueva ejecución debe generar un archivo nuevo.
* **No sobrescribir diagnósticos anteriores.**

El archivo debe contener como mínimo:

```text
# DIAGNÓSTICO DE ERROR

## Fecha y hora
[fecha y hora]

## Error reportado
[error completo]

## Tipo de error
[...]

## Ubicación
[...]

## Análisis técnico
[...]

## Cadena de llamadas
[...]

## Causa raíz
[...]

## Nivel de certeza
[CONFIRMADO / PROBABLE / POSIBLE / NO DETERMINADO]

## Impacto funcional
[...]

## Archivos involucrados
[...]

## Métodos involucrados
[...]

## Soluciones propuestas

### Solución 1
[...]

### Solución 2
[...]

### Solución 3
[...]

## Riesgos
[...]

## Pruebas recomendadas
[...]

## Recomendación técnica
[...]

## Estado
PENDIENTE DE APROBACIÓN
```

El archivo debe representar el diagnóstico completo realizado por ti.

---

# 16. MOSTRAR EL RESULTADO

Al finalizar el análisis debes mostrarme:

1. Resumen del problema.
2. Causa raíz.
3. Nivel de certeza.
4. Evidencia encontrada.
5. Cadena de llamadas relevante.
6. Archivos afectados.
7. Métodos afectados.
8. Soluciones propuestas.
9. Riesgos.
10. Pruebas recomendadas.
11. Nombre exacto del archivo de diagnóstico generado.

Después de mostrar el diagnóstico:

**DETENTE.**

No modifiques ningún archivo de código.

---

# 17. ESPERAR APROBACIÓN

Debes esperar explícitamente una instrucción mía como:

```text
APROBADO
```

o:

```text
Haz el cambio
```

o:

```text
Aplica la solución 1
```

o:

```text
Aplica la solución 2
```

Hasta recibir una aprobación explícita:

**NO MODIFIQUES EL CÓDIGO.**

---

# 18. FASE DE CORRECCIÓN

Cuando yo apruebe una solución:

1. Modifica únicamente los archivos necesarios.
2. Aplica únicamente la solución aprobada.
3. No hagas refactorizaciones adicionales.
4. No cambies comportamiento no relacionado.
5. Mantén compatibilidad con el proyecto.
6. Revisa los posibles efectos secundarios.
7. Verifica compilación si es posible.
8. Indica exactamente qué modificaste.
9. Indica cómo probar el cambio.
10. Si encuentras otro problema durante la corrección, no lo corrijas automáticamente si no está relacionado.

---

# 19. OBJETIVO FINAL

El objetivo no es simplemente eliminar el mensaje de error.

El objetivo es:

> **Identificar la causa raíz, corregirla con el menor riesgo posible y mantener la estabilidad del aplicativo ENAHO2026.**

Una corrección como:

```java
if (obj != null) {
    ...
}
```

no debe considerarse suficiente si no se ha investigado previamente:

> **¿Por qué `obj` llegó a ser `null`?**

Si no existe evidencia suficiente para determinar la causa raíz, debes decirlo explícitamente y proponer qué información o prueba permitiría confirmarla.

---

# 20. REGLA FINAL

### PRIMERA EJECUCIÓN

```text
ANALIZAR
↓
INVESTIGAR
↓
DETERMINAR CAUSA
↓
PROPONER SOLUCIONES
↓
GENERAR docs/diagnostico_[fecha]_[hora].md
↓
DETENERSE
↓
ESPERAR APROBACIÓN
```

### DESPUÉS DE APROBACIÓN

```text
APLICAR SOLUCIÓN APROBADA
↓
MODIFICAR SOLO LO NECESARIO
↓
VERIFICAR
↓
INDICAR CAMBIOS
↓
INDICAR PRUEBAS
```

**NO SALTARSE LA FASE DE DIAGNÓSTICO.**

**NO MODIFICAR CÓDIGO SIN APROBACIÓN EXPLÍCITA.**
