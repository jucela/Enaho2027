package gob.inei.enaho.dao;

import gob.inei.enaho.common.Contenedor;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dao.mapping.EnahoHogar01;
import gob.inei.enaho.dao.mapping.EnahoHogar01A;
import gob.inei.enaho.dao.mapping.EnahoHogar01B;
import gob.inei.enaho.dao.mapping.EnahoHogar02;
import gob.inei.enaho.dao.mapping.EnahoHogar04;
import gob.inei.enaho.dao.mapping.EnahoHogar;
import gob.inei.enaho.dao.mapping.EnahoVivienda;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.IncentivoEntity;
import gob.inei.enaho.model.entity.IntercambioViviendasEntity;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import util.StringUtil;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.OnSaveOrUpdateListener;
import util.android.sqlite.SQLiteUtil;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import util.www.sql.DeleteSql;
import util.www.sql.WhereSql;
import util.www.sql.WhereSqlDinamico;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class ViviendaDao extends SQLiteWithoutIdDao {
	
	public static final String T_VIVIENDA = "CAMPO_VIVIENDA"; 
	public static final String T_VIVIENDA_MARCO = "CAMPO_VIVIENDA_MARCO";
	public static final String T_LOG_INTERCAMBIO_VIVIENDAS = "CAMPO_LOG_INTERCAMBIO_VIVIENDAS";
	public static final String T_INCENTIVO = "INCENTIVO";
	
	private HogarDao hogarDao;
	
	public ViviendaDao(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public void cerrarVisitasNoCerradas() throws SQLException, ParseException {	
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				cerrarVisitasNoCerradas(db);
			}
		});	
	}
	
	public void cerrarVisitasNoCerradas(SQLiteDatabase db) throws SQLException, ParseException {
		List<VisitaEncuestadorEntity> lista = hogarDao.findVisitasEncuestadorsinDatosObligatorios(db,null,null);
		for(VisitaEncuestadorEntity ve : lista) {
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", ve.conglome);
			r.agregar("VIVIENDA", ve.vivienda);
			r.agregar("HOGAR", ve.hogar);
			r.agregar("VISITA", ve.visita.toString());
			if(StringUtil.esVacioONulo(ve.horafin_entre)) {					
				Date fechaCierre = hogarDao.getFechaCierreAutomatico(db,ve.conglome,ve.vivienda,ve.hogar,ve.visita.toString());					
				String horafin = DateUtil.dateFormatHora.format(fechaCierre);
				r.agregar("HORAFIN_ENTRE", horafin);
				r.agregar("DIAFIN_ENTRE", VisitaEncuestadorEntity.calcularDiaFinEntre(ve.horaini_entre,horafin)+"");
				r.agregar("CIERRE_AUTOMATICO", "1");
			}
			if(ve.lugar==null) {	
				r.agregar("LUGAR", "98");
				r.agregar("LUGAR_OTRO", "AUTOMATICO");
			}
			
			if(StringUtil.esVacioONulo(ve.resultado))
				r.agregar("RESULTADO", "2");
			
			if(StringUtil.esVacioONulo(ve.dni_enc)) {
				String codenc = hogarDao.findCodEncDeEntityHogar(db,ve.conglome,ve.vivienda,ve.hogar);
				//no debe ser con dni de usuario logueado porque el cierre automático, cierra viviendas que incluso el usuario logueado podría no haber trabajado
				r.agregar("DNI_ENC", codenc);
			}
			SQLiteUtil.saveOrUpdate(db, HogarDao.T_VISITA_ENC, r, null);
		}
	}

	public void guardarViviendaSiNoExiste(ViviendaEntity v) throws SQLException {
		this.save(T_VIVIENDA, v);
	}
	
	public ViviendaEntity findVivienda(String conglomerado, String vivienda) {
		ViviendaEntity v = (ViviendaEntity) getBean(T_VIVIENDA,
				"CONGLOME=? AND VIVIENDA=?",ViviendaEntity.class,conglomerado,vivienda);
		if(v!=null) {
		v.nroblock = StringUtil.trim(v.nroblock);
		v.interior = StringUtil.trim(v.interior);
		v.piso = StringUtil.trim(v.piso);
		v.mz = StringUtil.trim(v.mz);
		v.lote = StringUtil.trim(v.lote);
		v.km = StringUtil.trim(v.km);
		v.telefono = StringUtil.trim(v.telefono);
		}
		return v;
	}
	
	public List<IntercambioViviendasEntity> findIntercambioViviendas(String conglome, String vivienda) {
		return this.getBeans(T_LOG_INTERCAMBIO_VIVIENDAS,
			     "CONGLOME=? AND VIVIENDA=?",
			     IntercambioViviendasEntity.class, conglome, vivienda);
	}
	
	public List<IncentivoEntity> findIncentivos(String conglome, String vivienda) {
		return this.getBeans(T_INCENTIVO,
			     "CONGLOME=? AND VIVIENDA=?",
			     IncentivoEntity.class, conglome, vivienda);
	}
	
	public List<IncentivoEntity> findIncentivos() {
		return this.getBeans(T_INCENTIVO,
			     "conglome is not null",
			     IncentivoEntity.class);
	}
	
	public ViviendaEntity findViviendaByNroVivienda(String conglomerado, String vivienda) {
		ViviendaEntity v = (ViviendaEntity) getBean(T_VIVIENDA,
				"CONGLOME=? AND NROVIVIENDA=?",ViviendaEntity.class,conglomerado,vivienda);		
		return v;
	}
	
	public List<ViviendaMarcoEntity> findViviendasSinReemplazo(String c) throws SQLException {
		
		String sql = "select * from "+T_VIVIENDA_MARCO+" where activo=1 and conglome = '"+c+"' and tipovivienda = '2'"+ 
					" and vivienda not in  (select vivienda from campo_vivienda where conglome = '"+c+"') ";
		
		
		final List<ViviendaMarcoEntity> lista = new ArrayList<ViviendaMarcoEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {
												
				ViviendaMarcoEntity v = new ViviendaMarcoEntity();
				
				v.conglome = SQLiteUtil.getString(cursor,"CONGLOME");
				v.vivienda = SQLiteUtil.getString(cursor,"VIVIENDA");
				v.manzana = SQLiteUtil.getString(cursor,"MANZANA");
				v.nrovivienda = SQLiteUtil.getString(cursor,"NROVIVIENDA");
				v.tipovivienda = SQLiteUtil.getString(cursor,"TIPOVIVIENDA");
				v.vivienda = SQLiteUtil.getString(cursor,"VIVIENDA");
					
				lista.add(v);
			}
		});
		
		
		return lista; 
	}


	public ViviendaEntity findViviendaConDireccion(String conglomerado, String vivienda) {
		ViviendaEntity ve = findVivienda(conglomerado,vivienda);		
		Vivienda v = new Vivienda();
		ViviendaEntity.setearDireccion(ve, v);
		ve.setViviendaBean(v);		
		return ve;
	}
	
	public void saveOrUpdate(RegistroImpl reg) throws SQLException {
		//SQLiteUtil.saveOrUpdate(dbh, T_VIVIENDA, reg, null);
		saveOrUpdate(T_VIVIENDA,reg,null);
	}

	public void saveOrUpdate(RegistroImpl reg, OnSaveOrUpdateListener onSaveOrUpdateListener) throws SQLException {
		saveOrUpdate(T_VIVIENDA,reg,onSaveOrUpdateListener);
	}
	
	public void saveOrUpdateIncentivo(RegistroImpl reg) throws SQLException {
		saveOrUpdate(T_INCENTIVO,reg,null);
	}
	
	public Integer findNroHogaresFromTablaVivienda(String c, String v) throws SQLException {
		WhereSql w = new WhereSql();
		w.and("CONGLOME=",c)
		.and("VIVIENDA=",v);
		String sql = "select NROHOGARES from "+T_VIVIENDA+w.getSql();
		
		String nroHogares = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "NROHOGARES");
			}
		});			
		
		if(nroHogares==null || nroHogares.trim().isEmpty())
			return null;
		return Integer.parseInt(nroHogares); 
	}

	public boolean viviendaFueEntrevistadaAnhoPasado(Vivienda viv) throws SQLException {
		String c = viv.getConglomerado().getCodigo();
		String v = viv.getCodigo();
		String sql = "Select * from Persona_Panel where Conglome='" + c + "' And Vivienda='" + v + "'";		
		return SQLiteUtil.queryTieneResultados(dbh, sql);
	}

	public List<ViviendaEntity> findViviendas() {
		return getBeans(T_VIVIENDA,
				"1",ViviendaEntity.class);
	}
	
	public List<ViviendaEntity> findViviendas(final String odei,final String mes, final String periodo, final String conglomerado) throws SQLException {
		final Contenedor<List<ViviendaEntity>> c = new Contenedor<List<ViviendaEntity>>();
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase obj) throws Exception {
				c.objeto = findViviendas(obj,odei,mes,periodo,conglomerado);
			}
		});
		return c.objeto;
	}
			
	public List<ViviendaEntity> findViviendas(SQLiteDatabase db, String odei, String mes, String periodo, String conglomerado) throws SQLException {
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("C.ODEI=",odei);
		//w1.and("C.Anho=",filtro.getValorString("anho"));
		w1.and("C.MES=",mes);
		w1.and("C.PERIODO=",periodo);
		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("C.CONGLOME=",conglomerado);
		//w.or("0");
		
		String sql = "SELECT \n" +
					 "V.CONGLOME AS CONGLOME , V.NROHOGARES  AS NROHOGARES , \n"+				     
				     "V.VIVIENDA  AS VIVIENDA, V.NROVIVIENDA AS NROVIVIENDA, V.TIPOVIVIENDA , \n"+
				     "V.CATVIA , V.NOMBREVIA , V.PUERTA , V.NROBLOCK , V.INTERIOR ,V.PISO ,V.MZ ,V.LOTE,V.KM ,\n" +
				     "V.ESREEMPLAZO, V.LATITUD_GPS, V.LONGITUD_GPS\n"+				     
				     "FROM CAMPO_VIVIENDA V\n" +
//				     "LEFT JOIN CAMPO_VIVIENDA_MARCO VM\n"+
//				     "	ON VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA\n"+
				     "INNER JOIN CAMPO_CONGLOMERADO C\n"+
				     "	ON V.CONGLOME=C.CONGLOME\n"+
				     w.getSql()+"\n" +
				     "ORDER BY V.CONGLOME ASC,V.NROVIVIENDA ASC,V.VIVIENDA ASC "	;
		
		final List<ViviendaEntity> lista = new ArrayList<ViviendaEntity>();
		
		SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {
												
				ViviendaEntity v = new ViviendaEntity();
				
				v.conglome = SQLiteUtil.getString(cursor,"CONGLOME");
				v.nrovivienda = SQLiteUtil.getString(cursor,"NROVIVIENDA");
				v.vivienda = SQLiteUtil.getString(cursor,"VIVIENDA");
				v.nrohogares =  SQLiteUtil.getString(cursor,"NROHOGARES");
				v.longitud_gps =  SQLiteUtil.getString(cursor,"LONGITUD_GPS");
				v.latitud_gps =  SQLiteUtil.getString(cursor,"LATITUD_GPS");
				
				lista.add(v);
			}
		});		
		return lista;
	}

	public void eliminarVivienda(final ViviendaEntity vivienda) throws Exception {		
		String c = vivienda.conglome;
		String v = vivienda.vivienda;
		
		String where = "WHERE CONGLOME='"+c+"'" +
				     " AND VIVIENDA='"+v+"'";
		
		final DeleteSql delete = new DeleteSql();
		delete.setWhere(where);
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				
//				db.execSQL(delete.getSql(T_VIVIENDA));				
//				Enaho01Dao.eliminarTablas(db, delete);
//				Enaho01ADao.eliminarTablas(db, delete);
//				Enaho01BDao.eliminarTablas(db, delete);
//				Enaho02Dao.eliminarTablas(db, delete);
//				Enaho04Dao.eliminarTablas(db, delete);
				
				for(EnahoVivienda e : EnahoVivienda.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
				for(EnahoHogar e : EnahoHogar.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
				for(EnahoHogar01 e : EnahoHogar01.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
				for(EnahoHogar01A e : EnahoHogar01A.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
				for(EnahoHogar01B e : EnahoHogar01B.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
				for(EnahoHogar02 e : EnahoHogar02.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
				for(EnahoHogar04 e : EnahoHogar04.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}
				
			}
		});
		
	}
	
	
	
	////////////////////// INTERCAMBIO ////////////////////
	
	private String getNumeroVivienda(SQLiteDatabase db, String conglome, String vivienda) throws SQLException {
		String sql = "select NROVIVIENDA from Campo_Vivienda WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + vivienda + "' ; ";
		String nro = (String) SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr,"NROVIVIENDA");
			}
		});
		if(StringUtil.esVacioONulo(nro)) {
			sql = "select NROVIVIENDA from Campo_Vivienda_Marco WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + vivienda + "' ; ";
			nro = (String) SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {			
				@Override
				public Object execute(Cursor cr) throws SQLException {
					return SQLiteUtil.getString(cr,"NROVIVIENDA");
				}
			});
		}
		return nro;
	}
	
	public void intercambioViviendasCampo(Context context, final String vivDestino,final String conglome,final String vivOrigen) throws SQLException {
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				String n1 = getNumeroVivienda(db,conglome,vivOrigen);
				String n2 = getNumeroVivienda(db,conglome,vivDestino);
				
				String vivTemporal = "000";
				trasladoViviendasCampo(db,vivTemporal,conglome,vivOrigen);
				trasladoViviendasCampo(db,vivOrigen,conglome,vivDestino);
				trasladoViviendasCampo(db,vivDestino,conglome,vivTemporal);
				
				//Actualizando número de viviendas
				String sql;
				if(n1!=null) {
					sql="UPDATE CAMPO_VIVIENDA SET NroVivienda = '"+n1+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + vivOrigen + "' ; ";
					db.execSQL(sql);
				}
				
				if(n2!=null) {
					sql="UPDATE CAMPO_VIVIENDA SET NroVivienda = '"+n2+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + vivDestino + "' ; ";
					db.execSQL(sql);
				}
								
			}
		});
		
		
		//Log de intercambio
		IntercambioViviendasEntity v = new IntercambioViviendasEntity();
		v.conglome = conglome;
		v.vivienda = vivDestino;
		v.vivienda_origen = vivOrigen;
		v.dispositivo = EnahoUtil.getSerial(context);
		if(SQLiteUtil.existe(dbh,T_VIVIENDA, "WHERE CONGLOME = '"+v.conglome+"' AND VIVIENDA = '" + v.vivienda + "'"))
			save(T_LOG_INTERCAMBIO_VIVIENDAS, v);
		
		v.vivienda = vivOrigen;
		v.vivienda_origen = vivDestino;
		if(SQLiteUtil.existe(dbh,T_VIVIENDA, "WHERE CONGLOME = '"+v.conglome+"' AND VIVIENDA = '" + v.vivienda + "'"))
			save(T_LOG_INTERCAMBIO_VIVIENDAS, v);
		
	}
	
	private void trasladoViviendasCampo(final SQLiteDatabase db, final String viv,final String conglome,final String antviv) throws SQLException {
		String sql="";
		for(EnahoVivienda e: EnahoVivienda.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}
		for(EnahoHogar e: EnahoHogar.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}
		
		//ACTUALIZANDO P201P
		sql = "select * from CAMPOENA01_CAP_200 WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";		
		SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor cr) throws Exception {
				String hogar = SQLiteUtil.getString(cr, "HOGAR");
				String p201 = SQLiteUtil.getString(cr, "P201");

				String p201p_anterior = SQLiteUtil.getString(cr, "P201P");//2019005667007...
				
				String p201p_nuevo = p201p_anterior.replace(Configuracion.nANHO+conglome+antviv , Configuracion.nANHO+conglome+viv);
				if(!p201p_nuevo.equals(p201p_anterior)) {				
					String sql="UPDATE CAMPOENA01_CAP_200 SET P201P = '"+p201p_nuevo+"' " +
							" WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' AND HOGAR='"+hogar+"' AND P201='"+p201+"'; ";
					db.execSQL(sql);
				}
			}
		});
		
		
		for(EnahoHogar01 e: EnahoHogar01.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}	
		
		for(EnahoHogar01A e: EnahoHogar01A.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}
		for(EnahoHogar01B e: EnahoHogar01B.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}
		for(EnahoHogar02 e: EnahoHogar02.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}
		for(EnahoHogar04 e: EnahoHogar04.values()) {
			sql="UPDATE "+e.getTabla().getNombreTabla()+" SET VIVIENDA = '"+viv+"' WHERE CONGLOME = '"+conglome+"' AND VIVIENDA = '" + antviv + "' ; ";
			db.execSQL(sql);
		}
	}
		
	public List<ViviendaEntity> findViviendasCampoParaTraslado(String conglomerado) throws SQLException {
		String sql = "select * from (SELECT V.VIVIENDA,V.CONGLOME,V.NROVIVIENDA \n" +
				"FROM CAMPO_VIVIENDA V\n" +
				"LEFT JOIN CAMPO_VIVIENDA_MARCO VM\n" +
				"	ON VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA\n" +
				"WHERE V.CONGLOME = '" + conglomerado + "'\n"+
				"UNION ALL\n" +
				"SELECT VM.VIVIENDA,VM.CONGLOME,VM.NROVIVIENDA \n" +
				"FROM CAMPO_VIVIENDA_MARCO VM\n" +
				"LEFT JOIN CAMPO_VIVIENDA V\n" +
				"	ON VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA\n"+
				"WHERE V.CONGLOME is null and VM.CONGLOME = '" + conglomerado + "'\n"+
				") V order by NROVIVIENDA\n"
				;
	
//		String sql = "SELECT VIVIENDA,CONGLOME,NROVIVIENDA FROM CAMPO_VIVIENDA_MARCO VM\n" +				
//				 "LEFT JOIN CAMPO_VIVIENDA V\n"+
//			     "	ON VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA\n"+
//			     " WHERE VM.CONGLOME = '" + conglomerado + "'";
				
//		if(soloViviendasVacias) {
//			sql += " AND VIVIENDA NOT IN (SELECT VIVIENDA FROM CAMPO_HOGAR WHERE CONGLOME = '"+conglomerado+"')";//AND TIPOVIVIENDA <> '2' 
//		}
		
//		sql += " order by NROVIVIENDA";
		
		final List<ViviendaEntity> lista = new ArrayList<ViviendaEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {
												
				ViviendaEntity v = new ViviendaEntity();
				
				v.conglome = SQLiteUtil.getString(cursor,"CONGLOME");
				v.nrovivienda = SQLiteUtil.getString(cursor,"NROVIVIENDA");
				v.vivienda = SQLiteUtil.getString(cursor,"VIVIENDA");
								
				lista.add(v);
			}
		});		
		return lista;
	}


	
	///////////////////////////////////////////////////////
	public HogarDao getHogarDao() {
		return hogarDao;
	}

	public ViviendaDao setHogarDao(HogarDao hogarDao) {
		this.hogarDao = hogarDao;
		return this;
	}

	public IncentivoEntity findIncentivoEntity(String conglome,String vivienda) {
		return (IncentivoEntity) this.getBean(T_INCENTIVO,
			     "CONGLOME=? AND VIVIENDA=?",
			     IncentivoEntity.class, conglome, vivienda);
	}

	public void corregirIncentivos(final SQLiteDatabase db) throws SQLException {
		String sql = "select * from "+T_INCENTIVO;
		SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor cr) throws Exception {
				String conglome = SQLiteUtil.getString(cr, "CONGLOME");
				String vivienda = SQLiteUtil.getString(cr, "VIVIENDA");

				String i2 = SQLiteUtil.getString(cr, "I2");
				if(!StringUtil.esVacioONulo(i2)) {
					db.execSQL("update INCENTIVO set I2_"+i2+"='"+i2+"' where CONGLOME=? and VIVIENDA=?",new Object[]{conglome,vivienda});
				}
				String i3 = SQLiteUtil.getString(cr, "I3");
				if(!StringUtil.esVacioONulo(i3)) {
					db.execSQL("update INCENTIVO set I3_"+i3+"='"+i3+"' where CONGLOME=? and VIVIENDA=?",new Object[]{conglome,vivienda});
				}
			}
		});
	}
}
