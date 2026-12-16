package gob.inei.enaho.dao;

import java.sql.SQLException;
import java.util.List;

import gob.inei.enaho.dao.composicion.EnahoDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.SupervisionParametrosEvaluacionEntity;
import gob.inei.enaho.model.entity.SupervisionRevisionItemHogar;
import util.NumberUtil;
import util.StringUtil;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;

public class SupervisionDao 
extends SQLiteWithoutIdDao {
		 
	public static final String T_ITEM_HOGAR = "SUPERVISION_ITEM_HOGAR";
	public static final String T_PERSONA = "SUPERVISION_CAP_200";
	public static final String T_ITEM_PERSONA = "SUPERVISION_ITEM_CAP200";
	public static final String T_HOGAR_PRODUCTO = "SUPERVISION_HOGAR_PRODUCTO";
	public static final String T_HOGAR_ANEXO601 = "SUPERVISION_HOGAR_ANEXO601";
	public static final String T_PARAMETROS_EVALUACION = "SUPERVISION_PARAMETROS_EVALUACION";
	
	public static final String T_REVISION_ITEM_HOGAR = "SUPERVISION_REVISION_ITEM_HOGAR";
	
	private final EnahoDao enahoDao;

	public SupervisionDao(MyDatabaseHelper dbh, HogarDao hogarDao) {
		super(dbh);
		enahoDao = new EnahoDao(this,hogarDao);
	}
	

	public void guardarHogarProducto(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_HOGAR_PRODUCTO, reg, true);
		/*
		saveOrUpdate(T_HOGAR_PRODUCTO, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
		});
		*/
	}
	
	public void guardarHogarAnexo601(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_HOGAR_ANEXO601, reg, true);
	}

	public void guardarItemHogar(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_ITEM_HOGAR, reg, true);
		/*
		saveOrUpdate(T_ITEM_HOGAR, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
		});
		*/
	}
	
	public void guardarRevisionItemHogar(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_REVISION_ITEM_HOGAR, reg, true);
		/*
		saveOrUpdate(T_REVISION_ITEM_HOGAR, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
		});
		*/
	}
	

	public void guardarItemPersona(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_ITEM_PERSONA, reg, true);
		/*
		saveOrUpdate(T_ITEM_PERSONA, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
		});
		*/
	}
	
	public SupervisionItemHogar findItemHogarByID(String conglomerado, 
			String vivienda, String hogar, String item) {		
		return (SupervisionItemHogar) getBean(T_ITEM_HOGAR, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ITEM=?",
				SupervisionItemHogar.class, conglomerado,vivienda,hogar,item);
	}
	
	public SupervisionRevisionItemHogar findRevisionItemHogarByID(String conglomerado, 
			String vivienda, String hogar, String item) {		
		return (SupervisionRevisionItemHogar) getBean(T_REVISION_ITEM_HOGAR, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ITEM=?",
				SupervisionRevisionItemHogar.class, conglomerado,vivienda,hogar,item);
	}
	
	public List<SupervisionCap200> findItemPersonasByHogar(String conglomerado, 
			String vivienda, String hogar) {		
		return getBeans(T_PERSONA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"P201_ORDEN",
				SupervisionCap200.class, conglomerado,vivienda,hogar);
	}
	
	public List<SupervisionHogarAnexo601> findSupervisionHogarAnexo601ByHogarCategoriaProducto(
			String conglomerado, 
			String vivienda, String hogar,String categoria) {		
		return getBeans(T_HOGAR_ANEXO601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?",
				"CODIGO",
				SupervisionHogarAnexo601.class, conglomerado,vivienda,hogar,categoria);
	}	
	
	public boolean tienenItemsConErrorByHogarYSeccionSuperior(String conglomerado, String vivienda, String hogar,
			List<DiccionarioItem> lista) throws SQLException {
		StringBuilder sb = new StringBuilder();
		for(DiccionarioItem d : lista) {
			sb.append(d.id).append(",");
		}
		if(sb.length()>0) {
			sb.deleteCharAt(sb.length()-1);
		}		
		String sql = "select * from "+T_ITEM_HOGAR
				+" where TIENE_ERROR=1 AND CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ITEM in ("+sb.toString()+")";
		boolean b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,hogar);
		if(!b) {
			sql = "select * from "+T_ITEM_PERSONA
					+" where TIENE_ERROR=1 AND CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ITEM in ("+sb.toString()+")";
			b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,hogar);
		}
		return b;
	}

	public boolean tienenItemsByHogarYSeccionSuperior(String conglomerado, String vivienda, String hogar,
			List<DiccionarioItem> lista) throws SQLException {
		StringBuilder sb = new StringBuilder();
		for(DiccionarioItem d : lista) {
			sb.append(d.id).append(",");
		}
		if(sb.length()>0) {
			sb.deleteCharAt(sb.length()-1);
		}
		String sql = "select * from "+T_ITEM_HOGAR
				+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ITEM in ("+sb.toString()+")";
		boolean b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,hogar);
		if(!b) {
			sql = "select * from "+T_ITEM_PERSONA
					+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ITEM in ("+sb.toString()+")";
			b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,hogar);
		}
		return b;
	}
	
	public boolean tienenItemsByPersonaYSeccionSuperior(String conglomerado, String vivienda, String hogar, String p201,
			List<DiccionarioItem> lista) throws SQLException {		
		StringBuilder sb = new StringBuilder();
		for(DiccionarioItem d : lista) {
			sb.append(d.id).append(",");
		}
		if(sb.length()>0) {
			sb.deleteCharAt(sb.length()-1);
		}

		String sql = "select * from "+T_ITEM_PERSONA
				+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=? AND ITEM in ("+sb.toString()+")";
		boolean b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,hogar,p201);		
		return b;
	}

	public void guardarCap200(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_PERSONA, reg, true);
		/*
		saveOrUpdate(T_PERSONA, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
		});
		*/
	}

	public SupervisionCap200 findCap200ByID(Hogar hogar, String p201) {
		if(!StringUtil.esVacioONulo(p201))
			p201 = NumberUtil.intStringToString(p201, 2);
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (SupervisionCap200) getBean(T_PERSONA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?",
				SupervisionCap200.class, conglomerado,vivienda,h,p201);
	}

	public SupervisionItemPersona findItemPersonaByID(Hogar hogar, String p201, String item) {
		if(!StringUtil.esVacioONulo(p201))
			p201 = NumberUtil.intStringToString(p201, 2);
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (SupervisionItemPersona) getBean(T_ITEM_PERSONA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=? AND ITEM=?",
				SupervisionItemPersona.class, conglomerado,vivienda,h,p201,item);
	}


	public SupervisionHogarProducto findItemHogarProductoByID(Hogar hogar, String categoria, String codigo) {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (SupervisionHogarProducto) getBean(T_HOGAR_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=? AND CODIGO=?",
				SupervisionHogarProducto.class, conglomerado,vivienda,h,categoria,codigo);
	}
	
	public SupervisionHogarAnexo601 findItemHogarAnexo601ByID(Hogar hogar, String categoria, String codigo) {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (SupervisionHogarAnexo601) getBean(T_HOGAR_ANEXO601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=? AND CODIGO=?",
				SupervisionHogarAnexo601.class, conglomerado,vivienda,h,categoria,codigo);
	}
	
	public boolean tienenItemsHogarProductoByHogar(Hogar hogar) throws SQLException {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String sql = "select * from "+T_HOGAR_PRODUCTO
				+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		boolean b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h);
		return b;
	}

	public Integer tienenItemsConErrorByProductoOAnexo601HogarCategoria(Hogar hogar, String categoria) throws SQLException {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "select * from "+T_HOGAR_PRODUCTO
				+" where TIENE_ERROR=1 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?";
		boolean b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h,categoria);		
		if(b)
			return 1;	
		sql = "select * from "+T_HOGAR_PRODUCTO
				+" where TIENE_ERROR=2 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?";
		b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h,categoria);		
		if(b)
			return 2;		
		sql = "select * from "+T_HOGAR_PRODUCTO
				+" where TIENE_ERROR=3 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?";
		b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h,categoria);		
		if(b)
			return 3;
		
		
		sql = "select * from "+T_HOGAR_ANEXO601
				+" where TIENE_ERROR=1 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?";
		b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h,categoria);		
		if(b)
			return 1;	
		sql = "select * from "+T_HOGAR_ANEXO601
				+" where TIENE_ERROR=2 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?";
		b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h,categoria);		
		if(b)
			return 2;		
		sql = "select * from "+T_HOGAR_ANEXO601
				+" where TIENE_ERROR=3 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CATEGORIA=?";
		b = SQLiteUtil.queryTieneResultados(dbh, sql, conglomerado,vivienda,h,categoria);		
		if(b)
			return 3;
		return null;		
	}


	public List<SupervisionParametrosEvaluacionEntity> findSupervisionParametrosEvaluacionByItem_Opcion(
			String codigo,
			String opcion) {
		return getBeans(T_PARAMETROS_EVALUACION, 
				"ITEM_ID=? AND OPCION=?",
				"CODIGO",
				SupervisionParametrosEvaluacionEntity.class, codigo, opcion);
	}
	
	public List<SupervisionParametrosEvaluacionEntity> findSupervisionParametrosEvaluacionBySeccion_Opcion(
			String codigo,
			String opcion) {
		return getBeans(T_PARAMETROS_EVALUACION, 
				"SECCION_ID=? AND OPCION=?",
				"CODIGO",
				SupervisionParametrosEvaluacionEntity.class, codigo, opcion);
	}
	
	public List<SupervisionItemHogar> getDataObservaciones(String conglomerado,String vivienda, String hogar) {		
		return getBeans(T_ITEM_HOGAR, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"ITEM",
				SupervisionItemHogar.class, conglomerado,vivienda,hogar);
	}
	
	public List<SupervisionHogarProducto> getDataObservacionesProducto(String conglomerado,String vivienda, String hogar) {		
		return getBeans(T_HOGAR_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"VISITA",
				SupervisionHogarProducto.class, conglomerado,vivienda,hogar);
	}
	
	public List<SupervisionHogarAnexo601> getDataObservacionesProducto601(String conglomerado,String vivienda, String hogar) {		
		return getBeans(T_HOGAR_ANEXO601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"VISITA",
				SupervisionHogarAnexo601.class, conglomerado,vivienda,hogar);
	}
	
	public List<SupervisionItemPersona> getDataObservacionesPersona(String conglomerado,String vivienda, String hogar) {		
		return getBeans(T_ITEM_PERSONA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"VISITA",
				SupervisionItemPersona.class, conglomerado,vivienda,hogar);
	}
	

}
