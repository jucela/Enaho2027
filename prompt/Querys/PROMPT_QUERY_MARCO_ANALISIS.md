# ANÁLISIS DEL MÉTODO `findReporteHome()`

- **Proyecto:** enaho2025
- **Rama:** Enaho2026_A15_Dev
- **Archivo analizado:** `ENAHO2017/src/gob/inei/enaho/dao/HogarDao.java:265`
- **Base del prompt:** `prompt/Querys/PROMPT_QUERY_MARCO.md`
- **Regla aplicada:** solo documentación del comportamiento observable. No se modificó código ni se propusieron refactorizaciones.

---

## 1. Identificación del método

| Atributo | Valor |
|---|---|
| Nombre | `findReporteHome` |
| Clase | `gob.inei.enaho.dao.HogarDao` (`ENAHO2017/src/gob/inei/enaho/dao/HogarDao.java:265`) |
| Firma | `public List<Hogar> findReporteHome(String odei, String mes, String periodo, String conglomerado, String vivienda, ViviendaMarcoEntity viviendaMarcoEntity) throws SQLException` |
| Retorno | `List<Hogar>` (lista de hogares, cada uno con objetos anidados `Vivienda`, `Conglomerado`, `ViviendaMarco`) |
| Excepciones | `SQLException` declarada. `SQLiteUtil.executeQuery` envuelve cualquier `Exception` en `SQLException`. `WhereSql.and(...)` puede lanzar `SQLException`, pero con `WhereSqlDinamico` **nunca lanza** (ver §5) |
| Propósito aparente | Alimentar la tabla del **Marco de Viviendas**: obtiene las viviendas del marco para (ODEI, MES, PERIODO, CONGLOMERADO) y, si hay conglomerado, además las viviendas de campo aún no incorporadas al marco (`UNION`) |
| Consumidores | `HogarService.findReporteHome` (`HogarService.java:233`) → `MarcoFragment.java:376` (listado de la tabla) y `MarcoFragment.java:157` (apertura directa por extras) |

---

## 2. Parámetros de entrada

| Parámetro | Tipo | Uso | ¿Interviene en SQL? | ¿Puede ser null? | Comportamiento si null |
|---|---|---|---|---|---|
| `odei` | String | Filtro ODEI | Sí (vía `WhereSql` y concatenación en subquery) | Sí | En `w1` la condición `C.ODEI='…'` **se omite**; en la subquery `NOT IN` se concatena el literal `'null'` |
| `mes` | String | Filtro MES | Sí (igual que odei) | Sí | Igual: se omite en `w`; literal `'null'` en subquery |
| `periodo` | String | Filtro PERIODO | Sí (vía `WhereSql`) + `wperiodo` | Sí | En `w` se omite; en `wperiodo` **no se agrega** (`if(periodo != null)`) |
| `conglomerado` | String | Filtro CONGLOME y **disparador del UNION** | Sí (vía `WhereSql`, `wconglome`, `wunion`) | Sí | Si null → en `w` se omite; `wconglome=""`; **no se construye UNION** |
| `vivienda` | String | Filtro VIVIENDA | Sí (vía `WhereSql`) | Sí | Condición `V.VIVIENDA='…'` omitida |
| `viviendaMarcoEntity` | ViviendaMarcoEntity | Bandera "Solo Activos" | Indirectamente (`VM_ACTIVO=1`) | Sí | Si `null`, o `activo==null`, o `activo!=1` → **no** se agrega `VM_ACTIVO=1` |

**Detalle de comportamiento:**

- Ningún parámetro tiene validación explícita de `null`/vacío en el método.
- La omisión de condiciones la hace **`WhereSqlDinamico`** de forma silenciosa (ver §5).
- `odei`, `mes`, `conglomerado`, `periodo` se **concatenan directamente** en la subquery `NOT IN` (no parametrizados) → no hay protección contra inyección.
- `viviendaMarcoEntity` se usa solo como decisión de negocio: agregar o no la condición `VM_ACTIVO=1`.

---

## 3. SQL generado

### 3.1 Estructura general (SQL realmente ejecutado)

Un único `SELECT ... FROM ( <subconsulta base> [UNION <subconsulta campo>] ) T ORDER BY ...`.

**Tablas y participación:**

| Tabla | Alias | Tipo de participación | JOIN/relación | Uso |
|---|---|---|---|---|
| `CAMPO_VIVIENDA_MARCO` | VM | FROM (rama base) | — | Viviendas del marco (ESVIVIENDAMARCO='1') |
| `CAMPO_VIVIENDA` | V | LEFT JOIN (rama base) / FROM (rama UNION) | `VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA` | Datos de campo de la vivienda (prefijo `V_`) |
| `CAMPO_HOGAR` | H | LEFT JOIN | `CONGLOME=VIVIENDA` con la vivienda | Hogar, jefe, CODENC, RESFIN |
| `PERSONAL` | E | LEFT JOIN | `H.CODENC=E.DNI` | Nombre/apellidos del encuestador |
| `CAMPO_CONGLOMERADO` | C | INNER JOIN | `VM.CONGLOME=C.CONGLOME` | Filtros ODEI/MES/PERIODO/CONGLOME |
| `CAMPO_VIVIENDA_MARCO` | CVM | Subquery `NOT IN` | `CVM.CONGLOME=CC.CONGLOME` | Excluir viviendas ya en marco |
| `CAMPO_CONGLOMERADO` | CC | Subquery `NOT IN` (INNER JOIN) | `CVM.CONGLOME=CC.CONGLOME` | Filtrar marco por ODEI/MES/PERIODO/CONGLOME |

**Columnas:** 40 columnas en cada rama del UNION, con `'1' AS ESVIVIENDAMARCO` en la base y `'0' AS ESVIVIENDAMARCO` (y `0 as VM_ACTIVO`) en la rama de campo. Selecciones calculadas: `CAST(VM.NROVIVIENDA AS INTEGER) AS VM_NV` y `CAST(V.NROVIVIENDA AS INTEGER) AS VM_NV`.

**Cláusulas:** sin `GROUP BY`, `HAVING` ni `DISTINCT`. `ORDER BY` final: `CONGLOME, cast(ifnull(V_NROVIVIENDA,VM_NV) as integer), HOGAR_ORDEN`.

### 3.2 Variantes por parámetros

- **Variante A (sin UNION):** cuando `conglomerado == null`. Solo la subconsulta base.
- **Variante B (con UNION):** cuando `conglomerado != null`. Base + rama `UNION` de CAMPO_VIVIENDA no presentes en el marco.
- **Filtro de activos:** `VM_ACTIVO=1` se añade al `w.getSql()` compartido por **ambas** ramas cuando `viviendaMarcoEntity.activo==1`. Como la rama UNION define `0 as VM_ACTIVO`, ese filtro deja la rama de campo **sin filas** (ver §12).

### 3.3 SQL comentado (NO ejecutado)

Dentro de la cadena base existe un bloque **completamente comentado** (`/* ... */`) que replicaba la rama `UNION` pero **sin** la columna `0 as VM_ACTIVO` (desalineando columnas) y con `ESVIVIENDAMARCO='0'`. Está anulado; no se ejecuta.

---

## 4. Relaciones entre tablas

```text
CAMPO_CONGLOMERADO (C)
        │  CONGLOME
        ▼
CAMPO_VIVIENDA_MARCO (VM) ── VIVIENDA ──┐
        │  CONGLOME+VIVIENDA            │ (rama base, prefijo V_)
        ▼                               ▼
CAMPO_VIVIENDA (V) ── CONGLOME+VIVIENDA ── CAMPO_HOGAR (H)
                                                │  CODENC = DNI
                                                ▼
                                            PERSONAL (E)

Rama UNION (solo si conglomerado != null):
CAMPO_VIVIENDA (V) ── CONGLOME ──► CAMPO_CONGLOMERADO (C)
        └── VIVIENDA NOT IN ( CAMPO_VIVIENDA_MARCO CVM
                              INNER JOIN CAMPO_CONGLOMERADO CC
                              ON CVM.CONGLOME=CC.CONGLOME
                              WHERE CC.ODEI=… AND CC.MES=… [periodo] [conglome] )
```

Claves verificadas en esquema (`ENAHO2017/res/raw`):

- `CAMPO_VIVIENDA` PK `(CONGLOME,VIVIENDA)`; FK `CONGLOME→CAMPO_CONGLOMERADO`.
- `CAMPO_HOGAR` PK `(CONGLOME,VIVIENDA,HOGAR)`; FK `(CONGLOME,VIVIENDA)→CAMPO_VIVIENDA`.
- `CAMPO_VIVIENDA_MARCO` UNIQUE `(CONGLOME,VIVIENDA)`; FK `CONGLOME→CAMPO_CONGLOMERADO`. `VIVIENDA` **NOT NULL**.
- `CAMPO_CONGLOMERADO` UNIQUE `(CONGLOME)`; FK `PERIODO→PERIODO`, `ODEI→ODEI`.
- `PERSONAL` `DNI` (NOT NULL, PK implícita por diseño).

Las relaciones del JOIN usan columnas coincidentes; **no** puede afirmarse que `H.CODENC=E.DNI` sea clave foránea declarada (no se observa constraint en el esquema leído).

---

## 5. Filtros y condiciones dinámicas

### Mecanismo `WhereSql` / `WhereSqlDinamico`

- `WhereSql.and(prefijo, valor)` → `agregarCondicion(AND, prefijo+"'"+valor+"'", valor)`.
- `agregarCondicion`: si `valor==null || valor.trim().isEmpty()` → llama `lanzarExcepcion()`.
  - `WhereSql` normal → `lanzarExcepcion()==true` → lanzaría `SQLException`.
  - **`WhereSqlDinamico` → `lanzarExcepcion()==false` → NO hace nada (omite la condición).**
- `getSql()` devuelve `" where " + texto` (o `""` si no hay ninguna condición).
- `and(WhereSql w)` agrupa el contenido en **paréntesis**: `(<contenido>)`.

### Condiciones dinámicas

| # | Condición SQL | Controlada por | Se agrega cuando | No se agrega cuando | Efecto |
|---|---|---|---|---|---|
| 1 | `(C.ODEI='x' and C.MES='y' and C.PERIODO='z')` | odei/mes/periodo (grupo `w1`) | al menos uno no null/no vacío | los tres null/vacíos (el grupo entero se omite) | Restringe a ODEI/MES/PERIODO |
| 2 | `C.CONGLOME='x'` | conglomerado | no null/no vacío | null/vacío | Restringe conglomerado |
| 3 | `V.VIVIENDA='x'` | vivienda | no null/no vacío | null/vacío | Restringe vivienda |
| 4 | `VM_ACTIVO=1` | viviendaMarcoEntity.activo | `entidad!=null && activo!=null && activo==1` | caso contrario | Solo viviendas marco activas |
| 5 | `AND CC.CONGLOME = 'x'` (subquery) | conglomerado | `conglomerado != null` | null | Filtra subquery NOT IN |
| 6 | `AND CC.PERIODO = 'x'` (subquery) | periodo | `periodo != null` | null | Filtra subquery NOT IN |
| 7 | Bloque `UNION …` | conglomerado | `conglomerado != null` | null | Añade viviendas de campo no-marco |

**Comportamiento clave:** un `null` **no produce error ni condición inválida**; simplemente **desaparece el filtro**, ampliando el resultado. Ej.: `findReporteHome(null,null,null,conglome,vivienda,null)` (uso real en `MarcoFragment:157`) genera una consulta filtrada **solo** por CONGLOME/VIVIENDA.

---

## 6. Escenarios con null y valores especiales

| Entrada | Resultado esperado según el código |
|---|---|
| Todos válidos | Query con WHERE completo (grupo `w1` + CONGLOME + VIVIENDA [+ VM_ACTIVO=1]) y UNION si hay conglomerado |
| `odei=null` | Se omite `C.ODEI` en `w`; en subquery queda `CC.ODEI='null'` (literal) → subquery no coincide con ningún ODEI real |
| `mes=null` | Se omite `C.MES`; subquery `CC.MES = 'null'` |
| `periodo=null` | Se omite `C.PERIODO`; `wperiodo=""` (no se agrega) |
| `conglomerado=null` | Se omite `C.CONGLOME`; `wconglome=""`; **sin UNION**; resultado amplio |
| `vivienda=null` | Se omite `V.VIVIENDA` |
| `viviendaMarcoEntity=null` | No se agrega `VM_ACTIVO=1` |
| `viviendaMarcoEntity.activo=null` | Igual: sin filtro activo |
| `activo=1` | Se agrega `VM_ACTIVO=1` (rama UNION queda vacía, ver §12) |
| Todos null | `w.getSql()==""`; sin UNION → `FROM … INNER JOIN CAMPO_CONGLOMERADO C ON VM.CONGLOME=C.CONGLOME) T ORDER BY …` (todas las viviendas marco, activas e inactivas) |
| `conglomerado=""` (vacío no null) | Se omite `C.CONGLOME`, **sí** entra al bloque `wunion` (porque `!=null`) → concatenaría `V.VIVIENDA NOT IN(...CC.CONGLOME=''...)`. Riesgo de SQL inválido si además `w.getSql()==""` (ver §12) |
| `odei=""; mes=""` con `conglomerado!=null` | `w1` vacío → `w.and(w1)` omitido; subquery con comillas vacías |

`NO DETERMINABLE CON EL MÉTODO PROPORCIONADO` en caso de necesitar el texto SQL exacto resultante bajo combinaciones extremas, pues depende de la semántica de `WhereSql` (analizada y documentada en §5).

---

## 7. Flujo de ejecución

1. Crea `WhereSqlDinamico w1` y agrega `C.ODEI`, `C.MES`, `C.PERIODO` (los no nulos).
2. Crea `WhereSqlDinamico w`; agrega `w1` (entre paréntesis), `C.CONGLOME`, `V.VIVIENDA`.
3. Si `viviendaMarcoEntity.activo==1` → agrega `VM_ACTIVO=1`.
4. Construye `wconglome` (solo si `conglomerado!=null`) y `wperiodo` (solo si `periodo!=null`), por concatenación.
5. Si `conglomerado!=null` → construye `wunion` (SELECT `UNION` de CAMPO_VIVIENDA con subquery `NOT IN`).
6. Construye `sql` = `select * from ( <base … + w.getSql()> + wunion ) T ORDER BY …`.
7. `SQLiteUtil.executeQuery(dbh, sql, Command1<Cursor>)`: abre BD lectura, `db.rawQuery(sql, args)` (sin args), recorre filas.
8. Por cada fila: crea `Hogar`, aplica `HogarEntity.setear`; crea `Vivienda`, `ViviendaEntity.setear(cursor,v,"V_")`; crea `Conglomerado`, `ConglomeradoEntity.setear`; crea `ViviendaMarco`, `ViviendaMarcoEntity.setear`; añade a `lista`.
9. Cierra cursor/BD. Retorna `lista`.
10. `HogarService.beansToEntities(lista)` transforma `List<Hogar>` → `List<HogarEntity>` (**dependencia externa**, ver §11).

Ramas: el único condicional que cambia la **forma** del SQL es `conglomerado!=null` (UNION); el resto solo agrega/omite condiciones.

---

## 8. Resultado de la consulta y mapeo

`SQLiteUtil.executeQuery` (`rawQuery` + `while(moveToNext)`) → por cada fila ejecuta el `Command1`.

| Columna SQL | Método de mapeo | Atributo/objeto |
|---|---|---|
| `HOGAR` | `HogarEntity.setear` → `h.setCodigo` | Hogar.codigo |
| `HOGAR_ORDEN` | `HogarEntity.setear` → `h.setOrden` | Hogar.orden |
| `RESFIN` | `HogarEntity.setear` → `h.setResultadoFinal(getInt)` | Hogar.resultadoFinal |
| `V_VIVIENDA` | `ViviendaEntity.setear(cursor,v,"V_")` → `setCodigo` | Vivienda.codigo |
| `V_NROVIVIENDA` | idem → `setCorrelativo(StringtoInt)` | Vivienda.correlativo |
| `V_TIPOVIVIENDA` | idem → `setTipoVivienda` | Vivienda.tipoVivienda |
| `V_ESREEMPLAZO` | idem → `setEsReemplazo` | Vivienda.esReemplazo |
| `V_NROREEMPLAZO` | idem → `viviendaReemplazada.setCodigo` | Vivienda.viviendaReemplazada.codigo |
| `V_CATVIA,V_NOMBREVIA,V_PUERTA,V_NROBLOCK,V_INTERIOR,V_PISO,V_MZ,V_LOTE,V_KM` | `setearDireccion(cursor,v,"V_")` | campos de dirección Vivienda |
| `CONGLOME` | `ConglomeradoEntity.setear` → `c.setCodigo` | Conglomerado.codigo |
| `VIVIENDA` | `ViviendaMarcoEntity.setear` → `vm.setCodigo` | ViviendaMarco.codigo |
| `NROVIVIENDA` | idem → `setCorrelativo(StringtoInteger)` | ViviendaMarco.correlativo |
| `TIPOVIVIENDA` | idem → `setTipoVivienda` | ViviendaMarco.tipoVivienda |
| `ESVIVIENDAMARCO` | idem → `setEsviviendamarco` | ViviendaMarco.esviviendamarco |
| `VM_ACTIVO` | idem → `setActivo(getBoolean)` | ViviendaMarco.activo |
| `CATVIA,NOMBREVIA,PUERTA,NROBLOCK,INTERIOR,PISO,MZ,LOTE,KM` | `setearDireccion(cursor,vm,"")` | campos de dirección ViviendaMarco |
| `NOMBRE_JEFE,APELLIDO_JEFE,CODENC,NOMBRE,APEPATERNO,APEMATERNO` | **No mapeados** por los `setear` invocados | No alimentan objetos en este método (seleccionadas pero no consumidas aquí) |
| `VM_NV` | Calculada; **usada solo en ORDER BY** | — |

**Dependencias de mapeo:** `SQLiteUtil.getString` (null-safe), `getInt` (usa `cursor.getInt`, un NULL → 0), `getBoolean` (null → null). `StringUtil.StringtoInt/StringtoInteger` (conversión; comportamiento ante texto no numérico: **REQUIERE REVISIÓN EXTERNA**).

---

## 9. Casos de resultado

| Caso | Comportamiento |
|---|---|
| 0 registros | `executeQuery` no itera → retorna `ArrayList` vacía |
| 1 registro | Lista con 1 `Hogar` |
| Múltiples | Un `Hogar` por fila (una por vivienda u hogar, según JOIN H) |
| Columna NULL | `getString`→null; `getInt`→0; `getBoolean`→null. Garantizado por las utilidades SQLite |
| LEFT JOIN sin coincidencia | `V_*` null (vivienda no aperturada), `HOGAR/HOGAR_ORDEN/RESFIN` null (sin hogar), `NOMBRE/APE*` null (sin personal). `ViviendaMarco.setear` lee `VIVIENDA` (de VM, no null), pero `Hogar.setCodigo` puede quedar null |
| INNER JOIN sin coincidencia (`CAMPO_CONGLOMERADO`) | La fila se **excluye**; una vivienda marco sin registro de conglomerado no aparece |

SQL garantiza filas de VM (base) con `C` presente; los nulls provienen de los LEFT JOIN y dependen del mapeo Java.

---

## 10. Ordenamiento y duplicados

- `ORDER BY CONGLOME, cast(ifnull(V_NROVIVIENDA,VM_NV) as integer), HOGAR_ORDEN`.
- Ordena CONGLOME como texto; el 2.º criterio usa `V_NROVIVIENDA` (o `VM_NV`) convertido a entero; empates se rompen por `HOGAR_ORDEN` (texto).
- Se usa **`UNION`** (no `UNION ALL`): **elimina filas duplicadas idénticas**. Como `ESVIVIENDAMARCO` difiere ('1' vs '0') entre ramas, es improbable el solape entre ramas.
- Duplicados potenciales dentro de la base: el LEFT JOIN `CAMPO_HOGAR` **no filtra por HOGAR**, por lo que una vivienda con varios hogares produce varias filas (comportamiento deseado). `PERSONAL` se une por DNI (1:1 esperado).
- Con valores NULL en los criterios, el orden puede variar (`ifnull` mitiga el 2.º criterio). No puede asegurarse un orden determinista ante empates en los tres criterios.

---

## 11. Dependencias externas

| Dependencia | Clasificación |
|---|---|
| `WhereSql` / `WhereSqlDinamico` (semántica de omisión de null y `getSql()`) | CONOCIDA (leído) |
| `SQLiteUtil.executeQuery` (`rawQuery`, manejo cursor) | CONOCIDA (leído) |
| `HogarEntity.setear`, `ViviendaEntity.setear/setearDireccion`, `ConglomeradoEntity.setear`, `ViviendaMarcoEntity.setear` | CONOCIDA (leído) |
| Esquemas `CAMPO_VIVIENDA`, `CAMPO_HOGAR`, `CAMPO_VIVIENDA_MARCO`, `CAMPO_CONGLOMERADO`, `PERSONAL` | CONOCIDA (leído en `res/raw`) |
| `HogarService.beansToEntities(List<Hogar>)->List<HogarEntity>` | REQUIERE REVISIÓN EXTERNA (no leído) |
| `StringUtil.StringtoInt` / `StringtoInteger` | REQUIERE REVISIÓN EXTERNA |
| Modelo `Hogar`, `Vivienda`, `Conglomerado`, `ViviendaMarco` (getters/setters) | PARCIALMENTE CONOCIDA |
| `HogarDao` superclase / `dbh` (tipo de `DatabaseHelper`) | PARCIALMENTE CONOCIDA |

---

## 12. Riesgos o comportamientos importantes

**Confirmados:**

- **Omisión silenciosa de filtros:** `WhereSqlDinamico` no agrega la condición cuando el valor es null o vacío → resultado más amplio sin aviso.
- **Concatenación directa (SQL injection):** `odei`, `mes`, `conglomerado`, `periodo` se insertan con `+` en el `UNION`/subquery, sin parametrización.
- **Literal `'null'`:** con `odei`/`mes` null la subquery compara contra la cadena `'null'` (no NULL), alterando el `NOT IN`.
- **Filtro `VM_ACTIVO=1` en rama UNION:** la rama define `0 as VM_ACTIVO`, por lo que el filtro `VM_ACTIVO=1` **anula esa rama** cuando "Solo Activos" está marcado (comportamiento observable en el SQL, sujeto a la resolución de alias de SQLite).
- **`NOT IN` con subquery:** si la subquery devolviera algún NULL en `VIVIENDA`, `NOT IN` no retornaría filas. El esquema declara `VIVIENDA` NOT NULL en `CAMPO_VIVIENDA_MARCO`, por lo que el riesgo es bajo pero no nulo si cambiara el esquema.
- **Dependencia del orden de alias:** `VM_ACTIVO` es un alias de columna referenciado en `WHERE` (extensión de SQLite).

**Potenciales (no confirmados sin ejecución):**

- **Posible SQL sintácticamente inválido:** si `w.getSql()==""` **y** `conglomerado!=null` (p.ej. `conglomerado=""`, `vivienda=null`, odei/mes/periodo vacíos), la rama UNION quedaría `... ON VM.CONGLOME=C.CONGLOME AND V.VIVIENDA NOT IN (...)` (un `AND` sin `WHERE`).
- **Rendimiento:** subquery `NOT IN` con INNER JOIN y `CAST(... AS INTEGER)` en ORDER BY; el `SELECT *` externo sobre un UNION de 40 columnas puede ser costoso en tablas grandes.
- **`getInt("RESFIN")` ante NULL** devuelve 0 (posible valor pseudo-válido).
- Columnas `NOMBRE_JEFE/APELLIDO_JEFE/CODENC/E.NOMBRE/...` seleccionadas pero no mapeadas aquí (posible uso previsto o residuo).

**No determinable con el método proporcionado:** semántica exacta de `beansToEntities`, `StringtoInt` ante entradas no numéricas, y el tipo real de `dbh`/superclase de `HogarDao` → ver §11.

---

## 13. Resumen funcional

- **¿Qué hace?** Devuelve la lista de hogares/viviendas del **Marco** para un ODEI/MES/PERIODO/CONGLOMERADO, incorporando además (si hay conglomerado) las viviendas de campo que aún no están en el marco.
- **¿Qué información consulta?** Datos de vivienda marco, vivienda de campo, hogar, personal (encuestador) y conglomerado.
- **¿Qué tablas utiliza?** `CAMPO_VIVIENDA_MARCO`, `CAMPO_VIVIENDA`, `CAMPO_HOGAR`, `PERSONAL`, `CAMPO_CONGLOMERADO`.
- **¿Cómo filtra?** Condiciones dinámicas ODEI/MES/PERIODO/CONGLOME/VIVIENDA, más `VM_ACTIVO=1` opcional; los null se **omiten** (no filtran).
- **¿Qué obtiene?** `List<Hogar>` (cada uno con `Vivienda`, `Conglomerado`, `ViviendaMarco`).
- **¿Cómo transforma?** `HogarEntity/ViviendaEntity/ConglomeradoEntity/ViviendaMarcoEntity.setear(cursor,…)` mapean columnas a atributos.
- **¿Qué cambia el resultado?** La presencia de `conglomerado` (activa el UNION), `periodo` (subquery), y `viviendaMarcoEntity.activo==1` (filtro activos).

---

## 14. Diagrama final

```text
ENTRADAS: odei, mes, periodo, conglomerado, vivienda, viviendaMarcoEntity(activo)
   ↓
WhereSqlDinamico (w1 + w)  ── omite null/vacío ──┐
concatenación wconglome/wperiodo/wunion          │
   ↓                                             │
¿conglomerado != null? ── no ──► SQL base        │
        │ sí                                     │
        ▼                                        │
SQL base + UNION (CAMPO_VIVIENDA … NOT IN subquery)
   ↓
TABLAS / JOINS:
  CAMPO_VIVIENDA_MARCO VM
   ├ LEFT JOIN CAMPO_VIVIENDA V (CONGLOME,VIVIENDA)
   ├ LEFT JOIN CAMPO_HOGAR H (CONGLOME,VIVIENDA)
   ├ LEFT JOIN PERSONAL E (H.CODENC=E.DNI)
   └ INNER JOIN CAMPO_CONGLOMERADO C (VM.CONGLOME)
   ↓
SQLiteUtil.executeQuery → Cursor (rawQuery, sin args)
   ↓
por fila: Hogar ← HogarEntity.setear
          Vivienda ← ViviendaEntity.setear("V_")
          Conglomerado ← ConglomeradoEntity.setear
          ViviendaMarco ← ViviendaMarcoEntity.setear
   ↓
List<Hogar>  →  HogarService.beansToEntities  →  List<HogarEntity>  →  MarcoFragment.tcMarco
```
