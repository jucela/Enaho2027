package gob.inei.enaho.dao;

import gob.inei.enaho.dao.composicion.EnahoDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_2;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_4;
import gob.inei.enaho.model.entity.CAMPOENA04_DETALLECALCULO;
import gob.inei.enaho.model.entity.CAMPOENA04_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA04_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA04_OTROS;
import gob.inei.enaho.model.entity.Cap1Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Otros23A;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.NumberUtil;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import android.database.Cursor;

public class Enaho04Dao 
extends SQLiteWithoutIdDao {
		 
	public static final String T_FECHAVISITA = "CAMPOENA04_FECHAVISITA";
	public static final String T_OBSERVACIONES = "CAMPOENA04_OBSERVACION";
	public static final String T_OTROS_INGRESOS = "CAMPOENA04_OTROS";
	public static final String T_CAP1 = "CAMPOENA04_CAP_1";
	public static final String T_CAP2 = "CAMPOENA04_CAP_2";
	public static final String T_CAP3 = "CAMPOENA04_CAP_3";
	public static final String T_CAP4 = "CAMPOENA04_CAP_4";
	public static final String T_CALCULO = "CAMPOENA04_DETALLECALCULO"; 
	private final EnahoDao enahoDao;
	
	public Enaho04Dao(MyDatabaseHelper dbh, HogarDao hogarDao) {
		super(dbh);
		enahoDao = new EnahoDao(this,hogarDao);
	}

	public Cap1Entity findCap1(Hogar hogar, String p201) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (Cap1Entity) getBean(T_CAP1, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"P201 desc",
				Cap1Entity.class, c,v,h,p201);
	}
	
	public void guardarObservaciones(CAMPOENA04_OBSERVACION e) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_OBSERVACIONES, e, new String[]{"descripcion"},true);
	}
	
	public CAMPOENA04_OBSERVACION findObservacionesEntityById(CAMPOENA04_OBSERVACION e) {
		return (CAMPOENA04_OBSERVACION) getBean(T_OBSERVACIONES, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? AND ACTIVID=?", 
				CAMPOENA04_OBSERVACION.class, 
				e.conglome, e.vivienda, e.hogar, e.pregunta, e.ocurrencia, e.codperso, e.activid);
	}
	
	public void guardarCap10(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP1, reg,true);
	}
	
	public void guardarCap20(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP2, reg,true);
	}
	
	public void guardarCap30(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP3, reg,true);
	}
	
	public void guardarCap40(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP4, reg,true);
	}
	
	public void guardarFechaVisita(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_FECHAVISITA, reg,true);
	}
	
	
	public String findInformanteCap10(Cap200Entity miembro, String actividad)  throws SQLException{
		// TODO Auto-generated method stub
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		r.agregar("ACTIVID", actividad);

		return SQLiteUtil.findValorByColumna(dbh, "CODINFOR", T_CAP1, r);
	}
	
	public void EliminarCap10(Cap200Entity miembro, String actividad)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String codigoPersona = miembro.p201;
				
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("ACTIVID", actividad);
		
		SQLiteUtil.delete(dbh, T_CAP1, r);
	}
	
	public void EliminarCap20(Cap200Entity miembro, String actividad)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and ACTIVID = '" +actividad+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
		
		sql = "delete from "+T_CALCULO+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and ACTIVID = '" +actividad+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap30(Cap200Entity miembro, String actividad)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP3+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and ACTIVID = '" +actividad+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap40(Cap200Entity miembro, String actividad)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP4+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and ACTIVID = '" +actividad+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	
	public void eliminarFechaVisita(Cap200Entity miembro, String actividad)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_FECHAVISITA+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and ACTIVID = '" +actividad+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public CAMPOENA04_CAP_1 findCap1Entity(Cap200Entity miembro) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (CAMPOENA04_CAP_1) getBean(T_CAP1, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO asc",
				CAMPOENA04_CAP_1.class, c,v,h,n);
	}
	
	public CAMPOENA04_CAP_1 findCap1Entity(Cap200Entity miembro, String actividad) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (CAMPOENA04_CAP_1) getBean(T_CAP1, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=?",
				"CODPERSO asc",
				CAMPOENA04_CAP_1.class, c,v,h,n,actividad);
	}
	
	public CAMPOENA04_FECHAVISITA findFechaVisita(Cap200Entity miembro, String actividad) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (CAMPOENA04_FECHAVISITA) getBean(T_FECHAVISITA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=?",
				"CODPERSO asc",
				CAMPOENA04_FECHAVISITA.class, c,v,h,n,actividad);
	}
	
	public List<CAMPOENA04_CAP_3> findCap3Entity(Cap200Entity miembro) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		
		List<CAMPOENA04_CAP_3> lista = getBeans(T_CAP3, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? ",
				"CODPERSO asc",
				CAMPOENA04_CAP_3.class, c,v,h,n);
		
		return lista;
	}
	
	public List<CAMPOENA04_CAP_3> findCap3Entity(Cap200Entity miembro,String actividad) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		
		List<CAMPOENA04_CAP_3> lista = getBeans(T_CAP3, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID =? ",
				"CODPERSO asc",
				CAMPOENA04_CAP_3.class, c,v,h,n,actividad);
		
		return lista;
	}
	
	public CAMPOENA04_CAP_3 findCap3Entities(Cap200Entity miembro,String activid, String codigo) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		
		return (CAMPOENA04_CAP_3)getBean(T_CAP3, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND E23N = ? AND ACTIVID=? ",
				"CODPERSO asc",
				CAMPOENA04_CAP_3.class, c,v,h,n,codigo,activid);			
	}
	
	public CAMPOENA04_CAP_3 findCap3Entities(Cap200Entity miembro,String activid, String codigo, String subcodigo) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		
		return (CAMPOENA04_CAP_3)getBean(T_CAP3, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND E23N = ? AND ACTIVID=? AND E23N1 = ? ",
				"CODPERSO asc",
				CAMPOENA04_CAP_3.class, c,v,h,n,codigo,activid,subcodigo);			
	}
	
	public CAMPOENA04_CAP_2 findCap2Entity(Hogar hogar, String activid,String codperso,String modulo,String norden) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA04_CAP_2) getBean(T_CAP2, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? AND NORDEN=?",
				"CODPERSO asc",
				CAMPOENA04_CAP_2.class, c,v,h,codperso,activid,modulo,norden);
	}
	
	public CAMPOENA04_CAP_4 findCap4Entity(CAMPOENA04_CAP_1 cap1,String e24a) {
		String c = cap1.conglome;
		String v = cap1.vivienda;
		String h = cap1.hogar;
		String cp = cap1.codperso;
		String ac = cap1.activid;
		
		return (CAMPOENA04_CAP_4) getBean(T_CAP4, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND E24A=?",
				"CODPERSO asc",
				CAMPOENA04_CAP_4.class, c,v,h,cp,ac,e24a);
	}
	
	
	
	public CAMPOENA04_CAP_2 findCap2Entity(CAMPOENA04_CAP_1 cap4_1,String modulo,String norden) {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
		
		return (CAMPOENA04_CAP_2) getBean(T_CAP2, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? AND NORDEN=?",
				"CODPERSO asc",
				CAMPOENA04_CAP_2.class, c,v,h,cp,ac,modulo,norden);
	}
	
	public CAMPOENA04_CAP_2 findCap2EntityModulo141516(CAMPOENA04_CAP_1 cap4_1,String modulo) {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
		
		return (CAMPOENA04_CAP_2) getBean(T_CAP2, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? ",
				"CODPERSO asc",
				CAMPOENA04_CAP_2.class, c,v,h,cp,ac,modulo);
	}
	
	public boolean existeCap2Modulos(CAMPOENA04_CAP_1 cap4_1,String... modulos) {
		String condicion = ""; 
		
		String[] var = new String[5 + modulos.length];
		var[0] = cap4_1.conglome;
		var[1] = cap4_1.vivienda;
		var[2] = cap4_1.hogar;
		var[3] = cap4_1.codperso;
		var[4] = cap4_1.activid;
		
		if(modulos.length > 0 ) {
			for(int i = 0 ; i<modulos.length ; i++) {
				condicion = condicion + " MODULO = ? ";
				var[5+i] = modulos[i];
				if(i<modulos.length-1 ) {
				condicion = condicion + " OR ";
				}
			}
		}			
				
		return SQLiteUtil.existe(dbh, T_CAP2, "WHERE  CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND ("+condicion+")"
				,var			
			);
	}
	
	public List<CAMPOENA04_CAP_2> findCap20ProductosEntity(CAMPOENA04_CAP_1 cap4_1, String modulo) {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
		List<CAMPOENA04_CAP_2> lista =  getBeans(T_CAP2, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=?", 
				//"P702 ASC, P703 ASC", //cambiando el orden de acuerdo a la observacion 2 - Cap700,Otro,703
				CAMPOENA04_CAP_2.class, 
				c,v,h,cp,ac,modulo);
		/*for(CAMPOENA04_CAP_2 e : lista) {
			e.p702Bean = findCap200Entity(c, v, h, e.p702);
		}*/
		return lista;
	}
	
	public List<CAMPOENA04_CAP_4> findCap50PersonasEntity(CAMPOENA04_CAP_1 cap4_1) {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
		List<CAMPOENA04_CAP_4> lista =  getBeans(T_CAP4, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=?", 
				//"P702 ASC, P703 ASC", //cambiando el orden de acuerdo a la observacion 2 - Cap700,Otro,703
				CAMPOENA04_CAP_4.class, 
				c,v,h,cp,ac);
		/*for(CAMPOENA04_CAP_2 e : lista) {
			e.p702Bean = findCap200Entity(c, v, h, e.p702);
		}*/
		return lista;
	}
	
	
	
	private int findCantidadProductoDetCap20( CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT COUNT(NORDEN) AS N\n"+
				"FROM "+T_CAP2+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac,modulo);
				
		if(n==null)
			return 0;
		return n;
	}
	
	
	public int findCantidadPersonasDetCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT COUNT(E24A) AS N\n"+
				"FROM "+T_CAP4+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
				
		if(n==null)
			return 0;
		return n;
	}
	
	
	public int findCantidadPersonasRemuneradosDetCap50_24a(CAMPOENA04_CAP_1 cap4_1,String e24a) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT COUNT(E24A) AS N\n"+
				"FROM "+T_CAP4+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? And E24G > 0 And E24A <> '"+e24a+"' \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
				
		if(n==null)
			return 0;
		return n;
	}
	
	public int findCantidadPersonasNoRemuneradosDetCap50_24a(CAMPOENA04_CAP_1 cap4_1,String e24a) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT COUNT(E24A) AS N\n"+
				"FROM "+T_CAP4+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? And E24G = 0 And E24A <> '"+e24a+"' \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
				
		if(n==null)
			return 0;
		return n;
	}
	

	
	private int findMontoTotalProductoDetCap20( CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT SUM(MONTOTOT) AS N\n"+
				"FROM "+T_CAP2+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac,modulo);
				
		if(n==null)
			return 0;
		return n;
	}
	
	
	private int findMontoTotalProductosDetCap50_24a( CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT SUM(E24G) AS N\n"+
				"FROM "+T_CAP4+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
				
		if(n==null)
			return 0;
		return n;
	}
	
	public int findMontoTotalProductosCap50_23( CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT SUM(E23GG) AS N\n"+
				"FROM "+T_CAP3+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? " +"\n"+
				" AND E23GG <> '' AND E23GG <> '999999' AND E23N1 <> '00' " +"\n"+ //AND E23A = 1 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
				
		if(n==null)
			return 0;
		return n;
	}
	
	
	public int findMontoTotalProductosCap50_24( CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
				
		String sql = "SELECT SUM(E24G) AS N\n"+
				"FROM "+T_CAP4+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? " +"\n"+
				" AND E24G <> '' AND E24G <> '999999' " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
				
		if(n==null)
			return 0;
		return n;
	}
	
	public String findSiguienteNumeroC50_23(Hogar hogar, String codigo, String preg, String cap, String codPerso, String actividad) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = preg;
		
		String sql = "SELECT CAST("+codigo+" AS INTEGER) AS N \n"+
				" FROM CAMPOENA04_CAP_"+cap+ "\n"+
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND E23N=? AND CODPERSO=? AND ACTIVID=? \n"+ 
				" ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p,codPerso,actividad);
		
		if(n==null)
			return "01";
		return NumberUtil.intToString(n+1, 2);
	}
	
	public void eliminar23AOtros(Hogar hogar, String E23N, String E23N1, String Pregunta, String codPerso, String actividad) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_INGRESOS+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? AND ACTIVID=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, E23N1, codPerso, actividad);
		
		sql = "delete from "+T_CAP3+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND E23N=? AND E23N1=? AND CODPERSO=? AND ACTIVID=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,E23N, E23N1, codPerso, actividad);
	}
	
	public void eliminar23AOtrosAll(Hogar hogar, String E23N, String E23N1, String Pregunta , String Pregunta2, String Ocurrencia, String codPerso, String actividad) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_INGRESOS+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND CODPERSO=? AND ACTIVID=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, codPerso, actividad);
		
		sql = "delete from "+T_OTROS_INGRESOS+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=? AND CODPERSO=? AND ACTIVID=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia, codPerso, actividad);
		
		sql = "delete from "+T_CAP3+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND E23N=? AND E23N1<>? AND CODPERSO=? AND ACTIVID=? ";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,E23N, E23N1, codPerso, actividad);
	}
	
	public List<Otros23A> findCap3ListOtros(Hogar hogar, String pregunta, String P609N, String codigo, String codPerso, String actividad) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros23A> lista = new ArrayList<Otros23A>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.e23n, o.e23n1, o.e23a, o.e23gg \n" +				
				" FROM campoena04_otros p inner join campoena04_cap_3 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.e23N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.e23N=? AND o.activid =  p.activid and o.codperso = p.codperso) \n"+
				" WHERE o.e23n1<>? AND o.CODPERSO=? AND o.ACTIVID=? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";
		
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros23A r = new Otros23A();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.e23n = SQLiteUtil.getString(obj, "E23N");
				r.e23n1 = SQLiteUtil.getString(obj, "E23N1");
				r.e23a = SQLiteUtil.getString(obj, "E23A");
				r.e23gg = SQLiteUtil.getInteger(obj, "E23GG");
				lista.add(r);
			}
		},pregunta, P609N, codigo, codPerso, actividad,c,v,h);
		
		return lista;
	}

	
	
	private String findSiguienteNumeroProductoCap20( CAMPOENA04_CAP_1 cap4_1, String nombreTabla, String columnaCodigo,String modulo) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
		String sql = "SELECT CAST("+columnaCodigo+" AS INTEGER) AS N\n"+
				"FROM "+nombreTabla+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac,modulo);
		
		
		if(n==null)
			return "1";
		return NumberUtil.intToString(n+1,1);
	}
	
	private String findSiguienteNumeroPersonaCap50_24a(CAMPOENA04_CAP_1 cap4_1, String nombreTabla, String columnaCodigo) throws SQLException {
		String c = cap4_1.conglome;
		String v = cap4_1.vivienda;
		String h = cap4_1.hogar;
		String cp = cap4_1.codperso;
		String ac = cap4_1.activid;
		String sql = "SELECT CAST("+columnaCodigo+" AS INTEGER) AS N\n"+
				"FROM "+nombreTabla+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? " +"\n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,ac);
		
		
		if(n==null)
			return "1";
		return NumberUtil.intToString(n+1,1);
	}
	
	
	
	public int findCantidadProductoCap20(CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {		
		return findCantidadProductoDetCap20(cap4_1,modulo);
	}
	
	
	public int findCantidadPersonasCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {		
		return findCantidadPersonasDetCap50_24a(cap4_1);
	}
	
	
	public int findMontoTotalProductoCap20(CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {		
		return findMontoTotalProductoDetCap20(cap4_1,modulo);
	}			
	
	public int findMontoTotalProductosCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {		
		return findMontoTotalProductosDetCap50_24a(cap4_1);
	}		
	
	
	public String findSiguienteNumeroProductoCap20(CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {		
		return findSiguienteNumeroProductoCap20(cap4_1,T_CAP2,"NORDEN",modulo);
	}
	
	public String findSiguienteNumeroPersonaCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {		
		return findSiguienteNumeroPersonaCap50_24a(cap4_1,T_CAP4,"E24A");
	}		
	
	public void eliminarCap20ProductoDetalle(CAMPOENA04_CAP_2 cap4_2) throws Exception {
		eliminarCap20Producto(cap4_2);	
	}
	
	public void eliminarCap50PersonaDetalle(CAMPOENA04_CAP_4 cap4_4) throws Exception {
		eliminarCap50Persona(cap4_4);	
	}
	
	
	private void eliminarCap20Producto(CAMPOENA04_CAP_2 cap4_2) throws Exception {
			String c = cap4_2.conglome;
			String v = cap4_2.vivienda;
			String h = cap4_2.hogar;
			String cp = cap4_2.codperso;
			String ac = cap4_2.activid;
			String mo = cap4_2.modulo;
			String no = cap4_2.norden;
				
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", c);
			r.agregar("VIVIENDA", v);
			r.agregar("HOGAR", h);
			r.agregar("CODPERSO", cp);
			r.agregar("ACTIVID", ac);
			r.agregar("MODULO", mo);
			r.agregar("NORDEN", no);
		    
			SQLiteUtil.delete(dbh, T_CAP2, r);

			Cap200Entity miembro = new Cap200Entity();
			miembro.conglome=c;
			miembro.vivienda=v;
			miembro.hogar=h;
			miembro.p201=cp;
			deleteCalculos(miembro, ac, mo, Integer.valueOf(no));
		
			int n = Integer.parseInt(no);
			List<CAMPOENA04_CAP_2> lista =  getBeans(T_CAP2, 
					"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=? AND MODULO=? ", 
					"NORDEN ASC",
					CAMPOENA04_CAP_2.class, 
					c,v,h,cp,ac,mo);
			
			int n_anterior = 0;
			for(CAMPOENA04_CAP_2 e : lista) {
				int ne = Integer.parseInt(e.getNorden());
				if(ne>n) {
					r.agregar("NORDEN", e.getNorden());
					
					RegistroImpl reg = new RegistroImpl();
					n_anterior++;
					reg.agregar("NORDEN", NumberUtil.intToString(n_anterior, 1));
					update(T_CAP2,reg,r);
				}
				else {
					n_anterior = ne;
				}
				
			}
		}
	
	public void eliminarCap4DetalleCalculo() throws Exception {
		//String sql = "DELETE FROM CAMPOENA04_DETALLECALCULO X WHERE NOT EXISTS ( SELECT 1 FROM "+T_CAP2+" WHERE CONGLOME = X.CONGLOME AND VIVIENDA = X.VIVIENDA AND HOGAR = X.HOGAR AND CODPERSO = X.CODPERSO AND ACTIVID = X.ACTIVID AND MODULO = X.MODULO AND NORDEN=X.NORDEN);";
		String sql = "DELETE  FROM CAMPOENA04_DETALLECALCULO  WHERE NOT EXISTS( SELECT * FROM CAMPOENA04_CAP_2 WHERE CONGLOME = CAMPOENA04_DETALLECALCULO.CONGLOME AND VIVIENDA = CAMPOENA04_DETALLECALCULO.VIVIENDA AND HOGAR =CAMPOENA04_DETALLECALCULO.HOGAR AND CODPERSO = CAMPOENA04_DETALLECALCULO.CODPERSO AND ACTIVID = CAMPOENA04_DETALLECALCULO.ACTIVID AND MODULO = CAMPOENA04_DETALLECALCULO.MODULO AND NORDEN=CAMPOENA04_DETALLECALCULO.NORDEN);";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminarCap4DetalleCalculoX() throws SQLException {
		String sql = "DELETE FROM CAMPOENA04_DETALLECALCULO AS X WHERE NOT EXISTS ( SELECT 1 FROM CAMPOENA04_CAP_2 WHERE CONGLOME = X.CONGLOME AND VIVIENDA = X.VIVIENDA AND HOGAR = X.HOGAR AND CODPERSO = X.CODPERSO AND ACTIVID = X.ACTIVID AND MODULO = X.MODULO AND NORDEN=X.NORDEN);";

		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		});
				
		
	}
	
	
	private void eliminarCap50Persona(CAMPOENA04_CAP_4 cap4_4) throws Exception {
		String c = cap4_4.conglome;
		String v = cap4_4.vivienda;
		String h = cap4_4.hogar;
		String cp = cap4_4.codperso;
		String ac = cap4_4.activid;
		String no = cap4_4.e24a;
			
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", cp);
		r.agregar("ACTIVID", ac);
		r.agregar("E24A", no);
	    
		SQLiteUtil.delete(dbh, T_CAP4, r);		
	
		int n = Integer.parseInt(no);
		List<CAMPOENA04_CAP_4> lista =  getBeans(T_CAP4, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ACTIVID=?  ", 
				"E24A ASC",
				CAMPOENA04_CAP_4.class, 
				c,v,h,cp,ac);
		
		int n_anterior = 0;
		for(CAMPOENA04_CAP_4 e : lista) {
			int ne = Integer.parseInt(e.getE24a());
			if(ne>n) {
				r.agregar("E24A", e.getE24a());
				
				RegistroImpl reg = new RegistroImpl();
				n_anterior++;
				reg.agregar("E24A", NumberUtil.intToString(n_anterior, 2));
				update(T_CAP4,reg,r);
			}
			else {
				n_anterior = ne;
			}
			
		}
	}
	
	
	
	
	public void eliminarCap20Modulo(CAMPOENA04_CAP_1 cap4_1, String... modulos) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap4_1.conglome);
		r.agregar("VIVIENDA", cap4_1.vivienda);
		r.agregar("HOGAR", cap4_1.hogar);
		r.agregar("CODPERSO", cap4_1.codperso);
		r.agregar("ACTIVID", cap4_1.activid);
		
		if(modulos.length > 0 ) {
			for(int i = 0 ; i<modulos.length ; i++) {
				r.agregar("MODULO", modulos[i]);
				List<CAMPOENA04_CAP_2> lista = findCap20ProductosEntity(cap4_1, modulos[i]);
				for(CAMPOENA04_CAP_2 cap2:lista) {
					r.agregar("NORDEN", cap2.norden);
					SQLiteUtil.delete(dbh, T_CAP2, r);
					
					//SQLiteUtil.delete(dbh, T_CALCULO, r);//no usar esto, porque sale error debido a CODOP=null
					
					Cap200Entity miembro = new Cap200Entity();
					miembro.conglome=cap4_1.conglome;
					miembro.vivienda=cap4_1.vivienda;
					miembro.hogar=cap4_1.hogar;
					miembro.p201=cap4_1.codperso;
					deleteCalculos(miembro, cap4_1.activid, modulos[i], Integer.valueOf(cap2.norden));
				}
			}
		}	
		
	}
	
	public void eliminarCap50Modulo24(CAMPOENA04_CAP_1 cap4_1) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap4_1.conglome);
		r.agregar("VIVIENDA", cap4_1.vivienda);
		r.agregar("HOGAR", cap4_1.hogar);
		r.agregar("CODPERSO", cap4_1.codperso);
		r.agregar("ACTIVID", cap4_1.activid);
		
		List<CAMPOENA04_CAP_4> cap50_4 =  findCap50PersonasEntity(cap4_1);
		
		if(cap50_4.size() > 0 ) {			
			for(CAMPOENA04_CAP_4 cp4 : cap50_4) {
				r.agregar("E24A", cp4.e24a);				
				SQLiteUtil.delete(dbh, T_CAP4, r);
			}
		}	
		
	}
	
	public void eliminarCap10(CAMPOENA04_CAP_1 cap4_1) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap4_1.conglome);
		r.agregar("VIVIENDA", cap4_1.vivienda);
		r.agregar("HOGAR", cap4_1.hogar);
		r.agregar("CODPERSO", cap4_1.codperso);
		r.agregar("ACTIVID", cap4_1.activid);
		
		SQLiteUtil.delete(dbh, T_CAP1, r);
		
	}
	
	public void actualizaCap10LimpiaCampos(CAMPOENA04_CAP_1 cap4_1, String... campos) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap4_1.conglome);
		r.agregar("VIVIENDA", cap4_1.vivienda);
		r.agregar("HOGAR", cap4_1.hogar);
		r.agregar("CODPERSO", cap4_1.codperso);
		r.agregar("ACTIVID", cap4_1.activid);
		
		if(campos.length > 0 ) {
			for(int i = 0 ; i<campos.length ; i++) {
				r.agregar(campos[i], "");
			}
		}	
		guardarCap10(r);
	}
			
    
	public List<CAMPOENA04_FECHAVISITA> findFechaVisitaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_FECHAVISITA,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_FECHAVISITA.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA04_OBSERVACION> findObservacionesEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_OBSERVACIONES,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_OBSERVACION.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA04_OTROS> findOtrosIngresosEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_OTROS_INGRESOS,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_OTROS.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA04_CAP_1> findCap1EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP1,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_CAP_1.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CAMPOENA04_DETALLECALCULO> findDetalleCalculoEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CALCULO,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_DETALLECALCULO.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA04_CAP_2> findCap2EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_CAP_2.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA04_CAP_3> findCap3EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP3,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_CAP_3.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA04_CAP_4> findCap4EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP4,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA04_CAP_4.class,
				v.conglome,
				v.vivienda);
	}
	
	public String findDescripcionOtrosIngresosById(CAMPOENA04_CAP_1 cap1,
			String pregunta, String ocurrencia) throws SQLException {
		if(cap1==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap1.conglome);
		r.agregar("VIVIENDA", cap1.vivienda);
		r.agregar("HOGAR", cap1.hogar);
		r.agregar("CODPERSO", cap1.codperso);
		r.agregar("ACTIVID", cap1.activid);
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		return SQLiteUtil.findValorByColumna(dbh, "DESCRIPCION", T_OTROS_INGRESOS, r);
	}

	public void guardarOtrosIngreso(CAMPOENA04_CAP_1 cap1, String pregunta,
			String ocurrencia, String descripcion) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap1.conglome);
		r.agregar("VIVIENDA", cap1.vivienda);
		r.agregar("HOGAR", cap1.hogar);
		r.agregar("CODPERSO", cap1.codperso);
		r.agregar("ACTIVID", cap1.activid);
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		r.agregar("DESCRIPCION", descripcion);
		enahoDao.saveOrUpdateConVisita(T_OTROS_INGRESOS, r,true);
	}


	public void insertarCalculos(Cap200Entity miembro, String activid, String modulo, Integer orden, Integer codOp,Double cantidad,Double valoruni,String frecuencia)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		String activ = activid;
//		String  mod = modulo;
		int ord = orden;
		int codop = codOp;
		
		String sql = "Insert Into "+T_CALCULO+" (CONGLOME,VIVIENDA,HOGAR,CODPERSO,ACTIVID,MODULO,NORDEN,CODOP,CANTIDAD,VALORUNI,FRECUENCIA) Values ('"+c+"','"+v+"','"+h+"','"+cp+"','"+activ+"','"+modulo+"',"+ord+","+codop+","+cantidad+","+valoruni+",'"+frecuencia+"')";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	
	public void deleteCalculos(Cap200Entity miembro, String activid, String modulo, Integer orden)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
//		String act = activid;
//		String mod = modulo;
		int ord = orden;
		
		String sql = "Delete From "+T_CALCULO+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND ACTIVID = '"+activid+"' AND MODULO = '"+modulo+"' and rtrim(ltrim(NORDEN))='"+ord+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void deleteCalculosModulo(Cap200Entity miembro, String activid, String modulo)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
//		String act = activid;
//		String mod = modulo;
		
		String sql = "Delete From "+T_CALCULO+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND ACTIVID = '"+activid+"' AND MODULO = '"+modulo+"' ";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public List<CAMPOENA04_DETALLECALCULO> findDetalleCalculo(Cap200Entity miembro, String activid, String modulo, String orden)  {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		

		List<CAMPOENA04_DETALLECALCULO> lista = getBeans(T_CALCULO,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO =? AND ACTIVID=? AND MODULO=? AND NORDEN=?",
				"CODOP ASC",
				CAMPOENA04_DETALLECALCULO.class,
				c, v, h, p, activid, modulo, orden.toString());
		return lista; 
	}
	
	
	public void limpiarObservacion(Cap200Entity miembro,String act) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
				
		String sql = "delete from "+T_OBSERVACIONES+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and activid = '"+act+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiarOtros(Cap200Entity miembro, String act)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;

		
		String sql = "Delete From "+T_OTROS_INGRESOS+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND activid = '"+act+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public Integer countCap10(Cap200Entity miembro,String act) throws SQLException {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA04_CAP_1 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND ACTIVID = '"+act+"'";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		if(n==null)
			return 0;
		return n;
	}

//	public static void eliminarTablas(SQLiteDatabase db, DeleteSql delete) {
//		db.execSQL(delete.getSql(T_FECHAVISITA));
//		db.execSQL(delete.getSql(T_OBSERVACIONES));
//		db.execSQL(delete.getSql(T_OTROS_INGRESOS));
//		db.execSQL(delete.getSql(T_CAP1));
//		db.execSQL(delete.getSql(T_CAP2));
//		db.execSQL(delete.getSql(T_CAP3));
//		db.execSQL(delete.getSql(T_CAP4));
//		db.execSQL(delete.getSql(T_CALCULO));
//	}
}
