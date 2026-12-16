package gob.inei.enaho.dao;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.dao.composicion.EnahoDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.ActividadEconomica;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300_A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500C;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500D;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500E;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.CarreraMedioBasico;
import gob.inei.enaho.model.entity.CarreraSuperior;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.DiccionarioActividad;
import gob.inei.enaho.model.entity.NivelMedioBasico;
import gob.inei.enaho.model.entity.NivelSuperior;
import gob.inei.enaho.model.entity.Otros311;
import gob.inei.enaho.model.entity.Otros414;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import util.NumberUtil;
import util.StringUtil;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import util.www.sql.WhereSql;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Enaho01ADao 
extends SQLiteWithoutIdDao {
		 
	public static final String T_OBSERVACIONES = "CAMPOENA01A_OBSERVACIONES_PERSONA";
	public static final String T_OTROS_PERSONA = "CAMPOENA01A_OTROS_PERSONA";
//	public static final String T_OTROS_HOGAR = "CAMPOENA01_OTROS_HOGAR";
	public static final String T_CARRERA_SUPERIOR = "CARRERASUPERIOR";
	public static final String T_ACTIVIDAD_ECONOMICA = "ACTIVIDAD_ECONOMICA";
	public static final String T_DICCIONARIO_ACTIVIDAD = "DICCIONARIO_ACTIVIDAD";
	public static final String T_NIVEL_SUPERIOR = "NIVELSUPERIOR";
	public static final String T_CARRERA_MEDIO_BASICO  = "CARRERAMEDIOBASICO";
	public static final String T_NIVEL_MEDIO_BASICO = "NIVELMEDIOBASICO";
	public static final String T_CAP300 = "CAMPOENA01A_CAP_300";
	public static final String T_CAP311 = "CAMPOENA01A_CAP_300A";
	public static final String T_CAP300A = "CAMPOENA01A_CAP_300_A";
	public static final String T_CAP400 = "CAMPOENA01A_CAP_400";
	public static final String T_CAP414 = "CAMPOENA01A_CAP_400A";
	public static final String T_CAP500 = "CAMPOENA01A_CAP_500";
	public static final String T_CAP500A = "CAMPOENA01A_CAP_500A";
	public static final String T_CAP500B = "CAMPOENA01A_CAP_500B";
//	public static final String T_CAP556 = "CAMPOENA01A_CAP_556";
//	public static final String T_CAP557 = "CAMPOENA01A_CAP_557";
//	public static final String T_CAP558 = "CAMPOENA01A_CAP_558";
	public static final String T_CAP500C = "CAMPOENA01A_CAP_500C";
	public static final String T_CAP500D = "CAMPOENA01A_CAP_500D";
	public static final String T_CAP500E = "CAMPOENA01A_CAP_500E";

	public String[] campos;
	
	private final EnahoDao enahoDao;
	
	public Enaho01ADao(MyDatabaseHelper dbh, HogarDao hogarDao) {
		super(dbh);
		enahoDao = new EnahoDao(this, hogarDao);
	}
	
	public List<CAMPOENA01A_CAP_300> findCap300(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return this.getBeans(T_CAP300,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				CAMPOENA01A_CAP_300.class,
				c,
				v,
				h);
	}
	
	public List<CAMPOENA01A_CAP_400> findCap400(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return this.getBeans(T_CAP400,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				CAMPOENA01A_CAP_400.class,
				c,
				v,
				h);
	}

	public CAMPOENA01A_CAP_300 findCap300(Hogar hogar, String p201) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA01A_CAP_300) getBean(T_CAP300, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_300.class, c,v,h,p201);
	}
	
	public CAMPOENA01A_CAP_300 findCap300Entity(Cap200Entity miembro) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		
		CAMPOENA01A_CAP_300 cap = (CAMPOENA01A_CAP_300) getBean(T_CAP300, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO asc",
				CAMPOENA01A_CAP_300.class, c,v,h,n);
		
		/*
		//Arreglando p314c de char(2) c char(1)
		if(cap!=null) {
			if(!StringUtil.esVacioONulo(cap.p314c))
				cap.p314c = NumberUtil.intStringToString(v, 1);
			return cap;
		}	
		return null;
		*/		
		return cap;
	}
	
	public String findNivelCap300Entity(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		
		String sql = "SELECT P301A AS N \n"+
				" FROM "+T_CAP300+ "\n"+
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		String num = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},c,v,h,p);
		
		if(num==null)
			return "01";
		return num;
	}
	
	public String findAnoCap300Entity(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		
		String sql = "SELECT P301B AS N \n"+
				" FROM "+T_CAP300+ "\n"+
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		String num = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},c,v,h,p);
		
		if(num==null)
			return "0";
		return num;
	}
	
	public String findGradoCap300Entity(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		
		String sql = "SELECT P301C AS N \n"+
				" FROM "+T_CAP300+ "\n"+
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		String num = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},c,v,h,p);
		
		if(num==null)
			return "0";
		return num;
	}
	
	public CAMPOENA01A_CAP_500 findCap500(String cong, String viv, String hog, String p201) {		
		return (CAMPOENA01A_CAP_500) getBean(T_CAP500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_500.class, cong,viv,hog,p201);
	}
	
	public CAMPOENA01A_OBSERVACIONES_PERSONA findObservacionesEntityById(CAMPOENA01A_OBSERVACIONES_PERSONA e) {
		return (CAMPOENA01A_OBSERVACIONES_PERSONA) getBean(T_OBSERVACIONES, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?  AND PERSONA=? AND MODULO=? AND OCURRENCIA=?", 
				CAMPOENA01A_OBSERVACIONES_PERSONA.class, 
				e.conglome, e.vivienda, e.hogar, e.persona, e.modulo, e.ocurrencia);
	}

	public void guardarObservaciones(CAMPOENA01A_OBSERVACIONES_PERSONA e) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_OBSERVACIONES, e, new String[]{"descripcion"},true);
	}

	public void guardarCap300(RegistroImpl reg, boolean validarVisita) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP300, reg,validarVisita);
	}

	public void guardarCap311(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP311, reg,true);
	}
	
	public String findInformanteCap300(Cap200Entity miembro)  throws SQLException{
		// TODO Auto-generated method stub
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "CODINFOR", T_CAP300, r);
	}
	
	public String findInformanteCap400(Cap200Entity miembro)  throws SQLException{
		// TODO Auto-generated method stub
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "CODINFOR", T_CAP400, r);
	}
	
	public String findInformanteCap500(Cap200Entity miembro)  throws SQLException{
		// TODO Auto-generated method stub
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "CODINFOR", T_CAP500, r);
	}
	
	public void EliminarCap300(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP300+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap300A(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP311+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap300_A(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP300A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap400(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP400+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap400A(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP414+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminarOtrosPersonaOcurrenciaMayorIgual(Cap200Entity miembro,String pregunta, int ocurrencia) throws SQLException {
		WhereSql w = new WhereSql();
		w.and("CONGLOME=", miembro.conglome);
		w.and("VIVIENDA=", miembro.vivienda);
		w.and("HOGAR=", miembro.hogar);
		w.and("CODPERSO=", miembro.p201);
		w.and("PREGUNTA=", pregunta);
		w.and("CAST(OCURRENCIA AS INTEGER)>="+ocurrencia);
		
		String sql = "delete from "+T_OTROS_PERSONA+w.getSql();
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminarOtrosPersonaModuloCompleto(Cap200Entity miembro,String modulo)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String like = "";
		
		if(modulo.equals("300")) {
			like = " and pregunta like 'P3%'";
		}
		else if(modulo.equals("400")) {
			like = " and pregunta like 'P4%'";
		}
		else if(modulo.equals("500")) {
			like = " and pregunta like 'P5%'";
		}
		
		String sql = "delete from "+T_OTROS_PERSONA+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' "+like;
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarObservacionesPersona(Cap200Entity miembro,String modulo)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_OBSERVACIONES+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and persona = '"+cp+"' and modulo = '"+modulo+"'";		
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarObservacionesOcurrencia(Cap200Entity miembro,String modulo, String ocurrencia)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_OBSERVACIONES+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' " +
				"and persona = '"+cp+"' and modulo = '"+modulo+"'"+" and ocurrencia = '"+ocurrencia+"'";		
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	
	public void EliminarCap500(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP500+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap500A(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP500A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap500B(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP500B+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	
	}
	
//	public void EliminarCap556(Cap200Entity miembro)   throws Exception {
//		// TODO Auto-generated method stub
//		String c = miembro.conglome;
//		String v = miembro.vivienda;
//		String h = miembro.hogar;
//		String cp = miembro.p201;
//		
//		String sql = "delete from "+T_CAP556+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
//		SQLiteUtil.executeUpdate(dbh, sql);
//	
//	}
//	
//	public void EliminarCap557(Cap200Entity miembro)   throws Exception {
//		// TODO Auto-generated method stub
//		String c = miembro.conglome;
//		String v = miembro.vivienda;
//		String h = miembro.hogar;
//		String cp = miembro.p201;
//		
//		String sql = "delete from "+T_CAP557+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
//		SQLiteUtil.executeUpdate(dbh, sql);
//	
//	}
//	
//	public void EliminarCap558(Cap200Entity miembro)   throws Exception {
//		// TODO Auto-generated method stub
//		String c = miembro.conglome;
//		String v = miembro.vivienda;
//		String h = miembro.hogar;
//		String cp = miembro.p201;
//		
//		String sql = "delete from "+T_CAP558+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
//		SQLiteUtil.executeUpdate(dbh, sql);
//	
//	}

	public void EliminarCap500C(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP500C+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	
	}
	
	public void EliminarCap500D(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP500D+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	
	}
	
	public void EliminarCap500E(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP500E+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	
	}
	
	public boolean existeOcurrenciaOtrosPersona(String conglome, String vivienda, String pregunta, int ocurrencia) throws SQLException {
		WhereSql w = new WhereSql();
		w.and("CONGLOME=", conglome);
		w.and("VIVIENDA=", vivienda);
		w.and("PREGUNTA=", pregunta);
		w.and("CAST(OCURRENCIA AS INTEGER)="+ocurrencia);
		
		String sql = "select * from "+T_OTROS_PERSONA+w.getSql();
		
		CAMPOENA01A_OTROS_PERSONA c = (CAMPOENA01A_OTROS_PERSONA) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {	
				CAMPOENA01A_OTROS_PERSONA c = new CAMPOENA01A_OTROS_PERSONA();
//				c.ocurrencia = SQLiteUtil.getString(cr, "OCURRENCIA");
//				c.descripcion = SQLiteUtil.getString(cr, "DESCRIPCION");
				return c;
			}
		});
		
		return c!=null;
	}
	
	
		
	public CAMPOENA01A_OTROS_PERSONA findOcurrenciaOtrosPersona(Cap200Entity miembro, String pregunta, int ocurrencia) throws SQLException {
		WhereSql w = new WhereSql();
		w.and("CONGLOME=", miembro.conglome);
		w.and("VIVIENDA=", miembro.vivienda);
		w.and("HOGAR=", miembro.hogar);
		w.and("CODPERSO=", miembro.p201);
		w.and("PREGUNTA=", pregunta);
		w.and("CAST(OCURRENCIA AS INTEGER)="+ocurrencia);
		
		String sql = "select * from "+T_OTROS_PERSONA+w.getSql();
		
		return (CAMPOENA01A_OTROS_PERSONA) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {	
				CAMPOENA01A_OTROS_PERSONA c = new CAMPOENA01A_OTROS_PERSONA();
				c.ocurrencia = SQLiteUtil.getString(cr, "OCURRENCIA");
				c.descripcion = SQLiteUtil.getString(cr, "DESCRIPCION");
				return c;
			}
		});		
	}
	
	public String findDescripcionOtrosPersonaById(Cap200Entity miembro,
			String pregunta, String ocurrencia) throws SQLException {
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		return SQLiteUtil.findValorByColumna(dbh, "DESCRIPCION", T_OTROS_PERSONA, r);
	}

	public void guardarOtrosPersona(Cap200Entity miembro, String pregunta,
		String ocurrencia, String descripcion) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		r.agregar("DESCRIPCION", descripcion);
		enahoDao.saveOrUpdateConVisita(T_OTROS_PERSONA, r,true);
	}
	
	
	
	public void eliminarOtrosPersona(Cap200Entity miembro, String pregunta,
		String ocurrencia) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		
		SQLiteUtil.delete(dbh, T_OTROS_PERSONA, r);
		
	}

	public List<CarreraSuperior> findCarreraSuperiorByCadena(String cadena, CarreraSuperior.NivelEducativo nivel) {
		StringBuilder sb = new StringBuilder();		
		if(cadena!=null) {
			//sb.append("UPPER(NOMCARRERA) like '%" + cadena + "%' And ");
			sb.append("NOMCARRERA like '%" + cadena + "%' And ");
		}
		List<CarreraSuperior> lista = getBeans(T_CARRERA_SUPERIOR, 
				sb.toString()+"Substr(CODCARRERA,6,1)='" + nivel.getCodigoAlternativo() + "'",
				//"NOMCARRERA asc",
				CarreraSuperior.class);
		for(CarreraSuperior c : lista)
			c.nomcarrera = c.nomcarrera.trim();
		return lista;
	}
	
	public List<ActividadEconomica> findActividadEconomica(String filtro) {
		List<ActividadEconomica> lista = getBeans(T_ACTIVIDAD_ECONOMICA,"DESCRIPCION like '%"+filtro+"%'" ,
				"ORDEN asc",
				ActividadEconomica.class);
		for(ActividadEconomica c : lista){
			c.descripcion = c.descripcion.trim();
		}
			
			
		return lista;
	}
	
	public List<DiccionarioActividad> findDiccionarioActividad() {	

		List<DiccionarioActividad> lista = getBeans(T_DICCIONARIO_ACTIVIDAD,"1=1" ,
				"palabra asc",
				DiccionarioActividad.class);
		for(DiccionarioActividad c : lista){
			c.palabra = c.palabra.trim();
		}
			
			
		return lista;
	}
	
	public NivelSuperior findNivelSuperior(String codigo) {
		return (NivelSuperior) getBean(T_NIVEL_SUPERIOR, 
				"CODI=?",
				NivelSuperior.class,
				codigo);
	}
	
	public List<NivelSuperior> findNivelSuperiorByNivelTipo(String cadena,String sNivel,String sTipo) {
		StringBuilder sb = new StringBuilder();
		if(cadena!=null) {
			sb.append("ENTIDAD_CORTO like '%" + cadena + "%' And ");
		}
		
		List<NivelSuperior> lista = getBeans(T_NIVEL_SUPERIOR, 
				sb.toString()+"TIPO='" + sTipo + sNivel + "'",
				NivelSuperior.class);
		
		for (NivelSuperior nivelSuperior : lista) {
			nivelSuperior.entidad = nivelSuperior.entidad.trim();
		}
		
		return lista;
	}

	public List<CarreraMedioBasico> findCarreraMedioBasicoByNivel(String nivel) {
		List<CarreraMedioBasico> lista = getBeans(T_CARRERA_MEDIO_BASICO, 
				"Substr(CODCARRERA,6,1)=?",
				CarreraMedioBasico.class, nivel);		
		for (CarreraMedioBasico c : lista) {
			c.nomcarrera= c.nomcarrera.trim();
		}		
		return lista;
	}

	public List<NivelMedioBasico> findNivelMedioBasico() {
		List<NivelMedioBasico> lista = getBeans(T_NIVEL_MEDIO_BASICO, 
				"1",
				NivelMedioBasico.class);
		
		for (NivelMedioBasico n : lista) {
			n.entidad = n.entidad.trim();
		}
		
		return lista;
	}
	
	public List<NivelMedioBasico> findNivelMedioBasicoByCadena(String cadena) {
		StringBuilder sb = new StringBuilder();
		if(cadena!=null) {
			sb.append("ENTIDAD like '%" + cadena + "%' ");
		}
		List<NivelMedioBasico> lista = getBeans(T_NIVEL_MEDIO_BASICO, 
				sb.toString(),
				NivelMedioBasico.class);
		
		for (NivelMedioBasico n : lista) {
			n.entidad = n.entidad.trim();
		}		
		return lista;
	}

	public CAMPOENA01A_CAP_300A findCap311(Cap200Entity miembro, String codigo) {
		return (CAMPOENA01A_CAP_300A) getBean(T_CAP311, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P311N=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_300A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201, codigo);
	}
	
	public List<CAMPOENA01A_CAP_300A> findCap311Entity(Hogar hogar, String p311N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<CAMPOENA01A_CAP_300A> lista = new ArrayList<CAMPOENA01A_CAP_300A>();
		String sql = "select * from "+T_CAP311+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p311N!=null) {
			sql=sql+" AND P311N='"+p311N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA01A_CAP_300A c = new CAMPOENA01A_CAP_300A();
				c.p311n = SQLiteUtil.getString(obj,"P311N");
				c.p311n1 = SQLiteUtil.getString(obj,"P311N1");
				c.p311 = SQLiteUtil.getString(obj,"P311");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public CAMPOENA01A_CAP_300A findCap311(Cap200Entity miembro, String codigo1, String codigo2) {
		return (CAMPOENA01A_CAP_300A) getBean(T_CAP311, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P311N=? AND P311N1=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_300A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201, codigo1, codigo2);
	}
	
	public CAMPOENA01A_CAP_400A findCap414(Cap200Entity miembro, String codigo1, String codigo2) {
		return (CAMPOENA01A_CAP_400A) getBean(T_CAP414, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P414N=? AND P414N1=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_400A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201, codigo1, codigo2);
	}
	
	public boolean corresponde300(Cap200Entity miembro) {
		return SQLiteUtil.existe(dbh, Enaho01Dao.T_CAP200, "WHERE ( P204=1 OR ( P204=2 AND P206=1 ) ) AND CAST(P208A AS INTEGER)>= 3 AND CAST(P208A AS INTEGER)<= 99 AND CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?"
				,miembro.conglome
				,miembro.vivienda
				,miembro.hogar
				,miembro.p201
			);
	}
	
	//Valida si Corresponde aplicar el capítulo de la EVALUACION CENSAL DE ESTUDIANTES (ECE)
	public boolean corresponde300A(Cap200Entity miembro, ConglomeradoEntity c) {		
		int mes = StringUtil.StringtoInt(c.mes);
		if(mes<4) {
			//1er trimestre
			return corresponde300A(miembro,"1","2","2")
					|| corresponde300A(miembro,"1","2","3")
					|| corresponde300A(miembro,"1","2","4")
					|| corresponde300A(miembro,"2","2","1")
					|| corresponde300A(miembro,"2","3","2")
					|| corresponde300A(miembro,"2","3","3")
					|| corresponde300A(miembro,"2","3","4")
					|| corresponde300A(miembro,"3","2","1")
					|| corresponde300A(miembro,"3","3","1");//Descomentado por Ramón, debido al problema de Ucayali
		}
		else {
			if("2018".equals(c.anho)) {
				return false;//porque el 2017 no se aplicó la ECE, solo se aplica el 1er trimestre del 2018
			}
			
			//2do,3er,4to trimestre
			CAMPOENA01A_CAP_300 c300 = findCap300Entity(miembro);
			if(c300!=null) {						
				if("2".equals(c300.p304a)) {//primaria
					return "2".equals(c300.p304c) || "4".equals(c300.p304c);//2do y 4to
				}
				if("3".equals(c300.p304a)) {//secundaria
					return "2".equals(c300.p304b);//2do
				}
			}
			return false;
//			return corresponde300A(miembro,null,null,"2",null)//2do grado de primaria o secundaria
//					|| corresponde300A(miembro,null,"3","4",null)//4to grado de primaria
//					;
		}
		
	}

	private boolean corresponde300A(Cap200Entity miembro, String p301c, String p304c, String p305) {
		if(p301c==null && p305==null) {
			return SQLiteUtil.existe(dbh, T_CAP300, "WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P304C=?"
					,miembro.conglome
					,miembro.vivienda
					,miembro.hogar
					,miembro.p201
					,p304c
					);
		}
		else {
			return SQLiteUtil.existe(dbh, T_CAP300, "WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ( P301C=? AND P304C=? AND P305=? )"
					,miembro.conglome
					,miembro.vivienda
					,miembro.hogar
					,miembro.p201
					,p301c
					,p304c
					,p305
					);			
		}
	}
	
	public boolean correspondeCap10Actividad1A1(Cap200Entity miembro) {
		return SQLiteUtil.existe(dbh, Enaho01Dao.T_CAP500, "WHERE (p5116 = '6' or p5117 = '7') and (p510a = '2' or p510b = '2') and (p507 = '1' or p507 = '2') AND CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?"
				,miembro.conglome
				,miembro.vivienda
				,miembro.hogar
				,miembro.p201
			);
	}
	
	public boolean correspondeActividadSecundaria537(Cap200Entity miembro) {
		return SQLiteUtil.existe(dbh, Enaho01Dao.T_CAP500A, "WHERE  (p5377 = '7' ) AND CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?"
				,miembro.conglome
				,miembro.vivienda
				,miembro.hogar
				,miembro.p201
			);
	}
	
	
	public boolean correspondeCap10Actividad1A2(Cap200Entity miembro) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT A.*").append(" FROM  ")
		.append(T_CAP500).append(" A INNER JOIN ").append(T_CAP500A)
		.append(" B ON A.Conglome=B.Conglome And A.Vivienda=B.Vivienda And A.Hogar=B.hogar And A.Codperso=B.Codperso")
		.append(" WHERE ").append("(p5376 = '6' or p5377 = '7') and (p517b = '2' or p517c = '2') and (p517 = '1' or p517 = '2') ") 
		.append("And A.Conglome = '").append(c).append("' And A.Vivienda= '").append(v).append("' And A.Hogar = '").append(h).append("' ")
		.append(" And A.CODPERSO = '").append(cp).append("' ")
		.append("ORDER BY A.Conglome, A.Vivienda, A.Hogar, A.CODPERSO").append(" ");
		Query query = new Query(sb.toString());
        
		Entity bean;
		//String[] campos;
		try {
			bean = CAMPOENA01A_CAP_500.class.getConstructor().newInstance();
			campos = bean.getFieldsNames();
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
				
		List<CAMPOENA01A_CAP_500> lista = getBeans(query, CAMPOENA01A_CAP_500.class, campos);
		return lista.size() > 0;
		
		/*
		return SQLiteUtil.existe(dbh, Enaho01Dao.T_CAP500A, "WHERE (p5376 = '6' or p5377 = '7') and (p517b = '2' or p517c = '2') and (p517 = '1' or p517 = '2') AND CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?"
				,miembro.conglome
				,miembro.vivienda
				,miembro.hogar
				,miembro.p201
			); */
	}
	
	public String indicadorCap10Actividad1A(Cap200Entity miembro) {
		boolean t500 = correspondeCap10Actividad1A1(miembro);
		boolean t500a = correspondeCap10Actividad1A2(miembro);
		String valor ="";
		
		if(t500 == true && t500a == false) {
			valor = "1";			
		}
		else if(t500 == false && t500a == true) {
			valor = "2";			
		}
		else if(t500 == true && t500a == true) {
			valor = "3";			
		}
		else if(t500 == false && t500a == false) {
			valor = "9";			
		}		
		
		return valor;
	}
	
	public boolean noCorrespondeCap10ActividadPrincipal1A(Cap200Entity miembro) {
		 String ind = indicadorCap10Actividad1A(miembro);
		 
		 return ind != "1" && ind != "3";
	}
	
    public boolean noCorrespondeCap10ActividadSecundaria1A(Cap200Entity miembro) {
    	String ind = indicadorCap10Actividad1A(miembro);
		 
		 return ind != "2" && ind != "3";
    }

	public CAMPOENA01A_CAP_300_A findCap300AEntity(Cap200Entity miembro) {
		return (CAMPOENA01A_CAP_300_A) getBean(T_CAP300A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				CAMPOENA01A_CAP_300_A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}

	public void guardarCap300A(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP300A, reg,true);
	}

	public void guardarCap400(RegistroImpl reg, boolean validarVisita) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP400, reg,validarVisita);
	}

	public CAMPOENA01A_CAP_400 findCap400Entity(Cap200Entity miembro) {
		return (CAMPOENA01A_CAP_400) getBean(T_CAP400, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_400.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}
	
	public void eliminar311Otros(Hogar hogar, String P311N, String P311N1, String Pregunta, String codPerso) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P311N1, codPerso);
		
		sql = "delete from "+T_CAP311+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P311N=? AND P311N1=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P311N, P311N1, codPerso);
	}
	
	public void eliminar311OtrosAll(Hogar hogar, String P311N, String P311N1, String Pregunta , String Pregunta2, String Ocurrencia, String codPerso) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, codPerso);
		
		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia, codPerso);
		
//		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND CODPERSO=? ";		
//		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, codPerso);
		
		sql = "delete from "+T_CAP311+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P311N=? AND P311N1<>? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P311N, P311N1, codPerso);
	}
	
	public void eliminar414Otros(Hogar hogar, String P414N, String P414N1, String Pregunta, String codPerso) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P414N1, codPerso);
		
		sql = "delete from "+T_CAP414+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P414N=? AND P414N1=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P414N, P414N1, codPerso);
	}
	
	public void eliminar414OtrosAll(Hogar hogar, String P414N, String P414N1, String Pregunta , String Pregunta2, String Ocurrencia, String codPerso) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, codPerso);
		
		sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia, codPerso);
		
		sql = "delete from "+T_CAP414+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P414N=? AND P414N1<>? AND CODPERSO=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P414N, P414N1, codPerso);
	}
	
	public List<Otros311> findCap311ListOtros(Hogar hogar, String pregunta, String P311N, String codigo, String codPerso) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros311> lista = new ArrayList<Otros311>();		
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p311n, o.p311n1, o.p311, o.p311a1 \n" +
				" , o.p311a2, o.p311a3, o.p311a4, o.p311a5 , o.p311a6, o.p311a7, o.p311b, o.p311d, o.p311d2 \n" +
				" , o.p311d3, o.p311d4, o.p311d5, o.p311d6, o.p311d7 \n" +
				" FROM campoena01a_otros_persona p  inner join  CAMPOENA01A_CAP_300A o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P311N1 = p.ocurrencia AND o.codperso=p.codperso \n" +
				" AND p.pregunta=? AND o.P311N=?  ) \n"+
				" WHERE o.p311n1<>? AND o.CODPERSO=? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros311 r = new Otros311();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p311n = SQLiteUtil.getString(obj, "P311N");
				r.p311n1 = SQLiteUtil.getString(obj, "P311N1");
				r.p311 = SQLiteUtil.getString(obj, "P311");
				r.p311a1 = SQLiteUtil.getString(obj, "P311A1");
				r.p311a2 = SQLiteUtil.getString(obj, "P311A2");	
				r.p311a3 = SQLiteUtil.getString(obj, "P311A3");
				r.p311a4 = SQLiteUtil.getString(obj, "P311A4");
				r.p311a5 = SQLiteUtil.getString(obj, "P311A5");
				r.p311a6 = SQLiteUtil.getString(obj, "P311A6");
				r.p311a7 = SQLiteUtil.getString(obj, "P311A7");
				r.p311b = SQLiteUtil.getBigDecimal(obj, "P311B");
				r.p311d = SQLiteUtil.getBigDecimal(obj, "P311D");
				r.p311d2 = SQLiteUtil.getString(obj, "P311D2");
				r.p311d3 = SQLiteUtil.getString(obj, "P311D3");
				r.p311d4 = SQLiteUtil.getString(obj, "P311D4");
				r.p311d5 = SQLiteUtil.getString(obj, "P311D5");
				r.p311d6 = SQLiteUtil.getString(obj, "P311D6");
				r.p311d7 = SQLiteUtil.getString(obj, "P311D7");				
				lista.add(r);
			}
		},pregunta, P311N, codigo, codPerso,c,v,h);		
		return lista;
	}
	
	public List<Otros414> findCap414ListOtros(Hogar hogar, String pregunta, String P414N, String codigo, String codPerso) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros414> lista = new ArrayList<Otros414>();		
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p414n, o.p414n1, o.p414, o.p4151 \n" +
				" , o.p4152, o.p4153, o.p4154, o.p4155 , o.p4156, o.p4157, o.p4158, o.p41510, o.p41511, o.p416, o.p418, o.p4182 \n" +
				" , o.p4183, o.p4184, o.p4185, o.p4186, o.p4187, o.p4188, o.p41810, o.p41811 \n" +
				" FROM campoena01a_otros_persona p  inner join  CAMPOENA01A_CAP_400A o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P414N1 = p.ocurrencia AND p.codperso=o.codperso  \n" +
				" AND p.pregunta=? AND o.P414N=? ) \n"+
				" WHERE o.p414n1<>? AND o.CODPERSO=? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros414 r = new Otros414();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p414n = SQLiteUtil.getString(obj, "P414N");
				r.p414n1 = SQLiteUtil.getString(obj, "P414N1");
				r.p414 = SQLiteUtil.getString(obj, "P414");
				r.p4151 = SQLiteUtil.getString(obj, "P4151");
				r.p4152 = SQLiteUtil.getString(obj, "P4152");	
				r.p4153 = SQLiteUtil.getString(obj, "P4153");
				r.p4154 = SQLiteUtil.getString(obj, "P4154");
				r.p4155 = SQLiteUtil.getString(obj, "P4155");
				r.p4156 = SQLiteUtil.getString(obj, "P4156");
				r.p4157 = SQLiteUtil.getString(obj, "P4157");
				r.p4158 = SQLiteUtil.getString(obj, "P4158");
				r.p41510 = SQLiteUtil.getString(obj, "P41510");
				r.p41511 = SQLiteUtil.getString(obj, "P41511");
				r.p416 = SQLiteUtil.getBigDecimal(obj, "P416");
				r.p418 = SQLiteUtil.getBigDecimal(obj, "P418");
				r.p4182_dec = SQLiteUtil.getBigDecimal(obj, "P4182");
				r.p4183_dec = SQLiteUtil.getBigDecimal(obj, "P4183");
				r.p4184_dec = SQLiteUtil.getBigDecimal(obj, "P4184");
				r.p4185_dec = SQLiteUtil.getBigDecimal(obj, "P4185");
				r.p4186_dec = SQLiteUtil.getBigDecimal(obj, "P4186");
				r.p4187_dec = SQLiteUtil.getBigDecimal(obj, "P4187");				
				r.p4188_dec = SQLiteUtil.getBigDecimal(obj, "P4188");
				r.p41810_dec = SQLiteUtil.getBigDecimal(obj, "P41810");
				r.p41811_dec = SQLiteUtil.getBigDecimal(obj, "P41811");
				lista.add(r);
			}
		},pregunta, P414N, codigo, codPerso,c,v,h);		
		return lista;
	}
	
	public String findSiguienteNumero30XN1(Hogar hogar, String codigo, String preg, String cap, String codPerso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = preg;
		
		String sql = "SELECT CAST("+codigo+" AS INTEGER) AS N \n"+
				" FROM CAMPOENA01A_CAP_"+cap+ "\n"+
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P311N=? AND CODPERSO=? \n"+ 
				" ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p,codPerso);
		
		if(n==null)
			return "01";
		return NumberUtil.intToString(n+1, 2);
	}
	
	public String findSiguienteNumero40XN1(Hogar hogar, String codigo, String preg, String cap, String codPerso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = preg;
		
		String sql = "SELECT CAST("+codigo+" AS INTEGER) AS N \n"+
				" FROM CAMPOENA01A_CAP_"+cap+ "\n"+
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P414N=? AND CODPERSO=? \n"+ 
				" ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p,codPerso);
		
		if(n==null)
			return "01";
		return NumberUtil.intToString(n+1, 2);
	}

	public void eliminarCap300(Cap200Entity miembro) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		
		SQLiteUtil.delete(dbh, T_CAP300A, r);
		SQLiteUtil.delete(dbh, T_CAP311, r);
		SQLiteUtil.delete(dbh, T_CAP300, r);
		
	}

	public void eliminarCap400(Cap200Entity miembro) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		
		SQLiteUtil.delete(dbh, T_CAP414, r);
		SQLiteUtil.delete(dbh, T_CAP400, r);
	}
	
	public void eliminarCap500(Cap200Entity miembro) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		
		SQLiteUtil.delete(dbh, T_CAP500E, r);
		SQLiteUtil.delete(dbh, T_CAP500D, r);
		SQLiteUtil.delete(dbh, T_CAP500C, r);
		SQLiteUtil.delete(dbh, T_CAP500B, r);
		SQLiteUtil.delete(dbh, T_CAP500A, r);
		SQLiteUtil.delete(dbh, T_CAP500, r);
	}

	public void guardarCap414(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP414, reg,true);		
	}

	public CAMPOENA01A_CAP_400A findCap414Entity(Cap200Entity miembro, String codigo) {
		return (CAMPOENA01A_CAP_400A) getBean(T_CAP414, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P414N=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_400A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201, codigo);
	}

	public List<CAMPOENA01A_CAP_400A> findCap414Entity(Cap200Entity miembro) {
		return  getBeans(T_CAP414, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_400A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}
	
	public boolean existeEsSaludCap414Entity(Cap200Entity miembro) {
		return  getBeans(T_CAP414, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P417='2'",
				"CODPERSO desc",
				CAMPOENA01A_CAP_400A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201).size()>0;
	}

	public void guardarCap500(RegistroImpl reg, boolean validarVisita) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP500, reg,validarVisita);
	}

	public void guardarCap500d(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP500D, reg,true);
	}
	
	public CAMPOENA01A_CAP_500 findCap500Entity(Cap200Entity miembro) {
		return (CAMPOENA01A_CAP_500) getBean(T_CAP500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO desc",
				CAMPOENA01A_CAP_500.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}
	
	
	public void limpiar300A(Cap200Entity miembro) throws Exception {
		
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		SQLiteUtil.delete(dbh, T_CAP300A, reg);
		
		reg.agregar("P317",null);
		reg.agregar("P318",null);
		reg.agregar("P319",null);
		reg.agregar("P319A",null);
		reg.agregar("P320",null);
		
		reg.agregar("COMPLETO","1");//porque 320 es el final de la tabla		
		enahoDao.saveOrUpdateConVisita(T_CAP300A, reg, false);
	}

	public void limpiar505_544(Cap200Entity miembro) throws Exception {						
		//523 a 544
		limpiar523_544(miembro);
		
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
				
		//505 a 521D				
		reg.agregar("P505", null);
		reg.agregar("P505B", null);
		reg.agregar("P506", null);
		reg.agregar("P507", null);
		reg.agregar("P508", null);
		reg.agregar("P509", null);
		reg.agregar("P510", null);
		reg.agregar("P510A", null);
		reg.agregar("P510B", null);
		reg.agregar("P5111", null);
		reg.agregar("P5112", null);
		reg.agregar("P5113", null);
		reg.agregar("P5114", null);
		reg.agregar("P5115", null);
		reg.agregar("P5116", null);
		reg.agregar("P5117", null);
		reg.agregar("P5118", null);
		reg.agregar("P5119", null);
		reg.agregar("P51110", null);
		reg.agregar("P51111", null);
		reg.agregar("P51112", null);
		reg.agregar("P511A", null);
		reg.agregar("P512A", null);
		reg.agregar("P512B", null);
		reg.agregar("P513", null);
		reg.agregar("P513A", null);
		reg.agregar("P513B", null);
		reg.agregar("P513C", null);
		reg.agregar("P513D", null);
		reg.agregar("P513E", null);
		reg.agregar("P513F", null);
		reg.agregar("P513G", null);
		reg.agregar("P513T", null);
		reg.agregar("P513A1", null);
		reg.agregar("P513A2", null);
		reg.agregar("P514", null);
		reg.agregar("P5151", null);
		reg.agregar("P5152", null);
		reg.agregar("P5153", null);
		reg.agregar("P5154", null);
		reg.agregar("P5155", null);
		reg.agregar("P5156", null);
		reg.agregar("P5157", null);
		reg.agregar("P5158", null);
		reg.agregar("P5159", null);
		reg.agregar("P51510", null);
		reg.agregar("P51511", null);
		reg.agregar("P51512", null);
		limpiar516_518(reg);
		reg.agregar("P519", null);
		reg.agregar("P520", null);
		reg.agregar("P520A", null);
		reg.agregar("P521", null);
		reg.agregar("P521A", null);
//		reg.agregar("P521B1", null);
//		reg.agregar("P521B2", null);
		reg.agregar("P521C", null);
		reg.agregar("P521D", null);
		reg.agregar("P599", null);
		
		reg.agregar("COMPLETO", "1");//porque P599 es el final de la tabla
		
		enahoDao.saveOrUpdateConVisita(T_CAP500, reg,false);		
	}
	
	public void limpiar516_518(Cap200Entity miembro) throws SQLException {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		limpiar516_518(reg);
		
		enahoDao.saveOrUpdateConVisita(T_CAP500, reg,false);
	}

	private void limpiar516_518(RegistroImpl reg) {
		reg.agregar("P516", null);
		reg.agregar("P517", null);
		reg.agregar("P517A", null);
		reg.agregar("P517B", null);
		reg.agregar("P517C", null);
		reg.agregar("P517D1", null);
		reg.agregar("P517D2", null);
		reg.agregar("P518", null);
	}
	
	public void limpiar523_524(Cap200Entity miembro) throws Exception {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);		
	
		reg.agregar("P523", null);
		reg.agregar("P524A1", null);
		reg.agregar("P524A2", null);
		reg.agregar("P524B1", null);
		reg.agregar("P524B2", null);
		reg.agregar("P524C1", null);
		reg.agregar("P524C2", null);
		reg.agregar("P524D1", null);
		reg.agregar("P524D2", null);
		reg.agregar("P524E1", null);
		reg.agregar("P524E2", null);
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}
	
	public void limpiar523_529(Cap200Entity miembro) throws Exception {
		limpiar523_524(miembro);
		
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);		
	
		reg.agregar("P528", null);
		reg.agregar("P5291A", null);
		reg.agregar("P5291B", null);
		reg.agregar("P5291C", null);
		reg.agregar("P5292A", null);
		reg.agregar("P5292B", null);
		reg.agregar("P5292C", null);
		reg.agregar("P5293A", null);
		reg.agregar("P5293B", null);
		reg.agregar("P5293C", null);
		reg.agregar("P5294A", null);
		reg.agregar("P5294B", null);
		reg.agregar("P5294C", null);
		reg.agregar("P5295A", null);
		reg.agregar("P5295B", null);
		reg.agregar("P5295C", null);
		reg.agregar("P5296A", null);
		reg.agregar("P5296B", null);
		reg.agregar("P5296C", null);
		
		try {
			eliminarOtrosPersona(miembro, "P529", "1");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}

	public void limpiar523_544(Cap200Entity miembro) throws Exception {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);		
		
		//523 a 544
		SQLiteUtil.delete(dbh, T_CAP500A, reg);
		
		try {
			eliminarOtrosPersona(miembro, "P529", "1");
			eliminarOtrosPersona(miembro, "P540", "1");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		reg.agregar("COMPLETO","1");//porque 544 es el final de la tabla
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}

	public void limpiar523_555(Cap200Entity miembro) throws Exception {
		limpiar523_544(miembro);		
		limpiar545_555(miembro);
	}
			
	public void limpiar545_555(Cap200Entity miembro) throws Exception {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		
		
		reg.agregar("P545A",null);
		reg.agregar("P545B",null);
		reg.agregar("P545C",null);//FALTO LIMPIAR
		reg.agregar("P545D_1",null);
		reg.agregar("P545D_2",null);
		reg.agregar("P545D_3",null);
		reg.agregar("P545D_4",null);
		reg.agregar("P545D_5",null);
		reg.agregar("P545D_6",null);
		reg.agregar("P545D_7",null);
		reg.agregar("P545D_8",null);
		reg.agregar("P545D_9",null);
		reg.agregar("P545D_10",null);
		reg.agregar("P545D_GI",null);
		reg.agregar("P545E",null);
		reg.agregar("P545F",null);
		reg.agregar("P548A",null);
		
		reg.agregar("P545",null);
		reg.agregar("P546",null);
		reg.agregar("P547",null);
		reg.agregar("P548",null);
		reg.agregar("P549",null);
		reg.agregar("P550",null);
		reg.agregar("P551",null);
		reg.agregar("P552",null);
		reg.agregar("P554",null);
		reg.agregar("P555",null);
		
//		reg.agregar("COMPLETO","1");//comentado porque no llega al final de la tabla		
		enahoDao.saveOrUpdateConVisita(T_CAP500B, reg,false);
	}
	
	public void limpiar545a_551(Cap200Entity miembro) throws Exception {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		
		
		reg.agregar("P545A",null);
		reg.agregar("P545B",null);
		reg.agregar("P545C",null);//FALTO LIMPIAR
		reg.agregar("P545D_1",null);
		reg.agregar("P545D_2",null);
		reg.agregar("P545D_3",null);
		reg.agregar("P545D_4",null);
		reg.agregar("P545D_5",null);
		reg.agregar("P545D_6",null);
		reg.agregar("P545D_7",null);
		reg.agregar("P545D_8",null);
		reg.agregar("P545D_9",null);
		reg.agregar("P545D_10",null);
		reg.agregar("P545D_GI",null);
		reg.agregar("P545E",null);
		reg.agregar("P545F",null);
		reg.agregar("P548A",null);
		
		reg.agregar("P545",null);
		reg.agregar("P546",null);
		reg.agregar("P547",null);
		reg.agregar("P548",null);
		reg.agregar("P549",null);
		reg.agregar("P550",null);
		reg.agregar("P551",null);
		
//		reg.agregar("COMPLETO","1");//comentado porque no llega al final de la tabla		
		enahoDao.saveOrUpdateConVisita(T_CAP500B, reg,false);
	}
	
	public void limpiar530_555(Cap200Entity miembro) throws Exception {
		limpiar530_536(miembro);
		limpiar537_543(miembro);
		limpiar544(miembro);
		limpiar545_555(miembro);
	}
	
	public void limpiar530_536(Cap200Entity miembro) throws SQLException {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		reg.agregar("P530A",null);
		reg.agregar("P530B",null);
		reg.agregar("P535",null);
		reg.agregar("P536",null);
		
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}
	
	public void limpiar538_540(Cap200Entity miembro) throws SQLException {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		limpiar538_540(reg);
		
		try {
			eliminarOtrosPersona(miembro, "P540", "1");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}
	
	public void limpiar538_543(Cap200Entity miembro) throws SQLException {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		limpiar538_543(reg);
		
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}
	
	
	private void limpiar538_540(RegistroImpl reg) throws SQLException {
		reg.agregar("P538A1",null);
		reg.agregar("P538A2",null);
		reg.agregar("P538B1",null);
		reg.agregar("P538B2",null);
		reg.agregar("P538C1",null);
		reg.agregar("P538C2",null);
		reg.agregar("P538D1",null);
		reg.agregar("P538D2",null);
		reg.agregar("P538E1",null);
		reg.agregar("P538E2",null);
		reg.agregar("P539",null);
		reg.agregar("P5401A",null);
		reg.agregar("P5401B",null);
		reg.agregar("P5401C",null);
		reg.agregar("P5402A",null);
		reg.agregar("P5402B",null);
		reg.agregar("P5402C",null);
		reg.agregar("P5403A",null);
		reg.agregar("P5403B",null);
		reg.agregar("P5403C",null);
		reg.agregar("P5404A",null);
		reg.agregar("P5404B",null);
		reg.agregar("P5404C",null);
		reg.agregar("P5405A",null);
		reg.agregar("P5405B",null);
		reg.agregar("P5405C",null);
		reg.agregar("P5406A",null);
		reg.agregar("P5406B",null);
		reg.agregar("P5406C",null);
	}

	private void limpiar538_543(RegistroImpl reg) throws SQLException {
		limpiar538_540(reg);
		reg.agregar("P541A",null);
		reg.agregar("P541B",null);
		reg.agregar("P542",null);
		reg.agregar("P543",null);
	}
	
	public void limpiar523_536(Cap200Entity miembro) throws Exception {		
		limpiar523_529(miembro);
		limpiar530_536(miembro);		
	}
	
	public void limpiar523_543(Cap200Entity miembro) throws Exception {
		limpiar523_529(miembro);
		
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		reg.agregar("P530A", null);
		reg.agregar("P530B", null);
		reg.agregar("P535", null);
		reg.agregar("P536", null);
		reg.agregar("P5371", null);
		reg.agregar("P5372", null);
		reg.agregar("P5373", null);
		reg.agregar("P5374", null);
		reg.agregar("P5375", null);
		reg.agregar("P5376", null);
		reg.agregar("P5377", null);
		reg.agregar("P5378", null);
		reg.agregar("P5379", null);
		reg.agregar("P53710", null);
		reg.agregar("P53711", null);
		reg.agregar("P53712", null);
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
		
		limpiar538_543(miembro);	
		
	}
	
	public void limpiar537_543(Cap200Entity miembro) throws Exception {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		reg.agregar("P5371",null);
		reg.agregar("P5372",null);
		reg.agregar("P5373",null);
		reg.agregar("P5374",null);
		reg.agregar("P5375",null);
		reg.agregar("P5376",null);
		reg.agregar("P5377",null);
		reg.agregar("P5378",null);
		reg.agregar("P5379",null);
		reg.agregar("P53710",null);
		reg.agregar("P53711",null);
		reg.agregar("P53712",null);
		
		limpiar538_543(reg);
		
		try {
			eliminarOtrosPersona(miembro, "P540", "1");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
//		reg.agregar("COMPLETO","1");//comentado porque no llega al final de la tabla
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}
	

	public void limpiar544(Cap200Entity miembro) throws SQLException {
		RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		reg.agregar("P5441A", null);
		reg.agregar("P5441B", null);
		reg.agregar("P5442A", null);
		reg.agregar("P5442B", null);
		reg.agregar("P5443A", null);
		reg.agregar("P5443B", null);
		reg.agregar("P5444A", null);
		reg.agregar("P5444B", null);
		reg.agregar("P5445A", null);
		reg.agregar("P5445B", null);
		reg.agregar("P5446A", null);
		reg.agregar("P5446B", null);
		reg.agregar("P5447A", null);
		reg.agregar("P5447B", null);
		reg.agregar("P5448A", null);
		reg.agregar("P5448B", null);
		
		reg.agregar("COMPLETO", "1");//porque se llega hasta la ultima columna de la tabla
		
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,false);
	}


	
	public CAMPOENA01A_CAP_500A findCap500AEntity(Cap200Entity miembro) {
		return (CAMPOENA01A_CAP_500A) getBean(T_CAP500A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				CAMPOENA01A_CAP_500A.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}

	public void guardarCap500A(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP500A, reg,true);
	}

	public CAMPOENA01A_CAP_500B findCap500BEntity(Cap200Entity miembro) {
		return (CAMPOENA01A_CAP_500B) getBean(T_CAP500B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				CAMPOENA01A_CAP_500B.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}

	public CAMPOENA01A_CAP_500C findCap500CEntity(Cap200Entity miembro, String codigo) {
		return (CAMPOENA01A_CAP_500C) getBean(T_CAP500C, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P559N=?",
				CAMPOENA01A_CAP_500C.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201,codigo);
	}
	
	public List<CAMPOENA01A_CAP_500C> findCap500CEntity(Cap200Entity miembro, Integer desdeP559N) {		
		String adicional = "";	
		if(desdeP559N!=null)
			adicional = " AND CAST(P559N AS INTEGER)>="+desdeP559N;
		
		return getBeans(T_CAP500C, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?"+adicional,
				CAMPOENA01A_CAP_500C.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}
	
//	public List<CAMPOENA01A_CAP_500C> findCap500CEntity(Cap200Entity miembro, boolean soloOtros) {
//		String adicional = "";	
//		if(soloOtros)
//			adicional = " AND CAST(P559N AS INTEGER)>="+CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO;
//		
//		return getBeans(T_CAP500C, 
//				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?"+adicional,
//				CAMPOENA01A_CAP_500C.class,
//				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
//	}

	public CAMPOENA01A_CAP_500D findCap500DEntity(Cap200Entity miembro) {
		return (CAMPOENA01A_CAP_500D) getBean(T_CAP500D, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				CAMPOENA01A_CAP_500D.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}

	public CAMPOENA01A_CAP_500E findCap500EEntity(Cap200Entity miembro, String codigo) {
		return (CAMPOENA01A_CAP_500E) getBean(T_CAP500E, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P560N=?",
				CAMPOENA01A_CAP_500E.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201,codigo);
	}
	
	public List<CAMPOENA01A_CAP_500E> findCap500EEntity(Cap200Entity miembro) {
		return getBeans(T_CAP500E, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				CAMPOENA01A_CAP_500E.class,
				miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201);
	}

	public void guardarCap500B(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP500B, reg,true);
	}

	public void guardarCap500C(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP500C, reg,true);
	}
	
	public void guardarCap500E(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP500E, reg,true);
	}

	public List<CAMPOENA01A_OBSERVACIONES_PERSONA> findObservacionesPersonaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_OBSERVACIONES,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_OBSERVACIONES_PERSONA.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CAMPOENA01A_OBSERVACIONES_PERSONA> findObservacionesPersonaEntityByConglome(
			String conglome) throws SQLException {
			
			final List<CAMPOENA01A_OBSERVACIONES_PERSONA> lista = new ArrayList<CAMPOENA01A_OBSERVACIONES_PERSONA>();		
			String sql = " SELECT O.conglome as conglome, O.vivienda as vivienda, O.hogar as hogar, O.persona as persona, O.descripcion as descripcion FROM CAMPOENA01A_OBSERVACIONES_PERSONA O INNER JOIN CAMPO_HOGAR H ON O.conglome= H.conglome  \n" +
					" AND O.vivienda = H.vivienda AND O.hogar = H.hogar \n" +
					" WHERE O.modulo = '400' AND O.ocurrencia = '2' \n" +					
					" AND O.conglome = ?  AND H.resfin in (1,2) ";					
			
			SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
				@Override
				public void execute(Cursor obj) throws Exception {
					CAMPOENA01A_OBSERVACIONES_PERSONA r = new CAMPOENA01A_OBSERVACIONES_PERSONA();
					r.conglome = SQLiteUtil.getString(obj, "conglome");
					r.vivienda = SQLiteUtil.getString(obj, "vivienda");
					r.hogar = SQLiteUtil.getString(obj, "hogar");
					r.persona = SQLiteUtil.getString(obj, "persona");
					r.descripcion = SQLiteUtil.getString(obj, "descripcion");																		
					lista.add(r);
				}
			},conglome);		
			return lista;
		
	}
	
	public List<CAMPOENA01A_OTROS_PERSONA> findOtrosPersonaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_OTROS_PERSONA,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_OTROS_PERSONA.class,
				v.conglome,
				v.vivienda);
	}
	


	
	public List<CAMPOENA01A_CAP_300> findCap300EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP300,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_300.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_300A> findCap300AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP311,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_300A.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_300_A> findCap300_AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP300A,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_300_A.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_400> findCap400EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP400,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_400.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_400A> findCap400AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP414,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_400A.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_500> findCap500EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP500,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_500.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_500A> findCap500AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP500A,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_500A.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_500B> findCap500BEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP500B,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_500B.class,
				v.conglome,
				v.vivienda);
	}
	
//	public List<CAMPOENA01A_CAP_556> findCap556EntityByVivienda(ViviendaEntity v) {
//		return this.getBeans(T_CAP556,
//				"CONGLOME=? AND VIVIENDA=?",
//				CAMPOENA01A_CAP_556.class,
//				v.conglome,
//				v.vivienda);
//	}
//	
//	public List<CAMPOENA01A_CAP_557> findCap557EntityByVivienda(ViviendaEntity v) {
//		return this.getBeans(T_CAP557,
//				"CONGLOME=? AND VIVIENDA=?",
//				CAMPOENA01A_CAP_557.class,
//				v.conglome,
//				v.vivienda);
//	}
//	
//	public List<CAMPOENA01A_CAP_558> findCap558EntityByVivienda(ViviendaEntity v) {
//		return this.getBeans(T_CAP558,
//				"CONGLOME=? AND VIVIENDA=?",
//				CAMPOENA01A_CAP_558.class,
//				v.conglome,
//				v.vivienda);
//	}

	public List<CAMPOENA01A_CAP_500C> findCap500CEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP500C,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_500C.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_500D> findCap500DEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP500D,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_500D.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01A_CAP_500E> findCap500EEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP500E,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_500E.class,
				v.conglome,
				v.vivienda);
	}

	public void eliminarCap500C_Otros(final Cap200Entity miembro,final String ocurrencia) throws SQLException {
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase obj) throws Exception {
				String sql;
				sql = "delete from "+T_OTROS_PERSONA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PREGUNTA='P559' AND OCURRENCIA=?";
				obj.execSQL(sql, new String[]{miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,ocurrencia});
				
				sql = "delete from "+T_CAP500C+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P559N=?";
				obj.execSQL(sql, new String[]{miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,ocurrencia});
			}
		});
		
	}

	public void corregirP500C_Otros(final Cap200Entity miembro) throws SQLException {
		
		final List<CAMPOENA01A_CAP_500C> listaOtros = findCap500CEntity(miembro,CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO);
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {		
			@Override
			public void execute(SQLiteDatabase obj) throws Exception {				 
		 		 
				 int nNuevo = CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO;				 
				 String sql;
				 for(CAMPOENA01A_CAP_500C c : listaOtros) {
					 int nActual = c.p559n;
					 
					 if(nActual!=nNuevo) {
						 sql = "update "+T_OTROS_PERSONA+" set OCURRENCIA=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PREGUNTA='P559' AND OCURRENCIA=?";
						 obj.execSQL(sql, new String[]{String.valueOf(nNuevo),miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,String.valueOf(nActual)});
						 
						 sql = "update "+T_CAP500C+" set P559N=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P559N=?";
						 obj.execSQL(sql, new String[]{String.valueOf(nNuevo),miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,String.valueOf(nActual)});
					 }
					 
					 nNuevo++;
				}
				 
			}
		});		
		
	}
	
	
	public void corregirP500C_Otros_Item4(final Cap200Entity miembro) throws SQLException {
		CAMPOENA01A_OTROS_PERSONA c = findOcurrenciaOtrosPersona(miembro,"P559",4);
		if(c!=null) {
			final List<CAMPOENA01A_CAP_500C> listaOtros = findCap500CEntity(miembro,4);
			
			//Orden descendente
			Collections.sort(listaOtros, new Comparator<CAMPOENA01A_CAP_500C>() {
				@Override
				public int compare(CAMPOENA01A_CAP_500C arg0, CAMPOENA01A_CAP_500C arg1) {
					if(arg0.p559n>arg1.p559n)
						return -1;
					else if(arg0.p559n<arg1.p559n)
						return 1;
					else
						return 0;
				}
			} );
						
			SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {		
				@Override
				public void execute(SQLiteDatabase obj) throws Exception {				 
			 		 								 
					 String sql;
					 for(CAMPOENA01A_CAP_500C c : listaOtros) {
						 int nActual = c.p559n;
						 int nNuevo = nActual+1;
						 
					 	 sql = "update "+T_OTROS_PERSONA+" set OCURRENCIA=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PREGUNTA='P559' AND OCURRENCIA=?";
						 obj.execSQL(sql, new String[]{String.valueOf(nNuevo),miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,String.valueOf(nActual)});
						 
						 sql = "update "+T_CAP500C+" set P559N=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P559N=?";
						 obj.execSQL(sql, new String[]{String.valueOf(nNuevo),miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,String.valueOf(nActual)});						 
					}					 
					
				}
			});
			
			
			RegistroImpl reg = new RegistroImpl();
			reg.agregar("CONGLOME", miembro.conglome);
			reg.agregar("VIVIENDA", miembro.vivienda);
			reg.agregar("HOGAR", miembro.hogar);
			reg.agregar("CODPERSO", miembro.p201);
			reg.agregar("P559N", "4");
			
			if(listaOtros.isEmpty())
				reg.agregar("P559", "2");
			else
				reg.agregar("P559", "1");
			
			reg.agregar("COMPLETO", "1");
			guardarCap500C(reg); 
			
		}
	}

	public List<CAMPOENA01A_OTROS_PERSONA> findOtrosPersonaDesde(Cap200Entity miembro, 
			String pregunta, int ocurrencia) {
		return this.getBeans(T_OTROS_PERSONA,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PREGUNTA=? AND CAST(OCURRENCIA AS INTEGER)>="+ocurrencia,
				"OCURRENCIA",
				CAMPOENA01A_OTROS_PERSONA.class,
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar,
				miembro.p201,
				pregunta
				);
	}
//	public static void eliminarTablas(SQLiteDatabase db, DeleteSql delete) {
//		db.execSQL(delete.getSql(T_OBSERVACIONES));
//		db.execSQL(delete.getSql(T_OTROS_PERSONA));
//		db.execSQL(delete.getSql(T_OTROS_HOGAR));
//		db.execSQL(delete.getSql(T_CAP300));		
//		db.execSQL(delete.getSql(T_CAP311));
//		db.execSQL(delete.getSql(T_CAP300A));
//		db.execSQL(delete.getSql(T_CAP400));
//		db.execSQL(delete.getSql(T_CAP414));
//		db.execSQL(delete.getSql(T_CAP500));		
//		db.execSQL(delete.getSql(T_CAP500A));
//		db.execSQL(delete.getSql(T_CAP500B));
////		db.execSQL(delete.getSql(T_CAP556));
////		db.execSQL(delete.getSql(T_CAP557));
////		db.execSQL(delete.getSql(T_CAP558));
//		db.execSQL(delete.getSql(T_CAP500C));
//		db.execSQL(delete.getSql(T_CAP500D));
//		db.execSQL(delete.getSql(T_CAP500E));
//	}

	

}
