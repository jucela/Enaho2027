Quiero analizar y documentar completamente cómo funciona la pantalla **[NOMBRE DE LA PANTALLA]** de esta aplicación Android.

**No realices cambios en el código.**  
El objetivo es únicamente comprender y documentar su funcionamiento actual.

Primero inspecciona el proyecto y reconstruye el flujo completo de la pantalla, desde el punto donde se llega a ella hasta las acciones que puede realizar el usuario y los datos que utiliza.

### 1. Ubicación y flujo de entrada

Identifica:

- Activity, Fragment, Controller, ViewModel u otras clases relacionadas.
- Layout XML utilizado.
- Clase que inicia o muestra la pantalla.
- Desde qué pantalla o clase se llega.
- Métodos ejecutados antes de mostrarla.
- Parámetros o datos que recibe.
- Condiciones necesarias para llegar a ella.
- Si existen diferentes caminos para acceder a la pantalla.

Muestra el flujo de forma:

`Pantalla anterior → ... → [NOMBRE DE LA PANTALLA]`

### 2. Componentes visuales

Identifica todos los componentes utilizados:

- TextView
- Button
- ImageButton
- Spinner
- EditText
- CheckBox
- RadioButton / RadioGroup
- RecyclerView
- ListView
- tablas
- componentes personalizados
- títulos
- encabezados
- mensajes
- indicadores
- cualquier otro componente.

Para cada uno indica:

| Componente | ID | Tipo | Propósito | Definición | Acción |
|---|---|---|---|---|---|

Indica si el componente está definido en XML o creado dinámicamente mediante código.

### 3. Funcionamiento de cada componente

Para cada componente interactivo explica:

- qué evento lo activa;
- qué listener utiliza;
- qué método se ejecuta;
- qué validaciones realiza;
- qué datos utiliza;
- si consulta la base de datos;
- qué información modifica;
- qué otros componentes actualiza;
- si provoca navegación hacia otra pantalla.

No te quedes únicamente con el método del listener. Sigue la cadena de llamadas necesaria para comprender qué sucede realmente.

### 4. Datos mostrados en pantalla

Identifica todos los datos que aparecen visualmente.

Para cada dato determina su origen:

- SQLite;
- otra pantalla;
- parámetros recibidos;
- SharedPreferences/DataStore;
- configuración;
- datos calculados en memoria;
- valores constantes;
- servicios externos;
- otra fuente.

Utiliza esta estructura:

| Dato mostrado | Origen | Tabla/servicio | Columna/campo | Método que obtiene el dato | Componente donde se muestra |
|---|---|---|---|---|---|

### 5. Base de datos

Analiza todas las consultas a la base de datos relacionadas con esta pantalla.

Identifica:

- tablas consultadas;
- columnas utilizadas;
- INSERT;
- UPDATE;
- DELETE;
- SELECT;
- JOIN;
- WHERE;
- ORDER BY;
- GROUP BY;
- filtros;
- parámetros;
- consultas dinámicas.

Para cada consulta indica:

| Operación | Tabla | Columnas | Consulta SQL | Método | Uso |
|---|---|---|---|---|---|

Si la consulta está repartida entre varios métodos, sigue la cadena de llamadas hasta determinar cómo se construye y ejecuta.

### 6. Flujo de datos

Reconstruye cómo viajan los datos desde su origen hasta la interfaz.

Ejemplo:

```text
Base de datos
    ↓
Consulta SQL
    ↓
DAO / Helper / Repository
    ↓
Entity / Model / objeto
    ↓
Controller / Fragment / Activity
    ↓
Componente visual
```

Adapta el flujo a la arquitectura real del proyecto.

### 7. Acciones y navegación

Identifica todas las acciones que puede realizar el usuario.

Para cada una indica:

| Acción | Evento | Método | Datos utilizados | Operación BD | Resultado | Navegación |
|---|---|---|---|---|---|---|

Incluye botones, selección de elementos, cambios de Spinner, gestos u otras interacciones relevantes.

### 8. Ciclo de vida y actualización

Analiza el ciclo de vida de la pantalla:

- `onCreate`
- `onStart`
- `onResume`
- `onPause`
- `onStop`
- `onDestroy`

o sus equivalentes según corresponda.

Determina:

- cuándo se cargan los datos;
- cuándo se consulta la base de datos;
- cuándo se construye la interfaz;
- cuándo se actualizan los componentes;
- qué ocurre al regresar a la pantalla;
- si se conserva el estado;
- si se vuelven a ejecutar consultas;
- si existen variables estáticas, globales o temporales.

### 9. Clases relacionadas

Identifica únicamente las clases que realmente participan en el funcionamiento de la pantalla.

Clasifícalas cuando corresponda como:

- UI
- navegación
- lógica de negocio
- acceso a datos
- SQLite
- Entity/Model
- componentes personalizados
- utilitarios
- servicios.

Para cada clase indica brevemente qué función cumple dentro del flujo.

### 10. Diagrama general

Genera un diagrama textual que permita entender la pantalla de forma rápida.

Ejemplo:

```text
PANTALLA ANTERIOR
       │
       ▼
[NOMBRE DE LA PANTALLA]
       │
       ├── Componente A
       │      └── método → consulta BD → resultado
       │
       ├── Componente B
       │      └── método → actualización
       │
       ├── Componente C
       │      └── selección → navegación
       │
       └── Tabla/Listado
              └── consulta → datos → filas
```

### 11. Archivos y trazabilidad

Siempre que sea posible indica:

- ruta del archivo;
- nombre de la clase;
- nombre del método;
- ID del componente;
- consulta SQL;
- tabla y columna involucrada.

El análisis debe permitir que otra persona pueda ir al código y comprobar cada conclusión.

### 12. Hallazgos

Al finalizar identifica:

- dependencias importantes;
- lógica compleja;
- consultas repetidas;
- componentes con comportamiento dinámico;
- métodos que realizan varias responsabilidades;
- variables globales/estáticas relevantes;
- posibles puntos difíciles de mantener;
- comportamientos que requieran mayor investigación.

**No propongas cambios ni refactorizaciones todavía.** Solo documenta los hallazgos.

### Reglas

- NO modificar archivos.
- NO crear código.
- NO crear SPEC, PLAN ni TASKS.
- NO asumir comportamientos.
- NO inventar relaciones entre tablas.
- No indicar que un dato proviene de SQLite si no puede comprobarse.
- Si algo no puede determinarse con el código disponible, indicar claramente: **“No comprobado en el código”**.
- Diferenciar entre datos obtenidos de BD, datos calculados, datos recibidos y datos estáticos.
- Si existe una consulta SQL, mostrarla exactamente cuando sea posible.
- Si una consulta se construye dinámicamente, explicar cómo se construye.
- Seguir las llamadas entre métodos hasta encontrar el origen real de los datos.
- No detenerse en el primer método encontrado.
- El objetivo es entender el **funcionamiento actual**, no diseñar una solución nueva.

### Resultado final

El análisis debe permitir responder:

**¿Cómo funciona esta pantalla, qué componentes tiene, qué hace cada uno, de dónde obtiene sus datos, qué tablas de base de datos utiliza, qué operaciones realiza y qué sucede cuando el usuario interactúa con ella?**