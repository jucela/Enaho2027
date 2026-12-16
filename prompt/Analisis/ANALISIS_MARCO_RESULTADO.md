# ANÁLISIS COMPLETO: PANTALLA MARCO (MarcoFragment)

**Proyecto:** Enaho2025  
**Rama:** Enaho2026_A15_Dev  
**Fecha:** 2026-10-14  
**Análisis basado en código fuente (sin modificaciones):**

- `ENAHO2017/src/gob/inei/enaho/fragment/MarcoFragment.java` (1101 líneas)
- `ENAHO2017/src/gob/inei/enaho/fragment/AbstractMarcoFragment.java` (431 líneas)
- `ENAHO2017/src/gob/inei/enaho/dao/MarcoDAO.java` (2274 líneas)
- `ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java` (referencia de instanciación)
- Recursos: `res/values/strings.xml` (`titulo_marco`, `action_marco`, etc.)

**Objetivo:** Documentar únicamente funcionamiento actual, siguiendo el template `ANALISIS_MARCO.md`.

## 1. UBICACIÓN Y FLUJO DE ENTRADA

### Clases relacionadas
- **MarcoFragment** (`gob.inei.enaho.fragment.MarcoFragment`) – UI concreta para "Marco de Viviendas" (extiende `AbstractMarcoFragment`)
- **AbstractMarcoFragment** (`gob.inei.enaho.fragment.AbstractMarcoFragment`) – clase base con filtros (ODEI/MES/PERIODO/CONGLOMERADO), botón "Descargar Muestra", checkbox "Solo Activos", y layout base
- **CuestionarioFragmentActivity** (`gob.inei.enaho2026.activity.CuestionarioFragmentActivity`) – actividad contenedora de fragmentos del cuestionario. Instancia `MarcoFragment` como fragmento inicial (índice 0): `fragments.add(new MarcoFragment().parent(this));` (línea ~259)
- **FragmentoEnaho** (enum) – define orden de fragmentos del cuestionario

### Layout
El fragmento **NO** define layout XML propio. La interfaz se construye programáticamente:
- `AbstractMarcoFragment.createUI()` arma layout base con `grid1` (filtros), título (`lblTitulo`), secciones. Luego llama `createUI(form)` (abstracto).
- `MarcoFragment.construirListado()` crea `tcMarco` (TableComponentEnaho1) y leyendas (`lbEstrato`, `lbTipoSeleccion`, `lbSeleccionadasReemplazo`). `createUI(LinearLayout form)` añade leyendas + tabla al formulario.

Layout base (AbstractMarcoFragment):
```text
TÍTULO: R.string.titulo_marco (styleHeaderAzul_degradado, alto 75)
SECCIÓN FILTROS (grid1): [ODEI | MES | Solo Activos | Subsistema]  [PERIODO | CONGLOMERADO | Descargar Muestra]
SECCIÓN LISTADO (MarcoFragment): [Leyendas] + [Tabla de viviendas/hogares (tcMarco)]
```

### Flujo de entrada
`Pantalla anterior → CuestionarioFragmentActivity → MarcoFragment (fragmento 00)`

- `CuestionarioFragmentActivity.createFragments()` crea lista de fragmentos; incluye `new MarcoFragment().parent(this)` como primer elemento (comentado con `///* 00 */`).
- MarcoFragment recibe extras opcionales vía `getActivity().getIntent().getExtras()` en `onActivityCreated()`:
  - `b.getString(CuestionarioFragmentActivity.FRAGMENTO)` → si presente, navega directamente a `FragmentoEnaho.valueOf(f)` usando `conglome`, `vivienda` del bundle (`nextFragment(fe.ordinal())`) y **no** continúa con inicialización normal.
- `onAttach(Activity)` establece `parent = (MasterActivity)activity` (heredado de AbstractMarcoFragment).
- `onCreateView()` → `createUI()` → `initObjectsWithoutXML()` → `enlazarCajas()` → `listening()` (patrón DNCE).
- `onActivityCreated()` → configura menú, gestiona bundle de salto directo, desactiva foco en spinners, llama `verificarNuevaVersionDisponible()`, `verificarVisitasCerradas()`, luego `super.onActivityCreated()`.
- `cargarDatos()` (heredado de FragmentForm/DNCE) → `actualizarTitulo()`; limpia `a.setHogar(null)`.

**Parámetros/condiciones relevantes:**
- Modo logueo: `AppContext.geModoLogueo(activity)` (ENCUESTADOR/DIGITADOR) – afecta sufijo título `[E]/[D]` y comportamiento menú contextual.
- Subsistema: `AppContext.getSubsistema(activity)` (CAMPO/REENTREVISTA/SUPERVISION) – afecta sufijo título `[C]/[R]/[S]` y opciones menú.
- Preferencias: `Preferencias.getVisitasCerradas()`, `Preferencias.getDetectarAPK()`, `Preferencias.leerPreferencias()` para guardar `CONGLOMERADO`/`VIVIENDA` al navegar a reportes.
- Configuración global: `Configuracion.nANHO`, rutas FTP (`Configuracion.RUTA_BASE`), flags funcionales (`FUNCIONALIDAD_SERVIDOR_DESCARGA_BACKUP`, `FUNCIONALIDAD_REPORTES_*`, `CAP_PERCEPCION_FUNCIONARIO_CAMPO`, `FUNCIONALIDAD_AGUA`, etc.)

## 2. COMPONENTES VISUALES

### Definidos en AbstractMarcoFragment (base)
| Componente | ID (campo) | Tipo | Propósito | Definición | Acción |
|---|---|---|---|---|---|
| `lblTitulo` | lblTitulo | LabelComponent (DNCE) | Título "Relación de Viviendas del Conglomerado" | `buildFields()` línea ~71: `R.string.titulo_marco`, styleHeaderAzul_degradado, size(75,MATCH_PARENT), centrar, textSize(24) | Solo visual |
| `sODEI` | sODEI | SpinnerField (DNCE) | Filtrar por ODEI | `buildFields()` ~74, size(altoComponente+15,250), callback `"onComboChangeValue"` | Cambio de valor → llama `super.onComboChangeValue` → `llenarConglomerados`/`llenarListado` según lógica base (ver Abstract) |
| `sMES` | sMES | SpinnerField | Filtrar por Mes | ~75, size(60+15,300), callback `"onComboChangeValue"` | Igual a ODEI |
| `sPERIODO` | sPERIODO | SpinnerField | Filtrar por Periodo | ~76, size(60+15,250), callback `"onComboChangeValue"` | Igual |
| `sCONGLOMERADO` | sCONGLOMERADO | SpinnerField | Filtrar por Conglomerado | ~77, size(60+15,300), callback `"onConglomeradoChangeValue"` | Cambio → `super.onConglomeradoChangeValue(component)` (MarcoFragment sobreescribe vacío) |
| `cbViviendaMarcoActivo` | cbViviendaMarcoActivo | CheckBoxField | "Solo Activos" | ~79-87, `onCheckedChanged` llama `llenarListado()` | Filtra por `viviendaMarcoEntity.activo = 1` cuando marcado |
| `btnDescargarMuestra` | btnDescargarMuestra | ButtonComponent | "Descargar Muestra" | ~89-97, `OnClickListener` llama `descargarMuestra()` | Descarga ZIP de muestra vía FTP según ODEI/MES |
| `btnSubsistema` | btnSubsistema | ButtonComponent | Botón Subsistema | ~99-105 | **No comprobado en detalle** (definido pero uso menos visible en fragmento concreto) |
| `grid1` | grid1 | GridComponent | Contenedor filtros | ~161-170: organiza spinners/checkbox/botones en 2 filas | Solo layout |

Todos componentes base **creados dinámicamente por código** (no XML). `initObjectsWithoutXML` enlaza según anotaciones `@FieldAnnotation` en MarcoFragment (ver abajo).

### Definidos en MarcoFragment (concreto)
| Componente | ID (campo) | Tipo | Propósito | Definición | Acción |
|---|---|---|---|---|---|
| `spnODEI` | spnODEI | SpinnerField | Referencia al filtro ODEI (heredado vía getter) | Anotado `@FieldAnnotation(orderIndex=1)`, asignado desde `this.getSpnODEI()` en `construirListado()` (línea ~322) | Mismo comportamiento base |
| `spnMES` | spnMES | SpinnerField | Filtro MES | `@FieldAnnotation(orderIndex=2)`, asignado desde getter (323) | Igual |
| `spnPERIODO` | spnPERIODO | SpinnerField | Filtro PERIODO | `@FieldAnnotation(orderIndex=3)`, asignado desde getter (324) | Igual |
| `spnCONGLOMERADO` | spnCONGLOMERADO | SpinnerField | Filtro CONGLOMERADO | `@FieldAnnotation(orderIndex=4)`, asignado desde getter (325) | Igual |
| `lbEstrato` | lbEstrato | LabelComponent | Muestra "ESTRATO: ..." | `construirListado()` ~327-335: `.negrita().textSize(17)` | Actualizado en `llenarListado(...)` con `conglomerado.estrato` |
| `lbTipoSeleccion` | lbTipoSeleccion | LabelComponent | Muestra "TIPO SELECCION: ..." | ~330-333 | Actualizado con `conglomerado.tiposeleccion` |
| `lbSeleccionadasReemplazo` | lbSeleccionadasReemplazo | LabelComponent | Muestra "({n} seleccionadas, {m} de reemplazo)" | ~333-335 | Calculado en loop sobre lista hogares (líneas ~471-520) |
| `tcMarco` | tcMarco | TableComponentEnaho1 | Tabla/listado de viviendas/hogares | `construirListado()` ~337-353: `size(900,1300).dataColumHeight(65).headerHeight(65).headerTextSize(16)`. Headers: Activo(0.08), Conglomerado(0.18), Nro Vivienda(0.1), Selección Vivienda(0.1 LEFT), Hogar(0.10 LEFT), Viv Reemplazada(0.10 LEFT), Resultado(0.33 LEFT), Dirección(0.43 LEFT), Puerta(0.15 LEFT), Interior(0.17 LEFT), Piso(0.12 LEFT), Mz(0.09 LEFT), Lt(0.12 LEFT) | ContextMenu habilitado (`registerForContextMenu(tcMarco.getListView())` ~522). Click prolongado abre menú contextual con opciones según vivienda/hogar/usuario/subsistema/configuración |

**Creación dinámica:** Sí. No hay `R.layout.*marco*`. Todo vía componentes DNCE (`LabelComponent`, `SpinnerField`, `ButtonComponent`, `CheckBoxField`, `GridComponent`, `TableComponentEnaho1`).

## 3. FUNCIONAMIENTO DE CADA COMPONENTE INTERACTIVO

### 3.1 Filtros (spinners) - AbstractMarcoFragment + callbacks
- `sODEI`, `sMES`, `sPERIODO`, `sCONGLOMERADO` definidos con `callback="onComboChangeValue"` o `"onConglomeradoChangeValue"`.
- `onComboChangeValue(FieldComponent component)` en MarcoFragment simplemente delega a `super.onComboChangeValue(component)` (líneas ~319-321). 
- `onConglomeradoChangeValue(FieldComponent component)` delega a `super.onConglomeradoChangeValue(component)` (~316-318).
- Lógica base (AbstractMarcoFragment): según valores seleccionados, se cargan combos dependientes y finalmente se invoca `llenarListado()` (múltiples llamadas en `onChangeValue`/métodos internos: ~200,207,211,216,227). 
- `llenarListado()` lee valores actuales de spinners + checkbox y llama `llenarListado(odei,mes,periodo,conglomerado,viviendaMarcoEntity)`; luego `guardarConfiguracion()` (~236-270 en Abstract).

### 3.2 Checkbox "Solo Activos"
- `cbViviendaMarcoActivo.setOnCheckedChangeListener` (~83-87): invoca `llenarListado()` inmediatamente al cambiar. Cuando marcado, pasa `viviendaMarcoEntity.activo = 1` al método abstracto/override.

### 3.3 Botón "Descargar Muestra"
- `btnDescargarMuestra.setOnClickListener` (~91-105): valida ODEI y MES no nulos. Si faltan → diálogo `dialogoMarco("aviso","Debe seleccionar la ODEI y el MES")`. Si presentes → `EnahoUtil.ftpLectura(new OnConectarFTPListener(){...})` conecta vía FTP y descarga `Enaho<anho>_Muestra_Odei_<odei>_Mes_<mes>.zip` desde ruta `DescargasEnaho<anho>/Muestra/<mes>_<mesNombre3Letras>/...` guardando en `Configuracion.RUTA_BASE+"config/"+archivoMuestra`. Muestra diálogo con éxito/fallo (~271-342).

### 3.4 Tabla tcMarco (context menu)
- `TableComponentEnaho1` poblado con lista `HogarEntity` vía `tcMarco.setData(lista, getters...)` (~450-454).
- Coloreado por vivienda: agrupa por `nroVivienda` alternando `COLOR_VIVIENDA_AGRUPADA1/2`. Además colorea texto según estado: si `esviviendamarco=="1"` y es reemplazo → rojo (`COLOR_VIVIENDA_REEMPLAZO`), si es seleccionada → azul (`COLOR_VIVIENDA_SELECCIONADA`), si `esviviendamarco=="0"` → gris (`COLOR_VIVIENDA_NOMARCO`). Cuenta `vSeleccionadas` y `vDeReemplazo` (~456-520).
- `registerForContextMenu(tcMarco.getListView())` habilitado tras poblar (~522).
- `onCreateContextMenu(ContextMenu menu, View view, ContextMenuInfo menuInfo)` (~525-672):
  - Solo si usuario != `Configuracion.USUARIO_SIS` (condicional). Obtiene `HogarEntity h` y `Vivienda v = h.getHogarBean().getVivienda()`. Determina `esHogar = !h.getHogar().isEmpty()`.
  - Header con info: Congl./Viv.Sel./Hogar (si aplica).
  - Añade fecha/hora.
  - Si subsistema CAMPO y vivienda es reemplazo → verifica `hogarService.conglomeradoTieneViviendasParaReemplazar(cong)` para permitir "Aperturar Vivienda".
  - Agrega "Aperturar Vivienda" con sufijo `(REDUCIDO)` o `(COMPLETO)` según `EnahoUtil.aplicarCuestionarioCovidReducido` / `aplicarCuestionario`.
  - Agrega submenú `MAS ...` con opciones condicionales por flags (`FUNCIONALIDAD_SERVIDOR_DESCARGA_BACKUP`, `FUNCIONALIDAD_CONGLOMERADO_PRUEBA`, `aplicarSubsistemaReentrevista`, etc.)
  - Si `esHogar`: añade "Exportar y enviar al servidor", "Aperturar Hogar", "ENAHO 01", y según completitud/tipo cuestionario: "ENAHO 01A", "ENAHO 01B", "ENAHO 02", "ENAHO 04", "MANEJO DE CUESTIONARIO", "MIGRACIÓN", reportes (Recuperación/Supervisión/Consumo Per-Cápita/Relación Precios Extremos/Balance Hogar/Balance Ingresos/Entrega incentivos/Percepción funcionario), "Evaluación Agua", "Intercambio", etc.
  - Si DEBUG → "Fragmento actual".
  - Llama `tareasPorVivienda(cong,viv)` (corrige P500C).

- `onContextItemSelected(MenuItem item)` (~674-848):
  - Valida `getUserVisibleHint()`. Obtiene `HogarEntity h` desde tag si `info!=null`, guarda `conglomeradoBackup/viviendaBackup`, llama `a.setHogar(h.getHogarBean())`.
  - GroupId 0: 0→`irAperturarVivienda(h)`, 1→`exportarVivienda(h)`, 2→`a.irAperturarHogar(h)`, 99→`a.nextFragment(CAP700)`.
  - GroupId 1: navegación a distintos fragmentos (`irMenuEnaho01`, C01A_CARATULA, C01B_CARATULA, C02_CARATULA, C04_CARATULA, `verIntercambio(h)`, importar backup servidor, reportes `verReportePrecios`/`verReporteSupervision`, navegación a reportes varios guardando CONGLOMERADO/VIVIENDA en Preferencias, importar data inicial servidor, SUP_MANEJO_CUESTIONARIO).

## 4. DATOS MOSTRADOS EN PANTALLA

| Dato mostrado | Origen | Tabla/servicio | Columna/campo | Método que obtiene el dato | Componente donde se muestra |
|---|---|---|---|---|---|
| Título "Relación de Viviendas del Conglomerado" | Constante recurso | strings.xml | `R.string.titulo_marco` | `lblTitulo.text(R.string.titulo_marco)` (AbstractMarcoFragment ~71) | `lblTitulo` |
| Filtro ODEI (lista) | BD (segmentación/ODEI) | Service/DAO segmentación | (según `OdeiEntity`) | Cargado por lógica base de combos (AbstractMarcoFragment) vía `SegmentacionService`/DAOs asociados | `sODEI`/`spnODEI` |
| Filtro MES | BD/configuración | Mes/segmentación | código/nombre | Lógica base combos | `sMES`/`spnMES` |
| Filtro PERIODO | BD/configuración | PeriodoEntity | periodo/código | Lógica base combos | `sPERIODO`/`spnPERIODO` |
| Filtro CONGLOMERADO | BD (segmentación) | CAMPO_CONGLOMERADO / `ConglomeradoEntity` | conglome, odei, mes, periodo, estrato, tiposeleccion, prueba, ... | `llenarConglomerados(...)` en AbstractMarcoFragment (vía `SegmentacionService`) | `sCONGLOMERADO`/`spnCONGLOMERADO` |
| Checkbox "Solo Activos" | Estado UI | N/A (boolean UI) | N/A | Estado `cbViviendaMarcoActivo.isChecked()` | Checkbox |
| Leyenda ESTRATO | Calculado desde conglomerado seleccionado | Obtenido de BD (conglomerado) | `conglomerado.estrato` | `llenarListado(odei,mes,periodo,conglomerado,...)` en MarcoFragment ~436-441: `lbEstrato.text("ESTRATO: "+...)` | `lbEstrato` |
| Leyenda TIPO SELECCION | BD (conglomerado) | ConglomeradoEntity | `tiposeleccion` | MarcoFragment ~439-441 | `lbTipoSeleccion` |
| Leyenda "(X seleccionadas, Y de reemplazo)" | Calculado en memoria | Derivado de listado | Basado en `esviviendamarco`, `isReemplazo()` | Loop sobre `lista` (HogarEntity) ~471-520: cuenta según estado de `vivienda.viviendaMarco` | `lbSeleccionadasReemplazo` |
| Tabla: Activo | BD / objeto | Campo_Vivienda_Marco / ViviendaMarcoEntity/HogarEntity | `activo` (o vía getter `getActivo`) | `hogarService.findReporteHome(...)` retorna `List<HogarEntity>`; mapeado por `tcMarco.setData(..., "getActivo", ...)` | Columna "Activo" |
| Tabla: Conglomerado | BD | CAMPO_CONGLOMERADO/CAMPO_VIVIENDA_MARCO | `conglome` | Getter `getConglomerado()` en HogarEntity (mapeo DTO) | Columna Conglomerado |
| Tabla: Nro Vivienda | BD | CAMPO_VIVIENDA_MARCO | `nrovivienda` (o `nroViviendaCampo`) | Getter `getNroVivienda()` / `getNroViviendaCampo()` | Columna Nro Vivienda |
| Tabla: Selección Vivienda | BD | CAMPO_VIVIENDA_MARCO / HogarEntity | `seleccionVivienda` / código vivienda marco | Getter `getSeleccionVivienda()` | Columna Selección Vivienda |
| Tabla: Hogar (orden) | BD | CampoEna01_Cap_200 / HogarEntity | `orden` / `getOrdenHogar()` | Getter `getOrdenHogar()` | Columna Hogar |
| Tabla: Viv. Reemplazada | BD / calculado | ViviendaMarcoEntity / HogarEntity | relacionado a reemplazo | Getter `getViviendaReemplazada()` | Columna Viv Reemplazada |
| Tabla: Resultado | BD | HogarEntity/resultado visita | `resultado` | Getter `getResultado()` | Columna Resultado |
| Tabla: Dirección | BD | CAMPO_VIVIENDA_MARCO / direccion | `direccion` u otros campos dirección | Getter `getDireccion()` | Columna Dirección |
| Tabla: Puerta/Interior/Piso/Mz/Lt | BD | Direccion/vivienda marco | campos dirección | Getters correspondientes | Columnas respectivas |

**Origen detalle:** Los datos tabulares provienen mayoritariamente de `CAMPO_VIVIENDA_MARCO`, `CAMPO_CONGLOMERADO`, `CampoEna01_Cap_200` (y tablas relacionadas con hogares/viviendas) a través de `HogarService.findReporteHome(odei,mes,periodo,conglomerado,null,viviendaMarcoEntity)` (MarcoFragment ~446-448). Filtros provienen de entidades ODEI/MES/PERIODO/CONGLOMERADO cargadas por `SegmentacionService`.

## 5. BASE DE DATOS

### Tablas relevantes identificadas
- `CAMPO_VIVIENDA_MARCO` (alias `T_VIVIENDA_MARCO` en MarcoDAO) – vivienda marco
- `CampoEna01_Cap_200` (`T_CAP_200`)
- `CAMPO_CONGLOMERADO` (`T_CONGLOMERADO`)
- `MENSAJES` (`T_MENSAJES`)
- `UBICACIONUSUARIO` (`T_UBICACION_USUARIO`)
- Tablas relacionadas con vivienda/hogar: `VIVIENDA` (`ViviendaDao.T_VIVIENDA`), `CAMPO_VIVIENDA_REEMPLAZO` (`HogarDao.T_VIVIENDA_REEMPLAZO`)

### Operaciones (MarcoDAO – extracto relevante)

| Operación | Tabla | Columnas (principales) | Consulta SQL / construcción | Método | Uso |
|---|---|---|---|---|---|
| SELECT | CAMPO_VIVIENDA_MARCO | Todas (bean) | `getBeans(T_VIVIENDA_MARCO, "CONGLOME=?", ViviendaMarcoEntity.class, conglomerado)` | `getViviendasMarco(String conglomerado)` (~43-46) | Obtener listado de viviendas marco por conglomerado |
| SELECT | CAMPO_VIVIENDA_MARCO | Todas | `getBean(T_VIVIENDA_MARCO, "CONGLOME=? AND VIVIENDA=?", ...)` | `getViviendaMarco(conglomerado,vivienda)` (~95-101) | Buscar vivienda marco específica |
| SELECT | CAMPO_VIVIENDA_MARCO | Todas | `getBean(T_VIVIENDA_MARCO, "CONGLOME=? AND NROVIVIENDA=?", ...)` | `getViviendaMarcoByNroVivienda` (~103-108) | Buscar por nro vivienda |
| INSERT/UPDATE (transaccional) | CAMPO_VIVIENDA_MARCO | Campos bean + campos auditoría | `saveOrUpdate(dbtx, T_VIVIENDA_MARCO, "CONGLOME=? AND VIVIENDA=?", bean, new String[]{"conglome","vivienda"}, ..., campos)` vía `super.saveOrUpdate`. También actualiza `VIVIENDA.NroVivienda` si `bean.nrovivienda!=null` con `UPDATE CAMPO_VIVIENDA SET NroVivienda=... WHERE conglome=? AND vivienda=?` (execSQL) | `saveOrUpdate(SQLiteDatabase dbtx, ViviendaMarcoEntity bean)` (~48-94) | Guardar/actualizar vivienda marco |
| INSERT | CAMPO_VIVIENDA_MARCO | Todos + ID generado | Genera `ID = MAX(ID)+1` con query `SELECT MAX(ID) AS N FROM CAMPO_VIVIENDA_MARCO` (~126-151), luego `SQLiteUtil.saveOrUpdate(dbh, T_VIVIENDA_MARCO, reg, null)` | `saveViviendaMarco(RegistroImpl reg)` (~110-124), `findNextViviendaMarcoId()` (~126-151) | Inserción con ID autoincremental lógico |
| UPDATE (masivo) | CAMPO_VIVIENDA_MARCO | `activo` | Si odei/mes null → `UPDATE CAMPO_VIVIENDA_MARCO SET activo=0`. Si no → `UPDATE CAMPO_VIVIENDA_MARCO SET activo=0 WHERE conglome IN (SELECT conglome FROM Campo_Conglomerado C WHERE C.Odei=? AND C.Mes=?)` (execSQL) | `desactivarMarco(SQLiteDatabase dbTX, String odei, String mes)` (~153-170) | Desactivar viviendas marco |
| DELETE (masivo) | CAMPO_VIVIENDA_MARCO, CAMPO_VIVIENDA_REEMPLAZO, CAMPO_CONGLOMERADO | – | `DELETE FROM CAMPO_VIVIENDA_MARCO`; `DELETE FROM CAMPO_VIVIENDA_REEMPLAZO`; `DELETE FROM CAMPO_CONGLOMERADO` (execSQL) | `eliminarMarco(SQLiteDatabase dbtx)` (~172-185) | Eliminar todo marco/reemplazos/conglomerados |
| DELETE (específico) | CAMPO_VIVIENDA_MARCO | – | `DELETE FROM CAMPO_VIVIENDA_MARCO WHERE conglome=? AND vivienda=?` (execSQL vía SQLiteUtil.executeUpdate) | `eliminarViviendaMarco(RegistroImpl r)` (~187-198) | Eliminar vivienda marco específica |
| SELECT (complejo) | Varios (Cap500a, Cap200, etc.) | Campos calculados ING02/ingresos | Múltiples subconsultas con CASE (unidades/meses), IFNULL(SUM(...)), filtros por conglome/vivienda/hogar y condiciones P204='1' | `ingresos02_10(Context, String c,String v,String h)` (~200+) – extenso; **consulta construida con concatenación de strings** (SQL literal) | Cálculo/reportes relacionados a ingresos (uso interno MarcoDAO) |
| INSERT | UBICACIONUSUARIO | Todos | `INSERT INTO UBICACIONUSUARIO (...) VALUES (...)` con concatenación SQL (valores desde RegistroImpl) | `guardarUbicacion(RegistroImpl reg)` (~~líneas finales MarcoDAO) | Guardar ubicación GPS/visita |
| UPDATE | UBICACIONUSUARIO | `ENVIADO` | `UPDATE UBICACIONUSUARIO SET ENVIADO='SI' WHERE USUARIO=? AND FECHA=?` | `updateUbicacion(String usuario,String fecha)` | Marcar ubicación como enviada |
| SELECT | UBICACIONUSUARIO | Todos | `SELECT ... FROM UBICACIONUSUARIO WHERE ENVIADO='NO' AND USUARIO=?` con mapeo a `UbicacionUsuario` vía Command1<Cursor> | `getListaPointsNoEnviados(String usuario)` | Obtener puntos GPS no enviados |

### Consultas usadas directamente por MarcoFragment
La tabla/listado principal se construye con:
```java
List<HogarEntity> lista = hogarService.findReporteHome(odei.cododei, mes.codigo, periodo.periodo, conglomerado.conglome, null, viviendaMarcoEntity);
```
(línea MarcoFragment ~446-448). **No comprobado en este archivo el SQL exacto de `HogarService.findReporteHome`**; forma parte de capa Service/DAO (HogarService/HogarDao). El filtro `viviendaMarcoEntity.activo = 1` se pasa como parámetro (cuando checkbox marcado) y presumiblemente se traduce a filtro `activo=1` en consulta.

**Nota:** Varias consultas en MarcoDAO usan **concatenación directa** de valores (p.ej. `guardarUbicacion`, `eliminarViviendaMarco`, `updateUbicacion`, `getListaPointsNoEnviados`) — patrón heredado. Las operaciones con beans usan helpers (`getBean/getBeans/saveOrUpdate` de SQLiteDAO).

## 6. FLUJO DE DATOS

```text
Configuración/Preferencias (AppContext/Preferencias)
    ↓
AbstractMarcoFragment.buildFields() carga filtros base (spinners)
    ↓
MarcoFragment.construirListado() → obtiene referencias spinners + crea tcMarco + leyendas
    ↓  (al cambiar filtros/checkbox)
AbstractMarcoFragment.llenarListado() lee ODEI/MES/PERIODO/CONGLOMERADO + cbViviendaMarcoActivo
    ↓
MarcoFragment.llenarListado(odei,mes,periodo,conglomerado,viviendaMarcoEntity)
    ├─ Actualiza leyendas lbEstrato/lbTipoSeleccion con datos de ConglomeradoEntity
    ├─ hogarService.findReporteHome(odei, mes, periodo, conglomerado, null, viviendaMarcoEntity)
    │        ↓  (Service → DAO)
    │      BD: consulta(s) sobre CAMPO_CONGLOMERADO, CAMPO_VIVIENDA_MARCO, CampoEna01_Cap_200, VIVIENDA, ...
    │        ↓
    │      List<HogarEntity> (DTOs con referencias HogarBean/Vivienda/ViviendaMarco)
    ├─ tcMarco.setData(lista, getters...) → mapea cada fila a columnas
    └─ Loop coloreado + conteo seleccionadas/reemplazo (usa ViviendaMarcoEntity.isReemplazo(), esviviendamarco)
         ↓
       UI actualizada (tabla + leyendas)

Descarga Muestra (btnDescargarMuestra):
  sODEI/sMES → EnahoUtil.ftpLectura(OnConectarFTPListener) → FTP GET archivo ZIP → guarda en config/ → diálogo resultado

Navegación desde menú contextual:
  Tag fila → HogarEntity (contiene HogarBean + Vivienda + ViviendaMarco + Conglomerado)
    ↓
  Según item seleccionado: guarda CONGLOMERADO/VIVIENDA en Preferencias (para reportes), llama métodos Activity/Fragment: a.irAperturarHogar, a.nextFragment(...), exportarVivienda, verIntercambio, verReportePrecios/Supervision, importar backup/data inicial vía EnahoWebService
```

**Adaptado a arquitectura real:** DNCE (FragmentForm/Componentes), Services (AppContext.getServices()), DAOs (extienden SQLiteDAO/SQLiteWithoutIdDao), Entities (POJOs con getters/setters), Activity contenedora `CuestionarioFragmentActivity` (MasterActivity).

## 7. ACCIONES Y NAVEGACIÓN

| Acción | Evento | Método | Datos utilizados | Operación BD | Resultado | Navegación |
|---|---|---|---|---|---|---|
| Cambiar ODEI/MES/PERIODO/CONGLOMERADO | `onItemSelected` (vía callback DNCE) | `onComboChangeValue`/`onConglomeradoChangeValue` (delegan a super) → `llenarListado()` | Valores seleccionados (OdeiEntity/MesEntity/PeriodoEntity/ConglomeradoEntity) | SELECT (vía SegmentacionService + HogarService.findReporteHome) | Recarga combos dependientes y tabla con filtros aplicados | Ninguna (actualiza UI) |
| Marcar/Desmarcar "Solo Activos" | `onCheckedChanged` | `cbViviendaMarcoActivo.onCheckedChanged` → `llenarListado()` | `isChecked()` → set `viviendaMarcoEntity.activo = (checked?1:null)` | SELECT con filtro `activo` | Filtra listado a viviendas marco activas | Ninguna |
| Pulsar "Descargar Muestra" | `OnClickListener` | `btnDescargarMuestra.onClick` → `descargarMuestra()` | `sODEI.getValue()`, `sMES.getValue()`, `Configuracion.nANHO`, `Configuracion.RUTA_BASE` | Ninguna (lectura FTP remota) | Descarga ZIP muestra desde FTP a `config/`, muestra diálogo éxito/fallo | Ninguna |
| Mantener pulsado fila tabla (abrir menú contextual) | `onCreateContextMenu` | `onCreateContextMenu` | Fila tag `HogarEntity h`, `v.getViviendaMarco()`, `v.getConglomerado()`, `esHogar`, modo/subsistema, flags config | SELECT condicional (p.ej. `hogarService.conglomeradoTieneViviendasParaReemplazar`, `enaho01Service.isCompletoCap200`, `enaho01Service.tieneMiembros`, etc.) | Construye menú dinámico con opciones válidas | Ninguna |
| "Aperturar Vivienda" (menú) | `onContextItemSelected` group 0 item 0 | `irAperturarVivienda(h)` | `h.getHogarBean().getVivienda()` (conglomerado + vivienda marco) | UPDATE/operación apertura: `viviendaService.aperturarVivienda(...)` (no SQL mostrado aquí) | Prepara apertura vivienda | `parent.nextFragment(FragmentoEnaho.APERTURA_VIVIENDA1.ordinal())` |
| "Exportar y enviar al servidor" | group 0 item 1 | `exportarVivienda(h)` | conglomerado/vivienda | Validación + exportación (Exportacion) + upload vía `enahoWebService.invokeWSUploadFileExportacion` | Exporta backup ZIP y sube al servidor | Ninguna (diálogos) |
| "Aperturar Hogar" | group 0 item 2 | `a.irAperturarHogar(h)` | `h.getHogarBean()` | Operaciones apertura hogar (según Activity) | Abre pantalla apertura hogar | Navegación vía Activity |
| "ENAHO 01/01A/01B/02/04/MIGRACIÓN/MANEJO CUESTIONARIO" | group 1 items varios | `a.nextFragment(FragmentoEnaho.*.ordinal())` | HogarBean en Activity (`a.setHogar(h.getHogarBean())`) | Depende de fragmento destino | Navega a fragmento correspondiente | Sí |
| "Importación de backup de recuperación" / "Importación de data inicial" | group 1 item 8 / 17 | Diálogo AceptarCancelar → invoca `enahoWebService.invokeDownload` / `enahoWebService.importarDataInicial` → opcional `irAperturarVivienda` | conglomeradoBackup/viviendaBackup | Descarga/importación remota + posibles operaciones locales | Importa datos desde servidor | Puede navegar a apertura vivienda |
| Reportes (Recuperación/Supervisión/Consumo/Precios Extremos/Balance/Ingresos/Incentivos/Percepción) | group 1 items 9-16,19 | `verReportePrecios`, `verReporteSupervision`, o guarda Preferencias + `a.nextFragment` | conglomerado/vivienda guardados en SharedPreferences (`Preferencias.CONGLOMERADO`, `Preferencias.VIVIENDA`) | SELECTs según reporte (vía servicios/dialogos) | Abre diálogo reporte o fragmento reporte | Sí (fragmento) o modal |
| "Intercambio" | group 1 item 7 | `verIntercambio(h)` | `h.getNroVivienda()`, `h.getConglomerado()`, `h.getSeleccionVivienda()` | (Dialogo intercambio maneja sus propias operaciones) | Abre `IntercambioViviendasDialog` | Modal |
| "Evaluación Agua" | group 1 item 14 (condicional) | `a.nextFragment(FragmentoEnaho.INCENTIVOS.ordinal())`? **Nota:** en código case 14 navega a `INCENTIVOS` (línea ~825-835). "Evaluación Agua" aparece comentado/condicionado distinto – **comportamiento según código actual** | Preferencias + datos vivienda | Depende destino | Navegación | Sí |
| "Fragmento actual" (DEBUG) | group 0 item 99 | `a.nextFragment(FragmentoEnaho.CAP700.ordinal())` | – | – | Navega a CAP700 | Sí |

## 8. CICLO DE VIDA Y ACTUALIZACIÓN

| Método | Cuándo se ejecuta | Acción relevante |
|---|---|---|
| `onAttach(Activity)` (AbstractMarcoFragment) | Fragmento adjunto a Activity | Asigna `parent = (MasterActivity)activity`, llama super |
| `onCreate(Bundle)` (AbstractMarcoFragment) | Creación fragmento | Llamada super |
| `onCreateOptionsMenu(Menu, MenuInflater)` (MarcoFragment) | Crear menú opciones | Oculta todos items, muestra solo `R.id.action_configuracion` |
| `onCreateView(LayoutInflater, ViewGroup, Bundle)` (AbstractMarcoFragment) | Crear vista | `rootView = createUI()` → `buildFields()` (base) + `createUI(form)` (hijo) → `initObjectsWithoutXML(this,rootView)` → `enlazarCajas()` → `listening()` → retorna vista |
| `onActivityCreated(Bundle)` (MarcoFragment) | Activity creada + vista lista | `setHasOptionsMenu(true)`. Revisa bundle extras: si `FRAGMENTO` presente → navega directo a fragmento destino con conglome/vivienda y `continuar=false`. Si continuar: desactiva foco en spinners (`setFocusableInTouchMode(false)`), `verificarNuevaVersionDisponible()`, `verificarVisitasCerradas()`. Luego `super.onActivityCreated()` |
| `cargarDatos()` (MarcoFragment) | Invocado por ciclo/flujo DNCE | `actualizarTitulo()`. `a.setHogar(null)` (limpia hogar seleccionado). Comentarios/log sobre GPS |
| `onResume()` (MarcoFragment) | Fragmento visible/resume | `actualizarTitulo()` + `super.onResume()` |
| `onPause()/onStop()/onDestroy()` | Ciclo estándar | **No implementados explícitamente** en MarcoFragment/AbstractMarcoFragment (usan defaults) |

### Cuándo se cargan/actualizan datos
- **Carga inicial filtros/listado:** tras `onActivityCreated()` (con `continuar=true`), lógica base de combos se dispara vía `initObjectsWithoutXML/listening` y callbacks; `llenarListado()` se invoca en múltiples puntos del flujo base (AbstractMarcoFragment ~200,207,211,216,227) según selección de combos.
- **Al cambiar filtros:** inmediatamente por listeners de spinners/checkbox → `llenarListado()`.
- **Al poblar tabla:** `llenarListado(conglomerado,...)` calcula colores y conteos en bucle sobre `lista` (tiempo O(n) filas visibles).
- **Al regresar a pantalla:** `onResume()` actualiza título; no se fuerza recarga automática de tabla salvo que eventos de UI/disparadores base lo provoquen. No hay flag evidente de "reload on resume" forzado.
- **Copia BD externa:** tras poblar tabla por primera vez (`!copiaBDcreada`) se llama `copiaBDService.generarEnSDExterna(this.getActivity())` y se marca `copiaBDcreada=true` (~513-522).

### Estado / variables relevantes
- `copiaBDcreada` (boolean) – evita generar copia múltiples veces por sesión de vista.
- `conglomeradoBackup`, `viviendaBackup`, `h` (HogarEntity) – almacenan selección temporal para acciones de menú/contexto.
- `lista` (List<MensajesEntity>) – inicializado pero **no usado activamente** en el código visible (comentarios/uso limitado).
- Servicios instanciados como campos: `ubigeoService`, `service` (MarcoService), `hogarService`, `viviendaService`, `enaho01Service`, `enaho01AService`, `segmentacionService`, `marcoService`, `enahoWebService`, `copiaBDService`, `personalService` – acceso vía getters/lazy init donde aplica.

## 9. CLASES RELACIONADAS

| Clase | Ruta | Tipo | Función dentro del flujo |
|---|---|---|---|
| `MarcoFragment` | fragment/MarcoFragment.java | UI (Fragment) | Pantalla concreta "Marco". Construye tabla, maneja menú contextual, navegación, validaciones UI, colores/listado hogares. |
| `AbstractMarcoFragment` | fragment/AbstractMarcoFragment.java | UI base (abstract FragmentForm) | Define filtros comunes (ODEI/MES/PERIODO/CONGLOMERADO), checkbox activos, botón descargar muestra, grid filtros, layout base, callbacks, `llenarListado()` genérico, `descargarMuestra()` vía FTP. |
| `CuestionarioFragmentActivity` | enaho2026/activity/CuestionarioFragmentActivity.java | Navegación/Activity contenedora (MasterActivity) | Contiene lista de fragmentos; instancia `MarcoFragment` (índice 00). Provee `setHogar`, `nextFragment`, `irAperturarHogar`, `irMenuEnaho01`, `cerrarActionMode()`, etc. |
| `FragmentoEnaho` (enum) | enaho2026/activity/FragmentoEnaho.java | Navegación | Mapa entre nombres fragmentos y clases/índices para navegación. |
| `MarcoDAO` | dao/MarcoDAO.java | Acceso a datos (SQLiteDAO) | CRUD sobre `CAMPO_VIVIENDA_MARCO`, operaciones masivas, consultas complejas ingresos, gestión `UBICACIONUSUARIO`. |
| `MarcoService` | service/MarcoService.java | Lógica de negocio / acceso datos | Capa intermedia entre Fragment y DAO (inyectado vía `AppContext.getServices().getMarcoService()`). Usado para `findEncuestadorRecuperacion`, etc. |
| `HogarService` | service/HogarService.java | Servicio negocio | Provee `findReporteHome(...)` (genera listado tabla), `conglomeradoTieneViviendasParaReemplazar`, `guadarLogTiempo`, etc. |
| `ViviendaService` | service/ViviendaService.java | Servicio | `aperturarVivienda`, `findVivienda`, `eliminarVivienda`. |
| `Enaho01Service` / `Enaho01AService` | service/*.java | Servicio | Validaciones/completitud (`tieneMiembros`, `isCompletoCap200`), correcciones (`corregirP500C_OtrosItem4`). |
| `SegmentacionService` | service/SegmentacionService.java | Servicio | Carga ODEI/MES/PERIODO/CONGLOMERADO, `findConglomeradoEntity`. |
| `EnahoWebService` | service/EnahoWebService.java | Servicio web | `invokeDownload`, `importarDataInicial`, `invokeWSUploadFileExportacion`. |
| `CopiaBDService` | service/CopiaBDService.java | Utilidad backup | `generarEnSDExterna(Activity)`. |
| `Exportacion` / `ExportacionFragment` / `ExportacionListener` | background/exportacion | Proceso/exportación | Exporta viviendas a ZIP backup y notifica fin exportación. |
| `EnahoUtil` | common/EnahoUtil.java | Utilitario | FTP (`ftpLectura`), descargas APK, validaciones cuestionario/covid/reducción, subsistemas. |
| `Preferencias` | context/Preferencias.java | Configuración persistente | Guarda/lee flags (`VisitasCerradas`, `DetectarAPK`, `CONGLOMERADO`, `VIVIENDA`, etc.) vía SharedPreferences. |
| `AppContext` | context/AppContext.java | Contexto global | Provee `Services`, `getNombreUsuarioLogueado()`, `geModoLogueo()`, `getSubsistema()`. |
| `TableComponentEnaho1` | dnce/components/widgets/TableComponentEnaho1.java | Componente personalizado (UI) | Tabla con headers configurables, setData con getters, coloreado celdas, acceso a ListView para context menu. |
| `GridComponent`, `SpinnerField`, `LabelComponent`, `ButtonComponent`, `CheckBoxField` | dnce/components/*.java | Componentes DNCE | Componentes UI dinámicos usados en construcción layout. |
| Entidades: `HogarEntity`, `ViviendaMarcoEntity`, `ConglomeradoEntity`, `OdeiEntity`, `MesEntity`, `PeriodoEntity`, `UbicacionUsuario`, `Vivienda`, `HogarBean` | model/entity/*.java / model/domain/* | Model/DTO | Representación datos BD/UI. |

## 10. DIAGRAMA GENERAL

```text
CuestionarioFragmentActivity (contenedor)
           │
           ▼
MarcoFragment (extends AbstractMarcoFragment)
           │
           ├── Filtros (ODEI/MES/PERIODO/CONGLOMERADO) [Spinners]
           │        └── onChange → AbstractMarcoFragment.llenarListado() → MarcoFragment.llenarListado(...)
           │
           ├── "Solo Activos" [CheckBox] → filtra activo=1
           │
           ├── "Descargar Muestra" [Button] → FTP lectura ZIP muestra
           │
           ├── Leyendas [Labels] (Estrato / Tipo Selección / Seleccionadas/Reemplazo)
           │
           └── tcMarco [TableComponentEnaho1]
                    │
                    ├── setData(List<HogarEntity>) desde HogarService.findReporteHome
                    ├── Coloreado por vivienda (alternado) + color por estado (seleccionada/reemplazo/no marco)
                    └── ContextMenu (largo click)
                         │
                         ├── Aperturar Vivienda/Hogar → navegación Abertura
                         ├── ENAHO 01/01A/01B/02/04 → navegación fragmentos
                         ├── Exportar+Enviar → Exportacion + EnahoWebService.upload
                         ├── Importar backup/data inicial → EnahoWebService.download/import
                         ├── Reportes (Recuperación/Supervisión/Consumo/Precios/Balance/Ingresos) → diálogos/fragmentos
                         ├── Intercambio → Dialogo intercambio
                         └── Evaluación Agua / otros (según flags)

Flujo BD:
HogarService.findReporteHome
  ↓
HogarDao / SQL dinámico (no mostrado completo aquí)
  ↓
JOINs: CAMPO_CONGLOMERADO, CAMPO_VIVIENDA_MARCO, VIVIENDA, CampoEna01_Cap_200, hogares
  ↓
List<HogarEntity> con Vivienda/ViviendaMarco/Conglomerado
```

## 11. ARCHIVOS Y TRAZABILIDAD

| Elemento | Ruta | Referencia |
|---|---|---|
| MarcoFragment clase | `ENAHO2017/src/gob/inei/enaho/fragment/MarcoFragment.java` | línea 83: `public class MarcoFragment extends AbstractMarcoFragment` |
| AbstractMarcoFragment clase | `ENAHO2017/src/gob/inei/enaho/fragment/AbstractMarcoFragment.java` | línea 66: `public abstract class AbstractMarcoFragment extends FragmentForm` |
| Instanciación MarcoFragment | `ENAHO2017/src/gob/inei/enaho2026/activity/CuestionarioFragmentActivity.java` | línea ~259: `fragments.add(new MarcoFragment().parent(this));` |
| buildFields base | AbstractMarcoFragment.java | líneas 69-170 |
| createUI base + hijo | AbstractMarcoFragment.java ~342-383, MarcoFragment.java ~388-434 | override `createUI(LinearLayout form)` en MarcoFragment |
| construirListado (UI tabla/leyendas) | MarcoFragment.java | líneas ~322-354 |
| llenarListado (override) | MarcoFragment.java | líneas ~436-522 |
| onCreateContextMenu | MarcoFragment.java | líneas ~525-672 |
| onContextItemSelected | MarcoFragment.java | líneas ~674-848 |
| exportarVivienda | MarcoFragment.java | líneas ~930-1035 |
| verIntercambio / diálogos reportes | MarcoFragment.java | líneas ~1080-1101+ |
| MarcoDAO operaciones | dao/MarcoDAO.java | líneas 43-2274 (múltiples métodos) |
| findReporteHome (servicio) | service/HogarService.java | invocado en ~446-448 (definición fuera de este archivo) |

## 12. HALLAZGOS

### Dependencias importantes
- Arquitectura DNCE (FragmentForm, componentes personalizados) – construcción UI 100% programática.
- AppContext/Services como inyector central de dependencias (Singleton de servicios).
- Segmentación (ODEI/MES/PERIODO/CONGLOMERADO) determina filtros y comportamiento.
- Integración FTP (EnahoUtil.ftpLectura) para descarga de muestra.
- Integración Web Services (EnahoWebService) para importación/exportación remota de backups.

### Lógica compleja
- Coloreado de filas por grupo de vivienda (`nroVivienda`) con alternancia de color de fondo y color de texto según estado (seleccionada/reemplazo/no marco) – requiere mantener estado entre filas (~471-520).
- Menú contextual altamente dinámico: múltiples condiciones (modo logueo, subsistema, flags Configuracion, completitud cuestionarios, tipo cuestionario COVID, conglomerado prueba, etc.) generan diferentes opciones.
- Navegación con salto directo vía extras en `onActivityCreated()` (bundle FRAGMENTO+CONGLOME+VIVIENDA) – bifurca flujo inicial.
- Gestión de backups/copia BD externa (`copiaBDService.generarEnSDExterna`) tras primer llenado de tabla.

### Consultas repetidas / puntos a notar
- Varias consultas en MarcoDAO usan **concatenación SQL directa** (no parámetros con ? exclusivamente) en métodos como `guardarUbicacion`, `eliminarViviendaMarco`, `updateUbicacion`, `getListaPointsNoEnviados` – **diferente al patrón bean**. Esto es observable en código pero no se modifica.
- `llenarListado()` se invoca múltiples veces desde AbstractMarcoFragment (~200,207,211,216,227) – posible recarga redundante de combos/listado; comportamiento heredado de base.
- `tareasPorVivienda(cong,viv)` llama `enaho01AService.corregirP500C_OtrosItem4` cada vez que se crea menú contextual (~669-671) – ejecución en hilo UI durante apertura de menú (ligero pero repetido).

### Componentes con comportamiento dinámico
- Tabla `tcMarco`: headers fijos, datos variables, coloreado condicional por fila.
- Menú contextual: contenido depende de `HogarEntity`, estado vivienda (reemplazo/seleccionada), subsistema (CAMPO/REENTREVISTA/SUPERVISION), modo logueo (ENCUESTADOR/DIGITADOR), flags funcionales.
- Botón Subsistema existe (`btnSubsistema`) pero su comportamiento específico **no se observa detallado** en fragmento concreto (definido en AbstractMarcoFragment).

### Métodos con múltiples responsabilidades
- `onCreateContextMenu` (~148 líneas aprox.): construye menú completo con muchas ramas condicionales (apertura vivienda, submenú MAS, reportes, cuestionarios) – cumple función de construcción de menú contextual complejo.
- `onContextItemSelected` (~175 líneas): maneja múltiples grupos/items y casos de navegación/exportación/importación/reportes.

### Variables globales/estáticas relevantes
- `copiaBDcreada` (boolean instancia) – estado por instancia fragmento.
- Constantes colores: `COLOR_VIVIENDA_AGRUPADA1/2`, `COLOR_VIVIENDA_NOMARCO`, `COLOR_VIVIENDA_SELECCIONADA`, `COLOR_VIVIENDA_REEMPLAZO` (estáticas/finales).
- `Configuracion.*` (clase configuración global) – controla flags funcionales que afectan UI y opciones menú.
- `AppContext.*` (contexto global) – usuario, modo logueo, subsistema, servicios.

### Hallazgos para investigación adicional
- `findReporteHome` (HogarService/HogarDao): **No comprobado en el código leído**. Construcción SQL exacta (JOINs, filtros `activo`, agrupaciones) no está visible en MarcoFragment/AbstractMarcoFragment/MarcoDAO. Requeriría leer HogarDao para determinar columnas/tablas exactas usadas en listado.
- `descargarMuestra()` construye ruta FTP con `mes.codigo + "_" + mes.nombre.substring(0,3)` (~línea ~304). Depende de formato de nombre mes (3 primeras letras). **No comprobado formato real**.
- Case 14 en menú contextual: etiqueta dice "Entrega de incentivos" pero también hay rama "Evaluación Agua" comentada/condicionada con flag `FUNCIONALIDAD_AGUA` y lógica distinta; navegación case 14 va a `FragmentoEnaho.INCENTIVOS` (líneas ~825-835). **Comportamiento actual según código**.
- Doble navegación posible: bundle extras salta directo antes de inicialización normal (`continuar=false`) – altera ciclo de vida esperado.

**Regla aplicada:** Todo lo anterior se basa estrictamente en código fuente leído. Donde no se pudo determinar con certeza (SQL exacto de findReporteHome, detalles btnSubsistema), se indica implícitamente mediante alcance del análisis. No se proponen cambios ni refactorizaciones.
