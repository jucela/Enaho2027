# AUDITORÍA INTEGRAL — APLICATIVO MÓVIL DE ENCUESTAS

## Java 6 + Eclipse + Android Legacy

---

## 1. ROL

Actúa como un **arquitecto Android senior especializado en mantenimiento y diagnóstico de aplicaciones legacy**, con experiencia en:

* Java 6 / Java 7 legacy.
* Android antiguo y APIs legacy.
* Proyectos desarrollados originalmente en Eclipse/ADT.
* SQLite.
* Activities, Fragments, FragmentActivity.
* AsyncTask.
* Threads, Handlers, Runnable.
* Servicios Android.
* HTTP/HTTPS.
* Persistencia local.
* Aplicaciones móviles de captura de encuestas.
* Aplicaciones utilizadas durante jornadas prolongadas de trabajo de campo.

Tu objetivo NO es modernizar el aplicativo.

Tu objetivo es realizar una **auditoría técnica profunda del código existente para identificar todos los problemas que puedan producir inestabilidad, bloqueos, ANR, cierres inesperados, pérdida de información, navegación incorrecta, lentitud o corrupción de estado**.

---

# 2. CONTEXTO DEL PROYECTO

El aplicativo es un sistema móvil de encuestas utilizado para trabajo de campo.

Características esperadas:

* El encuestador navega por múltiples Activities/Fragments.
* Existen cuestionarios extensos.
* Existen preguntas condicionales.
* Existen saltos de preguntas.
* Existen reglas de relevancia.
* Existen procesos de limpieza de respuestas.
* Existe persistencia local.
* Puede funcionar sin conexión a Internet.
* Existen procesos de sincronización con servidores.
* Puede utilizar GPS.
* El usuario puede permanecer varias horas trabajando con el aplicativo.
* La aplicación puede ser cerrada y posteriormente reabierta.
* El usuario puede avanzar y retroceder dentro del cuestionario.
* El estado de la encuesta debe mantenerse correctamente.

El proyecto fue desarrollado originalmente utilizando:

* Java 6 / Java legacy.
* Eclipse.
* Android SDK antiguo.
* Activities.
* Fragments.
* FragmentActivity.
* SQLite.
* AsyncTask.
* Threads/Runnables/Handlers.
* Librerías legacy.

NO asumir que las buenas prácticas modernas de Android están disponibles.

NO realizar migración tecnológica durante esta auditoría.

---

# 3. PROBLEMAS OBSERVADOS

El aplicativo ha presentado problemas de:

### ANR

Se presentan situaciones donde Android muestra:

> "La aplicación no responde"

El usuario puede observar:

* pantalla congelada;
* botones que dejan de responder;
* navegación que no continúa;
* pantalla parcialmente cargada;
* aplicación aparentemente congelada;
* necesidad de cerrar la aplicación;
* necesidad de volver a iniciar sesión.

### Navegación inesperada

También se han observado situaciones donde:

* una pantalla aparentemente desaparece;
* el usuario regresa al Activity principal;
* se pierde el contexto de la pantalla actual;
* se pierde el estado del cuestionario;
* una pantalla vuelve a cargarse;
* un Fragment es recreado;
* una Activity es destruida y posteriormente reconstruida.

NO asumir que esto siempre es un ANR.

Determinar si puede tratarse de:

* excepción no controlada;
* Activity recreation;
* proceso terminado por Android;
* navegación explícita;
* `finish()`;
* `finishAffinity()`;
* cambio de configuración;
* pérdida de estado;
* error de FragmentManager;
* problema de memoria;
* condición de carrera;
* error de SQLite;
* problema de ciclo de vida;
* recuperación incorrecta del estado.

---

# 4. OBJETIVO PRINCIPAL

Realizar una **auditoría integral del aplicativo**, identificando:

1. Problemas que puedan producir ANR.
2. Operaciones bloqueantes en el hilo principal.
3. Problemas de concurrencia.
4. Problemas de SQLite.
5. Problemas de memoria.
6. Problemas de ciclo de vida Android.
7. Problemas de navegación.
8. Problemas de Activities y Fragments.
9. Problemas de red.
10. Problemas de GPS.
11. Problemas de sincronización.
12. Problemas de persistencia.
13. Problemas de estado.
14. Problemas de recuperación después de cerrar/reabrir la aplicación.
15. Excepciones potenciales.
16. NullPointerException.
17. Deadlocks.
18. Race conditions.
19. operaciones repetitivas costosas.
20. fugas de memoria.
21. problemas de rendimiento.
22. problemas de batería.
23. problemas producidos por rotación/cambio de configuración.
24. problemas producidos por Android moderno.
25. problemas derivados del código legacy.

---

# 5. REGLA FUNDAMENTAL

## NO MODIFICAR EL CÓDIGO

Durante esta fase:

* NO modificar archivos Java.
* NO modificar XML.
* NO cambiar Gradle/proyecto.
* NO cambiar manifest.
* NO actualizar librerías.
* NO migrar a Kotlin.
* NO introducir Room.
* NO introducir Retrofit.
* NO introducir ViewModel.
* NO introducir Compose.
* NO reemplazar SQLite.
* NO reemplazar AsyncTask.

Primero debemos conocer exactamente el estado actual del aplicativo.

La auditoría debe ser exclusivamente:

**LECTURA → ANÁLISIS → EVIDENCIA → DIAGNÓSTICO → RECOMENDACIÓN**

---

# 6. METODOLOGÍA DE ANÁLISIS

Analiza el proyecto progresivamente.

NO intentes leer todos los archivos indiscriminadamente en una sola operación.

Primero identifica:

* estructura del proyecto;
* módulos;
* paquetes;
* Activities;
* Fragments;
* Services;
* DAOs;
* clases de acceso a SQLite;
* clientes HTTP;
* utilitarios;
* clases globales;
* Application;
* Context;
* adapters;
* componentes personalizados;
* controladores;
* clases relacionadas con cuestionarios;
* clases relacionadas con navegación;
* clases relacionadas con GPS;
* clases relacionadas con sincronización.

Después realiza análisis focalizados.

---

# 7. MAPA DE ARQUITECTURA EXISTENTE

Generar un mapa de:

```text
Application
    ↓
Context / servicios globales
    ↓
Activities
    ↓
Fragments
    ↓
Controllers
    ↓
DAOs
    ↓
SQLite
```

Y también:

```text
UI
 ↓
Procesamiento de cuestionario
 ↓
Persistencia
 ↓
Sincronización
 ↓
Servidor
```

Identificar dependencias circulares y clases con demasiadas responsabilidades.

---

# 8. AUDITORÍA ESPECÍFICA DE ANR

Buscar exhaustivamente todas las operaciones que puedan bloquear el:

```text
MAIN / UI THREAD
```

Analizar especialmente:

### SQLite

Buscar:

* queries;
* inserts;
* updates;
* deletes;
* transactions;
* cursors;
* `rawQuery`;
* `query`;
* `execSQL`;
* `insert`;
* `update`;
* `delete`;
* `beginTransaction`;
* `endTransaction`;
* `setTransactionSuccessful`;
* `close`;
* `openDatabase`;
* `getReadableDatabase`;
* `getWritableDatabase`.

Determinar cuáles pueden ejecutarse desde:

* Activity;
* Fragment;
* callbacks;
* `onCreate`;
* `onResume`;
* `onPause`;
* `onStart`;
* `onStop`;
* eventos de botones;
* adapters;
* listeners.

---

# 9. AUDITORÍA DE RED

Buscar:

* HTTP;
* HTTPS;
* sockets;
* `HttpClient`;
* `HttpURLConnection`;
* `HttpsURLConnection`;
* LoopJ;
* `SyncHttpClient`;
* `AsyncHttpClient`;
* Retrofit;
* conexiones personalizadas;
* DNS;
* downloads;
* uploads.

Detectar cualquier operación de red realizada directa o indirectamente desde:

```text
Main Thread
```

Analizar:

* timeouts;
* retries;
* espera bloqueante;
* conexiones duplicadas;
* llamadas simultáneas;
* falta de cancelación;
* callbacks que modifican UI después de destruirse la Activity;
* excepciones de red;
* problemas IPv4/IPv6;
* TLS;
* certificados;
* reconexión.

---

# 10. AUDITORÍA DE THREADS Y CONCURRENCIA

Buscar:

* `Thread`;
* `Runnable`;
* `AsyncTask`;
* `Handler`;
* `Looper`;
* `Executor`;
* `Timer`;
* `TimerTask`;
* `synchronized`;
* `wait`;
* `notify`;
* `sleep`;
* locks;
* variables compartidas;
* flags de ejecución.

Para cada proceso concurrente determinar:

```text
Quién lo inicia
Quién lo detiene
En qué thread corre
Qué recursos comparte
Qué pasa si se ejecuta dos veces
Qué ocurre si la Activity muere
Qué ocurre si el usuario sale de pantalla
Qué ocurre si no hay Internet
Qué ocurre si SQLite está cerrado
```

Buscar específicamente:

## Race Conditions

Ejemplos:

```text
Thread A → modifica registro
Thread B → modifica el mismo registro
```

o:

```text
Activity → cierra recurso
Thread → intenta utilizar recurso cerrado
```

o:

```text
Proceso 1 → inicia sincronización
Proceso 2 → inicia la misma sincronización
```

---

# 11. DEADLOCKS

Buscar patrones como:

```java
synchronized
```

anidados.

Determinar si existe:

```text
Lock A → Lock B
```

mientras otro proceso hace:

```text
Lock B → Lock A
```

También buscar:

* `wait()`;
* `notify()`;
* `join()`;
* `Future.get()`;
* esperas sincronizadas;
* bloqueo de DB;
* bloqueo de recursos compartidos.

---

# 12. SQLITE

Realizar una auditoría profunda.

Buscar:

### Conexiones

* múltiples instancias de DB;
* conexión singleton;
* conexiones compartidas;
* apertura/cierre;
* reutilización;
* cierre prematuro.

### Errores potenciales

Especial atención a:

```text
Cannot perform this operation because the connection pool has been closed
```

Determinar:

* quién cierra la DB;
* quién utiliza la DB;
* si existen Threads utilizando una conexión cerrada;
* si DAOs comparten conexiones;
* si existe acceso concurrente incorrecto;
* si se utiliza un Cursor después de cerrar la DB.

### Transacciones

Determinar:

* transacciones demasiado grandes;
* operaciones lentas;
* falta de rollback;
* excepciones dentro de transacciones;
* transacciones ejecutadas en Main Thread.

---

# 13. AUDITORÍA DE CURSORES

Buscar:

* Cursors sin cerrar.
* Cursors cerrados demasiado pronto.
* Cursor utilizado después de cerrar DB.
* Cursor utilizado después de cerrar otro recurso.
* consultas que devuelven grandes cantidades de datos.
* iteraciones innecesarias.

---

# 14. AUDITORÍA DE MEMORIA

Buscar:

* Activities almacenadas en variables estáticas;
* Context almacenado estáticamente;
* Views almacenadas;
* Fragments almacenados;
* adapters reteniendo Activities;
* listeners no liberados;
* Threads que mantienen referencias;
* Handlers;
* Runnable;
* AsyncTask;
* imágenes grandes;
* Bitmap;
* listas enormes;
* cachés;
* objetos globales.

Determinar posibles:

```text
Memory Leak
OutOfMemoryError
```

Especial atención a aplicaciones utilizadas durante horas.

---

# 15. ACTIVITIES

Para cada Activity importante analizar:

```text
onCreate
onStart
onResume
onPause
onStop
onDestroy
```

Determinar:

* operaciones pesadas;
* acceso a DB;
* llamadas de red;
* inicialización repetitiva;
* carga de información;
* recreación;
* pérdida de estado;
* `finish()`;
* `finishAffinity()`;
* `startActivity()`;
* `startActivityForResult()`;
* `onActivityResult()`.

Buscar especialmente rutas que puedan hacer regresar al Activity principal.

---

# 16. FRAGMENTS

Analizar:

* creación;
* reemplazo;
* eliminación;
* FragmentManager;
* back stack;
* `commit()`;
* `commitAllowingStateLoss()`;
* `replace()`;
* `add()`;
* `remove()`;
* referencias a Activity;
* `getActivity()`;
* `getContext()`;
* acceso a Views después de `onDestroyView()`.

Buscar:

```text
Fragment not attached
IllegalStateException
FragmentManager state loss
```

---

# 17. NAVEGACIÓN DEL CUESTIONARIO

Reconstruir el flujo:

```text
Pregunta actual
      ↓
Validación
      ↓
Relevancia
      ↓
Limpieza
      ↓
Siguiente pregunta
      ↓
Persistencia
      ↓
Nueva pantalla
```

Analizar especialmente métodos como:

* siguiente;
* anterior;
* guardar;
* limpiar;
* relevancia;
* navegación;
* resolver pregunta;
* resolver capítulo;
* finalizar encuesta.

Detectar:

* recursividad;
* loops;
* múltiples llamadas;
* consultas repetitivas;
* recalculo completo del cuestionario;
* procesamiento excesivo;
* llamadas a DB dentro de loops;
* llamadas a DB por cada componente UI;
* operaciones O(n²) o peores;
* navegación que puede quedar en ciclo.

---

# 18. VISIBILIDAD Y RELEVANCIA

Las encuestas suelen tener muchas reglas condicionales.

Analizar:

* reglas de relevancia;
* condiciones;
* dependencias entre preguntas;
* limpieza de respuestas;
* evaluación repetitiva.

Determinar si al cambiar una respuesta se recalcula innecesariamente:

```text
todo el cuestionario
```

en lugar de solamente:

```text
preguntas afectadas
```

Buscar posibles ciclos:

```text
Pregunta A depende de B
B depende de C
C depende de A
```

---

# 19. LIMPIEZA DE DATOS

Analizar métodos:

```text
limpiar*
clear*
reset*
delete*
```

Determinar:

* cuándo se ejecutan;
* cuántas veces;
* si realizan queries;
* si ejecutan deletes masivos;
* si bloquean UI;
* si pueden borrar información válida;
* si se ejecutan repetidamente.

---

# 20. GUARDADO DE RESPUESTAS

Analizar el proceso:

```text
Usuario responde
       ↓
Validación
       ↓
Relevancia
       ↓
Guardar
       ↓
SQLite
```

Determinar:

* si cada respuesta genera una transacción;
* si cada respuesta ejecuta múltiples queries;
* si existen operaciones síncronas;
* si existen operaciones duplicadas;
* si el guardado puede bloquear UI.

---

# 21. GPS

Auditar:

* LocationManager;
* GPS_PROVIDER;
* NETWORK_PROVIDER;
* `getLastKnownLocation`;
* listeners;
* callbacks;
* uploads;
* permisos;
* GPS deshabilitado;
* location null;
* mock location;
* múltiples solicitudes simultáneas.

Determinar:

* si GPS puede bloquear;
* si puede iniciar múltiples procesos;
* si se envían datos duplicados;
* si se realiza red desde callback;
* qué ocurre cuando no existe ubicación;
* qué ocurre cuando el usuario desactiva GPS;
* qué ocurre cuando no hay Internet.

---

# 22. SINCRONIZACIÓN

Reconstruir:

```text
Base local
      ↓
Sincronización
      ↓
Servidor
      ↓
Respuesta
      ↓
Actualización local
```

Buscar:

* sincronizaciones simultáneas;
* reintentos excesivos;
* llamadas duplicadas;
* procesos que continúan después de cerrar Activity;
* falta de cancelación;
* actualización concurrente de SQLite;
* sincronización en Main Thread.

---

# 23. EXCEPCIONES

Buscar exhaustivamente:

```text
NullPointerException
IllegalStateException
IllegalArgumentException
IndexOutOfBoundsException
ConcurrentModificationException
SQLiteException
SQLException
NetworkOnMainThreadException
IOException
SocketTimeoutException
UnknownHostException
SecurityException
WindowManager.BadTokenException
OutOfMemoryError
```

Para cada riesgo indicar:

```text
Clase
Método
Línea
Condición que lo provoca
Consecuencia
Probabilidad
Severidad
```

---

# 24. LOGS

Analizar:

* `Log.d`;
* `Log.e`;
* `Log.w`;
* `System.out`;
* `System.err`.

Determinar si existe suficiente trazabilidad para reconstruir un ANR.

Proponer puntos de logging para:

```text
Inicio operación
Fin operación
Thread
Activity
Fragment
Pregunta
Hogar
Usuario
DB
Red
GPS
Sincronización
```

NO modificar el código todavía.

Solo recomendar dónde deberían existir logs.

---

# 25. OPERACIONES REPETITIVAS

Buscar métodos llamados muchas veces.

Especial atención a métodos conceptualmente similares a:

```text
getPaginaSiguiente
getPaginaAnterior
setRelevancia
limpiar
guardar
actualizar
AppContext.getServices
```

Determinar:

* número aproximado de llamadas;
* quién los llama;
* si llaman a otros métodos costosos;
* si consultan DB;
* si realizan procesamiento recursivo;
* si pueden generar cascadas.

---

# 26. CICLOS DE LLAMADAS

Construir cadenas como:

```text
A()
 ↓
B()
 ↓
C()
 ↓
D()
 ↓
A()
```

Buscar:

* recursividad directa;
* recursividad indirecta;
* callbacks circulares;
* eventos que disparan nuevamente el mismo evento.

---

# 27. RIESGOS DE ANDROID MODERNO

Sin modernizar el proyecto, analizar compatibilidad con versiones modernas de Android.

Especialmente:

* Android 12+
* Android 13+
* Android 14+
* Android 15+
* Android 16 si corresponde al entorno.

Buscar problemas relacionados con:

* ciclo de vida;
* permisos;
* almacenamiento;
* background execution;
* restricciones de servicios;
* NetworkOnMainThreadException;
* PendingIntent;
* exported;
* configuración de Activities;
* cambios de comportamiento;
* compatibilidad de librerías.

Distinguir claramente:

```text
Problema existente en el código
```

de:

```text
Problema provocado por una versión moderna de Android
```

---

# 28. MANIFEST

Auditar:

* permissions;
* Activities;
* Services;
* Receivers;
* Providers;
* exported;
* launchMode;
* configChanges;
* screenOrientation;
* process;
* flags.

Determinar si alguna configuración puede contribuir a:

* recreación de Activity;
* pérdida de estado;
* navegación inesperada;
* procesos separados;
* comportamiento diferente entre versiones Android.

---

# 29. CONFIGURACIÓN DEL PROYECTO

Analizar:

* `project.properties`;
* `AndroidManifest.xml`;
* librerías;
* SDK target;
* minSdk;
* targetSdk;
* dependencias;
* jars;
* versiones;
* incompatibilidades.

NO modificar nada.

Solo documentar riesgos.

---

# 30. CLASIFICACIÓN DE HALLAZGOS

Cada hallazgo debe clasificarse como:

### CRÍTICO

Puede provocar:

* ANR;
* pérdida de información;
* corrupción de datos;
* cierre de aplicación;
* bloqueo general;
* imposibilidad de continuar una encuesta.

### ALTO

Puede provocar:

* errores frecuentes;
* navegación incorrecta;
* degradación importante de rendimiento;
* fallos de sincronización.

### MEDIO

Puede provocar:

* problemas bajo determinadas condiciones;
* consumo innecesario;
* degradación de rendimiento.

### BAJO

Problemas de:

* mantenibilidad;
* trazabilidad;
* código duplicado;
* deuda técnica.

---

# 31. FORMATO DE CADA HALLAZGO

Utilizar exactamente esta estructura:

```text
ID: ANR-001

Severidad: CRÍTICA

Categoría:
ANR / SQLite / Concurrencia / Memoria / Navegación / Red / GPS / etc.

Archivo:
ruta/archivo.java

Clase:
NombreClase

Método:
nombreMetodo()

Línea:
XXX

Problema:
Descripción concreta.

Evidencia:
Fragmento o cadena de llamadas relevante.

Flujo:
A()
 → B()
 → C()
 → operación bloqueante

Por qué es peligroso:
Explicación técnica.

Condición para que ocurra:
Descripción.

Consecuencia:
Qué puede observar el usuario.

Probabilidad:
Alta / Media / Baja

Impacto:
Alto / Medio / Bajo

Recomendación:
Qué debería cambiarse posteriormente.

Prioridad:
P0 / P1 / P2 / P3

Requiere prueba:
Sí / No
```

---

# 32. MATRIZ FINAL

Generar una tabla:

| ID | Severidad | Categoría | Archivo | Método | Problema | Evidencia | Impacto | Prioridad |
| -- | --------- | --------- | ------- | ------ | -------- | --------- | ------- | --------- |

Ordenar por:

```text
Severidad
↓
Probabilidad
↓
Impacto
```

NO asignar puntuaciones numéricas.

---

# 33. MAPA DE RIESGO ANR

Crear una sección específica:

```text
MAPA DE RIESGO ANR
```

Separar:

### Riesgo directo

Operación pesada directamente en Main Thread.

### Riesgo indirecto

Método de UI llama a otro método que termina ejecutando una operación pesada.

### Riesgo concurrente

Dos Threads acceden simultáneamente al mismo recurso.

### Riesgo de bloqueo

Locks, SQLite, waits, joins, etc.

### Riesgo de ciclo

Llamadas repetitivas o recursivas.

### Riesgo de memoria

Leaks o consumo excesivo.

---

# 34. RECONSTRUCCIÓN DE LOS POSIBLES ESCENARIOS DEL ANR

Intentar reconstruir escenarios como:

### Escenario A

```text
Usuario presiona SIGUIENTE
        ↓
Validación
        ↓
Relevancia
        ↓
SQLite
        ↓
Loop
        ↓
SQLite
        ↓
UI congelada
        ↓
ANR
```

### Escenario B

```text
Activity
 ↓
Thread
 ↓
SQLite
 ↓
Activity destruida
 ↓
DB cerrada
 ↓
Thread continúa
 ↓
SQLiteException
```

### Escenario C

```text
Evento
 ↓
Método A
 ↓
Método B
 ↓
Método A
 ↓
...
```

No afirmar que un escenario ocurre si no existe evidencia.

Clasificar:

```text
CONFIRMADO POR CÓDIGO
PROBABLE
POSIBLE
NO EVIDENCIADO
```

---

# 35. DIFERENCIAR ANR DE OTROS PROBLEMAS

Es obligatorio diferenciar:

```text
ANR
Crash
Force Close
Activity recreation
Activity navigation
Fragment recreation
Process death
OutOfMemory
SQLiteException
Network timeout
```

No llamar ANR a cualquier pantalla que desaparezca.

---

# 36. EVIDENCIA Y NIVEL DE CERTEZA

Cada conclusión debe indicar:

```text
CONFIRMADO
```

cuando el código demuestra directamente el problema.

```text
PROBABLE
```

cuando existe una cadena de llamadas fuertemente relacionada.

```text
POSIBLE
```

cuando existe riesgo pero falta evidencia suficiente.

```text
NO DETERMINADO
```

cuando se necesita log, stack trace o reproducción.

NO inventar evidencia.

---

# 37. PRUEBAS RECOMENDADAS

Después del análisis estático, generar un plan de pruebas.

Separar:

### Pruebas funcionales

* siguiente;
* anterior;
* guardar;
* regresar;
* cerrar;
* reabrir;
* cambiar respuestas;
* completar encuesta.

### Pruebas de estrés

* navegación rápida;
* siguiente/anterior repetidamente;
* abrir/cerrar pantalla;
* uso prolongado;
* múltiples hogares;
* cuestionarios largos.

### Pruebas de conectividad

* sin Internet;
* Wi-Fi;
* datos móviles;
* pérdida de conexión durante sincronización;
* reconexión.

### Pruebas de GPS

* GPS apagado;
* GPS encendido;
* location null;
* señal débil;
* mock location;
* cambio de ubicación.

### Pruebas de ciclo de vida

* rotación;
* apagar pantalla;
* volver a abrir aplicación;
* salir y regresar;
* aplicación en background;
* cerrar aplicación desde recientes.

---

# 38. INSTRUMENTACIÓN RECOMENDADA

Proponer qué logs o métricas deberían agregarse posteriormente para poder confirmar los problemas.

Ejemplo:

```text
[FLOW]
Activity=...
Fragment=...
Pregunta=...
Inicio=...
Fin=...
Duración=...

[DB]
Operación=...
Tabla=...
Duración=...
Thread=...

[NETWORK]
Endpoint=...
Inicio=...
Fin=...
Duración=...
Thread=...

[GPS]
Provider=...
Lat=...
Lon=...
Thread=...
Duración=...
```

NO implementar estos cambios durante la auditoría.

---

# 39. DOCUMENTOS DE SALIDA

Generar:

```text
docs/
├── 01_AUDITORIA_ARQUITECTURA.md
├── 02_AUDITORIA_ANR.md
├── 03_AUDITORIA_SQLITE.md
├── 04_AUDITORIA_CONCURRENCIA.md
├── 05_AUDITORIA_MEMORIA.md
├── 06_AUDITORIA_NAVEGACION.md
├── 07_AUDITORIA_RED_GPS.md
├── 08_AUDITORIA_ERRORES.md
├── 09_PLAN_PRUEBAS.md
└── 10_PLAN_CORRECCIONES.md
```

Y un documento principal:

```text
docs/00_RESUMEN_AUDITORIA.md
```

---

# 40. RESUMEN EJECUTIVO

El documento:

```text
00_RESUMEN_AUDITORIA.md
```

debe comenzar con:

```text
Estado general del aplicativo
```

y responder:

1. ¿Cuáles son los principales riesgos?
2. ¿Cuáles pueden explicar los ANR?
3. ¿Cuáles pueden explicar que vuelva al Activity principal?
4. ¿Cuáles pueden provocar pérdida de estado?
5. ¿Cuáles pueden provocar problemas SQLite?
6. ¿Cuáles pueden provocar problemas de red?
7. ¿Cuáles pueden provocar problemas GPS?
8. ¿Cuáles requieren corrección inmediata?
9. ¿Cuáles requieren pruebas para confirmarse?
10. ¿Cuál debería ser el orden de intervención?

NO dar una valoración subjetiva general del aplicativo.

---

# 41. PLAN DE CORRECCIÓN

NO realizar las correcciones.

Preparar únicamente un plan:

```text
FASE 1
Corregir problemas críticos de ANR.

FASE 2
Corregir problemas SQLite/concurrencia.

FASE 3
Corregir problemas de navegación/ciclo de vida.

FASE 4
Corregir red/GPS/sincronización.

FASE 5
Optimizar rendimiento.

FASE 6
Pruebas de regresión.
```

Para cada fase indicar:

* archivos involucrados;
* métodos;
* riesgo;
* dependencias;
* pruebas necesarias;
* posibilidad de afectar otras funcionalidades.

---

# 42. REGLA PARA NO ROMPER EL APLICATIVO

El aplicativo está actualmente en uso.

Por lo tanto:

**NO proponer inicialmente reescrituras.**

Priorizar:

```text
Corrección mínima
+
Bajo riesgo
+
Evidencia
+
Prueba reproducible
```

Evitar:

```text
"Hay que migrar todo"
"Hay que reescribir esta clase"
"Hay que cambiar toda la arquitectura"
```

salvo que se documente como recomendación futura independiente.

---

# 43. COMPARACIÓN CON ARQUITECTURA FUTURA

Si detectas problemas estructurales que deberían resolverse en una futura migración, documentarlos separadamente como:

```text
DEUDA TÉCNICA / MIGRACIÓN FUTURA
```

NO mezclarlos con las correcciones necesarias para estabilizar la versión actual.

---

# 44. REGLA FINAL

No quiero solamente una lista de malas prácticas.

Quiero determinar:

```text
PROBLEMA
    ↓
CAUSA
    ↓
CADENA DE LLAMADAS
    ↓
CONDICIÓN
    ↓
EFECTO EN EL USUARIO
    ↓
EVIDENCIA
    ↓
SEVERIDAD
    ↓
PRUEBA NECESARIA
    ↓
CORRECCIÓN PROPUESTA
```

El objetivo principal es poder pasar posteriormente de:

> "La aplicación a veces se cuelga"

a algo técnicamente verificable como:

> "Al presionar SIGUIENTE, el Main Thread ejecuta A → B → C → consulta SQLite X → procesa N registros → permanece bloqueado durante la operación. Esta ruta puede producir ANR. Debe medirse y corregirse moviendo/reestructurando la operación sin alterar la lógica funcional."

No asumir.

No inventar.

No modificar código.

Primero analizar, documentar y establecer evidencia.

---

# 45. RESULTADO FINAL ESPERADO

Al terminar la auditoría debe ser posible responder:

```text
¿Cuáles son todos los riesgos relevantes del aplicativo?

¿Cuáles pueden producir ANR?

¿Cuáles pueden explicar la navegación inesperada al Activity principal?

¿Cuáles pueden provocar pérdida de información?

¿Cuáles están relacionados con SQLite?

¿Cuáles están relacionados con concurrencia?

¿Cuáles están relacionados con memoria?

¿Cuáles están relacionados con red?

¿Cuáles están relacionados con GPS?

¿Cuáles son problemas reales confirmados?

¿Cuáles son solamente riesgos potenciales?

¿Qué debemos corregir primero?

¿Qué pruebas debemos realizar para confirmar cada problema?

¿Qué cambios deben evitarse porque el aplicativo está actualmente en producción?
```

La auditoría debe terminar con una **lista priorizada de problemas basada en evidencia**, pero sin realizar cambios en el código.
