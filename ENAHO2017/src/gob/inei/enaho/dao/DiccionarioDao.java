package gob.inei.enaho.dao;

import java.sql.SQLException;
import java.util.List;

import android.database.Cursor;
import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import gob.inei.enaho.model.entity.DiccionarioTabla;
import gob.inei.enaho.model.entity.DiccionarioTipoTabla;
import gob.inei.enaho.model.entity.DiccionarioVariable;
import gob.inei.enaho.model.entity.ProductoEntity;
import util.StringUtil;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;

public class DiccionarioDao extends SQLiteDAO {
	
	public static final String T_TIPO = "DICCIONARIO_DATOS_TABLAS_TIPO";
	public static final String T_TABLA = "DICCIONARIO_DATOS_TABLAS";
	public static final String T_VARIABLE = "DICCIONARIO_DATOS_VARIABLES_SPSS";
	
	public static final String T_SECCION = "DICCIONARIO_SECCION";
	public static final String T_ITEM = "DICCIONARIO_ITEM";
	public static final String T_PRODUCTO = "PRODUCTO";
	
	public DiccionarioDao(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public List<DiccionarioTipoTabla> findTipos() {
		String sql = "select * from "+T_TIPO;
		Query query = new Query(sql);
		return getBeans(query,DiccionarioTipoTabla.class,getCamposDiccionarioTipoTabla());
	}

	public List<DiccionarioTipoTabla> findTiposParaObservacionEntrevistas() {
		String sql = "select * from "+T_TIPO+" where cod_tipo>=200 and cod_tipo<300";
		Query query = new Query(sql);
		return getBeans(query,DiccionarioTipoTabla.class,getCamposDiccionarioTipoTabla());
	}
		
	private String[] getCamposDiccionarioTipoTabla() {
		return new String[] {"COD_TIPO","DESCRIPCION"};
	}
	
	public List<DiccionarioTabla> findTablas() {
		String sql = "select * from "+T_TABLA;
		Query query = new Query(sql);
		return getBeans(query,DiccionarioTabla.class,getCamposDiccionarioTabla());
	}
	
	public List<DiccionarioTabla> findTablasByTipo(String cod_tipo) {
		String sql = "select * from "+T_TABLA+" where cod_tipo="+cod_tipo;
		Query query = new Query(sql);
		return getBeans(query,DiccionarioTabla.class,getCamposDiccionarioTabla());
	}
	
	private String[] getCamposDiccionarioTabla() {
		return new String[] {"NOMBRE","COD_TIPO","DESCRIPCION"};
	}

	public List<DiccionarioVariable> findVariablesByTabla(String nombre) {
		String sql = "select * from "+T_VARIABLE+" where tabla='"+nombre+"'";
		Query query = new Query(sql);
		return getBeans(query,DiccionarioVariable.class,"TABLA","NOMBRE","ACTIVO","ETIQUETA");
	}

//////////////////////////////////////////////////////////////////////////////////////////////	
	public List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1() throws SQLException {
		String sql = "select * from "+T_SECCION+" where seccion_padre is null order by orden";	
		Query query = new Query(sql);
		return getBeans(query,DiccionarioSeccion.class,getCamposDiccionarioSeccion());
	}
	
	private String[] getCamposDiccionarioSeccion() {
		return new String[] {"ID","SECCION_PADRE","ORDEN","NOMBRE","ETIQUETA","REGLAS","ITEM_ANTERIOR"};
	}
	
	public List<DiccionarioSeccion> findSeccionesByPadre(Integer seccionPadreId) {
		String sql = "select * from "+T_SECCION+" where seccion_padre="+seccionPadreId+" order by orden";	
		Query query = new Query(sql);
		return getBeans(query,DiccionarioSeccion.class,getCamposDiccionarioSeccion());
	}

	public DiccionarioSeccion findDiccionarioSeccionById(String idSeccion) {
		String sql = "select * from "+T_SECCION+" where ID="+idSeccion;	
		Query query = new Query(sql);
		return (DiccionarioSeccion)getBean(query,DiccionarioSeccion.class,getCamposDiccionarioSeccion());
	}
	
	private String getQueryItemsParaObservacionEntrevistas(Integer seccionid) {
		return "select * from (\r\n" + 
				"select I.ID\r\n" + 
				",I.SECCION\r\n"+
				",case when IA.ID is not null then IA.SECCION\r\n" + 
				"when IP.ID is not null then IP.SECCION\r\n" + 
				"else I.SECCION end SECCION_calculada\r\n" + 
				",case when IA.ID is not null then IA.ORDEN \r\n" + 
				"when IP.ID is not null then IP.ORDEN \r\n" + 
				"else I.ORDEN end ORDEN1\r\n" + 
				",case when IA.ID is not null then I.ORDEN\r\n" + 
				"when IP.ID is not null then I.ORDEN\r\n" + 
				"else 0 end ORDEN2\r\n" + 
				",I.ORDEN\r\n" + 
				",case when I.nombre is null then V.nombre else I.nombre end NOMBRE\r\n" + 
				",case when I.etiqueta is null then V.etiqueta else I.etiqueta end ETIQUETA\r\n" + 
				",I.REGLAS\r\n" + 
				",S.REGLAS REGLAS_SECCION\r\n" + 
				",I.PADRE\r\n"+
				"from Diccionario_Item I\r\n" + 
				"left join Diccionario_Seccion S on I.seccion=S.ID\r\n" + 
				"left join Diccionario_Item IA on IA.ID=S.item_anterior\r\n" + 
				"left join Diccionario_Datos_Variables_SPSS V on I.etiqueta is null and I.ID=V.item\r\n" + 
				"left join Diccionario_Item IP on I.padre=IP.ID\r\n" +
				"where I.activo=1\r\n"+
				") T\r\n" + 
				"where seccion="+seccionid+"\r\n"+ 
				"order by SECCION_calculada,orden1,orden2";		

	}
	
	
	public boolean tieneItemsParaObservacionEntrevistas(Integer seccionid) throws SQLException {
		String sql = getQueryItemsParaObservacionEntrevistas(seccionid);
		return SQLiteUtil.queryTieneResultados(dbh, sql);
	}
	
	public List<DiccionarioItem> findItemsParaObservacionEntrevistas(Integer seccionid) throws SQLException {
		String sql = getQueryItemsParaObservacionEntrevistas(seccionid);
		Query query = new Query(sql);
		return getBeans(query,DiccionarioItem.class,getCamposDiccionarioItem());
	}
	public List<DiccionarioItem> findDiccionarioItemsByIdItemPadre(Integer idItemPadre) {
		String sql = "select * from Diccionario_Item\r\n" + 
				"where PADRE="+idItemPadre;	
		Query query = new Query(sql);
		return getBeans(query,DiccionarioItem.class,getCamposDiccionarioItem());
	}
	
	private String[] getCamposDiccionarioItem() {
		return new String[] {"ID","SECCION","PADRE","ORDEN","NOMBRE","ETIQUETA","REGLAS","REGLAS_SECCION"};
	}
	
	public DiccionarioItem findDiccionarioItemById(String id) {
		String sql = "select I.*,S.reglas REGLAS_SECCION from Diccionario_Item I\r\n" + 
				"left join Diccionario_Seccion S\r\n" + 
				"on I.seccion=S.ID\r\n" + 
				"where I.ID="+id;	
		Query query = new Query(sql);
		return (DiccionarioItem)getBean(query,DiccionarioItem.class,getCamposDiccionarioItem());
	}

	public String getNombreNoNullEnPadreBySeccionId(Integer idSeccion) throws SQLException {
		String sql = "select P1.nombre nombre1,P2.nombre nombre2,P3.nombre nombre3,P4.nombre nombre4"
				+ " from Diccionario_Seccion H"
				+ " left join Diccionario_Seccion P1 on H.seccion_padre=P1.ID"
				+ " left join Diccionario_Seccion P2 on P1.seccion_padre=P2.ID"
				+ " left join Diccionario_Seccion P3 on P2.seccion_padre=P3.ID"
				+ " left join Diccionario_Seccion P4 on P3.seccion_padre=P4.ID"
				+ " where H.id="+idSeccion;
		return (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				String s = SQLiteUtil.getString(cr, "nombre1");
				if(StringUtil.esVacioONulo(s))
					s = SQLiteUtil.getString(cr, "nombre2");
				if(StringUtil.esVacioONulo(s))
					s = SQLiteUtil.getString(cr, "nombre3");
				if(StringUtil.esVacioONulo(s))
					s = SQLiteUtil.getString(cr, "nombre4");
				return s;
			}
		});
	}
	
	//SUPERVISION
	
	private String getQueryItemParaObservacionEntrevistas(Integer item) {
		return "select * from (\r\n" + 
				"select I.ID\r\n" + 
				",I.SECCION\r\n"+
				",case when IA.ID is not null then IA.SECCION\r\n" + 
				"when IP.ID is not null then IP.SECCION\r\n" + 
				"else I.SECCION end SECCION_calculada\r\n" + 
				",case when IA.ID is not null then IA.ORDEN \r\n" + 
				"when IP.ID is not null then IP.ORDEN \r\n" + 
				"else I.ORDEN end ORDEN1\r\n" + 
				",case when IA.ID is not null then I.ORDEN\r\n" + 
				"when IP.ID is not null then I.ORDEN\r\n" + 
				"else 0 end ORDEN2\r\n" + 
				",I.ORDEN\r\n" + 
				",case when I.nombre is null then V.nombre else I.nombre end NOMBRE\r\n" + 
				",case when I.etiqueta is null then V.etiqueta else I.etiqueta end ETIQUETA\r\n" + 
				",I.REGLAS\r\n" + 
				",S.REGLAS REGLAS_SECCION\r\n" + 
				",I.PADRE\r\n"+
				"from Diccionario_Item I\r\n" + 
				"left join Diccionario_Seccion S on I.seccion=S.ID\r\n" + 
				"left join Diccionario_Item IA on IA.ID=S.item_anterior\r\n" + 
				"left join Diccionario_Datos_Variables_SPSS V on I.etiqueta is null and I.ID=V.item\r\n" + 
				"left join Diccionario_Item IP on I.padre=IP.ID\r\n" +
				"where I.activo=1\r\n"+
				") T\r\n" + 
				"where ID="+item+"\r\n"+ 
				"order by SECCION_calculada,orden1,orden2";		

	}
	

	
	public DiccionarioItem findItemParaObservacionEntrevistas(Integer item) throws SQLException {
		String sql = getQueryItemParaObservacionEntrevistas(item);
		Query query = new Query(sql);
		return (DiccionarioItem)getBean(query,DiccionarioItem.class,getCamposDiccionarioItem());
	}
	

	//ITEM
	public DiccionarioItem findDiccionarioItem(Integer item) {
		String sql = "select * from "+T_ITEM+" where ID="+item;	
		Query query = new Query(sql);
		return (DiccionarioItem)getBean(query,DiccionarioItem.class,getCamposDiccionarioItem());
	}
	
	//PRODUCTO
	private String[] getCamposProducto() {
		return new String[] {"CATEGORIA","CODIGO","PRODUC61","DESCRIPCION"};
	}
	
	public ProductoEntity findProduct(String categoria,String codigo) {
		String sql = "select * from "+T_PRODUCTO+" where CATEGORIA='"+categoria+"' AND CODIGO='"+codigo+"'";	
		Query query = new Query(sql);
		return (ProductoEntity)getBean(query,ProductoEntity.class,getCamposProducto());
	}
	
//	public ProductoEntity findProductoByCategoriaCodigo(String categoria_codigo) {
//		String categoria = categoria_codigo.substring(0, 2);
//		String codigo = categoria_codigo.substring(2, 4);
//		
//		return (ProductoEntity) getBean(T_PRODUCTO, 
//			     "CATEGORIA=? AND CODIGO=?",
//			ProductoEntity.class,
//			categoria,codigo);
//	}


}
