package gob.inei.enaho.dao;


import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.model.domain.tiempo.Mes;
import gob.inei.enaho.model.domain.tiempo.Periodo;
import gob.inei.enaho.model.domain.ubicacion.AreaGeografica;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Odei;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.www.sql.WhereSql;
import util.www.sql.WhereSqlDinamico;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class SegmentacionDAO extends SQLiteDAO {
	
	//public static final String TABLA = "T_SEGMENTACION"; 
	//public static final String VISTA = "V_SEGMENTACION";
	
	public static final String T_ODEI = "ODEI";
	public static final String T_CONGLOMERADO = "CAMPO_CONGLOMERADO";
	public static final String T_VIVIENDA = "CAMPO_VIVIENDA";
	public static final String T_HOGAR = "CAMPO_HOGAR";
	//public static final String col_ANHO = "AÑO";
	
	
	public SegmentacionDAO(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public List<ConglomeradoEntity> getConglomerados(String odei, String mes, String periodo) throws java.sql.SQLException {
		WhereSql w = new WhereSqlDinamico();		
		w.and("ODEI=",odei)
		.and("MES=",mes)
		.and("PERIODO=",periodo)
		.or("0");
		String sql = w.getSql(true); 
		return getBeans(T_CONGLOMERADO, sql, "CONGLOME", ConglomeradoEntity.class);
		//return getBeans(T_CONGLOMERADO, "ODEI=? AND MES=? AND PERIODO=?", Conglomerado.class,odei,mes,periodo);
	}
	
	public List<ViviendaEntity> getViviendas(String conglomerado) throws java.sql.SQLException {
		WhereSql w = new WhereSqlDinamico();		
		w.and("CONGLOME=",conglomerado);
		String sql = w.getSql(true); 
		return getBeans(T_VIVIENDA, sql, ViviendaEntity.class);
	}
	
	public List<HogarEntity> getHogares(String conglomerado, String vivienda) throws java.sql.SQLException {
		WhereSql w = new WhereSqlDinamico();		
		w.and("CONGLOME=",conglomerado)
		.and("VIVIENDA=",vivienda);
		String sql = w.getSql(true); 
		return getBeans(T_HOGAR, sql, HogarEntity.class);
	}
	
	public boolean saveOrUpdate(SQLiteDatabase dbtx, final ConglomeradoEntity bean) throws java.sql.SQLException {
//		return getBeans(T_CONGLOMERADO, "ODEI=?", Conglomerado.class,odei);
		boolean esTX = true;
		if (dbtx == null) {
			esTX = false;
			dbtx = this.dbh.getWritableDatabase();
		}
		String[] campos = bean.getFieldsNames();
				
		EnahoUtil.setearCamposGenerados(dbtx, bean, T_CONGLOMERADO, "CONGLOME=?", bean.conglome);
		
		boolean flag = super.saveOrUpdate(dbtx, T_CONGLOMERADO, "CONGLOME=?", bean, new String[]{"conglome"}, -1, -1, campos);
		if (!esTX) {
			dbtx = null;
			SQLiteDatabase.releaseMemory();
		}
		return flag;
	}
		
	/*
	public List<CentroPobladoEntity> getCentrosPoblados(Integer periodo, String ccdd, String ccpp, String ccdi) {
		String id = App.getInstance().getUsuario().id.toString();
		StringBuilder query = new StringBuilder();
		query.append("SELECT DISTINCT m.UBIGEO, s.CCCP, m.NOMCCPP AS CENTRO_POBLADO").append(" ")
			.append("FROM ").append(VISTA).append(" s").append(" ")
			.append("JOIN ").append(MarcoDAO.TABLA).append(" m ON m.ubigeo = s.ubigeo").append(" ")
			.append("WHERE ENC_ID=0 OR (ENC_ID=").append(id).append(" OR JEFSUP_ID=").append(id).append(" OR SUP_ID=").append(id)
			.append(" OR COOR_ID=").append(id).append(" OR SUPNAC_ID=").append(id).append(") ")
			.append("AND (PERIODO=0 OR PERIODO=?)").append(" ")
			.append("AND (s.CCDD='00' OR s.CCDD=?)").append(" ")
			.append("AND (s.CCPP='00' OR s.CCPP=?)").append(" ")
			.append("AND (s.CCDI='00' OR s.CCDI=?)").append(" ");		
		return getBeans(new Query(query.toString(), periodo.toString(), ccdd, ccpp, ccdi), CentroPobladoEntity.class, "UBIGEO", "CCCP", "CENTRO_POBLADO");
	}*/
	
	public List<PeriodoEntity> getPeriodos() {
		List<PeriodoEntity> periodos = new ArrayList<PeriodoEntity>();
		PeriodoEntity p = new PeriodoEntity();
		p.periodo = null;
		p.periodo_desc = "--Periodo--";
		periodos.add(p);
		for (int i = 0; i < 5; i++) {
			p = new PeriodoEntity();
			p.periodo = (i+1)+"";
			p.periodo_desc = "Periodo "+Util.getText(i+1);
			periodos.add(p);
		}
		return periodos;
	}
	
/*
	public boolean saveOrUpdate(SegmentacionEntity bean, SQLiteDatabase dbTX) throws SQLException {
		String oper = existeRegistro(dbTX, "ID", TABLA, "ID = ?", bean.id.toString()) ? "edit":"add";
		ContentValues content = new ContentValues();
		String[] campos = bean.getFieldsSaveNames();	
		content = bean.getContentValues(content, -1, -1, campos);		
		boolean result;
		if (oper.equals("add")) {
			result = dbTX.insertOrThrow(TABLA, null, content)!=-1;
		} else {
			result = dbTX.update(TABLA, content, "ID=?", new String[]{bean.id.toString()})>0;
		}		
		SQLiteDatabase.releaseMemory();		
		return result;
	}	
*/
	
	public List<OdeiEntity> getOdeis() {
		return getBeans("ODEI", "1", OdeiEntity.class);
	}
	
	public OdeiEntity getOdei(String codigo) {
		return (OdeiEntity)getBean(T_ODEI, "CODODEI=?", OdeiEntity.class, codigo);
	}

	public ConglomeradoEntity getConglomerado(String conglomerado) {
		return (ConglomeradoEntity) getBean(T_CONGLOMERADO, "CONGLOME=?", ConglomeradoEntity.class, conglomerado);
	}

	public Conglomerado findConglomeradoById(String conglomerado) throws SQLException {
		final Conglomerado c = new Conglomerado();
		c.setCodigo(conglomerado);
		String sql = "select * from "+T_CONGLOMERADO+" where CONGLOME='" + conglomerado + "'";
		SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				c.setAnho( SQLiteUtil.getString(cr, "ANHO") );
				c.setEstrato( SQLiteUtil.getString(cr, "ESTRATO") );
				c.setTipoSeleccion(SQLiteUtil.getString(cr, "TIPOSELECCION"));	
				Odei odei = new Odei();
				odei.setCodigo(SQLiteUtil.getString(cr, "ODEI"));
				c.setOdei(odei);
				
				Mes mes = new Mes();
				mes.setCodigo(SQLiteUtil.getString(cr, "MES"));
				c.setMes(mes);
				
				Periodo periodo = new Periodo();
				periodo.setCodigo(SQLiteUtil.getString(cr, "PERIODO"));
				c.setPeriodo(periodo);
				
				c.setAreaGeografica(AreaGeografica.findByCodigo(SQLiteUtil.getString(cr, "SEDE")));				
				//c.setUb(SQLiteUtil.getString(cr, "TIPOSELECCION"));
				return null;
			}
		});
		return c;
	}
	


}

