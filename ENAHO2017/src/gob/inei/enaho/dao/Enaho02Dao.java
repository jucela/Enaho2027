package gob.inei.enaho.dao;

import gob.inei.enaho.dao.composicion.EnahoDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;   // 06/07/2024
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2300;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2400;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2500;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2600;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2700;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.CAMPOENA02_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA02_NOTA;
import gob.inei.enaho.model.entity.CAMPOENA02_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA02_OTROS;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODSUBPRO;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODUCTO;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.HojaControl2000;
import gob.inei.enaho.model.entity.ProductoE02_601;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.ProductoForestal;
import gob.inei.enaho.model.entity.ProductoPecuario;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.NumberUtil;
import util.StringUtil;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import util.www.sql.WhereSql;
import android.database.Cursor;

public class Enaho02Dao 
extends SQLiteWithoutIdDao {

	public static final String T_FECHAVISITA01 = "CAMPOENA01_FECHAVISITA";
	public static final String T_FECHAVISITA = "CAMPOENA02_FECHAVISITA";
//	public static final String T_NOTA = "CAMPOENA02_NOTA";
	public static final String T_OBSERVACION = "CAMPOENA02_OBSERVACION";
	public static final String T_OTROS = "CAMPOENA02_OTROS";
	
	public static final String T_CAP2000 = "CAMPOENA02_CAP_2000";
	public static final String T_CAP2000A = "CAMPOENA02_CAP_2000A";
	public static final String T_CAP2100 = "CAMPOENA02_CAP_2100";
	public static final String T_CAP2200 = "CAMPOENA02_CAP_2200";
	public static final String T_CAP2300 = "CAMPOENA02_CAP_2300";
	public static final String T_CAP2400 = "CAMPOENA02_CAP_2400";
	public static final String T_CAP2500 = "CAMPOENA02_CAP_2500";
	public static final String T_CAP2600 = "CAMPOENA02_CAP_2600";
	public static final String T_CAP2700 = "CAMPOENA02_CAP_2700";
	public static final String T_PRODUCTO = "CAMPOENA02_PRODUCTO";
	public static final String T_CALCULO = "CAMPOENA02_DETALLECALCULO";
	public static final String T_CAP2600_SUBPROD = "CAMPOENA02_PRODSUBPRO";
	public static final String T_PRODUCTOE02_601 = "PRODUCTO_E02_601";
	public static final String T_CAP601 = "CAMPOENA01_CAP_601";
	public static final String T_PRODUCTO601 = "PRODUCTO";
	

	private final EnahoDao enahoDao;
	
	public Enaho02Dao(MyDatabaseHelper dbh, HogarDao hogarDao) {
		super(dbh);
		enahoDao = new EnahoDao(this,hogarDao);
	}

	public void guardarCap2000(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2000, reg,true);
	}
	
	public void guardarCap2000A(RegistroImpl reg)  throws SQLException {
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2000A, reg,true);
	}
	
	public void guardarOrderCap2000A(RegistroImpl reg)  throws SQLException {
		// TODO Auto-generated method stub
		
		enahoDao.saveOrUpdateConVisita(T_CAP2000A, reg,true);
	}
	
	public void guardarCap2100(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2100, reg,true);
	}
	
	public void insertarCalculos(Cap200Entity miembro, String capitulo, String codprod, Integer pregunta, Integer codOp, Double cant, Double valor)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		String cap = capitulo;
		Integer p = pregunta;
		
		String sql = "Insert Into "+T_CALCULO+" (CONGLOME,VIVIENDA,HOGAR,CODPERSO,CAPITULO,CODPROD, PREGUNTA,CODOP,CANTIDAD,VALORUNI) Values ('"+c+"','"+v+"','"+h+"','"+cp+"','"+cap+"','"+codprod+"',"+p+","+codOp+","+cant+","+valor+")";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void insertarCalculos(Cap200Entity miembro, String capitulo, String codprod, Integer pregunta, Integer codOp, Integer trab, Integer dia, Integer pagodia, Double pagoespecie)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		String cap = capitulo;
		Integer p = pregunta;
		
		String sql = "Insert Into "+T_CALCULO+" (CONGLOME,VIVIENDA,HOGAR,CODPERSO,CAPITULO,CODPROD, PREGUNTA,CODOP,TRABAJADOR,DIA,PAGOXDIA,PESPECIE) Values ('"+c+"','"+v+"','"+h+"','"+cp+"','"+cap+"','"+codprod+"',"+p+","+codOp+","+trab+","+dia+","+pagodia+","+pagoespecie+")";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void insertarCalculos(Cap200Entity miembro, String capitulo, String codprod, Integer pregunta, Integer codOp, Double cantlechedia, Double cantlechemes,Double cantlechesem, Double cantquesodia, Double cantquesomes,Double cantquesosem, Double cantmanteqdia, Double cantmanteqmes,Double cantmanteqsem)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		String cap = capitulo;
		Integer p = pregunta;
		
		String sql = "Insert Into "+T_CALCULO+" (CONGLOME,VIVIENDA,HOGAR,CODPERSO,CAPITULO,CODPROD, PREGUNTA,CODOP,CANLECHEDIA,CANLECHEMES,CANLECHESEM,CANQUESODIA,CANQUESOMES,CANQUESOSEM,CANMANTEQDIA,CANMANTEQMES,CANMANTEQSEM) Values ('"+c+"','"+v+"','"+h+"','"+cp+"','"+cap+"','"+codprod+"',"+p+","+codOp+","+cantlechedia+","+cantlechemes+","+cantlechesem+","+cantquesodia+","+cantquesomes+","+cantquesosem+","+cantmanteqdia+","+cantmanteqmes+","+cantmanteqsem+")";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	
	public void deleteCalculos(Cap200Entity miembro, String capitulo, String codprod, Integer pregunta)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		String cap = capitulo;
		
		String sql = "Delete From "+T_CALCULO+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND CAPITULO = '"+cap+"' AND CODPROD = '"+codprod+"' and PREGUNTA="+pregunta;
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void deleteCalculos(Hogar hogar, String codigoPersona, String capitulo, String codprod)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		String cap = capitulo;
		
		String sql = "Delete From "+T_CALCULO+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND CAPITULO = '"+cap+"' AND CODPROD = '"+codprod+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void deleteCalculos2600(Cap2000Entity cap2000, String codprod)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		String cap = "2600";
		
		
		List<CAMPOENA02_PRODSUBPRO> lista =  findCap2600SubproductosByIdProducto(cap2000, codprod);
		
		for(CAMPOENA02_PRODSUBPRO capsubprod : lista) {
			 
			 String sql = "Delete From "+T_CALCULO+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND CAPITULO = '"+cap+"' AND CODPROD = '"+capsubprod.orden+"'";
			 SQLiteUtil.executeUpdate(dbh, sql);
		}
	}
	
	public void updateOrdenCalculos(Hogar hogar, String codigoPersona, String capitulo, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		String cap = capitulo;
		//String nuevoCambio=NumberUtil.intToString(icambio-1, 2);
		//String cambio=NumberUtil.intToString(icambio, 2);
		String nuevoCambio= String.valueOf(icambio-1);
		String cambio=      String.valueOf(icambio);
		
		String sql2 = "UPDATE "+T_CALCULO+" SET CODPROD = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND CAPITULO=? AND CODPROD=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql2, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, cp, cap,cambio);
	}
	
	public void updateOrdenCalculos(Hogar hogar, String codigoPersona, String capitulo, Integer nuevoValor, Integer valor)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		String cap = capitulo;
		
		String nuevoCambio=NumberUtil.intToString(nuevoValor, 2);
		String cambio=NumberUtil.intToString(valor, 2);
		
		String sql2 = "UPDATE "+T_CALCULO+" SET CODPROD = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND CAPITULO=? AND CODPROD=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql2, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, cp, cap,cambio);
	}
	
	public void updateOrdenCalculos2(Hogar hogar, String codigoPersona, String capitulo, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		String cap = capitulo;
		
		String nuevoCambio=NumberUtil.intToString(icambio-1, 2);
		String cambio=NumberUtil.intToString(icambio, 2);
		//String nuevoCambio= String.valueOf(icambio-1);
		//String cambio=      String.valueOf(icambio);
		
		String sql2 = "UPDATE "+T_CALCULO+" SET CODPROD = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND CAPITULO=? AND CODPROD=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql2, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, cp, cap,cambio);
	}
	
	public void updateOrdenOtros(Hogar hogar, String codigoPersona, String capitulo, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		String cap = capitulo;
		//String nuevoCambio=NumberUtil.intToString(icambio-1, 2);
		//String cambio=NumberUtil.intToString(icambio, 2);
		String nuevoCambio= String.valueOf(icambio-1);
		String cambio=      String.valueOf(icambio);
		
		String sql2 = "UPDATE "+T_OTROS+" SET OCURRENCIA = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PREGUNTA=? AND OCURRENCIA=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql2, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, cp, cap,cambio);
	}
	
	public void deleteOtros(Hogar hogar, String codigoPersona, String pregunta, String ocurrencia)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		String preg = pregunta;
		
		String sql = "Delete From "+T_OTROS+" WHERE conglome = '"+c+"' AND vivienda = '"+v+"' AND hogar = '"+h+"' AND codperso = '"+cp+"' AND PREGUNTA = '"+preg+"' AND OCURRENCIA = '"+ocurrencia+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiarOtros(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_OTROS+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public List<CAMPOENA02_DETALLECALCULO> findDetalleCalculo(Cap200Entity miembro, String capitulo, String codProd, Integer pregunta)  {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		String cap = capitulo;

		List<CAMPOENA02_DETALLECALCULO> lista = getBeans(T_CALCULO,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO =? AND CAPITULO=? AND CODPROD=? AND PREGUNTA=?",
				"CODOP ASC",
				CAMPOENA02_DETALLECALCULO.class,
				c, v, h, p, cap, codProd, pregunta.toString());
		return lista; 
	}
	
	
	
	public void guardarCap2200(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2200, reg,true);
	}
	
	public void guardarCap2300(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2300, reg,true);
	}
	
	public void guardarCap2400(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2400, reg,true);
	}
	
	public void guardarCap2500(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2500, reg,true);
	}
	
	public void guardarCap2600(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2600, reg,true);
	}
	
	public void guardarCap2600SubProd(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2600_SUBPROD, reg,true);
	}	
	
	public void guardarCap2700(RegistroImpl reg) throws SQLException{
		// TODO Auto-generated method stub
		enahoDao.saveOrUpdateConVisita(T_CAP2700, reg,true);
	}
	
	public CAMPOENA02_OBSERVACION findObservacionesEntityById(CAMPOENA02_OBSERVACION e) {
		return (CAMPOENA02_OBSERVACION) getBean(T_OBSERVACION, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?  AND CODPERSO=? AND PREGUNTA=? AND OCURRENCIA=?", 
				CAMPOENA02_OBSERVACION.class, 
				e.conglome, e.vivienda, e.hogar, e.codperso, e.pregunta, e.ocurrencia);
	}
	
	public void guardarObservaciones(CAMPOENA02_OBSERVACION e) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_OBSERVACION, e, new String[]{"descripcion"},true);
	}
	
	public String findInformanteCap2000(Cap200Entity miembro)  throws SQLException{
		// TODO Auto-generated method stub
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "CODINFOR", T_CAP2000, r);
	}
	
	public Cap2000Entity findCap2000Entity(Cap200Entity miembro) {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (Cap2000Entity) getBean(T_CAP2000,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO asc",
				Cap2000Entity.class, c,v,h,n);
	}
	
	public void limpiar2000(Cap200Entity miembro) throws Exception {
		
		/*RegistroImpl reg =  new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		
		//SQLiteUtil.delete(dbh, T_CAP2000, reg);
		
		reg.agregar("p20002c",null);

		reg.agregar("COMPLETO","1");
		enahoDao.saveOrUpdateConVisita(T_CAP2000, reg);*/
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2000+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
		
		sql = "delete from "+T_CALCULO+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void actualizarP20002C(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "UPDATE "+T_CAP2000+" SET P20002C = null \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, cp);
	}
	
	public void limpiar2000A(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2000A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public void limpiarDetalleCalculo(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CALCULO+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiarFechaVisita(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_FECHAVISITA+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiarObservacion(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_OBSERVACION+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiarDetalleCalculoxCap(Cap200Entity miembro, String capitulo) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CALCULO+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' AND CAPITULO = '"+capitulo+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public void limpiar2100(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2100+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiar2200(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2200+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiar2300(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2300+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiar2400(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2400+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiar2500(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2500+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiar2600(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;

		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", cp);
		String sql0 = "delete from "+T_CAP2600+" where conglome = '" + c + "' and vivienda = '" + v + "' and hogar = '" + h + "' and codperso = '" + cp +"' " ;
		SQLiteUtil.executeUpdate(dbh, sql0);
		
		//SQLiteUtil.delete(dbh, T_CAP2600, r);
		
		RegistroImpl r2 = new RegistroImpl();
		r2.agregar("CONGLOME", c);
		r2.agregar("VIVIENDA", v);
		r2.agregar("HOGAR", h);
		r2.agregar("CODPERSO", cp);
		r2.agregar("CAPITULO", "2600");
		
		String sql = "delete from "+T_CAP2600_SUBPROD+" where conglome = '" + c + "' and vivienda = '" + v + "' and hogar = '" + h + "' and codperso = '" + cp + "' and capitulo='2600'" ;
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void limpiar2700(Cap200Entity miembro) throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2700+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public CAMPOENA02_CAP_2100 findCap2100Entity(Cap200Entity miembro) {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (CAMPOENA02_CAP_2100) getBean(T_CAP2100,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO asc",
				CAMPOENA02_CAP_2100.class, c,v,h,n);
	}
	
	public CAMPOENA02_CAP_2200 findCap2200Entity(Cap200Entity miembro) {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (CAMPOENA02_CAP_2200) getBean(T_CAP2200,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO asc",
				CAMPOENA02_CAP_2200.class, c,v,h,n);
	}
	
	public CAMPOENA02_CAP_2700 findCap2700Entity(Cap200Entity miembro) {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String n = miembro.p201;
		return (CAMPOENA02_CAP_2700) getBean(T_CAP2700,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"CODPERSO asc",
				CAMPOENA02_CAP_2700.class, c,v,h,n);
	}
	
	
	public String findDescripcionSuperficie1ById(Cap200Entity miembro,
			String pregunta)  throws SQLException{
		// TODO Auto-generated method stub
		if(miembro==null)
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		r.agregar("PREGUNTA", pregunta);

		return SQLiteUtil.findValorByColumna(dbh, "P20002B1", T_CAP2000, r);
	}
	public Cap2000Entity findCap2000(Hogar hogar, String p201) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (Cap2000Entity) getBean(T_CAP2000, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				Cap2000Entity.class, c,v,h,p201);
	}
	
	public Cap2000Entity findCap2000(Cap200Entity miembro) {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		
		return (Cap2000Entity) getBean(T_CAP2000, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				Cap2000Entity.class, c,v,h,miembro.p201);
	}

	public List<CAMPOENA02_FECHAVISITA> findFechaVisitaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_FECHAVISITA,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_FECHAVISITA.class,
				v.conglome,
				v.vivienda);
	}
	
	public CAMPOENA02_FECHAVISITA findFechaVisitaEntityByHogar(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		return (CAMPOENA02_FECHAVISITA) getBean(T_FECHAVISITA,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? ",
				CAMPOENA02_FECHAVISITA.class,
				c,v,h,cp);
	}

//	public List<CAMPOENA02_NOTA> findNotaEntityByVivienda(ViviendaEntity v) {
//		// TODO Auto-generated method stub
//		return this.getBeans(T_NOTA,
//				"CONGLOME=? AND VIVIENDA=?",
//				CAMPOENA02_NOTA.class,
//				v.conglome,
//				v.vivienda);
//	}

	public List<CAMPOENA02_OBSERVACION> findObservacionEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_OBSERVACION,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_OBSERVACION.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2000> findCap2000EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2000,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2000.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2000A> findCap2000AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2000A,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2000A.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2100> findCap2100EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2100,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2100.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2200> findCap2200EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2200,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2200.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2300> findCap2300EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2300,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2300.class,
				v.conglome,
				v.vivienda);
	}


	public List<CAMPOENA02_CAP_2500> findCap2500EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2500,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2500.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CAMPOENA02_PRODSUBPRO> findCap2600SubProductoEntityByVivienda(
			ViviendaEntity v) {
		return this.getBeans(T_CAP2600_SUBPROD,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_PRODSUBPRO.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2700> findCap2700EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2700,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2700.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2400> findCap2400EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2400,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2400.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_CAP_2600> findCap2600EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP2600,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_CAP_2600.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA02_OTROS> findOtrosEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_OTROS,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_OTROS.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CAMPOENA02_DETALLECALCULO> findDetalleCalculoEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CALCULO,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA02_DETALLECALCULO.class,
				v.conglome,
				v.vivienda);
	}

	
	public RegistroImpl findCap2000AByHogar(Hogar hogar, String p201, String p117, List<String> columnas) throws SQLException {
		Map<String,String> valores = new HashMap<String, String>();
		valores.put("CODPERSO", p201);
		valores.put("P2005A", p117);
		return findRegistroByHogar(T_CAP2000A, hogar, valores, columnas);
	}
	
	private RegistroImpl findRegistroByHogar(
			String nombreTabla, 
			String conglomerado, String vivienda, String hogar, 
			Map<String,String> valoresClaveAdicionales, 
			final List<String> columnas) throws SQLException {
		final RegistroImpl r = new RegistroImpl();
		
		WhereSql w = new WhereSql();
		w.and("CONGLOME=", conglomerado);
		w.and("VIVIENDA=", vivienda);
		w.and("HOGAR=", hogar);
		
		if(valoresClaveAdicionales!=null) {
			for(Map.Entry<String, String> e: valoresClaveAdicionales.entrySet()) {
				w.and(e.getKey()+"=", e.getValue());
			}
		}
		
		String sql = "select * from "+nombreTabla + w.getSql();
		SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				for(String col : columnas) {
					r.agregar(col, SQLiteUtil.getString(cr, col));
				}
				return null;
			}
		});
		
		return r;
	}
	
	private RegistroImpl findRegistroByHogar(
			String nombreTabla, 
			Hogar hogar, 
			Map<String,String> valoresClaveAdicionales, 
			final List<String> columnas) throws SQLException {
		
		return findRegistroByHogar(nombreTabla
				,hogar.getVivienda().getConglomerado().getCodigo()
				,hogar.getVivienda().getCodigo()
				,hogar.getCodigoString()
				,valoresClaveAdicionales
				,columnas
				);
	}

	public void eliminarCap2000APersonaHogar(Hogar hogar, String codigoPersona, String p2005a)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("P2005A", p2005a);
		
		SQLiteUtil.delete(dbh, T_CAP2000A, r);
		
	}
	
	public void EliminarCap2000(Cap200Entity miembro)   throws Exception {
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
		
		SQLiteUtil.delete(dbh, T_CAP2000, r);
		SQLiteUtil.delete(dbh, T_CALCULO, r);
	}
	
	public void EliminarCap2000APropia(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2000A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and P2005D = '1'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void EliminarCap2000ANoPropia(Cap200Entity miembro)   throws Exception {
		// TODO Auto-generated method stub
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP2000A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and P2005D <> '1'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminarCap2100PersonaHogar(Hogar hogar, String codigoPersona, String p2100a)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("P2100A", p2100a);
		
		SQLiteUtil.delete(dbh, T_CAP2100, r);

	}
	
	public void updateOrdenarCap2100PersonaHogar(Hogar hogar, String codigoPersona, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String nuevoCambio= String.valueOf(icambio-1);
		String cambio=      String.valueOf(icambio);
		
		String sql = "UPDATE "+T_CAP2100+" SET P2100A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2100A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2200PersonaHogar(Hogar hogar, String codigoPersona, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String nuevoCambio= String.valueOf(icambio-1);
		String cambio=      String.valueOf(icambio);
		
		String sql = "UPDATE "+T_CAP2200+" SET P2200A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2200A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2300PersonaHogar(Hogar hogar, String codigoPersona, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String nuevoCambio= String.valueOf(icambio-1);
		String cambio=      String.valueOf(icambio);
		
		String sql = "UPDATE "+T_CAP2300+" SET P2300A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2300A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2500PersonaHogar(Hogar hogar, String codigoPersona, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String nuevoCambio= String.valueOf(icambio-1);
		String cambio=      String.valueOf(icambio);
		
		String sql = "UPDATE "+T_CAP2500+" SET P2500A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2500A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2600PersonaHogar(Hogar hogar, String codigoPersona, Integer icambio)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String nuevoCambio=NumberUtil.intToString(icambio-1, 2);
		String cambio=NumberUtil.intToString(icambio, 2);
		
		//String nuevoCambio= String.valueOf(icambio-1);
		//String cambio=      String.valueOf(icambio);
		
		String sql = "UPDATE "+T_CAP2600+" SET P2600A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2600A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codigoPersona, cambio);
		
		CAMPOENA02_PRODSUBPRO capsubpro = findCap2600SubproductoEntityById(hogar, codigoPersona, cambio);
		
		RegistroImpl r2 = new RegistroImpl();
		r2.agregar("CONGLOME", c);
		r2.agregar("VIVIENDA", v);
		r2.agregar("HOGAR", h);
		r2.agregar("CODPERSO", codigoPersona);
		r2.agregar("CAPITULO", capsubpro.capitulo);
		r2.agregar("ORDEN", capsubpro.orden);
		r2.agregar("PRODUCTO", capsubpro.producto);
		r2.agregar("SUBPRODUCTO", capsubpro.subproducto);
		
		String sql2 = "UPDATE "+T_CAP2600_SUBPROD+" SET ORDEN = '" + nuevoCambio + "' \n"+
					  "WHERE conglome = '" + c + "' and vivienda = '" + v + "' and hogar = '" + h + "' \n"+
					  "and codperso = '" + codigoPersona + "' and capitulo='"+capsubpro.capitulo + "' \n"+
					  "and orden = '" + capsubpro.orden + "'" ;
		SQLiteUtil.executeUpdate(dbh, sql2);
	}
	
	public void updateOrdenarCap2600PersonaHogar(Hogar hogar, String codigoPersona, Integer nuevoValor, Integer valor)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String nuevoCambio=NumberUtil.intToString(nuevoValor, 2);
		String cambio=NumberUtil.intToString(valor, 2);
		
		String sql = "UPDATE "+T_CAP2600+" SET P2600A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2600A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codigoPersona, cambio);
		
		CAMPOENA02_PRODSUBPRO capsubpro = findCap2600SubproductoEntityById(hogar, codigoPersona, cambio);
		
		RegistroImpl r2 = new RegistroImpl();
		r2.agregar("CONGLOME", c);
		r2.agregar("VIVIENDA", v);
		r2.agregar("HOGAR", h);
		r2.agregar("CODPERSO", codigoPersona);
		r2.agregar("CAPITULO", capsubpro.capitulo);
		r2.agregar("ORDEN", capsubpro.orden);
		r2.agregar("PRODUCTO", capsubpro.producto);
		r2.agregar("SUBPRODUCTO", capsubpro.subproducto);
		
		String sql2 = "UPDATE "+T_CAP2600_SUBPROD+" SET ORDEN = '" + nuevoCambio + "' \n"+
					  "WHERE conglome = '" + c + "' and vivienda = '" + v + "' and hogar = '" + h + "' \n"+
					  "and codperso = '" + codigoPersona + "' and capitulo='"+capsubpro.capitulo + "' \n"+
					  "and orden = '" + capsubpro.orden + "'" ;
		SQLiteUtil.executeUpdate(dbh, sql2);
	}
	
	public void eliminarCap2600Producto(Cap2000Entity cap2000, String p2600a)   throws Exception {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", cp);
		r.agregar("P2600A", p2600a);
		
		SQLiteUtil.delete(dbh, T_CAP2600, r);
		
		CAMPOENA02_PRODSUBPRO capsubpro = findCap2600SubproductoEntityById(cap2000, p2600a);
		
		RegistroImpl r2 = new RegistroImpl();
		r2.agregar("CONGLOME", c);
		r2.agregar("VIVIENDA", v);
		r2.agregar("HOGAR", h);
		r2.agregar("CODPERSO", cp);
		r2.agregar("CAPITULO", capsubpro.capitulo);
		r2.agregar("ORDEN", capsubpro.orden);
		r2.agregar("PRODUCTO", capsubpro.producto);
		r2.agregar("SUBPRODUCTO", capsubpro.subproducto);
		
		String sql = "delete from "+T_CAP2600_SUBPROD+" where conglome = '" + c + "' and vivienda = '" + v + "' and hogar = '" + h + "' and codperso = '" + cp + "' and capitulo='"+
		capsubpro.capitulo + "' and orden = '" + capsubpro.orden + "'" ;
		SQLiteUtil.executeUpdate(dbh, sql);
			
	}
	
	public void eliminarCap2600ProductoByPersona(Cap2000Entity cap2000)   throws Exception {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;		
		
		String sql = "delete from "+T_CAP2600+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"'" ;
		SQLiteUtil.executeUpdate(dbh, sql);
		
		eliminarCap2600SubProducto(cap2000);					
	}
	
	public void eliminarCap2600ProductoByProducto(Cap2000Entity cap2000,String codprod)   throws Exception {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;		
		
		List<CAMPOENA02_PRODSUBPRO> lista =  findCap2600SubproductosByIdProducto(cap2000, codprod);
		
		for(CAMPOENA02_PRODSUBPRO capsubprod : lista) {
			String sql = "delete from "+T_CAP2600+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h
					     +"' and codperso = '"+cp+"' and p2600a = '" +capsubprod.orden +"'" ;
			SQLiteUtil.executeUpdate(dbh, sql);
			
			 eliminarCap2600SubProductoByOrden(cap2000,capsubprod.orden);
		}
							
	}
	
	
	public void eliminarCap2600SubProducto(Cap2000Entity cap2000)   throws Exception {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		String sql = "delete from "+T_CAP2600_SUBPROD+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and capitulo='2600'" ;
		SQLiteUtil.executeUpdate(dbh, sql);		
	}
	
	public void eliminarCap2600SubProductoByOrden(Cap2000Entity cap2000,String orden)   throws Exception {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		String sql = "delete from "+T_CAP2600_SUBPROD+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and codperso = '"+cp+"' and capitulo='2600' and orden ='" +orden+"'" ;
		SQLiteUtil.executeUpdate(dbh, sql);		
	}
	
	
	
	
	public void eliminarCap2200PersonaHogar(Hogar hogar, String codigoPersona, String p2200a)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("P2200A", p2200a);
		
		SQLiteUtil.delete(dbh, T_CAP2200, r);
		
	}
	public void eliminarCap2300PersonaHogar(Hogar hogar, String codigoPersona, String p2300)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("P2300A", p2300);
		
		SQLiteUtil.delete(dbh, T_CAP2300, r);
		
	}
	public void eliminarCap2500PersonaHogar(Hogar hogar, String codigoPersona, String p2500a)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("P2500A", p2500a);
		
		SQLiteUtil.delete(dbh, T_CAP2500, r);
		
	}
	public void eliminarCap2600PersonaHogar(Hogar hogar, String codigoPersona, String p2600a)   throws Exception {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("CODPERSO", codigoPersona);
		r.agregar("P2600A", p2600a);
		
		SQLiteUtil.delete(dbh, T_CAP2600, r);
		
	}
	
	private String findSiguienteNumeroPersonaCap(Hogar hogar, String nombreTabla, String columnaCodigo, String codperso ) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT CAST("+columnaCodigo+" AS INTEGER) AS N\n"+
				"FROM "+nombreTabla+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?\n"+ 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codperso);
		
		
		if(n==null)
			return "01";
		
		return NumberUtil.intToString(n+1, 2);
	}
	
	
	private String findSiguienteNumeroProductoCap(Cap2000Entity cap2000, String nombreTabla, String columnaCodigo) throws SQLException {
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		String sql = "SELECT CAST("+columnaCodigo+" AS INTEGER) AS N\n"+
				"FROM "+nombreTabla+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n"+ 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp);
		
		
		if(n==null)
			return "01";
		
		return NumberUtil.intToString(n+1, 2);
	}
	
	public String findSiguienteNumeroPersonaCap2000A(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		return findSiguienteNumeroPersonaCap(hogar,T_CAP2000A,"P2005A",codperso);
	}
	
	public String findNumeroCambioPersonaCap2000A(Hogar hogar, String codperso, String parcela) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT P2005A AS N\n"+
				"FROM "+T_CAP2000A+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2005B < ? \n"+ 
				"ORDER BY P2005B DESC LIMIT 1";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},c,v,h,codperso,parcela);

		if(n==null)
			return "0";
		
		return n;
	}
	public Integer findMaxNumeroPersonaCap2000A(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT MAX(CAST(P2005A AS INTEGER)) AS N\n"+
				"FROM "+T_CAP2000A+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findMaxNumeroPersonaCap2100(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT MAX(CAST(P2100A AS INTEGER)) AS N\n"+
				"FROM "+T_CAP2100+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findMaxNumeroPersonaCap2200(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT MAX(CAST(P2200A AS INTEGER)) AS N\n"+
				"FROM "+T_CAP2200+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findMaxNumeroPersonaCap2300(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT MAX(CAST(P2300A AS INTEGER)) AS N\n"+
				"FROM "+T_CAP2300+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findMaxNumeroPersonaCap2500(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT MAX(CAST(P2500A AS INTEGER)) AS N\n"+
				"FROM "+T_CAP2500+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findMaxNumeroPersonaCap2600(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT MAX(CAST(P2600A AS INTEGER)) AS N\n"+
				"FROM "+T_CAP2600+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer countPersonaCap2600(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT COUNT(P2600A) AS N\n"+
				"FROM "+T_CAP2600+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso);

		if(n==null)
			return 0;
		
		return n;
	}
	
	public Boolean findPersonaCap2600ById(Hogar hogar, String codperso, Integer id) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sId=NumberUtil.intToString(id, 2);
		
		String sql = "SELECT CAST(P2600A AS INTEGER) AS N\n"+
				"FROM "+T_CAP2600+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2600A=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,codperso, sId);

		if(n==null)
			return false;
		if(n>0)
			return true;
		return false;
	}
	
	public Integer CountPersonaCap2000A(Cap200Entity miembro) throws SQLException{
		// TODO Auto-generated method stub
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "SELECT COUNT(P2005A) AS N\n"+
				"FROM "+T_CAP2000A+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? \n";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "N");
			}
		},c,v,h,cp);

		if(n==null)
			return 0;
		return n;
	}
	
	public void updateOrdenarPersonaCap2000A(Hogar hogar, String codperso, Integer icambio) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		//Integer icambio = Integer.valueOf(cambio);
		String nuevoCambio=NumberUtil.intToString(icambio+1, 2);
		String cambio=NumberUtil.intToString(icambio, 2);
		
		String sql = "UPDATE "+T_CAP2000A+" SET P2005A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2005A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codperso, cambio);
		
	}
	
	public void updateOrdenarDeletePersonaCap2000A(Hogar hogar, String codperso, Integer icambio) throws SQLException{
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		//Integer icambio = Integer.valueOf(cambio);
		String nuevoCambio=NumberUtil.intToString(icambio-1, 2);
		String cambio=NumberUtil.intToString(icambio, 2);
		
		String sql = "UPDATE "+T_CAP2000A+" SET P2005A = '"+nuevoCambio+"' \n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2005A=? \n";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h, codperso, cambio);
		
	}
	
	public String findSiguienteNumeroPersonaCap2100(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		return findSiguienteNumeroPersonaCap(hogar,T_CAP2100,"P2100A",codperso);
	}
	
	public String findSiguienteNumeroPersonaCap2200(Hogar hogar, String codperso) throws SQLException{
		// TODO Auto-generated method stub
		return findSiguienteNumeroPersonaCap(hogar,T_CAP2200,"P2200A",codperso);
	}
	

	public String findSiguienteNumeroProductoCap2600(Cap2000Entity cap2000) throws SQLException{
		// TODO Auto-generated method stub
		return findSiguienteNumeroProductoCap(cap2000,T_CAP2600,"P2600A");
	}
	/*
	public String findSiguienteNumeroPersonaCap2700(Hogar hogar) throws SQLException{
		// TODO Auto-generated method stub
		return findSiguienteNumeroPersonaCap(hogar,T_CAP2700,"");
	}*/

	public List<CAMPOENA02_CAP_2000A> findCap2000APersonaEntity(Hogar hogar) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		List<CAMPOENA02_CAP_2000A> lista =  getBeans(T_CAP2000A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P2005B ASC",
				CAMPOENA02_CAP_2000A.class,
				c,v,h);
		return lista;
	}
	
	public List<CAMPOENA02_CAP_2000A> findCap2000APersonaEntity(Hogar hogar,  String codPerso) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		List<CAMPOENA02_CAP_2000A> lista =  getBeans(T_CAP2000A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?",
				"P2005B DESC",
				CAMPOENA02_CAP_2000A.class,
				c,v,h, codPerso);
		return lista;
	}
	
	public double SumaHecPropiaCap2000APersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codPerso;
		
		String sql = " SELECT SUM(P2005B) AS N FROM CAMPOENA02_CAP_2000A \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P2005D = '1'";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},c,v,h,p);

		if(n==null)
			return Double.valueOf(0);
		
		return Double.valueOf(n);
	}
	
	public double SumaHecNoPropiaCap2000APersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codPerso;
		
		String sql = " SELECT SUM(P2005B) AS N FROM CAMPOENA02_CAP_2000A \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND (P2005D = '2' OR P2005D = '3' OR P2005D = '4' OR P2005D = '5')";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},c,v,h,p);

		if(n==null)
			return Double.valueOf(0);
		
		return Double.valueOf(n);
	}
	
	public Integer EstadoIncompletoCap2000APersonaEntity(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2000A \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P2005D IS NULL";
		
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
	
	public Integer EstadoIncompletoCap2100PersonaEntity(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2100 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P21002N IS NULL";
		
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
	
	public Integer EstadoIncompletoCap2200PersonaEntity(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2200 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P22002H IS NULL";
		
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
	
	public Integer EstadoIncompletoCap2300PersonaEntity(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2300 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P23002C IS NULL";
		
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
	
	public Integer EstadoIncompletoCap2500PersonaEntity(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2500 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P25002O3 IS NULL";
		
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
	
	public Integer EstadoIncompletoCap2600PersonaEntity(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2600 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ? AND P26002H IS NULL";
		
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

	public CAMPOENA02_CAP_2000A findCap2000APersonaEntityById(Hogar hogar, String codigoPersona, String p2005a) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA02_CAP_2000A) getBean(T_CAP2000A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2005A=?",
				"P2005A desc",
				CAMPOENA02_CAP_2000A.class, c,v,h,codigoPersona, p2005a);
	}  //findCap2100PersonaEntityById
	
	public List<CAMPOENA02_CAP_2100> findCap2100PersonaEntity(Hogar hogar, String codPerso) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codPerso;
		List<CAMPOENA02_CAP_2100> lista =  getBeans(T_CAP2100, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?", 
				"P2100A ASC",
				CAMPOENA02_CAP_2100.class,
				c,v,h, cp);
		return lista;
	}
	
	public List<CAMPOENA02_REPORTE> findCapReporteEntity(Hogar hogar, String codPerso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codPerso;		
		final List<CAMPOENA02_REPORTE> lista = new ArrayList<CAMPOENA02_REPORTE>();		
		//P21002M: Total
		//P21001B: Unidad de medida
		String sql = " SELECT CONGLOME, VIVIENDA, HOGAR, CODPERSO,  CAP, LTRIM(RTRIM(PRODUCTO)) AS PRODUCTO, P2100B, P21002E, P21002M, P21001B FROM  (   \n" +
				" SELECT CONGLOME, VIVIENDA, HOGAR, CODPERSO, '2100' AS CAP, PRODUCTO, A.P2100B, A.P21002E, A.P21002M, A.P21001B FROM CAMPOENA02_CAP_2100 A  \n" +
				" UNION ALL   \n" +
				" SELECT CONGLOME, VIVIENDA, HOGAR, CODPERSO, '2200' AS CAP, PRODUCTO, B.P2200B as P2100B, B.P22002C as P21002E, B.P22002G as P21002M, B.P22001B as P21001B FROM CAMPOENA02_CAP_2200 B   \n" +
				" UNION ALL   \n" +
				" SELECT CONGLOME, VIVIENDA, HOGAR, CODPERSO, '2500' AS CAP, PRODUCTO, C.P2500B as P2100B, C.P25002H1 as P21002E, C.P25002N1 as P21002M, 'UNIDAD' as P21001B FROM CAMPOENA02_CAP_2500 C   \n" +
				" UNION ALL   \n" +
				" SELECT CONGLOME, VIVIENDA, HOGAR, CODPERSO, '2600' AS CAP, PRODUCTO, D.P2600B as P2100B, D.P26002C as P21002E, D.P26002G as P21002M, D.P26001B as P21001B FROM CAMPOENA02_CAP_2600 D   \n" +
				" ) AS T WHERE CONGLOME = '"+c+"' AND VIVIENDA = '"+v+"' AND HOGAR = '"+h+"' AND CODPERSO='"+cp+"' AND CAST(IFNULL(P21002E,'0') AS INTEGER) > 0  \n";		
				
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA02_REPORTE r = new CAMPOENA02_REPORTE();
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.codperso = SQLiteUtil.getString(obj, "CODPERSO");
				r.cap = SQLiteUtil.getString(obj, "CAP");
				r.producto = SQLiteUtil.getString(obj, "PRODUCTO");
				r.p2100b = SQLiteUtil.getString(obj, "P2100B");
				r.p21002e = SQLiteUtil.getString(obj, "P21002E");
				r.p21002m = SQLiteUtil.getString(obj, "P21002M");
				r.p21001b = SQLiteUtil.getString(obj, "P21001B");
				lista.add(r);
			}
		});
		return lista;
	}
	
	
	
	public CAMPOENA02_CAP_2100 findCap2100PersonaEntityById(Hogar hogar, String codigoPersona, String p2100a) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA02_CAP_2100) getBean(T_CAP2100, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2100A=?",
				"PRODUCTO desc",
				CAMPOENA02_CAP_2100.class, c,v,h,codigoPersona, p2100a);
	}
	
	public CAMPOENA02_CAP_2200 findCap2200PersonaEntityById(Hogar hogar, String codigoPersona, String p2200a) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA02_CAP_2200) getBean(T_CAP2200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2200A=?",
				"P2200A desc",
				CAMPOENA02_CAP_2200.class, c,v,h,codigoPersona, p2200a);
	}
	
	public CAMPOENA02_CAP_2300 findCap2300PersonaEntityById(Hogar hogar, String codigoPersona, String p2300a) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA02_CAP_2300) getBean(T_CAP2300, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2300A=?",
				"P2300A desc",
				CAMPOENA02_CAP_2300.class, c,v,h,codigoPersona, p2300a);
	}
	
	public List<CAMPOENA02_CAP_2300> findCap2300ByPersona(Hogar hogar, String codigoPersona) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return getBeans(T_CAP2300, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? ",
				"P2300A desc",
				CAMPOENA02_CAP_2300.class, c,v,h,codigoPersona);
	}
	
	public CAMPOENA02_CAP_2400 findCap2400ByPersona(Hogar hogar, String codigoPersona) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA02_CAP_2400)getBean(T_CAP2400, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? ",
				//"P2300A desc",
				CAMPOENA02_CAP_2400.class, c,v,h,codigoPersona);
	}
	
	public CAMPOENA02_CAP_2500 findCap2500PersonaEntityById(Hogar hogar, String codigoPersona, String p2500a) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA02_CAP_2500) getBean(T_CAP2500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2500A=?",
				"P2500A desc",
				CAMPOENA02_CAP_2500.class, c,v,h,codigoPersona, p2500a);
	}
	
	public CAMPOENA02_CAP_2500 findCap2500ProductoEntityByIdProducto(Cap2000Entity cap2000, String p2500b) {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		return (CAMPOENA02_CAP_2500) getBean(T_CAP2500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2500B=?",
				"P2500A desc",
				CAMPOENA02_CAP_2500.class, c,v,h,cp, p2500b);
	}
	
	public CAMPOENA02_CAP_2600 findCap2600PersonaEntityById(Hogar hogar, String codigoPersona, String p2600a) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (CAMPOENA02_CAP_2600) getBean(T_CAP2600, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND P2600A=?",
				"P2600A desc",
				CAMPOENA02_CAP_2600.class, c,v,h,codigoPersona, p2600a);
	}
	
	public CAMPOENA02_PRODUCTO findCap2600ProductoEntityById(String codigo) throws SQLException {
		// TODO Auto-generated method stub
			
		//CAMPOENA02_PRODUCTO
		final CAMPOENA02_PRODUCTO r = new CAMPOENA02_PRODUCTO();
			
		String sql = " SELECT FLAG, CCOD1, CCOD2, V4, FLAH, CCODA, CCODB, DESCRIPCION, CONCATCOD \n" +
				" FROM CAMPOENA02_PRODUCTO \n" +				
				" WHERE CONCATCOD = '"+codigo+"'  \n" +
				" ORDER BY DESCRIPCION ";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				
				r.flag = SQLiteUtil.getString(obj, "FLAG");
				r.ccod1 = SQLiteUtil.getString(obj, "CCOD1");
				r.ccod2 = SQLiteUtil.getString(obj, "CCOD2");
				r.v4 = SQLiteUtil.getString(obj, "V4");
				r.flah = SQLiteUtil.getString(obj, "FLAH");
				r.ccoda = SQLiteUtil.getString(obj, "CCODA");
				r.ccodb = SQLiteUtil.getString(obj, "CCODB");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.concatcod = SQLiteUtil.getString(obj, "CONCATCOD");
				
			}
		});
		return r;
	}
	
	
	public List<CAMPOENA02_CAP_2200> findCap2200PersonaEntity(Hogar hogar, String codPerso) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codPerso;
		
		List<CAMPOENA02_CAP_2200> lista =  getBeans(T_CAP2200,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=?", 
				"P2200A ASC",
				CAMPOENA02_CAP_2200.class,
				c,v,h,cp);
		return lista;
	}
	
	public CAMPOENA02_PRODSUBPRO findCap2600SubproductoEntityById(Cap2000Entity cap2000,  String p2600a) {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		return (CAMPOENA02_PRODSUBPRO) getBean(T_CAP2600_SUBPROD, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ORDEN=?",
				"ORDEN desc",
				CAMPOENA02_PRODSUBPRO.class, c,v,h,cp, p2600a);
	}
	
	public CAMPOENA02_PRODSUBPRO findCap2600SubproductoEntityById(Hogar hogar, String codigoPersona, String orden) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codigoPersona;
		
		return (CAMPOENA02_PRODSUBPRO) getBean(T_CAP2600_SUBPROD, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND ORDEN=?",
				"ORDEN desc",
				CAMPOENA02_PRODSUBPRO.class, c,v,h,cp, orden);
	}
	
	public List<CAMPOENA02_PRODSUBPRO> findCap2600SubproductosByIdProducto(Cap2000Entity cap2000,  String codprod) {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		
		return getBeans(T_CAP2600_SUBPROD, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PRODUCTO=?",
				"ORDEN desc",
				CAMPOENA02_PRODSUBPRO.class, c,v,h,cp, codprod);
	}
	
	public boolean findExisteCap2600Subproducto(Cap2000Entity cap2000,  String producto, String subproducto) {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		List<CAMPOENA02_PRODSUBPRO> lista = getBeans(T_CAP2600_SUBPROD, 
		//		"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PRODUCTO=? AND SUBPRODUCTO=? AND (PRODUCTO ='3100' AND SUBPRODUCTO NOT IN ('4199','4299')) ",
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? AND PRODUCTO=? AND SUBPRODUCTO=? AND (SUBPRODUCTO NOT IN ('4199','4299')) ",
				CAMPOENA02_PRODSUBPRO.class, c,v,h,cp,producto,subproducto);
		return lista.size() > 0;
	}
	
	public List<CAMPOENA02_CAP_2300> findCap2300PersonaEntity(Hogar hogar) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		List<CAMPOENA02_CAP_2300> lista =  getBeans(T_CAP2300, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P2300A ASC",
				CAMPOENA02_CAP_2300.class,
				c,v,h);
		return lista;
	}
	
	public List<CAMPOENA02_CAP_2500> findCap2500PersonaEntity(Hogar hogar) {
		// TODO Auto-generated method stub
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		List<CAMPOENA02_CAP_2500> lista =  getBeans(T_CAP2500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P2500A ASC",
				CAMPOENA02_CAP_2500.class,
				c,v,h);
		return lista;
	}
	
	public List<CAMPOENA02_CAP_2500> findCap2500CodPerso(Hogar hogar, String codPerso) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codPerso;
		List<CAMPOENA02_CAP_2500> lista =  getBeans(T_CAP2500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO=? ", 
				"P2500A ASC",
				CAMPOENA02_CAP_2500.class,
				c,v,h,p);
		return lista;
	}
	
	public List<CAMPOENA02_CAP_2600> findCap2600ProductoEntity(Cap2000Entity cap2000) throws SQLException {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		List<CAMPOENA02_CAP_2600> lista =  getBeans(T_CAP2600, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ?", 
				"P2600A ASC",
				CAMPOENA02_CAP_2600.class,
				c,v,h,cp);
		for(CAMPOENA02_CAP_2600 cap : lista) {
			CAMPOENA02_PRODSUBPRO capsub = findCap2600SubproductoEntityById(cap2000, cap.p2600a);
			if(capsub!=null) {
				CAMPOENA02_PRODUCTO cappro = findCap2600ProductoEntityById(capsub.producto);
				cap.productoPadre = cappro.descripcion;
			}
		}
		
		return lista;
	}
	
	public List<CAMPOENA02_PRODSUBPRO> findCap2600SubProductoEntity(Cap2000Entity cap2000) {
		// TODO Auto-generated method stub
		String c = cap2000.conglome;
		String v = cap2000.vivienda;
		String h = cap2000.hogar;
		String cp = cap2000.codperso;
		List<CAMPOENA02_PRODSUBPRO> lista =  getBeans(T_CAP2600_SUBPROD, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ? AND CAPITULO = '2500'", 
				CAMPOENA02_CAP_2600.class,
				c,v,h,cp);
		return lista;
	}
	
	public List<ProductoForestal> listaProdForestal(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String m = codperso;
		final List<ProductoForestal> lista = new ArrayList<ProductoForestal>();		
		String sql = " SELECT (SELECT COUNT(*) FROM (SELECT  F1.P2300A, F1.PRODUCTO AS DESCRIPCION, F1.P23002A, F1.P23002B, F1.P23002C    \n" +
				" FROM CAMPOENA02_CAP_2300 F1 INNER JOIN CAMPOENA02_PRODUCTO P ON F1.P2300B = P.CONCATCOD   \n" +
				" WHERE F1.conglome = ? AND F1.vivienda = ? AND F1.hogar = ? AND F1.codperso= ? ORDER BY CAST(F1.P2300A AS INTEGER) )  \n" +
				" as P2 WHERE CAST(P2.P2300A AS INTEGER) <= CAST(P.P2300A AS INTEGER) )  as ID, CODPERSO, P2300A, DESCRIPCION, P23002A, P23002B, P23002C  FROM  \n " +
				" (SELECT  F.CODPERSO, F.P2300A, F.PRODUCTO AS DESCRIPCION, F.P23002A, F.P23002B, F.P23002C   \n " +
				" FROM CAMPOENA02_CAP_2300 F INNER JOIN CAMPOENA02_PRODUCTO P ON F.P2300B = P.CONCATCOD  \n " +
				" WHERE F.conglome = ? AND F.vivienda = ? AND F.hogar = ? AND F.codperso= ? ORDER BY CAST(F.P2300A AS INTEGER)  ) as P ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				ProductoForestal r = new ProductoForestal();
				r.id = SQLiteUtil.getString(obj, "ID");
				r.codperso = SQLiteUtil.getString(obj, "CODPERSO");
				r.p2300a = SQLiteUtil.getString(obj, "P2300A");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.p23002a = SQLiteUtil.getString(obj, "P23002A");
				r.p23002b = SQLiteUtil.getString(obj, "P23002B");				
				r.p23002c = SQLiteUtil.getString(obj, "P23002C");
				lista.add(r);
			}
		},c,v,h,m,c,v,h,m);				
		return lista;
	}
	
	public List<ProductoPecuario> listaProdPecuario(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String m = codperso;
		final List<ProductoPecuario> lista = new ArrayList<ProductoPecuario>();		
		String sql = " SELECT (SELECT COUNT(*) FROM (SELECT  P2500A, PRODUCTO, P2500B, P25002O3      \n" +
				" FROM CAMPOENA02_CAP_2500  WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ORDER BY CAST(P2500A AS INTEGER) ) as P2  \n" +
				" WHERE CAST(P2.P2500A AS INTEGER) <= CAST(P.P2500A AS INTEGER) )  as ID, CODPERSO, P2500A, PRODUCTO, P2500B, P25002O3  FROM   \n" +
				" (SELECT  CODPERSO, P2500A, PRODUCTO, P2500B, P25002O3 \n" +
				" FROM CAMPOENA02_CAP_2500 WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ORDER BY CAST(P2500A AS INTEGER)  ) as P ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				ProductoPecuario r = new ProductoPecuario();
				r.id = SQLiteUtil.getString(obj, "ID");
				r.codperso = SQLiteUtil.getString(obj, "CODPERSO");
				r.p2500a = SQLiteUtil.getString(obj, "P2500A");
				r.p2500b = SQLiteUtil.getString(obj, "P2500B");								
				r.producto = SQLiteUtil.getString(obj, "PRODUCTO");
				r.p25002o3 = SQLiteUtil.getString(obj, "P25002O3");
				lista.add(r);
			}
		},c,v,h,m,c,v,h,m);				
		return lista;
	}
	
	public List<CAMPOENA02_PRODUCTO> listaProductos() throws SQLException {
		
		final List<CAMPOENA02_PRODUCTO> lista = new ArrayList<CAMPOENA02_PRODUCTO>();		
		String sql = " SELECT FLAG, CCOD1, CCOD2, V4, FLAH, CCODA, CCODB, DESCRIPCION, CONCATCOD \n" +
				" FROM CAMPOENA02_PRODUCTO \n" +				
				" WHERE CCOD1=20 AND CCOD2 <> '00'  \n" +
				" ORDER BY DESCRIPCION ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA02_PRODUCTO r = new CAMPOENA02_PRODUCTO();
				r.flag = SQLiteUtil.getString(obj, "FLAG");
				r.ccod1 = SQLiteUtil.getString(obj, "CCOD1");
				r.ccod2 = SQLiteUtil.getString(obj, "CCOD2");
				r.v4 = SQLiteUtil.getString(obj, "V4");
				r.flah = SQLiteUtil.getString(obj, "FLAH");
				r.ccoda = SQLiteUtil.getString(obj, "CCODA");
				r.ccodb = SQLiteUtil.getString(obj, "CCODB");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.concatcod = SQLiteUtil.getString(obj, "CONCATCOD");
				lista.add(r);
			}
		});
		return lista;
	}
	
	public List<CAMPOENA02_PRODUCTO> listaProductosAgricola() throws SQLException {
		
		final List<CAMPOENA02_PRODUCTO> lista = new ArrayList<CAMPOENA02_PRODUCTO>();		
		String sql = " SELECT FLAG, CCOD1, CCOD2, V4, FLAH, CCODA, CCODB, DESCRIPCION, CONCATCOD \n" +
				" FROM CAMPOENA02_PRODUCTO \n" +				
				" WHERE (ccod1 >= 11 And ccod1 <= 18) And CCOD2 <> '00' And Flah=3  \n" +
				" ORDER BY DESCRIPCION ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA02_PRODUCTO r = new CAMPOENA02_PRODUCTO();
				r.flag = SQLiteUtil.getString(obj, "FLAG");
				r.ccod1 = SQLiteUtil.getString(obj, "CCOD1");
				r.ccod2 = SQLiteUtil.getString(obj, "CCOD2");
				r.v4 = SQLiteUtil.getString(obj, "V4");
				r.flah = SQLiteUtil.getString(obj, "FLAH");
				r.ccoda = SQLiteUtil.getString(obj, "CCODA");
				r.ccodb = SQLiteUtil.getString(obj, "CCODB");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.concatcod = SQLiteUtil.getString(obj, "CONCATCOD");
				lista.add(r);
			}
		});
		return lista;
	}
	
	public List<CAMPOENA02_PRODUCTO> listaSubProductosAgricola() throws SQLException {
		
		final List<CAMPOENA02_PRODUCTO> lista = new ArrayList<CAMPOENA02_PRODUCTO>();		
		String sql = " SELECT FLAG, CCOD1, CCOD2, V4, FLAH, CCODA, CCODB, DESCRIPCION, CONCATCOD \n" +
				" FROM CAMPOENA02_PRODUCTO \n" +				
				" WHERE (cCod1='41' Or cCod1='42' Or cCod1='43') And (cCod2 <> '00') And (Flah='4' Or Flah='6' Or Flah='7')  \n" +
				" ORDER BY DESCRIPCION ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA02_PRODUCTO r = new CAMPOENA02_PRODUCTO();
				r.flag = SQLiteUtil.getString(obj, "FLAG");
				r.ccod1 = SQLiteUtil.getString(obj, "CCOD1");
				r.ccod2 = SQLiteUtil.getString(obj, "CCOD2");
				r.v4 = SQLiteUtil.getString(obj, "V4");
				r.flah = SQLiteUtil.getString(obj, "FLAH");
				r.ccoda = SQLiteUtil.getString(obj, "CCODA");
				r.ccodb = SQLiteUtil.getString(obj, "CCODB");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.concatcod = SQLiteUtil.getString(obj, "CONCATCOD");
				lista.add(r);
			}
		});
		return lista;
	}
	
	public List<CAMPOENA02_PRODUCTO> listaProductosPecuario() throws SQLException {
		
		final List<CAMPOENA02_PRODUCTO> lista = new ArrayList<CAMPOENA02_PRODUCTO>();		
		String sql = " SELECT FLAG, CCOD1, CCOD2, V4, FLAH, CCODA, CCODB, DESCRIPCION, CONCATCOD \n" +
				" FROM CAMPOENA02_PRODUCTO \n" +				
				" WHERE CCOD1 > 30 AND CCOD1 < 40 AND FLAH=3  \n" +
				" ORDER BY DESCRIPCION ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA02_PRODUCTO r = new CAMPOENA02_PRODUCTO();
				r.flag = SQLiteUtil.getString(obj, "FLAG");
				r.ccod1 = SQLiteUtil.getString(obj, "CCOD1");
				r.ccod2 = SQLiteUtil.getString(obj, "CCOD2");
				r.v4 = SQLiteUtil.getString(obj, "V4");
				r.flah = SQLiteUtil.getString(obj, "FLAH");
				r.ccoda = SQLiteUtil.getString(obj, "CCODA");
				r.ccodb = SQLiteUtil.getString(obj, "CCODB");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.concatcod = SQLiteUtil.getString(obj, "CONCATCOD");
				lista.add(r);
			}
		});
		return lista;
	}
	
	public List<CAMPOENA02_PRODUCTO> listasubProductosPecuarios() throws SQLException  {
		
		final List<CAMPOENA02_PRODUCTO> lista = new ArrayList<CAMPOENA02_PRODUCTO>();		
		String sql = " SELECT FLAG, CCOD1, CCOD2, V4, FLAH, CCODA, CCODB, DESCRIPCION, CONCATCOD \n" +
				" FROM CAMPOENA02_PRODUCTO \n" +				
				" WHERE (CCOD1='41' OR CCOD1='42' OR CCOD1='43') AND (CCOD2 <> '00') AND (FLAH='5' OR  FLAH='6' OR FLAH='7') \n" +
				" ORDER BY DESCRIPCION ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA02_PRODUCTO r = new CAMPOENA02_PRODUCTO();
				r.flag = SQLiteUtil.getString(obj, "FLAG");
				r.ccod1 = SQLiteUtil.getString(obj, "CCOD1");
				r.ccod2 = SQLiteUtil.getString(obj, "CCOD2");
				r.v4 = SQLiteUtil.getString(obj, "V4");
				r.flah = SQLiteUtil.getString(obj, "FLAH");
				r.ccoda = SQLiteUtil.getString(obj, "CCODA");
				r.ccodb = SQLiteUtil.getString(obj, "CCODB");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.concatcod = SQLiteUtil.getString(obj, "CONCATCOD");
				lista.add(r);
			}
		});
		return lista;
			
		}	
	
	public List<CAMPOENA02_CAP_2500> listaProductosPecuarios2500(Cap2000Entity cap2000)  {
	
	return getBeans(T_CAP2500,
			"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ?",
			CAMPOENA02_CAP_2500.class,
			cap2000.conglome,
			cap2000.vivienda,cap2000.hogar,cap2000.codperso);	
	}	
	
	public String findSiguienteNumeroCap2300(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = " SELECT MAX(CAST(P2300A AS INTEGER)) AS N FROM CAMPOENA02_CAP_2300 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		
		
		if(n==null)
			return "1";
		
		return String.valueOf(n+1);
	}
	
	public String findSiguienteNumeroCap2100(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = " SELECT MAX(CAST(P2100A AS INTEGER)) AS N FROM CAMPOENA02_CAP_2100 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		
		
		if(n==null)
			return "1";
		
		return String.valueOf(n+1);
	}
	
	public String findSiguienteNumeroCap2200(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = " SELECT MAX(CAST(P2200A AS INTEGER)) AS N FROM CAMPOENA02_CAP_2200 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		
		
		if(n==null)
			return "1";
		
		return String.valueOf(n+1);
	}
	
	public String findSiguienteNumeroCap2500(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = " SELECT MAX(CAST(P2500A AS INTEGER)) AS N FROM CAMPOENA02_CAP_2500 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		
		
		if(n==null)
			return "1";
		
		return String.valueOf(n+1);
	}
	
	public List<CAMPOENA02_CAP_2300> findValorCap2300Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		String f = codigo;
		List<CAMPOENA02_CAP_2300> lista =  getBeans(T_CAP2300, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ? AND P2300B=? ", 
				"P2300A ASC",
				CAMPOENA02_CAP_2300.class,
				c,v,h,p,f);
		return lista;
	}
	
	public List<CAMPOENA02_CAP_2100> findValorCap2100Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		String f = codigo;
		List<CAMPOENA02_CAP_2100> lista =  getBeans(T_CAP2100, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ? AND P2100B=? ", 
				"P2100A ASC",
				CAMPOENA02_CAP_2100.class,
				c,v,h,p,f);
		return lista;
	}
	
	public List<CAMPOENA02_CAP_2200> findValorCap2200Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		String f = codigo;
		List<CAMPOENA02_CAP_2200> lista =  getBeans(T_CAP2200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ? AND P2200B=? ", 
				"P2200A ASC",
				CAMPOENA02_CAP_2200.class,
				c,v,h,p,f);
		return lista;
	}
	
	
	public List<CAMPOENA02_CAP_2500> findValorCap2500Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		String f = codigo;
		List<CAMPOENA02_CAP_2500> lista =  getBeans(T_CAP2500, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODPERSO = ? AND P2500B=? ", 
				"P2500A ASC",
				CAMPOENA02_CAP_2500.class,
				c,v,h,p,f);
		return lista;
	}

	public Integer countCap2000A(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2000A \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ?";
		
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
	
	public Integer countCap2000(Cap200Entity miembro) throws SQLException {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2000 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ?";
		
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
	
	public Integer countCap2200(Cap200Entity miembro) throws SQLException {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		
		String sql = "SELECT COUNT(*) as N FROM CAMPOENA02_CAP_2200 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso = ?";
		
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
	
	
	public String sumaSemillaCap2100(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT SUM(Cast(p21002d as integer)) as N FROM campoena02_cap_2100 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		if(n==null)
			return "0";
		return String.valueOf(n);
	}

	public String findTotalAlimentoAnimalesCap2100(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = " SELECT SUM(CAST(P21002L1 AS INTEGER)) AS N FROM CAMPOENA02_CAP_2100 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp);
				
		if(n==null)
			return "0";		
		return String.valueOf(n);
	}
	
	public String sumaSubProductosCap2100(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT SUM(Cast(p21002j as integer)) as N FROM campoena02_cap_2100 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		if(n==null)
			return "0";
		return String.valueOf(n);
	}
	
	public String sumaSubProductosCap2500(Hogar hogar, String codperso) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = codperso;
		
		String sql = "SELECT SUM(Cast(P25002J2 as integer)) as N FROM campoena02_cap_2500 \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ? ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		if(n==null)
			return "0";
		return String.valueOf(n);
	}
	
	public String findDescripcionOtrosProductoById(Cap200Entity miembro,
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
		return SQLiteUtil.findValorByColumna(dbh, "DESCRIPCION", T_OTROS, r);
	}
	
	public void guardarOtrosProducto(Cap200Entity miembro, String pregunta,
			String ocurrencia, String descripcion) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("CODPERSO", miembro.p201);
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		r.agregar("DESCRIPCION", descripcion);
		enahoDao.saveOrUpdateConVisita(T_OTROS, r,true);
	}
	
	
	
	public HojaControl2000 generaHojaControl2000(String conglome,String vivienda, String hogar, String codperso) throws SQLException {
		String c = conglome;
		String v = vivienda;
		String h = hogar;
		String m = codperso;
		final List<HojaControl2000> lista = new ArrayList<HojaControl2000>();		
		String sql = "SELECT SUM(TOT2100) AS TOT2100,SUM(TOT2200) AS TOT2200,SUM(TOT2300) AS TOT2300,SUM(TOT2400) AS TOT2400,SUM(TOT2500) AS TOT2500,SUM(TOT2600) AS TOT2600,SUM(TOT2700) AS TOT2700 FROM \n"+
					 "(SELECT \n"+ 
					 "(SELECT  SUM(P21002N) \n"+  
					 " FROM CAMPOENA02_CAP_2100 A WHERE A.conglome = H.conglome AND A.vivienda = H.vivienda AND A.hogar = H.hogar AND A.codperso= H.codperso) AS TOT2100, \n"+
					 "(SELECT  SUM(P22002H) "+  
					 " FROM CAMPOENA02_CAP_2200 B WHERE B.conglome = H.conglome AND B.vivienda = H.vivienda AND B.hogar = H.hogar AND B.codperso= H.codperso) AS TOT2200, \n"+
					 "(SELECT  SUM(P23002C) "+  
					 "FROM CAMPOENA02_CAP_2300 C WHERE C.conglome = H.conglome AND C.vivienda = H.vivienda AND C.hogar = H.hogar AND C.codperso= H.codperso) AS TOT2300, \n"+
					 "(SELECT  SUM(P2400M) "+  
					 "FROM CAMPOENA02_CAP_2400 D WHERE D.conglome = H.conglome AND D.vivienda = H.vivienda AND D.hogar = H.hogar AND D.codperso= H.codperso) AS TOT2400, \n"+
					 "(SELECT  SUM(P25002O3) "+  
					 "FROM CAMPOENA02_CAP_2500 E WHERE E.conglome = H.conglome AND E.vivienda = H.vivienda AND E.hogar = H.hogar AND E.codperso= H.codperso) AS TOT2500, \n"+
					 "(SELECT  SUM(P26002H) "+  
					 "FROM CAMPOENA02_CAP_2600 F WHERE F.conglome = H.conglome AND F.vivienda = H.vivienda AND F.hogar = H.hogar AND F.codperso= H.codperso) AS TOT2600,	(SELECT  SUM(P2700G) \n"+  
					 "FROM CAMPOENA02_CAP_2700 G WHERE G.conglome = H.conglome AND G.vivienda = H.vivienda AND G.hogar = H.hogar AND G.codperso= H.codperso) AS TOT2700 \n"+
					 "FROM CAMPOENA02_CAP_2000 H WHERE conglome = ? AND vivienda = ? AND hogar = ? AND codperso= ?)  ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				HojaControl2000  r = new HojaControl2000();
				r.tot2100 = SQLiteUtil.getString(obj, "TOT2100");
				r.tot2200 = SQLiteUtil.getString(obj, "TOT2200");
				r.tot2300 = SQLiteUtil.getString(obj, "TOT2300");
				r.tot2400 = SQLiteUtil.getString(obj, "TOT2400");								
				r.tot2500 = SQLiteUtil.getString(obj, "TOT2500");
				r.tot2600 = SQLiteUtil.getString(obj, "TOT2600");
				r.tot2700 = SQLiteUtil.getString(obj, "TOT2700");
				lista.add(r);
			}
		},c,v,h,m);				
		return lista.get(0);
	}

	public void guardarFechaVisita(Cap200Entity miembro, String valor) throws SQLException {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CONGLOME", miembro.conglome);
		reg.agregar("VIVIENDA", miembro.vivienda);
		reg.agregar("HOGAR", miembro.hogar);
		reg.agregar("CODPERSO", miembro.p201);
		reg.agregar("FECHA_VISITA", valor);
		
		enahoDao.saveOrUpdateConVisita(T_FECHAVISITA, reg,true);
	}

//	public static void eliminarTablas(SQLiteDatabase db, DeleteSql delete) {
//		db.execSQL(delete.getSql(T_FECHAVISITA));
//		db.execSQL(delete.getSql(T_NOTA));
//		db.execSQL(delete.getSql(T_OBSERVACION));
//		db.execSQL(delete.getSql(T_OTROS));
//		db.execSQL(delete.getSql(T_CAP2000));
//		db.execSQL(delete.getSql(T_CAP2000A));
//		db.execSQL(delete.getSql(T_CAP2100));
//		db.execSQL(delete.getSql(T_CAP2200));
//		db.execSQL(delete.getSql(T_CAP2300));
//		db.execSQL(delete.getSql(T_CAP2400));
//		db.execSQL(delete.getSql(T_CAP2500));
//		db.execSQL(delete.getSql(T_CAP2600));
//		db.execSQL(delete.getSql(T_CAP2700));
//		//db.execSQL(delete.getSql(T_PRODUCTO));
//		db.execSQL(delete.getSql(T_CALCULO));
//		db.execSQL(delete.getSql(T_CAP2600_SUBPROD));		
//	}
	
	public Integer findProduct02in601(Hogar hogar, String codProducto) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codProducto;
		
		String sql = " SELECT count(*) as N FROM CAMPOENA01_CAP_601 WHERE conglome = ? and vivienda = ? and hogar = ? \n"+ 
					" and p601B = 1 and P601a2 = 2 and (p601a = (SELECT P601a FROM PRODUCTO_E02_601 \n"+
					" WHERE PRODUC02 = ?) or produc61 = (SELECT PRODUC61 FROM PRODUCTO_E02_601 \n"+
					" WHERE PRODUC02 = ?) ) ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,cp,cp);				
		if(n==null)
			return 0;		
		return n;
	}
	
	public Integer findProductos02in601(Hogar hogar, String codProducto) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codProducto;
		
		String sql = " SELECT count(*) as N FROM CAMPOENA01_CAP_601 WHERE conglome = ? and vivienda = ? and hogar = ? "+ 
					" and p601B = 1 and P601a2 = 2 and p601a like '"+cp+"%' ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h);				
		if(n==null)
			return 0;		
		return n;
	}
	
	public Cap601Entity findCap601Entity(Hogar hogar, String p601A, String produc61) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();		 
		return (Cap601Entity) getBean(T_CAP601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (P601A=? OR PRODUC61=?)", 
				Cap601Entity.class, 
				c,v,h,p601A,produc61);
	}
	/*
	public ProductoE02_601 findProducto02Entity(String codProducto) {
		String cp = codProducto;
		return (ProductoE02_601) getBean(T_PRODUCTOE02_601,
				"produc02=?",				
				ProductoE02_601.class, cp);
	}
	*/

	public ProductoE02_601 findProducto02Entity(String codProducto) throws SQLException {		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT id, flag02, produc02, produc61, p601a").append(" ")
			.append("FROM ").append(T_PRODUCTOE02_601).append(" ")
			.append("WHERE produc02 =?").append(" ");			
		Query query = new Query(sb.toString(), codProducto);		
		ProductoE02_601 p = (ProductoE02_601) getBean(query, ProductoE02_601.class, "ID","FLAG02","PRODUC02","PRODUC61","P601A");
		if(p==null) {
			CAMPOENA02_PRODUCTO c = findCap2600ProductoEntityById(codProducto);
			String producto = codProducto;
			if(c!=null) {
				producto += " "+c.descripcion;
			}
			//throw new SQLException("El producto '"+producto+"' no tiene una correspondencia en la tabla ENAHO02 vs CAP 601");
		}
		else { 
			if(StringUtil.esVacioONulo(p.p601a)) {
				p.p601a = findProductoinAnexo(p.produc61);
			}
		}
		return p;
	
	}
		
	public ProductoEntity findProducto601(String codProducto) {		
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT categoria, codigo, produc61, descripcion").append(" ")
			.append("FROM ").append(T_PRODUCTO601).append(" ")
			.append("WHERE produc61 =?").append(" ");			
		Query query = new Query(sb.toString(), codProducto);
		return (ProductoEntity) getBean(query, ProductoEntity.class, "CATEGORIA","CODIGO","PRODUC61","DESCRIPCION");
	}
	
	public Integer findProductosOtrosin601(Hogar hogar, String codProducto) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String cp = codProducto;
		
		String sql = " SELECT count(*) as N FROM CAMPOENA01_CAP_601 WHERE conglome = ? and vivienda = ? and hogar = ? "+ 
					" and p601a like '"+cp+"%' ";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h);				
		if(n==null)
			return 0;		
		return n;
	}
	
	public String findProductoinAnexo(String produc61) throws SQLException {
		String sql = " SELECT grupo as G FROM ANEXO " +
				"WHERE produc61 =  '"+produc61+"' ";		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "G");
			}
		});				
		if(n==null)
			return "";		
		return n;
	}
	
	public Integer findMaxIteminProducto(String categoria) throws SQLException {		
		String sql = " SELECT count(*) as N FROM PRODUCTO WHERE categoria =  '"+categoria+"' ";		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		});				
		if(n==null)
			return 0;		
		return n;
	}
	
	public String findProducto61(String categoria, String codigo) throws SQLException {
		String sql = " SELECT PRODUC61 as G FROM PRODUCTO " +
				"WHERE categoria =  '"+categoria+"' AND codigo = '"+codigo+"' ";		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "G");
			}
		});				
		if(n==null)
			return "";		
		return n;
	}

	// Se agrega 06/07/2024
	public CAMPOENA01_FECHAVISITA findFechaVisitaEntityByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01_FECHAVISITA) getBean(T_FECHAVISITA01, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOENA01_FECHAVISITA.class, 
				c,v,h);
	}
	
	
}