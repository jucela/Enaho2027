package gob.inei.enaho.dao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.Contenedor;
import gob.inei.enaho.context.Aplicacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dao.mapping.EnahoHogar;
import gob.inei.enaho.dao.mapping.EnahoHogar01;
import gob.inei.enaho.dao.mapping.EnahoHogar01A;
import gob.inei.enaho.dao.mapping.EnahoHogar01B;
import gob.inei.enaho.dao.mapping.EnahoHogar02;
import gob.inei.enaho.dao.mapping.EnahoHogar04;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.persona.MiembroHogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.domain.ubicacion.ViviendaMarco;
import gob.inei.enaho.model.entity.AbstractVisitaEntity;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.model.entity.Cap130Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.CategoriaProductoEntity;
import gob.inei.enaho.model.entity.CoberturaEna01AProductosEntity;
import gob.inei.enaho.model.entity.CoberturaEna01BEntity;
import gob.inei.enaho.model.entity.CoberturaEna04Entity;
import gob.inei.enaho.model.entity.CoberturaEnaho01AEntity;
import gob.inei.enaho.model.entity.CoberturaEnaho02Entity;
import gob.inei.enaho.model.entity.CoberturaEntity;
import gob.inei.enaho.model.entity.CoberturaP110;
import gob.inei.enaho.model.entity.CoberturaViviendaEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.ConsumoPerCapitaEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.HogarReemplazo;
import gob.inei.enaho.model.entity.LOG_HOGAR_CAMBIOS;
import gob.inei.enaho.model.entity.LOG_HOGAR_DIGITADOR;
import gob.inei.enaho.model.entity.LOG_TIEMPOS;
import gob.inei.enaho.model.entity.MascotaEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.RelacionPrecioEntity;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import gob.inei.enaho.model.entity.ViviendaReemplazoEntity;
import util.StringUtil;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.OnSaveOrUpdateListener;
import util.android.sqlite.SQLiteUtil;
import util.android.sqlite.SelectSQLite;
import util.android.sqlite.SeteadorSQLite;
import util.date.DateUtil;
import util.form.respuesta.Registro;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import util.www.sql.DeleteSql;
import util.www.sql.WhereSql;
import util.www.sql.WhereSqlDinamico;

public class HogarDao
extends SQLiteWithoutIdDao {
//extends SQLiteDAO {
	
	public static final String T_HOGAR = "CAMPO_HOGAR"; 
	public static final String T_VISITA_ENC = "CAMPO_VISITA_ENCUESTADOR"; 
	public static final String T_VISITA_SUP = "CAMPO_VISITA_SUPERVISOR"; 
	public static final String T_PERSONA_PANEL = "PERSONA_PANEL"; 
	public static final String T_CATEGORIA_PRODUCTO = "CATEGORIA_PRODUCTO"; 
	public static final String T_PRODUCTO = "PRODUCTO";
	public static final String T_MASCOTA = "MASCOTA";
	public static final String T_VIVIENDA_REEMPLAZO = "CAMPO_VIVIENDA_REEMPLAZO"; 
	public static final String T_PRECIO_EXTREMO = "PRECIO_EXTREMO";
//	public static final String T_CAPTURA_GPS = "LOG_CAPTURA_GPS"; 
	public static final String T_LOG_HOGAR_DIGITADOR = "CAMPO_LOG_HOGAR_DIGITADOR";
	public static final String T_LOG_HOGAR_CAMBIOS = "CAMPO_LOG_HOGAR_CAMBIOS";
	public static final String T_LOG_TIEMPOS = "CAMPO_LOG_TIEMPOS";
	public static final String T_CAP100PANEL = "CAP100PANEL";
	
	public HogarDao(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public Date getFechaCierreAutomatico(final String conglome,final String vivienda,final String hogar,final  String visita) throws SQLException {
		final Date d[] = new Date[1];
		d[0]=null;
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase obj) throws Exception {
				d[0]=getFechaCierreAutomatico(obj,conglome,vivienda,hogar,visita);
			}
		});
		return d[0];
	}
	
	public String findCodEncDeEntityHogar(SQLiteDatabase db, String conglome, String vivienda, String hogar) throws SQLException {
		String sql = "select * from " +T_HOGAR+
				" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		return (String)SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "CODENC");
			}
		}, 
		conglome,
		vivienda,
		hogar);
	}
	
	public Date getFechaCierreAutomatico(SQLiteDatabase db, String conglome, String vivienda, String hogar, String visita) throws SQLException, ParseException {
		Date dFechaUltimoGuardadoDatos = getUltimoFECCRE_REG(db,conglome,vivienda,hogar,visita.toString());		
		AbstractVisitaEntity vis = findVisitaEntity(db, conglome, vivienda, hogar, visita);
		
		String f = vis.fecha_entre+" "+vis.horaini_entre+":00";
		Date fechaInicioEntrevista = Util.formatoFechaEnaho.parse(f);
		
		if(dFechaUltimoGuardadoDatos!=null) {			
			if(!StringUtil.esVacioONulo(vis.a_fecfin_entre)) {
				Date d = Util.formatoFechaEnaho.parse(vis.a_fecfin_entre);
				if(d.compareTo(dFechaUltimoGuardadoDatos)<0)
					dFechaUltimoGuardadoDatos = d;
			}
		}
		
		//correccion cuando dFechaUltimoGuardadoDatos es menor que fecha de inicio de entrevista
		if(dFechaUltimoGuardadoDatos==null || dFechaUltimoGuardadoDatos.before(fechaInicioEntrevista)) {			
			dFechaUltimoGuardadoDatos = fechaInicioEntrevista;
		}
		
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dFechaUltimoGuardadoDatos);
		
		//Cierre Automatico de la visita
		calendar.add(Calendar.MINUTE, Configuracion.MINUTOS_PARA_CIERRE_VISITA);//Sumando tiempo de cierre automático
		
		Date dFechaUltimoGuardadoDatosNuevos_MasTiempoCierreAutomatico = calendar.getTime();
		
		Date dHoy = new Date();
		if(dHoy.compareTo(dFechaUltimoGuardadoDatos)<0) {
			return dFechaUltimoGuardadoDatos;
		}
		else if(dHoy.compareTo(dFechaUltimoGuardadoDatosNuevos_MasTiempoCierreAutomatico)<0) {
			return dHoy;
		}
		else {
			return dFechaUltimoGuardadoDatosNuevos_MasTiempoCierreAutomatico;
		}
	}
	
	
	private Date getUltimoFECCRE_REG(SQLiteDatabase db, String conglome, String vivienda, String hogar, String visita) throws SQLException {
		//EnahoVivienda.VIVIENDA;
		//EnahoHogar.HOGAR;
		//VisitaEncuestadorEntity ve = findVisitaEncuestadorEntity(db,conglome,vivienda,hogar,visita);
			
		final Date[] arr = new Date[1];
		arr[0] = null;
		
		calcularFECCRE_REGMayor(arr,db,EnahoHogar.SUP_ITEM_HOGAR.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		calcularFECCRE_REGMayor(arr,db,EnahoHogar.SUP_PERSONA.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		calcularFECCRE_REGMayor(arr,db,EnahoHogar.SUP_ITEM_PERSONA.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		calcularFECCRE_REGMayor(arr,db,EnahoHogar.SUP_HOGAR_PRODUCTO.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		calcularFECCRE_REGMayor(arr,db,EnahoHogar.SUP_HOGAR_ANEXO601.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		
		for(EnahoHogar01 e : EnahoHogar01.values()) {
			calcularFECCRE_REGMayor(arr,db,e.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		}
		
		for(EnahoHogar01A e : EnahoHogar01A.values()) {
			calcularFECCRE_REGMayor(arr,db,e.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		}
		
		for(EnahoHogar01B e : EnahoHogar01B.values()) {
			calcularFECCRE_REGMayor(arr,db,e.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		}
		
		for(EnahoHogar02 e : EnahoHogar02.values()) {
			if(e==EnahoHogar02.CALCULO)
				continue;
			calcularFECCRE_REGMayor(arr,db,e.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		}
		
		for(EnahoHogar04 e : EnahoHogar04.values()) {
			if(e==EnahoHogar04.CALCULO)
				continue;
			calcularFECCRE_REGMayor(arr,db,e.getTabla().getNombreTabla(),conglome,vivienda,hogar,visita);
		}
		return arr[0];
	}
	
	
	
	private void calcularFECCRE_REGMayor(final Date[] arr, SQLiteDatabase db, String nombreTabla, String conglome, String vivienda, String hogar, String visita) throws SQLException {
		String sql = "select FECCRE,FECREG from "+nombreTabla
		+" where conglome=? and vivienda=? and hogar=? and visita=?";
		SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {				
			@Override
			public void execute(Cursor obj) throws Exception {
				String feccre = SQLiteUtil.getString(obj, "FECCRE");
				if(feccre!=null) {
					Date dfeccre = Util.formatoFechaEnaho.parse(feccre);
					if(arr[0]==null || dfeccre.compareTo(arr[0])>0) {
						arr[0] = dfeccre;
					}
				}
				
				String fecreg = SQLiteUtil.getString(obj, "FECREG");
				if(fecreg!=null) {
					Date dfecreg = Util.formatoFechaEnaho.parse(fecreg);
					if(arr[0]==null || dfecreg.compareTo(arr[0])>0) {
						arr[0] = dfecreg;
					}
				}
			}
		}, conglome, vivienda, hogar, visita);
	}		
		
	public void crearHogaresFaltantes(String conglomerado, String vivienda, Integer nHogares) throws SQLException {
		
		if(nHogares!=null) {
			
			List<HogarEntity> hogares =  findByVivienda(conglomerado, vivienda);
			int n = hogares.size();
			
			int hogar_id_ultimo = (n==0 ? 0 : Integer.parseInt(hogares.get(n-1).hogar) );		
			int hogar_orden = n + 1; 
			
			RegistroImpl registro = new RegistroImpl();
			registro.agregar("CONGLOME", conglomerado);
			registro.agregar("VIVIENDA", vivienda);
			
			for(int i=hogar_orden; i<=nHogares; i++) {
				hogar_id_ultimo++;				
				registro.agregar("HOGAR", hogar_id_ultimo+"");
				
				registro.agregar("HOGAR_ORDEN", i+"");
				
				SQLiteUtil.save(dbh, T_HOGAR, registro);
			}
		}
	}
	
	public List<Hogar> findReporteHome(String odei, String mes, String periodo, String conglomerado, String vivienda, ViviendaMarcoEntity viviendaMarcoEntity) throws SQLException {
		//WhereSql w1 = new WhereSql();
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("C.ODEI=",odei);
		//w1.and("C.Anho=",filtro.getValorString("anho"));
		w1.and("C.MES=",mes);
		w1.and("C.PERIODO=",periodo);		
		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("C.CONGLOME=",conglomerado);
		w.and("V.VIVIENDA=",vivienda);
		//w.or("0");
		
		if(viviendaMarcoEntity!=null && viviendaMarcoEntity.activo!=null && viviendaMarcoEntity.activo==1) {
			w.and("VM_ACTIVO=1");
		}
		
		
		String wconglome="";
		
		if(conglomerado !=null) {
			wconglome = "AND CC.CONGLOME = '"+conglomerado+"'";			
		}
		
		String wperiodo="";
		
		if(periodo != null) {
			wperiodo = "AND CC.PERIODO = '"+periodo+"'";
		}
		
		String wunion = "";
		
		if(conglomerado !=null) {
			wunion = " UNION \n" +
				     "SELECT CAST(V.NROVIVIENDA AS INTEGER) AS VM_NV,\n" +
				     "0 as VM_ACTIVO, V.CONGLOME AS CONGLOME ,V.VIVIENDA AS VIVIENDA,H.HOGAR AS HOGAR,H.HOGAR_ORDEN AS HOGAR_ORDEN,V.NROVIVIENDA AS NROVIVIENDA,V.TIPOVIVIENDA AS TIPOVIVIENDA,\n" +
				     "V.CATVIA AS CATVIA,V.NOMBREVIA AS NOMBREVIA,V.PUERTA AS PUERTA,V.NROBLOCK AS NROBLOCK,V.INTERIOR AS INTERIOR, V.PISO AS PISO,V.MZ AS MZ,V.LOTE AS LOTE,V.KM AS KM,\n" +
				     "V.VIVIENDA AS V_VIVIENDA, V.NROVIVIENDA AS V_NROVIVIENDA, V.TIPOVIVIENDA AS V_TIPOVIVIENDA, \n"+
				     "V.CATVIA AS V_CATVIA, V.NOMBREVIA AS V_NOMBREVIA, V.PUERTA AS V_PUERTA, V.NROBLOCK AS V_NROBLOCK, V.INTERIOR AS V_INTERIOR,V.PISO AS V_PISO,V.MZ AS V_MZ,V.LOTE AS V_LOTE,V.KM AS V_KM,\n" +
				     "V.ESREEMPLAZO AS V_ESREEMPLAZO,\n"+
				     "V.NROREEMPLAZO AS V_NROREEMPLAZO,\n"+
				     "H.NOMBRE_JEFE AS NOMBRE_JEFE,H.APELLIDO_JEFE AS APELLIDO_JEFE,H.CODENC AS CODENC, H.RESFIN AS RESFIN,\n" +
				     "E.NOMBRE AS NOMBRE, E.APEPATERNO AS APEPATERNO, E.APEMATERNO AS APEMATERNO, '0' AS ESVIVIENDAMARCO  \n" +
				     "FROM CAMPO_VIVIENDA V\n"+
				     "LEFT JOIN CAMPO_HOGAR H\n" +
				     "	ON V.CONGLOME=H.CONGLOME AND V.VIVIENDA=H.VIVIENDA\n" +
				     "LEFT JOIN PERSONAL E\n " +
				     "	ON H.CODENC=E.DNI\n "+
				     "INNER JOIN CAMPO_CONGLOMERADO C\n "+
				     "	ON V.CONGLOME=C.CONGLOME\n "+
				     w.getSql()+ " AND V.VIVIENDA NOT IN ( SELECT VIVIENDA FROM CAMPO_VIVIENDA_MARCO CVM INNER JOIN CAMPO_CONGLOMERADO CC ON " +
				     		" CVM.CONGLOME=CC.CONGLOME WHERE (CC.ODEI='"+odei+"' AND CC.MES = '"+mes+"' "+wperiodo+") "+wconglome+" )"+"\n ";			
		}
		String sql = "select * from " +
					 "(SELECT CAST(VM.NROVIVIENDA AS INTEGER) AS VM_NV,\n" +
				     "VM.ACTIVO AS VM_ACTIVO,VM.CONGLOME AS CONGLOME ,VM.VIVIENDA AS VIVIENDA,H.HOGAR AS HOGAR,H.HOGAR_ORDEN AS HOGAR_ORDEN,VM.NROVIVIENDA AS NROVIVIENDA,VM.TIPOVIVIENDA AS TIPOVIVIENDA,\n" +
				     "VM.CATVIA AS CATVIA,VM.NOMBREVIA AS NOMBREVIA,VM.PUERTA AS PUERTA,VM.NROBLOCK AS NROBLOCK,VM.INTERIOR AS INTERIOR, VM.PISO AS PISO,VM.MZ AS MZ,VM.LOTE AS LOTE,VM.KM AS KM,\n" +
				     "V.VIVIENDA AS V_VIVIENDA, V.NROVIVIENDA AS V_NROVIVIENDA, V.TIPOVIVIENDA AS V_TIPOVIVIENDA, \n"+
				     "V.CATVIA AS V_CATVIA, V.NOMBREVIA AS V_NOMBREVIA, V.PUERTA AS V_PUERTA, V.NROBLOCK AS V_NROBLOCK, V.INTERIOR AS V_INTERIOR,V.PISO AS V_PISO,V.MZ AS V_MZ,V.LOTE AS V_LOTE,V.KM AS V_KM,\n" +
				     "V.ESREEMPLAZO AS V_ESREEMPLAZO,\n"+
				     "V.NROREEMPLAZO AS V_NROREEMPLAZO,\n"+
				     "H.NOMBRE_JEFE AS NOMBRE_JEFE,H.APELLIDO_JEFE AS APELLIDO_JEFE,H.CODENC AS CODENC, H.RESFIN AS RESFIN,\n" +
				     "E.NOMBRE AS NOMBRE, E.APEPATERNO AS APEPATERNO, E.APEMATERNO AS APEMATERNO,'1' AS ESVIVIENDAMARCO  \n" +
				     "FROM CAMPO_VIVIENDA_MARCO VM\n" +
				     "LEFT JOIN CAMPO_VIVIENDA V\n"+
				     "	ON VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA\n"+
				     "LEFT JOIN CAMPO_HOGAR H\n" +
				     "	ON VM.CONGLOME=H.CONGLOME AND VM.VIVIENDA=H.VIVIENDA\n" +
				     "LEFT JOIN PERSONAL E\n " +
				     "	ON H.CODENC=E.DNI\n "+
				     "INNER JOIN CAMPO_CONGLOMERADO C\n "+
				     "	ON VM.CONGLOME=C.CONGLOME\n "+
				w.getSql()+"\n" +
				   /*  " UNION \n" +
				     "SELECT CAST(V.NROVIVIENDA AS INTEGER) AS VM_NV,\n" +
				     "V.CONGLOME AS CONGLOME ,V.VIVIENDA AS VIVIENDA,H.HOGAR AS HOGAR,H.HOGAR_ORDEN AS HOGAR_ORDEN,V.NROVIVIENDA AS NROVIVIENDA,V.TIPOVIVIENDA AS TIPOVIVIENDA,\n" +
				     "V.CATVIA AS CATVIA,V.NOMBREVIA AS NOMBREVIA,V.PUERTA AS PUERTA,V.NROBLOCK AS NROBLOCK,V.INTERIOR AS INTERIOR, V.PISO AS PISO,V.MZ AS MZ,V.LOTE AS LOTE,V.KM AS KM,\n" +
				     "V.VIVIENDA AS V_VIVIENDA, V.NROVIVIENDA AS V_NROVIVIENDA, V.TIPOVIVIENDA AS V_TIPOVIVIENDA, \n"+
				     "V.CATVIA AS V_CATVIA, V.NOMBREVIA AS V_NOMBREVIA, V.PUERTA AS V_PUERTA, V.NROBLOCK AS V_NROBLOCK, V.INTERIOR AS V_INTERIOR,V.PISO AS V_PISO,V.MZ AS V_MZ,V.LOTE AS V_LOTE,V.KM AS V_KM,\n" +
				     "V.ESREEMPLAZO AS V_ESREEMPLAZO,\n"+
				     "V.NROREEMPLAZO AS V_NROREEMPLAZO,\n"+
				     "H.NOMBRE_JEFE AS NOMBRE_JEFE,H.APELLIDO_JEFE AS APELLIDO_JEFE,H.CODENC AS CODENC, H.RESFIN AS RESFIN,\n" +
				     "E.NOMBRE AS NOMBRE, E.APEPATERNO AS APEPATERNO, E.APEMATERNO AS APEMATERNO, '0' AS ESVIVIENDAMARCO  \n" +
				     "FROM CAMPO_VIVIENDA V\n"+
				     "LEFT JOIN CAMPO_HOGAR H\n" +
				     "	ON V.CONGLOME=H.CONGLOME AND V.VIVIENDA=H.VIVIENDA\n" +
				     "LEFT JOIN PERSONAL E\n " +
				     "	ON H.CODENC=E.DNI\n "+
				     "INNER JOIN CAMPO_CONGLOMERADO C\n "+
				     "	ON V.CONGLOME=C.CONGLOME\n "+
				     w.getSql()+ " AND V.VIVIENDA NOT IN ( SELECT VIVIENDA FROM CAMPO_VIVIENDA_MARCO CVM INNER JOIN CAMPO_CONGLOMERADO CC ON " +
				     		" CVM.CONGLOME=CC.CONGLOME WHERE (CC.ODEI='"+odei+"' AND CC.MES = '"+mes+"' "+wperiodo+") "+wconglome+" )"+"\n" +*/
				     wunion+
				     //" ORDER BY CONGLOME,ESVIVIENDAMARCO DESC, VM_NV, HOGAR_ORDEN "	;
				     " ) T ORDER BY CONGLOME,cast (ifnull(V_NROVIVIENDA,VM_NV) as integer), HOGAR_ORDEN "	;
		
		final List<Hogar> lista = new ArrayList<Hogar>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {
				Hogar h = new Hogar();				
				HogarEntity.setear(cursor, h);
								
				Vivienda v = new Vivienda();
				h.setVivienda(v);
				ViviendaEntity.setear(cursor, v,"V_");
				
				Conglomerado c = new Conglomerado();
				v.setConglomerado(c);
				ConglomeradoEntity.setear(cursor, c);
				
				ViviendaMarco vm = new ViviendaMarco();
				v.setViviendaMarco(vm);
				ViviendaMarcoEntity.setear(cursor, vm);
				
				lista.add(h);
			}
		});		
		return lista;
	}

	
	public List<ViviendaReemplazoEntity> findReporteReemplazo(String odei, String mes, String periodo, String conglomerado) throws SQLException {
		//WhereSql w1 = new WhereSql();
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("C.ODEI=",odei);
		//w1.and("C.Anho=",filtro.getValorString("anho"));
		w1.and("C.MES=",mes);
		w1.and("C.PERIODO=",periodo);
		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("C.CONGLOME=",conglomerado);
		w.or("0");
		
		String sql = "SELECT "+ //CAST(VM.NROVIVIENDA AS INTEGER) AS VM_NV,\n" +
				     "VM.ANHOANT AS ANHOANT, VM.MESANT AS MESANT, VM.CONGLOME AS CONGLOME,VM.VIVIENDA AS VIVIENDA,CAST(VM.VIVIENDA AS INTEGER) AS  ORDENVIVIENDA,VM.SELECCIONANT AS SELECCIONANT,VM.OCUPADA AS OCUPADA, " +
				     "VM.GRUPO AS GRUPO,VM.NOMCCPP AS NOMCCPP,VM.AERINI AS AERINI,VM.AERFIN AS AERFIN,VM.NOMVIA AS NOMVIA,VM.PTANRO AS PTANRO,VM.NROBLOCK AS NROBLOCK,VM.INTNRO AS INTNRO," +
				     "VM.NROPISO AS NROPISO,VM.NROMZA AS NROMZA, VM.NROLOTE AS NROLOTE,VM.NROKM AS NROKM,VM.USOLOCAL AS USOLOCAL,VM.JEFEHOGAR AS JEFEHOGAR,VM.SELECCION AS SELECCION," +
				     "VM.REEMPLAZO AS REEMPLAZO,VM.CONTIGUASEL AS CONTIGUASEL,VM.CONTIGUAREE AS CONTIGUAREE,VM.REEMPLAZOCAMPO AS REEMPLAZOCAMPO,CAST(VM.ORDEN AS INTEGER) AS ORDEN,CV.NROREEMPLAZO AS NROREEMPLAZO " +
				     "FROM CAMPO_VIVIENDA_REEMPLAZO VM " +
				     /*"LEFT JOIN CAMPO_VIVIENDA V\n"+
				     "	ON VM.CONGLOME=V.CONGLOME AND VM.VIVIENDA=V.VIVIENDA\n"+
				     "LEFT JOIN CAMPO_HOGAR H\n" +
				     "	ON VM.CONGLOME=H.CONGLOME AND VM.VIVIENDA=H.VIVIENDA\n" +
				     "LEFT JOIN PERSONAL E\n" +
				     "	ON H.CODENC=E.DNI\n"+*/
				     "LEFT JOIN CAMPO_CONGLOMERADO C "+
				     "	ON VM.CONGLOME=C.CONGLOME "+
				     " LEFT JOIN CAMPO_VIVIENDA CV ON VM.VIVIENDA=CV.VIVIENDA AND VM.CONGLOME = CV.CONGLOME "+
				     w.getSql()+"\n" +
				     " ORDER BY VM.CONGLOME,ORDENVIVIENDA "	;
			
		final List<ViviendaReemplazoEntity> lista = new ArrayList<ViviendaReemplazoEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {
				ViviendaReemplazoEntity vr = new ViviendaReemplazoEntity();
				vr.setConglome(SQLiteUtil.getString(cursor, "CONGLOME"));
			
				vr.setVivienda(SQLiteUtil.getString(cursor, "VIVIENDA"));
				//vr.set(SQLiteUtil.getString(cursor, "ESTADO"));
				vr.setSeleccionant(SQLiteUtil.getString(cursor, "SELECCIONANT"));
				vr.setOcupada(SQLiteUtil.getString(cursor, "OCUPADA"));
				vr.setGrupo(SQLiteUtil.getString(cursor, "GRUPO"));
				vr.setNomccpp(SQLiteUtil.getString(cursor, "NOMCCPP"));
				vr.setAerini(SQLiteUtil.getString(cursor, "AERINI"));
				vr.setAerfin(SQLiteUtil.getString(cursor, "AERFIN"));
				vr.setNomvia(SQLiteUtil.getString(cursor, "NOMVIA"));
				vr.setPtanro(SQLiteUtil.getString(cursor, "PTANRO"));
				vr.setNroblock(SQLiteUtil.getString(cursor, "NROBLOCK"));
				vr.setNropiso(SQLiteUtil.getString(cursor, "NROPISO"));
				vr.setIntnro(SQLiteUtil.getString(cursor, "INTNRO"));
				vr.setNromza(SQLiteUtil.getString(cursor, "NROMZA"));
				vr.setNrolote(SQLiteUtil.getString(cursor, "NROLOTE"));
				vr.setNrokm(SQLiteUtil.getString(cursor, "NROKM"));
				vr.setUsolocal(SQLiteUtil.getString(cursor, "USOLOCAL"));
				vr.setJefehogar(SQLiteUtil.getString(cursor, "JEFEHOGAR"));
				
				vr.setNroreemplazo(SQLiteUtil.getString(cursor, "NROREEMPLAZO"));				
				vr.setOrden(SQLiteUtil.getString(cursor, "ORDEN"));
				vr.setAnhoant(SQLiteUtil.getString(cursor, "ANHOANT"));
				vr.setMesant(SQLiteUtil.getString(cursor, "MESANT"));
				vr.setSeleccion(SQLiteUtil.getString(cursor, "SELECCION"));
				vr.setReemplazo(SQLiteUtil.getString(cursor, "REEMPLAZO"));
				vr.setContiguasel(SQLiteUtil.getString(cursor, "CONTIGUASEL"));
				vr.setContiguaree(SQLiteUtil.getString(cursor, "CONTIGUAREE"));
				vr.setReemplazocampo(SQLiteUtil.getString(cursor, "REEMPLAZOCAMPO"));

				lista.add(vr);
			}
		});		
		return lista;
	}
	
	
	public Integer findNroOrdenViviendaReemplazo(String odei, String mes, String periodo, String conglomerado) throws Exception {
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("C.ODEI=",odei);
		//w1.and("C.Anho=",filtro.getValorString("anho"));
		w1.and("C.MES=",mes);
		w1.and("C.PERIODO=",periodo);
		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("C.CONGLOME=",conglomerado);
			
		String sql = "SELECT "+ 
			     "COUNT(VM.CONGLOME) AS N   " +
			     "FROM CAMPO_VIVIENDA_REEMPLAZO VM " +
			     "LEFT JOIN CAMPO_CONGLOMERADO C "+
			     "	ON VM.CONGLOME=C.CONGLOME "+
			     w.getSql()+"\n" + " AND CAST (ORDEN AS INTEGER) > 0  ";
				
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		});
		
		if(n==null)
			return 0;
		
		return n+1;
	}
	
	public List<ViviendaReemplazoEntity> findViviendasReemplazoByConglome(String odei, String mes, String periodo, String conglomerado) throws SQLException {
		//WhereSql w1 = new WhereSql();
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("C.ODEI=",odei);
		//w1.and("C.Anho=",filtro.getValorString("anho"));
		w1.and("C.MES=",mes);
		w1.and("C.PERIODO=",periodo);
		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("C.CONGLOME=",conglomerado);
		w.or("0");
		
		String sql = "SELECT "+ 
				     "VM.CONGLOME AS CONGLOME,CAST(VM.VIVIENDA AS INTEGER) AS  VIVIENDA " +
				     "FROM CAMPO_VIVIENDA_REEMPLAZO VM " +

				     "LEFT JOIN CAMPO_CONGLOMERADO C "+
				     "	ON VM.CONGLOME=C.CONGLOME "+
				     w.getSql()+"\n" + " AND ORDER <> '' "+
				     " ORDER BY VM.CONGLOME,VM.VIVIENDA "	;
		
		//Log.d("mensaje","sql "+sql);
		
		final List<ViviendaReemplazoEntity> lista = new ArrayList<ViviendaReemplazoEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {
				ViviendaReemplazoEntity vr = new ViviendaReemplazoEntity();
				vr.setConglome(SQLiteUtil.getString(cursor, "CONGLOME"));
				vr.setVivienda(SQLiteUtil.getString(cursor, "VIVIENDA"));				

				lista.add(vr);
			}
		});		
		return lista;
	}


	
	public List<CoberturaEntity> findCobertura(String odei, String mes,String periodo, String conglomerado) throws SQLException {		
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("a.PERIODO=",periodo);		
		w1.and("a.CONGLOME=",conglomerado);
		w1.and("a.ODEI=",odei);
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		
		w.and("a.MES=",mes);
		
		String sql = "SELECT a.*, \n" +
				     "CASE WHEN a.RESFIN IN (1,2) THEN \n" +
				     "CASE WHEN (a.CAP100='Ok') AND (a.CAP200='Ok') AND (a.CAP602='Ok') AND (a.CAP603='Ok') AND (a.CAP604='Ok') \n" +
				     "THEN 'Ok' ELSE 'Pendiente' END \n" +
				     "WHEN  a.RESFIN IN (5,7) THEN '-' \n" +
				     "WHEN  a.RESFIN IN (3,4,6) THEN '-' \n" +
				     "ELSE '-' END AS ESTADO \n" +
				     "FROM ( \n" +
				     "SELECT a.PERIODO,a.CONGLOME,b.NROVIVIENDA,b.VIVIENDA,d.HOGAR,d.RESFIN,c.NROREEMPLAZO, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN \n" +
				     "CASE WHEN " +
				     "(SELECT COUNT(*) FROM CAMPOENA01_CAP_100  WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=1 AND \n" +
				     "(SELECT COUNT(*) FROM CAMPOENA01_CAP_100A WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=16 AND \n" +
				     "(SELECT COUNT(*) FROM CAMPOENA01_CAP_118  WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')>=2 \n" +
				     "THEN 'Ok' ELSE 'Pend.' END \n" +
				     "ELSE '-' END \n" +
				     "AS CAP100, \n" +
				     "	CASE WHEN d.RESFIN IN (1,2) THEN \n" + 
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_200 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')= \n" +
				     "	(SELECT COUNT(*) FROM CAMPOENA01_CAP_200  \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR) \n" +
				     "	AND (SELECT COUNT(*) FROM CAMPOENA01_CAP_200 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1') <> 0 \n" +
				     "	AND (SELECT COUNT(*) FROM CAMPOENA01_CAP_200  \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR)<>0 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "AS CAP200, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_602 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=16	 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "AS CAP602, \n" +
				     "	 \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN \n" + 
				     "CASE WHEN (SELECT COUNT(*) AS TOTAL FROM CAMPOENA01_CAP_200 WHERE \n" + 
				     "( P204=1 AND P203 <> 8 AND P203 <> 9 AND P208A < 14 ) AND CONGLOME=a.CONGLOME AND VIVIENDA=B.VIVIENDA AND HOGAR=D.HOGAR) > 0 \n" +	
				     "THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_602A \n" + 
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=5 \n" +	
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "ELSE '-' END \n" +						 
				     "ELSE '-' END \n" +
				     "AS CAP602A, \n" +
				
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_603 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P603N) )=15 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP603, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_604 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P604N) )=12 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP604,	 \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_605 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P605N) )=8 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP605,	 \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_606 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P606N) )=9 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP606, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_606D \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P606DN) )=11 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP606D, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_607 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P607N) )=7 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP607, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_609 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P609N) )=9 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP609, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_610 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1' GROUP BY P610N) )=6 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP610, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM ( SELECT * FROM CAMPOENA01_CAP_611 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1'  GROUP BY P611N) )=11 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP611, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_612 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=28	 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP612,	 \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_612A \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=1	 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP612A, \n" +
				     /*
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_900 \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=1	 \n" +
				     "	THEN 'Ok' ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP900, \n" +
				     "0 AS CAP900,\n" +*/
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_700A \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=1	 \n" +
				     "	THEN   \n" +
				     "		CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_700A \n" +
				     "		WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND P7019=0)>0	 \n" +
				     "		THEN  \n" +
				     "			CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_700B \n" +
				     "			WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')>0	 \n" +
				     "			THEN 'Ok' ELSE 'Pend.' END		 \n" +
				     "		ELSE 'Ok' END \n" +
				     "	ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP700, \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_700C \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND  \n" +
				     "	(P7101='1' OR P7102='2' OR P7103='3' OR P7104='4' OR P7105='5' OR P7106='6' OR P7107='7' OR P7108='8' OR P7109='9' OR P71010='10' OR P71011='11' OR P71012='12' OR P71013='13' OR P71014='14' OR P71015='15' OR P71028='28' OR P71033='33' OR P71034='34'))=1 OR \n" +
				     "   (SELECT COUNT(*) FROM CAMPOENA01_OTROS_HOGAR WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND PREGUNTA='P71020' AND DESCRIPCION='20')=1 OR "+
				     "   (SELECT COUNT(*) FROM CAMPOENA01_OTROS_HOGAR WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND PREGUNTA='P71021' AND DESCRIPCION='21')=1 "+
				     "	THEN   \n" +
//				     "		CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_700C \n" +
//				     "		WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND P71014='0')>0	 \n" +
//				     "		THEN  \n" +
				     "			CASE WHEN "+
				     "			(SELECT COUNT(*) FROM CAMPOENA01_CAP_700D WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')>0 OR \n" +
				     "			(SELECT COUNT(*) FROM CAMPOENA01_CAP_700C WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND P71014='14')=1 \n" +
				     "			THEN 'Ok' ELSE 'Pend.' END		 \n" +
//				     "		ELSE 'Ok' END \n" +
				     "	ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP710,	 \n" +
				     "CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_800A \n" +
				     "	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=1	 \n" +
				     "	THEN   \n" +
				     "		CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_800A \n" +
				     "		WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND P801_19='00')>0	 \n" +
				     "		THEN  \n" +
				     "			CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_800B \n" +
				     "			WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')>0	 \n" +
				     "			THEN 'Ok' ELSE 'Pend.' END		 \n" +
				     "		ELSE 'Ok' END \n" +
				     "	ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP800, \n" +
				     "  CASE \n" +
				     "       WHEN d.RESFIN IN (1,2) THEN  \n" +
				     "	          CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01_CAP_130 WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND (P130_1!='' AND P130_2!='' AND P130_3!='' AND P130_4!='' AND P130_5!='' AND P130_6!='' AND P130_7!='' AND P130_8!=''))=1 \n" +
				     "		 THEN  'Ok' \n" +
				     "		 ELSE 'Pend.' END \n" +
				     "	ELSE '-' END \n" +
				     "	AS CAP130 \n" +
				     "FROM CAMPO_CONGLOMERADO a \n" +
				     "LEFT JOIN CAMPO_VIVIENDA_MARCO b ON ( A.CONGLOME=B.CONGLOME )  \n" +
				     "LEFT JOIN CAMPO_VIVIENDA c ON ( b.CONGLOME=c.CONGLOME AND b.VIVIENDA=c.VIVIENDA ) 	 \n" +
				     "LEFT JOIN CAMPO_HOGAR d ON ( c.CONGLOME = d.CONGLOME AND c.VIVIENDA = d.VIVIENDA )  \n" +
				w.getSql()+" \n" +
//				     "WHERE a.CONGLOME='7561' -- AND a.PERIODO='1'   \n" +
				     ") AS a \n" +
				
				     "ORDER BY a.CONGLOME,a.NROVIVIENDA \n";		
		
		final List<CoberturaEntity> lista = new ArrayList<CoberturaEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaEntity c = new CoberturaEntity();
				c.periodo = SQLiteUtil.getString(obj, "PERIODO");
				c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogar = SQLiteUtil.getString(obj, "HOGAR");
				c.resfin = SQLiteUtil.getString(obj, "RESFIN");
				c.nroreemplazo = SQLiteUtil.getString(obj, "NROREEMPLAZO");
				c.cap100 = SQLiteUtil.getString(obj, "CAP100");
				c.cap200 = SQLiteUtil.getString(obj, "CAP200");
				c.cap602 = SQLiteUtil.getString(obj, "CAP602");
				c.cap602a = SQLiteUtil.getString(obj, "CAP602A");
				c.cap603 = SQLiteUtil.getString(obj, "CAP603");
				c.cap604 = SQLiteUtil.getString(obj, "CAP604");
				c.cap605 = SQLiteUtil.getString(obj, "CAP605");
				c.cap606 = SQLiteUtil.getString(obj, "CAP606");
				c.cap606d = SQLiteUtil.getString(obj, "CAP606D");
				c.cap607 = SQLiteUtil.getString(obj, "CAP607");
				c.cap609 = SQLiteUtil.getString(obj, "CAP609");				
				c.cap610 = SQLiteUtil.getString(obj, "CAP610");
				c.cap611 = SQLiteUtil.getString(obj, "CAP611");
				c.cap612 = SQLiteUtil.getString(obj, "CAP612");
				c.cap612a = SQLiteUtil.getString(obj, "CAP612A");
				c.cap700 = SQLiteUtil.getString(obj, "CAP700");
				c.cap710 = SQLiteUtil.getString(obj, "CAP710");
				c.cap800 = SQLiteUtil.getString(obj, "CAP800");
				//c.cap900 = SQLiteUtil.getString(obj, "CAP900");
				c.cap130 = SQLiteUtil.getString(obj, "CAP130");
				c.estado = SQLiteUtil.getString(obj, "ESTADO");
				lista.add(c);
			}
		});		
		return lista;
	}

	public List<CoberturaEnaho02Entity> findCoberturaEnaho02(String odei,String mes, String periodo, String conglomerado) throws SQLException {

				
		String w1;
		w1=((conglomerado!=null && !conglomerado.isEmpty())?" And a.CONGLOME='"+conglomerado+"' \n":"");
		w1+=((odei!=null && !odei.isEmpty())?" And e.ODEI='"+odei+"' \n":"");
		w1+=((mes!=null && !mes.isEmpty())?" And e.MES='"+mes+"' \n":"");

		
		String sql = "Select A.Conglome,D.NroVivienda,A.Vivienda,A.Hogar,A.p201,A.p202a,A.p202b,B.p507,B.p517,B.p5118,C.p5378, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome = A.CONGLOME And \n"+
                          "                 Vivienda = A.Vivienda And \n"+
                          "                 Hogar    = A.Hogar    And \n"+
                          "                 CodPerso = A.p201     And \n"+
                          "                 P20001A > 0) > 0         THEN \n"+
                          "    ( Select P20001A From CAMPOENA02_CAP_2000 \n"+
                          "      Where Conglome = A.CONGLOME And \n"+
                          "            Vivienda = A.Vivienda And \n"+
                          "            Hogar    = A.Hogar    And \n"+
                          "            CodPerso = A.p201 ) \n"+
                          "ELSE '-' \n"+
                          "END as agricola, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome = A.CONGLOME And \n"+
                          "                 Vivienda = A.Vivienda And \n"+
                          "                 Hogar    = A.Hogar    And \n"+
                          "                 CodPerso = A.p201     And \n"+
                          "                 P20001A > 0) > 0         THEN \n"+
                          "        ( CASE WHEN (Select Count(*) \n"+
                          "                     From CAMPOENA02_CAP_2100 \n"+
                          "                     Where Conglome = A.CONGLOME And  \n"+
                          "                           Vivienda = A.Vivienda And \n"+
                          "                           Hogar    = A.Hogar    And \n"+
                          "                           CodPerso = A.p201) >0    THEN \n"+
                          "            (  Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "               Where Conglome = A.CONGLOME And \n"+
                          "                     Vivienda = A.Vivienda And \n"+
                          "                     Hogar    = A.Hogar    And \n"+
                          "                     CodPerso = A.p201) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2100_Tot, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome = A.CONGLOME And \n"+
                          "                 Vivienda = A.Vivienda And \n"+
                          "                 Hogar    = A.Hogar    And \n"+
                          "                 CodPerso = A.p201     And \n"+
                          "                 P20001A > 0) > 0         THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                   From CAMPOENA02_CAP_2100 \n"+
                          "                   Where Conglome = A.CONGLOME And  \n"+
                          "                         Vivienda = A.Vivienda And \n"+
                          "                         Hogar    = A.Hogar And \n"+
                          "                         CodPerso = A.p201) >0 THEN \n"+
                          "            (  Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "               Where Conglome = A.CONGLOME And \n"+
                          "                     Vivienda = A.Vivienda And \n"+
                          "                     Hogar    = A.Hogar    And \n"+
                          "                     CodPerso = A.p201     And \n"+
                          "                     Completo = 1) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2100_Ok, \n"+
                          "CASE WHEN ( Select Count(*) \n"+
                          "            From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome  = A.CONGLOME And \n"+
                          "                  Vivienda  = A.Vivienda And \n"+
                          "                  Hogar     = A.Hogar    And \n"+
                          "                  CodPerso  = A.p201     And \n"+
                          "                  P20001A > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                   From CAMPOENA02_CAP_2400 \n"+
                          "                   Where Conglome = A.CONGLOME And  \n"+
                          "                         Vivienda = A.Vivienda And \n"+
                          "                         Hogar    = A.Hogar    And \n"+
                          "                        CodPerso = A.p201) >0     THEN \n"+
                          "            (  Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "               Where Conglome = A.CONGLOME And \n"+
                          "                     Vivienda = A.Vivienda And \n"+
                          "                     Hogar    = A.Hogar    And \n"+
                          "                     CodPerso = A.p201 ) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2400_Tot, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "                 From CAMPOENA02_CAP_2000 \n"+
                          "                 Where Conglome  = A.CONGLOME And \n"+
                          "                       Vivienda  = A.Vivienda And \n"+
                          "                       Hogar     = A.Hogar    And \n"+
                          "                       CodPerso  = A.p201     And \n"+
                          "                       P20001A > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                     From CAMPOENA02_CAP_2400 \n"+
                          "                     Where Conglome = A.CONGLOME And  \n"+
                          "                           Vivienda = A.Vivienda And \n"+
                          "                           Hogar    = A.Hogar    And \n"+
                          "                           CodPerso = A.p201) >0    THEN \n"+
                          "            ( Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1 ) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2400_Ok, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001B > 0) > 0          THEN \n"+
                          "      (Select P20001B From CAMPOENA02_CAP_2000 \n"+
                          "       Where Conglome = A.CONGLOME And \n"+
                          "             Vivienda = A.Vivienda And \n"+
                          "             Hogar    = A.Hogar    And \n"+
                          "             CodPerso = A.p201) \n"+
                          "ELSE '-' \n"+
                          "END as pecuaria, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001B > 0 ) > 0         THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                     From CAMPOENA02_CAP_2500 \n"+
                          "                     Where Conglome = A.CONGLOME And  \n"+
                          "                           Vivienda = A.Vivienda And \n"+
                          "                           Hogar    = A.Hogar    And \n"+
                          "                           CodPerso = A.p201) >0    THEN \n"+
                          "            (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                   Vivienda = A.Vivienda And \n"+
                          "                   Hogar    = A.Hogar    And \n"+
                          "                   CodPerso = A.p201) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2500_Tot, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001B > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                   From CAMPOENA02_CAP_2500 \n"+
                          "                   Where Conglome = A.CONGLOME And  \n"+
                          "                         Vivienda = A.Vivienda And \n"+
                          "                         Hogar    = A.Hogar    And \n"+
                          "                         CodPerso = A.p201) >0    THEN \n"+
                          "            (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda  And \n"+
                          "                  Hogar    = A.Hogar     And \n"+
                          "                  CodPerso = A.p201      And \n"+
                          "                  Completo = 1) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2500_Ok, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001B > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                   From CAMPOENA02_CAP_2700 \n"+
                          "                   Where Conglome = A.CONGLOME And  \n"+
                          "                         Vivienda = A.Vivienda And \n"+
                          "                         Hogar    = A.Hogar    And \n"+
                          "                         CodPerso = A.p201) >0    THEN \n"+
                          "            (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                   Vivienda = A.Vivienda And \n"+
                          "                   Hogar    = A.Hogar    And \n"+
                          "                   CodPerso=A.p201) \n"+
                          "      ELSE '-' \n"+
                          "      END) \n"+
                          "ELSE '-' \n"+
                          "END as P2700_Tot, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001B > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                     From CAMPOENA02_CAP_2700 \n"+
                          "                     Where Conglome = A.CONGLOME And  \n"+
                          "                           Vivienda = A.Vivienda And \n"+
                          "                           Hogar    = A.Hogar    And \n"+
                          "                           CodPerso = A.p201) >0    THEN \n"+
                          "        (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "         Where Conglome = A.CONGLOME And \n"+
                          "               Vivienda = A.Vivienda And \n"+
                          "               Hogar    = A.Hogar    And \n"+
                          "               CodPerso = A.p201     And \n"+
                          "               Completo = 1) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2700_Ok, \n"+

                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001C > 0) > 0          THEN \n"+
                          "      (Select P20001C From CAMPOENA02_CAP_2000 \n"+
                          "       Where Conglome = A.CONGLOME And \n"+
                          "             Vivienda = A.Vivienda And \n"+
                          "             Hogar    = A.Hogar    And \n"+
                          "             CodPerso = A.p201) \n"+
                          "ELSE '-' \n"+
                          "END as forestal, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001C > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                     From CAMPOENA02_CAP_2300 \n"+
                          "                     Where Conglome = A.CONGLOME And \n"+
                          "                           Vivienda = A.Vivienda And \n"+
                          "                           Hogar    = A.Hogar    And \n"+
                          "                           CodPerso = A.p201) >0    THEN \n"+
                          "               (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "                Where Conglome = A.CONGLOME And \n"+
                          "                      Vivienda = A.Vivienda And \n"+
                          "                      Hogar    = A.Hogar    And \n"+
                          "                      CodPerso = A.p201) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2300_Tot, \n"+
                          "CASE WHEN (Select Count(*) \n"+
                          "           From CAMPOENA02_CAP_2000 \n"+
                          "           Where Conglome  = A.CONGLOME And \n"+
                          "                 Vivienda  = A.Vivienda And \n"+
                          "                 Hogar     = A.Hogar    And \n"+
                          "                 CodPerso  = A.p201     And \n"+
                          "                 P20001C > 0) > 0          THEN \n"+
                          "        (CASE WHEN ( Select Count(*) \n"+
                          "                     From CAMPOENA02_CAP_2300 \n"+
                          "                     Where Conglome = A.CONGLOME And  \n"+
                          "                           Vivienda = A.Vivienda And \n"+
                          "                           Hogar    = A.Hogar    And \n"+
                          "                           CodPerso = A.p201) >0    THEN \n"+
                          "                (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "                 Where Conglome = A.CONGLOME And \n"+
                          "                       Vivienda = A.Vivienda And \n"+
                          "                       Hogar    = A.Hogar    And \n"+
                          "                       CodPerso = A.p201     And \n"+
                          "                       Completo = 1) \n"+
                          "        ELSE '-' \n"+
                          "        END) \n"+
                          "ELSE '-' \n"+
                          "END as P2300_Ok, \n"+

                          "CASE WHEN ((Select P20001A From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201)=='1'             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    =A.Hogar     And \n"+
                          "                    CodPerso =A.p201) > 0 And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar And \n"+
                          "                    CodPerso = A.p201  And \n"+
                          "                    Completo = 1) > 0                  And \n"+
                          "              (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso =A.p201) == (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "                                        Where Conglome = A.CONGLOME And \n"+
                          "                                              Vivienda = A.Vivienda And \n"+
                          "                                              Hogar    = A.Hogar    And \n"+
                          "                                              CodPerso = A.p201     And \n"+
                          "                                              Completo = 1))               And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201) > 0            And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0               And \n"+
                          "           (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar And \n"+
                          "                  CodPerso = A.p201) == ( Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "                                          Where Conglome = A.CONGLOME And \n"+
                          "                                                Vivienda = A.Vivienda And \n"+
                          "                                                Hogar    = A.Hogar    And \n"+
                          "                                                CodPerso = A.p201     And \n"+
                          "                                                Completo = 1))           )        OR \n"+
                          "          ((Select P20001B From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201)=='2'             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                   Vivienda = A.Vivienda And \n"+
                          "                   Hogar    = A.Hogar    And \n"+
                          "                   CodPerso = A.p201) > 0 And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201     And \n"+
                          "                  Completo = 1) > 0                    And \n"+
                          "              (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                   Vivienda = A.Vivienda And \n"+
                          "                   Hogar    = A.Hogar    And \n"+
                          "                   CodPerso = A.p201) == (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "                                          Where Conglome = A.CONGLOME And \n"+
                          "                                                Vivienda = A.Vivienda And \n"+
                          "                                                Hogar    = A.Hogar    And \n"+
                          "                                                CodPerso = A.p201     And \n"+
                          "                                                Completo = 1))                And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso=A.p201) > 0              And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0               And \n"+
                          "           (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso=A.p201) == (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "                                     Where Conglome = A.CONGLOME And \n"+
                          "                                           Vivienda = A.Vivienda And \n"+
                          "                                           Hogar    = A.Hogar    And \n"+
                          "                                           CodPerso = A.p201     And \n"+
                          "                                           Completo = 1))           )            OR \n"+
                          "          ((Select P20001C From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201)=='3'             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201) > 0            And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0                  And \n"+
                          "              (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "               Where Conglome = A.CONGLOME And \n"+
                          "                     Vivienda = A.Vivienda And \n"+
                          "                     Hogar    = A.Hogar    And \n"+
                          "                     CodPerso = A.p201) == (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "                                          Where Conglome = A.CONGLOME And \n"+
                          "                                                Vivienda = A.Vivienda And \n"+
                          "                                                Hogar    = A.Hogar    And \n"+
                          "                                                CodPerso = A.p201     And \n"+
                          "                                                Completo = 1))          )             THEN \n"+
                          "      'Ok' \n"+
                          "ELSE 'Pendiente' \n"+
                          "END as estado, \n"+
                          "CASE WHEN ((Select P20001A From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201)=='1'             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    =A.Hogar     And \n"+
                          "                    CodPerso =A.p201) > 0             And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0                  And \n"+
                          "              (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    =A.Hogar     And \n"+
                          "                    CodPerso =A.p201) == (Select Count(*) From CAMPOENA02_CAP_2100 \n"+
                          "                                          Where Conglome = A.CONGLOME And \n"+
                          "                                              Vivienda = A.Vivienda   And \n"+
                          "                                              Hogar    = A.Hogar      And \n"+
                          "                                              CodPerso = A.p201       And \n"+
                          "                                              Completo = 1))                  And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201) > 0            And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0               And \n"+
                          "           (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201) == ( Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "                                          Where Conglome = A.CONGLOME And \n"+
                          "                                                Vivienda = A.Vivienda And \n"+
                          "                                                Hogar    = A.Hogar    And \n"+
                          "                                                CodPerso = A.p201     And \n"+
                          "                                                Completo = 1))            )        OR \n"+
                          "          ((Select P20001B From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201)=='2'             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                   Vivienda = A.Vivienda And \n"+
                          "                   Hogar    = A.Hogar    And \n"+
                          "                   CodPerso = A.p201) > 0             And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201     And \n"+
                          "                  Completo = 1) > 0                    And \n"+
                          "              (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "             Where Conglome = A.CONGLOME And \n"+
                          "                   Vivienda = A.Vivienda And \n"+
                          "                   Hogar    = A.Hogar    And \n"+
                          "                   CodPerso = A.p201) == (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "                                          Where Conglome = A.CONGLOME And \n"+
                          "                                                Vivienda = A.Vivienda And \n"+
                          "                                                Hogar    = A.Hogar    And \n"+
                          "                                                CodPerso = A.p201     And \n"+
                          "                                                Completo = 1))             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso=A.p201) > 0              And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2400 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0               And \n"+
                          "           (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso=A.p201) == (Select Count(*) From CAMPOENA02_CAP_2700 \n"+
                          "                                       Where Conglome = A.CONGLOME And \n"+
                          "                                             Vivienda = A.Vivienda And \n"+
                          "                                             Hogar    = A.Hogar    And \n"+
                          "                                             CodPerso = A.p201     And \n"+
                          "                                             Completo = 1))            )            OR \n"+
                          "          ((Select P20001C From CAMPOENA02_CAP_2000 \n"+
                          "            Where Conglome = A.CONGLOME And \n"+
                          "                  Vivienda = A.Vivienda And \n"+
                          "                  Hogar    = A.Hogar    And \n"+
                          "                  CodPerso = A.p201)=='3'             And \n"+
                          "           ( (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201) > 0            And \n"+
                          "             (Select Count(*) From CAMPOENA02_CAP_2500 \n"+
                          "              Where Conglome = A.CONGLOME And \n"+
                          "                    Vivienda = A.Vivienda And \n"+
                          "                    Hogar    = A.Hogar    And \n"+
                          "                    CodPerso = A.p201     And \n"+
                          "                    Completo = 1) > 0                  And \n"+
                          "              (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "               Where Conglome = A.CONGLOME And \n"+
                          "                     Vivienda = A.Vivienda And \n"+
                          "                     Hogar    = A.Hogar    And \n"+
                          "                     CodPerso = A.p201) == (Select Count(*) From CAMPOENA02_CAP_2300 \n"+
                          "                                            Where Conglome = A.CONGLOME And \n"+
                          "                                                  Vivienda = A.Vivienda And \n"+
                          "                                                  Hogar    = A.Hogar    And \n"+
                          "                                                  CodPerso = A.p201     And \n"+
                          "                                                  Completo = 1))           )             THEN \n"+
                          "      '1' \n"+
                          "ELSE '0' \n"+
                          "END as Tot \n"+
                          "FROM CAMPOENA01_CAP_200 A \n"+
                          "INNER JOIN CAMPOENA01A_CAP_500 B ON ( A.Conglome  = B.Conglome And \n"+
                          "                                      A.Vivienda  = B.Vivienda And \n"+
                          "                                      A.Hogar     = B.hogar    And \n"+
                          "                                      A.p201      = B.Codperso ) \n"+
                          "INNER JOIN CAMPOENA01A_CAP_500A C ON  ( A.Conglome = C.Conglome And \n"+
                          "                                        A.Vivienda = C.Vivienda And \n"+
                          "                                        A.Hogar    = C.hogar    And \n"+
                          "                                        A.p201     = C.Codperso ) \n"+
                          "LEFT JOIN CAMPO_CONGLOMERADO E \n" +
     				      "LEFT JOIN CAMPO_VIVIENDA_MARCO F ON ( E.CONGLOME=F.CONGLOME )  \n" +
                          "INNER JOIN CAMPO_VIVIENDA D ON ( A.Conglome = D.Conglome And \n"+
                          "                                 A.Vivienda = D.Vivienda And \n"+
                          "                                 F.CONGLOME=D.CONGLOME And \n"+
                          "                                 F.VIVIENDA=D.VIVIENDA ) \n"+
                          "Where ( ( (B.p507='1' Or B.p507='2') And B.P5118='8' ) Or \n"+
                          "        ( (B.p517='1' Or B.p517='2') And C.p5378='8')     ) \n"+
                     w1+
                          "Order By A.Conglome, D.NroVivienda,A.Vivienda, A.Hogar, A.P201";

		final List<CoberturaEnaho02Entity> lista = new ArrayList<CoberturaEnaho02Entity>();

		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaEnaho02Entity c = new CoberturaEnaho02Entity();
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogar = SQLiteUtil.getString(obj, "HOGAR");
				c.p201 = SQLiteUtil.getString(obj, "P201");
				c.p202a = SQLiteUtil.getString(obj, "P202A");
				c.p202b = SQLiteUtil.getString(obj, "P202B");
				c.p507 = SQLiteUtil.getString(obj, "P507");
				c.p517 = SQLiteUtil.getString(obj, "P517");
				c.p5378 = SQLiteUtil.getString(obj, "P5378");
				
				c.agricola = SQLiteUtil.getString(obj, "agricola");
				c.p2100_tot = SQLiteUtil.getString(obj, "P2100_Tot");
				c.p2100_ok = SQLiteUtil.getString(obj, "P2100_Ok");
				c.p2400_tot = SQLiteUtil.getString(obj, "P2400_Tot");
				c.p2400_ok = SQLiteUtil.getString(obj, "P2400_Ok");
				c.pecuaria = SQLiteUtil.getString(obj, "pecuaria");
				c.p2500_tot = SQLiteUtil.getString(obj, "P2500_Tot");
				c.p2500_ok = SQLiteUtil.getString(obj, "P2500_Ok");
				c.p2700_tot = SQLiteUtil.getString(obj, "P2700_Tot");
				c.p2700_ok = SQLiteUtil.getString(obj, "P2700_Ok");
				c.forestal = SQLiteUtil.getString(obj, "forestal");
				c.p2300_tot = SQLiteUtil.getString(obj, "P2300_Tot");
				c.p2300_ok = SQLiteUtil.getString(obj, "P2300_Ok");
				c.estado = SQLiteUtil.getString(obj, "estado");
				c.tot = SQLiteUtil.getString(obj, "Tot");
				lista.add(c);
			}
		});
		return lista;
	}

	public List<CoberturaEnaho01AEntity> findCoberturaEnaho01A(String odei,String mes,String periodo, String conglomerado) throws SQLException {
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("a.PERIODO=",periodo);		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("a.ODEI=",odei);
		w.and("a.MES=",mes);
		w.and("a.CONGLOME=",conglomerado);
			
		String sql = "Select A.Periodo, A.Conglome, B.NroVivienda, B.Vivienda, D.Hogar, D.ResFin, C.NroReemplazo, \n"+
                          "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE   ( Select Count(*) \n"+
                     "         From CAMPOENA01_CAP_200 \n"+
                     "         Where Conglome = C.Conglome  And \n"+
                     "               Vivienda = C.Vivienda  And \n"+
                     "               Hogar    = D.Hogar        ) \n"+
                     "END as Tot200, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE   ( Select Count(*) \n"+
                     "         From CAMPOENA01_CAP_200 \n"+
                     "         Where Conglome = C.Conglome  And \n"+
                     "               Vivienda = C.Vivienda  And \n"+
                     "               Hogar    = D.Hogar     And \n"+
                     "               RTrim(LTrim(P212)) =  '1' ) \n"+
                     "END as Tot300, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE   ( Select Count(*) \n"+
                     "         From CAMPOENA01A_CAP_300 \n"+
                     "         Where Conglome = C.Conglome  And \n"+
                     "               Vivienda = C.Vivienda  And \n"+
                     "               Hogar    = D.Hogar     And \n"+
                     "               Completo ='1'             ) \n"+
                     "END as Dig300, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE   ( Select Count(*) \n"+
                     "         From CAMPOENA01_CAP_200 \n"+
                     "         Where Conglome = C.Conglome  And \n"+
                     "               Vivienda = C.Vivienda  And \n"+
                     "               Hogar    = D.Hogar     And \n"+
                     "               RTrim(LTrim(P213)) ='1'   ) \n"+
                     "END as Tot400, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE   ( Select Count(*) As Valor \n"+
                     "         From CAMPOENA01A_CAP_400 \n"+
                     "         Where Conglome = C.Conglome  And \n"+
                     "               Vivienda = C.Vivienda  And \n"+
                     "               Hogar    = D.Hogar     And \n"+
                     "               Completo='1'              ) \n"+
                     "END as Dig400, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE   ( Select Count(*) As Valor \n"+
                     "         From CAMPOENA01_CAP_200 \n"+
                     "         Where Conglome = C.Conglome  And \n"+
                     "               Vivienda = C.Vivienda  And \n"+
                     "               Hogar    = D.Hogar     And \n"+
                     "               LTrim(RTrim(P214)) = '1'  ) \n"+
                     "END as Tot500, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE        (CASE WHEN ( Select Count(*) \n"+
                     "                        From CAMPOENA01A_CAP_500E \n"+
                     "                        Where Conglome = C.Conglome  And \n"+
                     "                              Vivienda = C.Vivienda  And \n"+
                     "                              Hogar    = D.Hogar     And \n"+
                     "                             (p560 = '2' Or P560C='2' Or P560E='1' Or \n"+
                     "                              ( P560E ='2' And P560F1 <> '' And P560F2 <> '' ) Or \n"+
                     "                              (p560n >= 8  And p560n  <= 10 And p560d > 0)        )) > 0   THEN \n"+
                     "                ( Select CAST(Count(*)/10 as integer) \n"+
                     "                  From CAMPOENA01A_CAP_500E \n"+
                     "                  Where Conglome = C.Conglome  And \n"+
                     "                        Vivienda = C.Vivienda  And \n"+
                     "                        Hogar    = D.Hogar     And \n"+
                     "                       (p560 = '2' Or P560C='2' Or P560E='1' Or \n"+
                     "                        (P560E='2' And P560F1 <> '' And P560F2 <> '' ) Or \n"+
                     "                        (p560n >= 8 And p560n <= 10 And p560d > 0)        )) \n"+
                     "            ELSE '-' \n"+
                     "            END) \n"+
                     "END as Dig500, \n"+
                     "CASE WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '5' Or ResFin == '6' Or ResFin == '7')  THEN \n"+
                     "    '-' \n"+
                     "ELSE        (CASE WHEN ( ( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P212)) =  '1' ) == 0 Or \n"+
                     "                       ( Select Count(*) \n"+
                     "                         From CAMPOENA01A_CAP_300 \n"+
                     "                         Where Conglome = C.Conglome  And \n"+
                     "                               Vivienda = C.Vivienda  And \n"+
                     "                               Hogar    = D.Hogar     And \n"+
                     "                               Completo ='1'             ) == 0 Or \n"+
                     "                       (( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P212)) =  '1' ) <> ( Select Count(*) \n"+
                     "                                                                 From CAMPOENA01A_CAP_300 \n"+
                     "                                                                 Where Conglome = C.Conglome  And \n"+
                     "                                                                       Vivienda = C.Vivienda  And \n"+
                     "                                                                       Hogar    = D.Hogar     And \n"+
                     "                                                                       Completo ='1'             )) Or \n"+
                     "                        ( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P213)) ='1'   ) == 0 Or \n"+
                     "                       ( Select Count(*) As Valor \n"+
                     "                         From CAMPOENA01A_CAP_400 \n"+
                     "                         Where Conglome = C.Conglome  And \n"+
                     "                               Vivienda = C.Vivienda  And \n"+
                     "                               Hogar    = D.Hogar     And \n"+
                     "                               Completo='1'              ) == 0 Or \n"+
                     "                       (( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P213)) ='1'   ) <> ( Select Count(*) As Valor \n"+
                     "                                                                 From CAMPOENA01A_CAP_400 \n"+
                     "                                                                 Where Conglome = C.Conglome  And \n"+
                     "                                                                       Vivienda = C.Vivienda  And \n"+
                     "                                                                       Hogar    = D.Hogar     And \n"+
                     "                                                                       Completo='1'              )) Or \n"+
                     "                        ( Select Count(*) As Valor \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                LTrim(RTrim(P214)) = '1'  ) == 0 Or \n"+
                     "                        ( Select CAST(Count(*)/10 as integer) \n"+
                     "                          From CAMPOENA01A_CAP_500E \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                               (p560 = '2' Or P560C='2' Or P560E='1' Or \n"+
                     "                               (P560E='2' And P560F1 <> '' And P560F2 <> '' ) Or \n"+
                     "                               (p560n >= 8 And p560n <= 10 And p560d > 0)        )) == 0 Or \n"+
                     "                       (( Select Count(*) As Valor \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                LTrim(RTrim(P214)) = '1'  ) <> ( Select CAST(Count(*)/10 as integer) \n"+
                     "                                                                 From CAMPOENA01A_CAP_500E \n"+
                     "                                                                 Where Conglome = C.Conglome  And \n"+
                     "                                                                       Vivienda = C.Vivienda  And \n"+
                     "                                                                       Hogar    = D.Hogar     And \n"+
                     "                                                                      (p560 = '2' Or P560C='2' Or P560E='1' Or \n"+
                     "                                                                      (P560E='2' And P560F1 <> '' And P560F2 <> '' ) Or \n"+
                     "                                                                      (p560n >= 8 And p560n <= 10 And p560d > 0)        )))   )   THEN \n"+
                     "                 'Pendiente' \n"+
                     "            ELSE 'Ok' \n"+
                     "            END) \n"+
                     "END as Estado, \n"+
                     "CASE WHEN ( ResFin == '5' Or ResFin == '7')  THEN \n"+
                     "    '1' \n"+
                     "     WHEN ( ResFin == '3' Or ResFin == '4' Or ResFin == '6')  THEN \n"+
                     "    '0' \n"+
                     "ELSE        (CASE WHEN ( ( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P212)) =  '1' ) == 0 Or \n"+
                     "                       ( Select Count(*) \n"+
                     "                         From CAMPOENA01A_CAP_300 \n"+
                     "                         Where Conglome = C.Conglome  And \n"+
                     "                               Vivienda = C.Vivienda  And \n"+
                     "                               Hogar    = D.Hogar     And \n"+
                     "                               Completo ='1'             ) == 0 Or \n"+
                     "                       (( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P212)) =  '1' ) <> ( Select Count(*) \n"+
                     "                                                                 From CAMPOENA01A_CAP_300 \n"+
                     "                                                                 Where Conglome = C.Conglome  And \n"+
                     "                                                                       Vivienda = C.Vivienda  And \n"+
                     "                                                                       Hogar    = D.Hogar     And \n"+
                     "                                                                       Completo ='1'             )) Or \n"+
                     "                        ( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P213)) ='1'   ) == 0 Or \n"+
                     "                       ( Select Count(*) As Valor \n"+
                     "                         From CAMPOENA01A_CAP_400 \n"+
                     "                         Where Conglome = C.Conglome  And \n"+
                     "                               Vivienda = C.Vivienda  And \n"+
                     "                               Hogar    = D.Hogar     And \n"+
                     "                               Completo='1'              ) == 0 Or \n"+
                     "                       (( Select Count(*) \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                RTrim(LTrim(P213)) ='1'   ) <> ( Select Count(*) As Valor \n"+
                     "                                                                 From CAMPOENA01A_CAP_400 \n"+
                     "                                                                 Where Conglome = C.Conglome  And \n"+
                     "                                                                       Vivienda = C.Vivienda  And \n"+
                     "                                                                       Hogar    = D.Hogar     And \n"+
                     "                                                                       Completo='1'              )) Or \n"+
                     "                        ( Select Count(*) As Valor \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                LTrim(RTrim(P214)) = '1'  ) == 0 Or \n"+
                     "                        ( Select CAST(Count(*)/10 as integer) \n"+
                     "                          From CAMPOENA01A_CAP_500E \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                               (p560 = '2' Or P560C='2' Or P560E='1' Or \n"+
                     "                               (P560E='2' And P560F1 <> '' And P560F2 <> '' ) Or \n"+
                     "                               (p560n >= 8 And p560n <= 10 And p560d > 0)        )) == 0 Or \n"+
                     "                       (( Select Count(*) As Valor \n"+
                     "                          From CAMPOENA01_CAP_200 \n"+
                     "                          Where Conglome = C.Conglome  And \n"+
                     "                                Vivienda = C.Vivienda  And \n"+
                     "                                Hogar    = D.Hogar     And \n"+
                     "                                LTrim(RTrim(P214)) = '1'  ) <> ( Select CAST(Count(*)/10 as integer) \n"+
                     "                                                                 From CAMPOENA01A_CAP_500E \n"+
                     "                                                                 Where Conglome = C.Conglome  And \n"+
                     "                                                                       Vivienda = C.Vivienda  And \n"+
                     "                                                                       Hogar    = D.Hogar     And \n"+
                     "                                                                      (p560 = '2' Or P560C='2' Or P560E='1' Or \n"+
                     "                                                                      (P560E='2' And P560F1 <> '' And P560F2 <> '' ) Or \n"+
                     "                                                                      (p560n >= 8 And p560n <= 10 And p560d > 0)        )))   )   THEN \n"+
                     "                 '0' \n"+
                     "            ELSE '1' \n"+
                     "            END) \n"+
                     "END as Tot \n"+
                     "From CAMPO_CONGLOMERADO A \n"+
                     "Left Join CAMPO_VIVIENDA_MARCO B On ( A.Conglome=B.Conglome ) \n"+
                     "Left Join CAMPO_VIVIENDA C On ( B.Conglome=C.Conglome And B.Vivienda=C.Vivienda ) \n"+
                     "Left Join CAMPO_HOGAR D On ( C.Conglome = D.Conglome And c.Vivienda = D.Vivienda ) \n"+
                     w.getSql()+" \n" +
			         "Order By A.Conglome,B.NroVivienda";
				     
		
		final List<CoberturaEnaho01AEntity> lista = new ArrayList<CoberturaEnaho01AEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor obj) {
				CoberturaEnaho01AEntity c = new CoberturaEnaho01AEntity();
				c.periodo = SQLiteUtil.getString(obj, "PERIODO");
				c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogar = SQLiteUtil.getString(obj, "HOGAR");
				c.resfin = SQLiteUtil.getString(obj, "RESFIN");
				c.nroreemplazo = SQLiteUtil.getString(obj, "NROREEMPLAZO");
				
				c.tot200 = SQLiteUtil.getString(obj, "Tot200");
				c.tot300 = SQLiteUtil.getString(obj, "Tot300");
				c.dig300 = SQLiteUtil.getString(obj, "Dig300");
				c.tot400 = SQLiteUtil.getString(obj, "Tot400");
				c.dig400 = SQLiteUtil.getString(obj, "Dig400");
				c.tot500 = SQLiteUtil.getString(obj, "Tot500");
				c.dig500 = SQLiteUtil.getString(obj, "Dig500");
				c.estado = SQLiteUtil.getString(obj, "Estado");
				c.tot = SQLiteUtil.getString(obj, "Tot");
				lista.add(c);
			}
		});
		return lista;
	}
	
	public List<CoberturaEna01AProductosEntity> findCoberturaEnaho01AProductos(String odei,String mes,String periodo, String conglomerado) throws SQLException {		
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("a.PERIODO=",periodo);
		w1.and("a.ODEI=",odei);
		w1.and("a.MES=",mes);
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("a.CONGLOME=",conglomerado);
		
		String sql = "SELECT *, \n " + 
					 " (CASE WHEN  RESFIN = '1'  OR RESFIN = '2' THEN \n"+ 
					 " CASE WHEN  TOT_601_1 <> 0 And TOT_601_2 <> 0 And TOT_601_1 + TOT_601_2 < 203 THEN 'PEND.'  ELSE 'OK' END \n"+
					 " WHEN RESFIN <> '1'  AND RESFIN <> '2' THEN '-'  END) AS ESTADO \n" +
					 " ,TOT_601_1 + TOT_601_2  AS P601_Ok FROM \n" +
					 " (SELECT A.PERIODO,A.CONGLOME,B.NROVIVIENDA,B.VIVIENDA,D.HOGAR,D.RESFIN,C.NROREEMPLAZO, \n" +
					 " (SELECT COUNT(p601b) AS Valor FROM  CAMPOENA01_CAP_601 WHERE p601b='1' AND conglome=A.CONGLOME AND Vivienda=D.VIVIENDA AND Hogar=D.HOGAR ) as TOT_601_1, \n" +
					 " (SELECT COUNT(p601b) AS Valor FROM  CAMPOENA01_CAP_601 WHERE p601b='2' AND conglome=A.CONGLOME AND Vivienda=D.VIVIENDA AND Hogar=D.HOGAR ) as TOT_601_2 \n"+
 					 " FROM CAMPO_CONGLOMERADO A \n"+  
 					 " LEFT JOIN CAMPO_VIVIENDA_MARCO B ON ( A.CONGLOME=B.CONGLOME ) \n"+  
 					 " LEFT JOIN CAMPO_VIVIENDA C ON ( B.CONGLOME=C.CONGLOME AND B.VIVIENDA=C.VIVIENDA ) \n" +  
 					 " LEFT JOIN CAMPO_HOGAR D ON ( C.CONGLOME = D.CONGLOME AND C.VIVIENDA = D.VIVIENDA ) \n" +  
 					 w.getSql()+" \n" +
 					 " ) " +
					 "Order By Conglome,NroVivienda  \n";
		
		final List<CoberturaEna01AProductosEntity> lista = new ArrayList<CoberturaEna01AProductosEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaEna01AProductosEntity c = new CoberturaEna01AProductosEntity();
			/*	c.periodo = SQLiteUtil.getString(obj, "PERIODO");
				c.conglome = SQLiteUtil.getString(obj, "CONGLOME"); */
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogar = SQLiteUtil.getString(obj, "HOGAR");
				c.resfin = SQLiteUtil.getString(obj, "RESFIN");
				c.nroreemplazo = SQLiteUtil.getString(obj, "NROREEMPLAZO");
				c.p601Ok = SQLiteUtil.getString(obj, "P601_Ok");
				c.p601_1 = SQLiteUtil.getString(obj, "TOT_601_1");
				c.p601_2 = SQLiteUtil.getString(obj, "TOT_601_2");
				c.estado = SQLiteUtil.getString(obj, "ESTADO");
				/*c.cap100 = SQLiteUtil.getString(obj, "CAP100");
				c.cap200 = SQLiteUtil.getString(obj, "CAP200");
				c.cap602 = SQLiteUtil.getString(obj, "CAP602");
				c.cap602a = SQLiteUtil.getString(obj, "CAP602A");
				c.cap603 = SQLiteUtil.getString(obj, "CAP603");
				c.cap604 = SQLiteUtil.getString(obj, "CAP604");
				c.cap605 = SQLiteUtil.getString(obj, "CAP605");
				c.cap606 = SQLiteUtil.getString(obj, "CAP606");
				c.cap606d = SQLiteUtil.getString(obj, "CAP606D");
				c.cap607 = SQLiteUtil.getString(obj, "CAP607");
				c.cap609 = SQLiteUtil.getString(obj, "CAP609");				
				c.cap610 = SQLiteUtil.getString(obj, "CAP610");
				c.cap611 = SQLiteUtil.getString(obj, "CAP611");
				c.cap612 = SQLiteUtil.getString(obj, "CAP612");
				c.cap612a = SQLiteUtil.getString(obj, "CAP612A");
				c.cap700 = SQLiteUtil.getString(obj, "CAP700");
				c.cap710 = SQLiteUtil.getString(obj, "CAP710");
				c.cap800 = SQLiteUtil.getString(obj, "CAP800");
				c.estado = SQLiteUtil.getString(obj, "ESTADO");*/
				lista.add(c);
			}
		});
		return lista;
	}

	
	public List<CoberturaEna04Entity> findCoberturaEna04(String odei, String mes, String periodo, String conglomerado) throws SQLException {		
		//WhereSql w1 = new WhereSqlDinamico();
		//w1.and("a.PERIODO=",periodo);		
		//WhereSqlDinamico w = new WhereSqlDinamico();
		//w.and(w1);
		//w1.and("a.CONGLOME=",conglomerado);
		
		String sql = "SELECT A.*, CASE WHEN COMPLETO = '1' AND (E20 = 'OK' OR E20 = '-')  AND (E30 = 'OK' OR E30 = '-') AND (E40 = 'OK' OR E40 = '-') AND (E20 = 'OK' OR E30 = 'OK' OR E40 = 'OK') AND E50 = 'OK' " +
				     " THEN 'OK' ELSE 'PEND.' END  AS ESTADO FROM (SELECT C.NROVIVIENDA,A.CONGLOME,A.VIVIENDA,A.HOGAR,P201,P202A,P202B,P507,P510A,P510B,P5117,P517,P517B,P517C,'PRINCIPAL' AS ACTIVID,D.COMPLETO AS COMPLETO, "+
				     "CASE WHEN E13A<>'1' AND E13B<>'2' AND E13C<>'3'  THEN '-' ELSE  E13A END  AS E13A, "+
				     "CASE WHEN E13A<>'1' AND E13B<>'2' AND E13C<>'3'  THEN '-' ELSE  E13B END  AS E13B, "+
				     "CASE WHEN E13A<>'1' AND E13B<>'2' AND E13C<>'3'  THEN '-' ELSE  E13C END AS E13C, "+
				     "CASE WHEN E13A = '1' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND MODULO='14' AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND MODULO='16' AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '-' END  AS  E20, "+
				     "CASE WHEN E13B = '2' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND MODULO='17' AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND MODULO='19' AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '-' END  AS  E30, "+
				     "CASE WHEN E13C = '3' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND MODULO='20' AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND MODULO='22' AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '-' END  AS  E40, "+
				     "CASE WHEN E8A > '1' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_3 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_4 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID  AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "WHEN E8A='1' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_3 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= D.ACTIVID AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '-' "+
				     "END AS  E50 "+
				     ",'0' AS TOT "+
				     "FROM CAMPOENA01_CAP_200 A  INNER JOIN CAMPOENA01A_CAP_500 B ON (A.CONGLOME=B.CONGLOME AND A.VIVIENDA=B.VIVIENDA AND A.HOGAR=B.HOGAR  AND A.P201=B.CODPERSO) "+
				     "INNER JOIN CAMPO_VIVIENDA C  ON  (A.CONGLOME=C.CONGLOME AND A.VIVIENDA=C.VIVIENDA) "+
				     "LEFT JOIN CAMPOENA04_CAP_1 D ON (A.CONGLOME=D.CONGLOME AND A.VIVIENDA=D.VIVIENDA AND A.HOGAR=D.HOGAR  AND A.P201=D.CODPERSO AND  D.ACTIVID='1') "+
				     "WHERE   ((P507='1' OR P507='2') AND (P510A='2' OR P510B='2') AND P5117='7') "+
				     "AND A.CONGLOME='"+conglomerado+"'"+
				     "UNION "+
				     "SELECT C.NROVIVIENDA,A.CONGLOME,A.VIVIENDA,A.HOGAR,P201,P202A,P202B,P507,P510A,P510B,P5117,P517,P517B,P517C,'SECUNDARIA' AS ACTIVID,E.COMPLETO AS COMPLETO, "+
				     "CASE WHEN E13A<>'1' AND E13B<>'2' AND E13C<>'3'  THEN '-' ELSE  E13A END  AS E13A, "+
				     "CASE WHEN E13A<>'1' AND E13B<>'2' AND E13C<>'3'  THEN '-' ELSE  E13B END  AS E13B, "+
				     "CASE WHEN E13A<>'1' AND E13B<>'2' AND E13C<>'3'  THEN '-' ELSE  E13C END AS E13C , "+
				     "CASE WHEN E13A = '1' THEN "+
				     "CASE WHEN (SELECT COUNT(*) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID=E.ACTIVID AND MODULO='14' AND COMPLETO='1') >0 "+
				     "AND (SELECT COUNT(*) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID=E.ACTIVID AND MODULO='16' AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END  "+
				     "ELSE '-' END  AS  E20, "+
				     "CASE WHEN E13B = '2' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID AND MODULO='17' AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID AND MODULO='19' AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '-' END  AS  E30, "+
				     "CASE WHEN E13C = '3' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID AND MODULO='20' AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_2 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID AND MODULO='22' AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '-' END  AS  E40, "+
				     "CASE WHEN E8A > '1' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_3 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID AND COMPLETO='1') > 0 "+
				     "AND (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_4 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID  AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "WHEN E8A='1' THEN "+
				     "CASE WHEN (SELECT COUNT(CONGLOME) AS VALOR FROM CAMPOENA04_CAP_3 WHERE CONGLOME= A.CONGLOME AND VIVIENDA=A.VIVIENDA AND HOGAR=A.HOGAR AND CODPERSO=D.CODPERSO AND ACTIVID= E.ACTIVID AND COMPLETO='1') > 0 "+
				     "THEN 'OK' ELSE 'PEND.' END "+
				     "ELSE '' "+
				     "END "+
				     "AS  E50 "+
				     ",'0' AS TOT "+
				     "FROM CAMPOENA01_CAP_200 A  INNER JOIN CAMPOENA01A_CAP_500 B ON (A.CONGLOME=B.CONGLOME AND A.VIVIENDA=B.VIVIENDA AND A.HOGAR=B.HOGAR  AND A.P201=B.CODPERSO) "+
				     
					 "left join CAMPO_CONGLOMERADO F \n"+
					 "Left Join CAMPO_VIVIENDA_MARCO G On ( F.Conglome=G.Conglome ) \n"+
					 "INNER JOIN CAMPO_VIVIENDA C  ON  (A.CONGLOME=C.CONGLOME AND A.VIVIENDA=C.VIVIENDA AND G.Conglome=C.Conglome And G.Vivienda=C.Vivienda ) "+
				     "INNER JOIN CAMPOENA01A_CAP_500A D ON (A.CONGLOME=D.CONGLOME AND A.VIVIENDA=D.VIVIENDA AND A.HOGAR=D.HOGAR  AND A.P201=D.CODPERSO) "+
				     "LEFT JOIN CAMPOENA04_CAP_1 E ON (A.CONGLOME=E.CONGLOME AND A.VIVIENDA=E.VIVIENDA AND A.HOGAR=E.HOGAR  AND A.P201=E.CODPERSO AND  E.ACTIVID='2') "+
				     "WHERE  (P517='1' OR P517='2') AND (P517B='2' OR P517C='2')  "+
				     "AND A.CONGLOME='"+conglomerado+"'";
		
					 sql+=((odei!=null && !odei.isEmpty())?" And f.ODEI='"+odei+"' \n":"");
					 sql+=((mes!=null && !mes.isEmpty())?" And f.MES='"+mes+"' \n":"");
		
					 sql+=") AS A "+ 
				     "ORDER BY A.NROVIVIENDA, A.VIVIENDA, A.HOGAR, A.P201";
		
		//w1+=((odei!=null && !odei.isEmpty())?" And e.ODEI='"+odei+"' \n":"");
		//w1+=((mes!=null && !mes.isEmpty())?" And e.MES='"+mes+"' \n":"");
				//w1.getSql();  //+" \n" +
//				     "WHERE a.CONGLOME='7561' -- AND a.PERIODO='1'   \n" +
			/*	") AS a \n" +
				
				     "ORDER BY a.CONGLOME,a.NROVIVIENDA \n";*/		

		final List<CoberturaEna04Entity> lista = new ArrayList<CoberturaEna04Entity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaEna04Entity c = new CoberturaEna04Entity();
		/*		c.periodo = SQLiteUtil.getString(obj, "PERIODO");
				c.conglome = SQLiteUtil.getString(obj, "CONGLOME"); */
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogar = SQLiteUtil.getString(obj, "HOGAR");
				c.p201 = SQLiteUtil.getString(obj, "P201");
				c.actividad= SQLiteUtil.getString(obj, "ACTIVID");
				c.p202a= SQLiteUtil.getString(obj, "P202A");
				c.p202b = SQLiteUtil.getString(obj, "P202B");
				c.p507 = SQLiteUtil.getString(obj, "P507");
				c.p510a = SQLiteUtil.getString(obj, "P510A");
				c.p510b = SQLiteUtil.getString(obj, "P510B");
				c.p5117 = SQLiteUtil.getString(obj, "P5117");
				c.p517 = SQLiteUtil.getString(obj, "P517");
				c.p517b = SQLiteUtil.getString(obj, "P517B");
				c.p517c = SQLiteUtil.getString(obj, "P517C");
				c.e13a = SQLiteUtil.getString(obj, "E13A");
				c.e13b = SQLiteUtil.getString(obj, "E13B");
				c.e13c = SQLiteUtil.getString(obj, "E13C");
				c.e20 = SQLiteUtil.getString(obj, "E20");
				c.e30 = SQLiteUtil.getString(obj, "E30");
				c.e40 = SQLiteUtil.getString(obj, "E40");
				c.e50 = SQLiteUtil.getString(obj, "E50");
				c.estado = SQLiteUtil.getString(obj, "ESTADO");
				//c.tot = SQLiteUtil.getString(obj, "TOT");
				lista.add(c);
			}
		});		
		return lista;
	}

		
	public List<Hogar> findByViviendaParaListaEnApertura(final Vivienda v) throws SQLException {
		WhereSql w = new WhereSql();
		w.and("CONGLOME=",v.getConglomerado().getCodigo());
		w.and("VIVIENDA=",v.getCodigo());		
		
		SelectSQLite<Hogar> s = new SelectSQLite<Hogar>(Hogar.class);
		s.setSelect("select *");
		s.setFrom("from "+T_HOGAR);
		s.setWhereHaving(w.getSql());
		s.setOrderby("order by HOGAR_ORDEN ASC");
		s.setSeteador(new SeteadorSQLite<Hogar>() {			
			@Override
			public void ejecutar(Cursor cr, Hogar obj) {
				obj.setVivienda(v);
				
				obj.setCodigo(SQLiteUtil.getString(cr, "HOGAR"));
				obj.setOrden(SQLiteUtil.getString(cr, "HOGAR_ORDEN"));
				
				MiembroHogar m = new MiembroHogar();
				m.setNombres(SQLiteUtil.getString(cr, "NOMBRE_JEFE"));
				m.setApellidos(SQLiteUtil.getString(cr, "APELLIDO_JEFE"));
				obj.setJefe(m);
				obj.setResultadoFinal(SQLiteUtil.getString(cr, "RESFIN"));		
				
			}
		});		
		return s.getLista(dbh);
	}
	
	public List<VisitaEncuestadorEntity> findVisitasEncuestadorOrdenAscendente(String c, String v, String h) {	
		VisitaEncuestadorEntity bean = new VisitaEncuestadorEntity();
		String fieldNames[] = bean.getFieldsNames(); 
		return getBeans(T_VISITA_ENC,"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '' ) ", 
				new String[]{c,v,h},
				     " VISITA_ORDEN ASC",
				VisitaEncuestadorEntity.class,-1,-1,fieldNames);
	}

	public List<VisitaEncuestadorEntity> findVisitasEncuestadorOrdenDescendente(String c, String v, String h) {	
		VisitaEncuestadorEntity bean = new VisitaEncuestadorEntity();
		String fieldNames[] = bean.getFieldsNames(); 
		return getBeans(T_VISITA_ENC,"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '' ) ", 
				new String[]{c,v,h},
				     " VISITA_ORDEN DESC",
				VisitaEncuestadorEntity.class,-1,-1,fieldNames);
	}
	
	public List<VisitaSupervisorEntity> findVisitasSupervisorOrdenDescendente(String c, String v, String h) {	
		VisitaSupervisorEntity bean = new VisitaSupervisorEntity();
		String fieldNames[] = bean.getFieldsNames(); 
		return getBeans(T_VISITA_SUP,"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '' ) ", 
				new String[]{c,v,h},
				     " VISITA_ORDEN DESC",
				VisitaSupervisorEntity.class,-1,-1,fieldNames);
	}
	
	public boolean existeVisitaEncuestadorSinOrden(String c, String v, String h)  {
		
		String sql = " SELECT COUNT(CONGLOME) AS N FROM " + T_VISITA_ENC + " \n" +
				" WHERE conglome = ? AND vivienda = ? AND hogar = ? AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '' ) \n" +
				" AND (VISITA_ORDEN IS NULL OR VISITA_ORDEN = '')  ";
		Integer n=0;
		try {
			n = (Integer)SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
				@Override
				public Object execute(Cursor cr) throws SQLException {
					return SQLiteUtil.getInteger(cr, "N");
				}
			},c,v,h);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if(n==null || n==0)
			return false;

		return true;
	}
	
	public void actualizaVisitaEncuestadorSinOrden(String c,String v,String h) {
		WhereSql w = new WhereSql();
		
		try {
			w.and("CONGLOME=",c);
			w.and("VIVIENDA=",v);
			w.and("HOGAR=",h);
			w.and("(VISITA_ORDEN IS NULL OR VISITA_ORDEN = '')");
			
			} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String sql = "UPDATE "+ T_VISITA_ENC +" SET VISITA_ORDEN = VISITA " + w.getSql();
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	
	public List<VisitaEncuestadorEntity> findVisitasActivasInactivasEncuestadorOrdenDescendiente(String c, String v, String h) {	
		VisitaEncuestadorEntity bean = new VisitaEncuestadorEntity();
		String fieldNames[] = bean.getFieldsNames();
		return getBeans(T_VISITA_ENC,"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				new String[]{c,v,h},
				     " VISITA DESC",
				VisitaEncuestadorEntity.class,-1,-1,fieldNames);
	}
	
	
	public Integer findVisitasActivasSinAperturar(String c, String v, String h) throws SQLException {
		String sql = " SELECT SUM(V.RESULTADO) as COMPLETO FROM ( \n"+
				" SELECT CASE WHEN resultado is not null THEN CAST(RESULTADO AS INTEGER) ELSE -10000 END AS RESULTADO \n "+
				" FROM CAMPO_VISITA_ENCUESTADOR \n "+
				" WHERE CONGLOME = ? AND VIVIENDA = ? AND HOGAR = ? AND ACTIVO='1') AS V ";
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "COMPLETO");
			}
		},c,v,h);
		if(n==null)
			return 0;
		return n;
	}
	
	
	
	public List<VisitaEncuestadorEntity> findVisitasEncuestadorTipo2(String c, String v, String h) {	
		VisitaEncuestadorEntity bean = new VisitaEncuestadorEntity();
		String fieldNames[] = bean.getFieldsNames();
		return getBeans(T_VISITA_ENC,"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND RESULTADO=2 AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
				new String[]{c,v,h},
				     " VISITA_ORDEN DESC",
				VisitaEncuestadorEntity.class,-1,-1,fieldNames);
	}
	
	public List<VisitaSupervisorEntity> findVisitasSupervisorOrdenAscendiente(
			String c, String v, String h) throws SQLException {
		return findVisitasSupervisor(c, v, h," VISITA_ORDEN ASC");
	}
	
	public List<VisitaSupervisorEntity> findVisitasSupervisorOrdenDescendiente(
			String c, String v, String h) throws SQLException {
		return findVisitasSupervisor(c, v, h," VISITA_ORDEN DESC");
	}
	private List<VisitaSupervisorEntity> findVisitasSupervisor(
			String c, String v, String h, String orderby) throws SQLException {
		VisitaSupervisorEntity bean = new VisitaSupervisorEntity();
		
		List<VisitaSupervisorEntity> lista = getBeans(T_VISITA_SUP,"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '') ", 
				new String[]{c,v,h},
				     orderby,
				VisitaSupervisorEntity.class,-1,-1,bean.getFieldsNames());
		
		HogarEntity hogar = new HogarEntity();
		hogar.codsuploc = findValorHogarByColumna(c,v,h,"CODSUPLOC");
		
		for(VisitaSupervisorEntity vs : lista) {
			vs.hogarEntity = hogar;
		}
		return lista;
	}
	
	public boolean existeVisitaSupervisorSinOrden(String c, String v, String h)  {
		
		String sql = " SELECT COUNT(CONGLOME) AS N FROM " + T_VISITA_SUP + " \n" +
				" WHERE conglome = ? AND vivienda = ? AND hogar = ? AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '' ) \n" +
				" AND (VISITA_ORDEN IS NULL OR VISITA_ORDEN = '')  ";
		Integer n=0;
		try {
			n = (Integer)SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
				@Override
				public Object execute(Cursor cr) throws SQLException {
					return SQLiteUtil.getInteger(cr, "N");
				}
			},c,v,h);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if(n==null || n==0)
			return false;

		return true;
	}

	public void actualizaVisitaSupervisorSinOrden(String c,String v,String h) {
		WhereSql w = new WhereSql();
		
		try {
			w.and("CONGLOME=",c);
			w.and("VIVIENDA=",v);
			w.and("HOGAR=",h);
			w.and("(VISITA_ORDEN IS NULL OR VISITA_ORDEN = '')");
			
			} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String sql = "UPDATE "+ T_VISITA_SUP +" SET VISITA_ORDEN = VISITA " + w.getSql();
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public List<VisitaSupervisorEntity> findVisitasSupervisorTodosOrdenDescendiente(
			String c, String v, String h) throws SQLException {
		VisitaSupervisorEntity bean = new VisitaSupervisorEntity();
		
		List<VisitaSupervisorEntity> lista = getBeans(T_VISITA_SUP,"CONGLOME=? AND VIVIENDA=? AND HOGAR=? ", 
				new String[]{c,v,h},
				     " VISITA DESC",
				VisitaSupervisorEntity.class,-1,-1,bean.getFieldsNames());
		
		HogarEntity hogar = new HogarEntity();
		hogar.codsuploc = findValorHogarByColumna(c,v,h,"CODSUPLOC");
		
		for(VisitaSupervisorEntity vs : lista) {
			vs.hogarEntity = hogar;
		}
		return lista;
	}


	/*
	public <T> List<T> getBeans(String tableName, String whereClause, String[] whereClauseValues, 
			String orderBy, Class<? extends Entity> clase, int from, int to, String... others) {
	 */
	
	public void actualizarVisitaEncuestador(Context context, RegistroImpl registro) throws SQLException, ParseException {
		//SQLiteUtil.saveOrUpdate(dbh, T_VISITA_ENC, registro);
		saveOrUpdate(T_VISITA_ENC, registro, null);
		
		//Actualizando RESFIN de Campo_Hogar
		String c = registro.getValorString("CONGLOME");
		String v = registro.getValorString("VIVIENDA");
		String h = registro.getValorString("HOGAR");
		actualizarResultadoFinalHogar(context,c,v,h);
	}
	
//	public void saveorupdateCaptura(RegistroImpl registro) throws SQLException {
//		
//		String sql = "Insert Into "+T_CAPTURA_GPS+" (METODO,FECHA,NRO_CAPTURA,LATITUD_GPS,LONGITUD_GPS,CONGLOME,VIVIENDA,HOGAR,VISITA,TIPO_VISITA,FRAGMENTO) Values ('"+registro.getValorString("METODO")+"','"+
//		registro.getValorString("FECHA")+"','"+registro.getValorString("NRO_CAPTURA")+"','"+registro.getValorString("LATITUD_GPS")+"','"+registro.getValorString("LONGITUD_GPS")+"','"+ 
//		registro.getValorString("CONGLOME") + "','" + registro.getValorString("VIVIENDA") + "','" + registro.getValorString("HOGAR") + "','" + registro.getValorString("VISITA") + "','" + registro.getValorString("TIPO_VISITA") + "','" + registro.getValorString("FRAGMENTO") + "')";
//		SQLiteUtil.executeUpdate(dbh, sql);
//	}

	
	public void actualizarVisitaLugarOtro(VisitaEncuestadorEntity vise, String lugarOtro) throws SQLException {
		RegistroImpl registro = new RegistroImpl(); 
		int nVisita = vise.visita.intValueExact();
		registro.agregar("CONGLOME", vise.conglome);
		registro.agregar("VIVIENDA", vise.vivienda);
		registro.agregar("HOGAR", vise.hogar);
		registro.agregar("VISITA", ""+nVisita);		
		registro.agregar("LUGAR_OTRO", ""+lugarOtro);		
		saveOrUpdate(T_VISITA_ENC, registro, null);
	}
	
	public void actualizarVisitaLugarOtro(VisitaSupervisorEntity vise, String lugarOtro) throws SQLException {
		RegistroImpl registro = new RegistroImpl(); 
		int nVisita = vise.visita.intValueExact();
		registro.agregar("CONGLOME", vise.conglome);
		registro.agregar("VIVIENDA", vise.vivienda);
		registro.agregar("HOGAR", vise.hogar);
		registro.agregar("VISITA", ""+nVisita);		
		registro.agregar("LUGAR_OTRO", ""+lugarOtro);		
		saveOrUpdate(T_VISITA_SUP, registro, null);
	}
	
	public String findLugarOtroByVisita(AbstractVisitaEntity ve) {
		int nVisita = ve.visita.intValueExact();
		String c = ve.conglome;
		String v = ve.vivienda;
		String h = ve.hogar;
		Integer n = nVisita;
		AbstractVisitaEntity ventidad = null;
		String tabla = "";
		if(ve instanceof VisitaEncuestadorEntity)
			tabla = T_VISITA_ENC;
		else if(ve instanceof VisitaSupervisorEntity)
			tabla = T_VISITA_SUP;
		ventidad = (AbstractVisitaEntity) getBean(tabla, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND VISITA=? ",
				"VIVIENDA asc",
				AbstractVisitaEntity.class, c,v,h,n.toString());
		
		return ventidad!=null ? ventidad.lugar_otro : null;
	}
	
	public void eliminar(Context context, VisitaEncuestadorEntity v) throws SQLException, ParseException {
		VisitaEncuestadorEntity uv = findUltimaVisitaEncuestadorByHogar(v.conglome,v.vivienda,v.hogar);
		eliminar(T_VISITA_ENC,v,uv);
		actualizarResultadoFinalHogar(context,v.conglome,v.vivienda,v.hogar);
	}
	
	//ALGORITMO PARA CALCULAR RESULTADO FINAL DEL HOGAR
	//Obtiene 5 o 7 o el MENOR valor de los resultados de las visitas	
	public Integer getResultadoFinalHogarCalculado(Context context, String conglomerado, String vivienda, String hogar) throws SQLException {
		String tablaVisita;
		if(Preferencias.getSubsistema(context)==SubsistemaSistemaEntrevistas.SUPERVISION) {
			tablaVisita = T_VISITA_SUP;
		}
		else {
			tablaVisita = T_VISITA_ENC;	
		}			
		
		String sql;
		
		//1. Obteniendo 5 o 7
		sql = "select CONGLOME,VIVIENDA,HOGAR,CAST(RESULTADO AS INTEGER) AS R from "+tablaVisita+
			     " where CONGLOME=? AND VIVIENDA=? AND HOGAR=?" +
			     " and (R=5 OR R=7) and (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')"+
			     " order by visita desc"
			     ;
		
		Integer r = (Integer)SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "R");
			}
		}, conglomerado,vivienda,hogar);
		
		if(r!=null)
			return r;
				
		//2. Obteniendo el menor resultado
		sql = "select CONGLOME,VIVIENDA,HOGAR,min(R) R from ("+
				"select CONGLOME,VIVIENDA,HOGAR,CAST(RESULTADO AS INTEGER) AS R from "+tablaVisita+
				     " where R is not null and CONGLOME=? AND VIVIENDA=? AND HOGAR=?" +
				     " AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')" +
				     ") T"+
				     " group by CONGLOME,VIVIENDA,HOGAR"
				     ;		
		return (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {				
				return SQLiteUtil.getInteger(cr,"R");
			}
		},conglomerado,vivienda,hogar);
	}
	
	public void actualizarResultadoFinalHogar(Context context,String conglomerado, String vivienda, String hogar) throws SQLException, ParseException {
		Date fechaReferencia = new Date();
		boolean esRecuperacion = esRecuperacion(fechaReferencia,conglomerado, vivienda, hogar);
		
		
		//Actualizando el resultado final del hogar 	
		Integer res_nuevo = getResultadoFinalHogarCalculado(context,conglomerado, vivienda, hogar);
		if(res_nuevo!=null) {
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", conglomerado);
			r.agregar("VIVIENDA", vivienda);
			r.agregar("HOGAR", hogar);
			
			String fecha = DateUtil.DateToString(fechaReferencia,"dd/MM/yyyy");
			if(esRecuperacion) {
				r.agregar("FECRESREC", fecha);
			}
			else {
				r.agregar("FECRESFIN", fecha);
			}
			r.agregar("RESFIN", String.valueOf(res_nuevo));
			saveOrUpdate(T_HOGAR, r, null);
		}
	}

	public boolean esRecuperacion(Date fechaReferencia, String conglome, String vivienda, String hogar) throws ParseException {	
		List<VisitaEncuestadorEntity> lista = findVisitasEncuestadorOrdenDescendente(conglome,vivienda,hogar);
		if(lista.isEmpty())
			return false;
		else {
			VisitaEncuestadorEntity primeraVisita = lista.get(lista.size()-1);
			Date f1 = DateUtil.StringToDate(primeraVisita.fecha_entre, "dd/MM/yyyy");
			if(f1!=null) {
				Date f2 = fechaReferencia;
						
				final long MILLSECS_PER_DAY = 24 * 60 * 60 * 1000; //Milisegundos al día 
				long diferencia = ( f2.getTime() - f1.getTime() )/MILLSECS_PER_DAY; 
				return diferencia > 7;//mas de una semana (un periodo)
			}
			return false;
		}
	}

	public void actualizarVisitaSupervisor(Context context, RegistroImpl registro) throws SQLException, ParseException {
		//SQLiteUtil.saveOrUpdate(dbh, T_VISITA_SUP, registro);
		saveOrUpdate(T_VISITA_SUP, registro, null);
		
		//Actualizando RESFIN de Campo_Hogar
		String c = registro.getValorString("CONGLOME");
		String v = registro.getValorString("VIVIENDA");
		String h = registro.getValorString("HOGAR");
		actualizarResultadoFinalHogar(context,c,v,h);
	}
	
	public final VisitaEncuestadorEntity findUltimaVisitaEncuestadorByHogar(String c, String v, String h) throws SQLException {
		List<VisitaEncuestadorEntity> lista = findVisitasEncuestadorOrdenDescendente(c,v,h);
		if(lista.isEmpty())
			return null;		
		return lista.get(0);
	}
		
	public final VisitaSupervisorEntity findUltimaVisitaSupervisorByHogar(String c, String v, String h) throws SQLException {
		List<VisitaSupervisorEntity> lista = findVisitasSupervisorOrdenDescendente(c,v,h);
		if(lista.isEmpty())
			return null;		
		return lista.get(0);
	}
		
	public final VisitaEncuestadorEntity findUltimaVisitaActivasInactivasEncuestadorByHogar(String c, String v, String h) throws SQLException {
		List<VisitaEncuestadorEntity> lista = findVisitasActivasInactivasEncuestadorOrdenDescendiente(c,v,h);
		if(lista.isEmpty())
			return null;		
		return lista.get(0);
	}
		
	public final Integer findUltimaVisitaEncuestadorTipo2(String c, String v, String h) throws SQLException {
		List<VisitaEncuestadorEntity> lista = findVisitasEncuestadorTipo2(c,v,h);
		if(lista.isEmpty())
			return 0;		
		return lista.size();
	}
	
	public VisitaSupervisorEntity findUltimaSupervisionByHogar(
			String c,
			String v, 
			String h) throws SQLException {
		List<VisitaSupervisorEntity> lista = findVisitasSupervisorOrdenDescendiente(c,v,h);
		if(lista.isEmpty())
			return null;		
		return lista.get(0);
	}
	
	public VisitaSupervisorEntity findUltimaSupervisionTodosByHogar(
			String c,
			String v, 
			String h) throws SQLException {
		List<VisitaSupervisorEntity> lista = findVisitasSupervisorTodosOrdenDescendiente(c,v,h);
		if(lista.isEmpty())
			return null;		
		return lista.get(0);
	}
		
	public void eliminar(Context context,VisitaSupervisorEntity v) throws SQLException, ParseException {
		VisitaSupervisorEntity uv = findUltimaVisitaSupervisorByHogar(v.conglome,v.vivienda,v.hogar);
		eliminar(T_VISITA_SUP,v,uv);
		actualizarResultadoFinalHogar(context,v.conglome,v.vivienda,v.hogar);
	}

	private void eliminar(String tabla, AbstractVisitaEntity v, AbstractVisitaEntity ultimaVisita) throws SQLException {		
		WhereSql w = new WhereSql();
		w.and("CONGLOME=",v.conglome);
		w.and("VIVIENDA=",v.vivienda);
		w.and("HOGAR=",v.hogar);
		//w.and("VISITA='"+v.visita+"'");
		w.and("VISITA=?");	
		
		//ELIMINANDO
		w.setParametro(1,v.visita.intValueExact());
		//String sql = "delete from "+tabla+" "+w.getSql();
		String sql = "update "+tabla+" set activo=0 " + w.getSql();
		
		SQLiteUtil.executeUpdate(dbh, sql);
				
		//ACTUALIZANDO NUMEROS DE VISITA POSTERIORES: 
		//Edgar desactivo este bloque, para que nVisita ahora no debe alterarse.
		//NOTA: Quizás aquí se podría agregar columna VISITA_ORDEN, en lugar de nVisita
		for(int i=v.visita_orden.intValueExact() ; i<=ultimaVisita.visita_orden.intValueExact(); i++) {
			//w.setParametro(1,i);
			
			WhereSql w2 = new WhereSql();
			w2.and("CONGLOME=",v.conglome);
			w2.and("VIVIENDA=",v.vivienda);
			w2.and("HOGAR=",v.hogar);
			//w.and("VISITA='"+v.visita+"'");
			w2.and("ACTIVO=",1);
			w2.and("VISITA_ORDEN=",i);
			
			SQLiteUtil.executeUpdate(dbh, "update "+tabla+
					     " set VISITA_ORDEN="+(i-1)
					+" "+w2.getSql());
			
		}
		
	}

	public void actualizarHogar(RegistroImpl r) throws SQLException {
		SQLiteUtil.saveOrUpdate(dbh, T_HOGAR, r, null);
	}

	public String findValorHogarByColumna(String conglomerado, String vivienda, String hogar, String columna) throws SQLException {	
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", conglomerado);
		r.agregar("VIVIENDA", vivienda);
		r.agregar("HOGAR", hogar);
		//r.agregar("CONGLOME", h.getVivienda().getConglomerado().getCodigo());
		//r.agregar("VIVIENDA", h.getVivienda().getCodigo());
		//r.agregar("HOGAR", h.getCodigoString());		
		return SQLiteUtil.findValorByColumna(dbh, columna, T_HOGAR, r); 
	}
	
	public HogarEntity findHogarEntityByHogar(String c, String v, String h) {
		return (HogarEntity) getBean(T_HOGAR,
				     "CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				HogarEntity.class, c,v,h);
	}
	
	public HogarEntity findHogarEntityCompletoIncompletoByVivienda(String c, String v) {
		return (HogarEntity) getBean(T_HOGAR,
				     "CONGLOME=? AND VIVIENDA=? AND (RESFIN='1' Or RESFIN='2')",
				HogarEntity.class, c,v);
	}

	public void saveOrUpdateHogar(RegistroImpl reg) throws SQLException {
		SQLiteUtil.saveOrUpdate(dbh, T_HOGAR, reg, new OnSaveOrUpdateListener() {			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg)
					throws SQLException {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg)
					throws SQLException {				
//				String modelo = android.os.Build.MODEL;
//				String androidVersion = android.os.Build.VERSION.RELEASE;								
//				reg.agregar("MOVIL", modelo+" / "+androidVersion);
			}
		});
	}

	public void saveOrUpdateViviendaReemplazo(RegistroImpl reg) throws SQLException {
		SQLiteUtil.saveOrUpdate(dbh, T_VIVIENDA_REEMPLAZO, reg, null);
	}	
	//Ver implementacion de Entrada.vb:Asigna_Fecha()
	public Date findFechaEntrevista(String c, String v, String h) throws ParseException {
		//return new Date();
		
		int modoPrograma = 2;
		
		Date fecha = null;
		if(modoPrograma==1) {
			fecha = new Date();
		}
		else if(modoPrograma==2) {
			List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
					     "CONGLOME=? AND VIVIENDA=? AND HOGAR=? " +
					     "AND (RESULTADO='1' OR RESULTADO='2')" +
					     "AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
					     "Conglome,Vivienda,Hogar,Visita",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = DateUtil.StringToDate(lista.get(0).fecha_entre);
			else
				fecha = new Date();
		}
		
		return fecha;
		
		/*
		Dim dfecha As Date
        If (Not F_HayContenido(cDia)) And (Not F_HayContenido(cMes)) And (Not F_HayContenido(cAño)) Then

            If ModoPrograma = "1" Then
                dfecha = FechaSistema
                cDia = dfecha.Day.ToString.PadLeft(2, "0")
                cMes = dfecha.Month.ToString.PadLeft(2, "0")
                cAño = dfecha.Year.ToString
            End If

            If ModoPrograma = "2" Then
                SQL_Select = "Select Count(*) As Total From Visita_Encuestador Where Conglome='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And (Resultado='1' Or Resultado='2')"
                If F_Existe(SQL_Select) Then
                    Dim Cmd As SqlCeCommand, dr As SqlCeDataReader
                    SQL_Select = "Select * From Visita_Encuestador Where Conglome='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And (Resultado='1' Or Resultado='2') Order By Conglome,Vivienda,Hogar,Visita"
                    Cmd = New SqlCeCommand(SQL_Select, dbConnection)
                    dr = Cmd.ExecuteReader
                    Cmd.Dispose()
                    If dr.Read Then
                        cDia = dr!Fecha_Entre.ToString.Substring(0, 2)
                        cMes = dr!Fecha_Entre.ToString.Substring(3, 2)
                        cAño = dr!Fecha_Entre.ToString.Substring(6, 4)
                    End If
                End If
            End If

        End If

        If EsFecha(cDia, cMes, cAño) Then
            dfecha = CDate(cDia & "/" & cMes & "/" & cAño)
        Else
            Mensaje_Usuario("La fecha grabada no es válida")
            Asigna_Fecha = Blank
            Exit Function
        End If

        Asigna_Fecha = cDia & "/" & cMes & "/" & cAño
		 */
	}
	
	public Date findFechaEntrevistaUltima(String c, String v, String h) throws ParseException {
		Date fecha = null;
		List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
						"CONGLOME=? AND VIVIENDA=? AND HOGAR=?"+
						" AND (RESULTADO='1' OR RESULTADO='2')"+
						" AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
					     "Conglome,Vivienda,Hogar,Visita",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = DateUtil.StringToDate(lista.get(0).fecha_entre);
			else
				fecha = new Date();
		return fecha;

	}
	
	public Date findFechaEntrevistaPrimera(String c, String v, String h) throws ParseException {
		Date fecha = null;
		List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
						"CONGLOME=? AND VIVIENDA=? AND HOGAR=?"+
						" AND (RESULTADO='1' OR RESULTADO='2')"+
						" AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
					     "Conglome,Vivienda,Hogar,Visita DESC",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = DateUtil.StringToDate(lista.get(0).fecha_entre);
			else
				fecha = new Date();
		return fecha;

	}
	
	public Date findFechaEntrevistaAnterior(String c, String v, String h) throws ParseException {
		Date fecha = null;
		List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
						"CONGLOME=? AND VIVIENDA=? AND HOGAR=? "+
						" AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
					     "Conglome,Vivienda,Hogar,Visita DESC",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = DateUtil.StringToDate(lista.get(0).fecha_entre);
			else
				fecha = new Date();
		return fecha;

	}


	
	public String findHoraEntrevista(String c, String v, String h) throws ParseException {		
		String fecha;
			List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
					     "CONGLOME=? AND VIVIENDA=? AND HOGAR=?"+
					     " AND (RESULTADO='1' OR RESULTADO='2')"+
					     " AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
					     "Conglome,Vivienda,Hogar,Visita",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = lista.get(0).horaini_entre;
			else
				fecha = findHoraEntrevistaUltima(c, v, h);
		return fecha;
	}

	
	public String findHoraEntrevistaUltima(String c, String v, String h) throws ParseException {		
		String fecha;
			List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
					     "CONGLOME=? AND VIVIENDA=? AND HOGAR=?"+
					     " AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')", 
					     "Conglome,Vivienda,Hogar,Visita",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = lista.get(0).horaini_entre;
			else
				fecha = null;
		return fecha;
	}
	
	public String findHoraEntrevistaPrimera(String c, String v, String h) throws ParseException {		
		String fecha;
			List<VisitaEncuestadorEntity> lista = getBeans(T_VISITA_ENC, 
					     "CONGLOME=? AND VIVIENDA=? AND HOGAR=?"+
					     " AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')",
					     "Conglome,Vivienda,Hogar,Visita DESC",
					VisitaEncuestadorEntity.class,
					c,v,h);
			if(!lista.isEmpty())
				fecha = lista.get(0).horaini_entre;
			else
				fecha = null;
		return fecha;
	}

	public boolean saveOrUpdates(PersonaPanelEntity p, SQLiteDatabase dbTX) throws SQLException {
		return saveOrUpdate(dbTX, T_PERSONA_PANEL, p, p.getFieldsSaveNames(),false,null);
	}
	
	public boolean saveOrUpdates(Cap100PanelEntity c, SQLiteDatabase dbTX) throws SQLException {
		return saveOrUpdate(dbTX, Enaho01Dao.T_CAP100PANEL, c, c.getFieldsSaveNames(),false,null);
	}
	
	public List<PersonaPanelEntity> findPersonasPanel(String conglomerado,String vivienda) throws SQLException {
		final List<PersonaPanelEntity> lista = new ArrayList<PersonaPanelEntity>();
		String sql = "select SUBSTR(CODPANEL,LENGTH(CODPANEL)-4,LENGTH(CODPANEL)) as COD_HOGAR_PANEL, * from "+T_PERSONA_PANEL
				+" where CONGLOME=? AND VIVIENDA=?"
				//+" order by COD_HOGAR_PANEL ASC"
				+" order by P201 ASC"
				;
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				PersonaPanelEntity p = new PersonaPanelEntity();
				p.fillEntity(obj, p.getFieldsNames());
				lista.add(p);	
			}
		}, conglomerado,vivienda);
		
//		return getBeans(T_PERSONA_PANEL,
//				     "CONGLOME=? AND VIVIENDA=?",
//				     " P201 ASC",PersonaPanelEntity.class, conglomerado,vivienda);
		return lista;
	}
	
	//RAMON: Creo q está mal implementado
	public List<PersonaPanelEntity> findPersonasPanelNoAsignados(String conglomerado,String vivienda, String hogar) throws SQLException {
		List<PersonaPanelEntity> listaVivienda = findPersonasPanel(conglomerado,vivienda);
				
		List<Cap200Entity> listaCap200 = getBeans(Enaho01Dao.T_CAP200, 
				     "CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				Cap200Entity.class, conglomerado,vivienda,hogar);
		
		List<PersonaPanelEntity> lista = new ArrayList<PersonaPanelEntity>();
		for(PersonaPanelEntity p : listaVivienda) {
			boolean asignado = false;
			for(Cap200Entity c : listaCap200) {
				if(c.p215!=null && !c.p215.isEmpty() && Integer.parseInt(p.p201)==Integer.parseInt(c.p215)) {
					asignado = true;
					break;
				}
			}
			
			if(!asignado) {
				lista.add(p);
			}
		}
		
		return lista;
	}

	public List<CategoriaProductoEntity> findCategoriaProductos() {
		return getBeans(T_CATEGORIA_PRODUCTO, 
				     "1",
				CategoriaProductoEntity.class);
	}
	
	public List<ProductoEntity> findProductosByCategoria(String categoria) {
		return getBeans(T_PRODUCTO, 
				     "CATEGORIA=?",
				ProductoEntity.class,
				categoria);
	}
	
	public List<MascotaEntity> findMascotasByCategoria(String categoria) {
		return getBeans(T_MASCOTA, 
				     "CATEGORIA=?",
				MascotaEntity.class,
				categoria);
	}
	
	public ProductoEntity findProductoByCategoriaCodigo(String categoria_codigo) {
		String categoria = categoria_codigo.substring(0, 2);
		String codigo = categoria_codigo.substring(2, 4);
		
		return (ProductoEntity) getBean(T_PRODUCTO, 
			     "CATEGORIA=? AND CODIGO=?",
			ProductoEntity.class,
			categoria,codigo);
	}
	
	public MascotaEntity findMascotaByCategoriaCodigo(String categoria_codigo) {
		String categoria = categoria_codigo.substring(0, 3);
		String codigo = categoria_codigo.substring(3, 5);
		
		return (MascotaEntity) getBean(T_MASCOTA, 
			     "CATEGORIA=? AND CODIGO=?",
			MascotaEntity.class,
			categoria,codigo);
	}
	
	public ProductoEntity findUltimoProductoByCategoria(String categoria) {
		return (ProductoEntity) getBean(T_PRODUCTO, 
				     "CATEGORIA=?",
				     "CODIGO DESC",
				ProductoEntity.class,
				categoria);
	}
	
	public MascotaEntity findUltimoMascotaByCategoria(String categoria) {
		return (MascotaEntity) getBean(T_MASCOTA, 
				     "CATEGORIA=?",
				     "CODIGO DESC",
				     MascotaEntity.class,
				categoria);
	}

	public void eliminarHogar(final Hogar hogar) throws Exception {		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String where = "WHERE CONGLOME='"+c+"'" +
				     " AND VIVIENDA='"+v+"'"+
				     " AND HOGAR='"+h+"'";
		
		final DeleteSql delete = new DeleteSql();
		delete.setWhere(where);
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {				
				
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
				
//				Enaho01Dao.eliminarTablas(db, delete);
//				Enaho01ADao.eliminarTablas(db, delete);
//				Enaho01BDao.eliminarTablas(db, delete);
//				Enaho02Dao.eliminarTablas(db, delete);
//				Enaho04Dao.eliminarTablas(db, delete);

			}
		});
		
	}
	
	public void eliminarEnaho04(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		String where = "WHERE CONGLOME='"+c+"'" +
				     " AND VIVIENDA='"+v+"'"+
				     " AND HOGAR='"+h+"'"+
				     " AND CODPERSO='"+p+"'"
				     ;
		
		final DeleteSql delete = new DeleteSql();
		delete.setWhere(where);
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {				
								
				for(EnahoHogar04 e : EnahoHogar04.values()) {
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}

			}
		});
	}
	
	public void eliminarEnaho02(Cap200Entity miembro) throws SQLException {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p = miembro.p201;
		String where = "WHERE CONGLOME='"+c+"'" +
				     " AND VIVIENDA='"+v+"'"+
				     " AND HOGAR='"+h+"'"+
				     " AND CODPERSO='"+p+"'"
				     ;
		
		final DeleteSql delete = new DeleteSql();
		delete.setWhere(where);
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {				
								
				for(EnahoHogar02 e : EnahoHogar02.values()) {					
					db.execSQL(delete.getSql(e.getTabla().getNombreTabla()));
				}

			}
		});
	}
	
	
	public final void corregirNroOrdenHogares(String conglomerado, String vivienda) throws SQLException {
		List<HogarEntity> hogares = findByVivienda(conglomerado,vivienda);
		
		RegistroImpl regWhere = new RegistroImpl();
		regWhere.agregar("CONGLOME", conglomerado);
		regWhere.agregar("VIVIENDA", vivienda);
						
		RegistroImpl regValores = new RegistroImpl();				
		
		int n = 0;
		for(HogarEntity he : hogares) {
			n++;
			regWhere.agregar("HOGAR", he.hogar);
			regValores.agregar("HOGAR_ORDEN", n+"");
			update(T_HOGAR, regValores, regWhere);
		}
	}

	
	public boolean conglomeradoTieneViviendasParaReemplazar(String cong) {
		return SQLiteUtil.existe(dbh, T_HOGAR, "WHERE CONGLOME=? AND "+tablaHogar_condicionViviendaReemplazable(), cong);
	}

	public List<HogarEntity> findViviendasReemplazables(String conglomerado) {
		return getBeans(T_HOGAR, 
				     "CONGLOME=? AND "+tablaHogar_condicionViviendaReemplazable(),
				HogarEntity.class,
				conglomerado);
	}
	
	private String tablaHogar_condicionViviendaReemplazable() {
		return "( RESFIN='5' OR RESFIN='7' )";
	}
	
	public List<HogarReemplazo> findHogarByReemplazo(Context context, String conglomerado,String vivienda) throws SQLException {		
		final List<HogarReemplazo> lista = new ArrayList<HogarReemplazo>();
		String joinHogar;
		if(AppContext.getSubsistema(context)==SubsistemaSistemaEntrevistas.CAMPO) {
			joinHogar = "INNER";
		}
		else {
			joinHogar = "LEFT";
		}
		
		String sql = "SELECT vm.TIPOVIVIENDA, vm.CONGLOME, vm.vivienda, h.HOGAR, h.HOGAR_ORDEN, h.RESFIN FROM CAMPO_VIVIENDA_MARCO vm \n" +
					 "LEFT JOIN CAMPO_VIVIENDA v ON ( vm.CONGLOME = v.CONGLOME AND vm.VIVIENDA = v.VIVIENDA) \n" +
					 joinHogar+" JOIN CAMPO_HOGAR h ON ( vm.CONGLOME = h.CONGLOME AND vm.VIVIENDA = h.VIVIENDA) \n" +
				     "WHERE (vm.TIPOVIVIENDA = '1' or vm.TIPOVIVIENDA = '4') AND vm.CONGLOME = ?";		
		if(AppContext.getSubsistema(context)==SubsistemaSistemaEntrevistas.CAMPO) {
			sql += 	" AND (h.RESFIN = '5' OR h.RESFIN = '7')" +
				     //La vivienda no está incluida en la lista de viviendas reemplazadas del conglomerado 
				     " AND h.vivienda not in " +
				     	"(select NROREEMPLAZO from CAMPO_VIVIENDA cv " +
				     		"INNER JOIN CAMPO_HOGAR ch ON ( cv.CONGLOME = ch.CONGLOME AND cv.VIVIENDA = ch.VIVIENDA) " +
				     	"INNER JOIN CAMPO_VIVIENDA_MARCO cm ON ( cv.CONGLOME = cm.CONGLOME AND cv.VIVIENDA = cm.VIVIENDA) "+
				     		"where cm.activo=1 and cv.CONGLOME='"+conglomerado+"' and NROREEMPLAZO is not null AND NOT (ch.RESFIN = '5' OR ch.RESFIN = '7') " +
				     		" and ch.vivienda<>'"+vivienda+"')";     
		}
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				HogarReemplazo r = new HogarReemplazo();
				r.tipovivienda = SQLiteUtil.getString(obj, "TIPOVIVIENDA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");				
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.hogar_orden = SQLiteUtil.getString(obj, "HOGAR_ORDEN");
				r.resfin = SQLiteUtil.getString(obj, "RESFIN");				
				lista.add(r);
			}
		},conglomerado);
		return lista;
	}
	
	public List<HogarReemplazo> findHogarIsReemplazo(String conglomerado, String vivienda) throws SQLException {		
		final List<HogarReemplazo> lista = new ArrayList<HogarReemplazo>();		
		String sql = " SELECT v.TIPOVIVIENDA, v.CONGLOME,  v.VIVIENDA, '' as HOGAR, '' as HOGAR_ORDEN, '' as RESFIN FROM CAMPO_VIVIENDA_MARCO v  \n" +
				     " WHERE v.TIPOVIVIENDA in (2,3) AND v.CONGLOME =?  AND v.VIVIENDA = ? ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				HogarReemplazo r = new HogarReemplazo();
				r.tipovivienda = SQLiteUtil.getString(obj, "TIPOVIVIENDA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");				
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.hogar_orden = SQLiteUtil.getString(obj, "HOGAR_ORDEN");
				r.resfin = SQLiteUtil.getString(obj, "RESFIN");				
				lista.add(r);
			}
		},conglomerado, vivienda);
		return lista;
	}

	

	public List<PersonaPanelEntity> findPersonaPanelByP215(String conglomerado, String vivienda, String p215) {
		if(StringUtil.esVacioONulo(p215)) {
			return null;
		}
		return getBeans(T_PERSONA_PANEL, 
				     "CONGLOME=? AND VIVIENDA=? AND P201=?",
				PersonaPanelEntity.class,
				conglomerado,vivienda,p215);
	}
	
	public PersonaPanelEntity findPersonaPanelByCodigoPanel(String p201p) {
		if(StringUtil.esVacioONulo(p201p)) {
			return null;
		}
		return (PersonaPanelEntity) getBean(T_PERSONA_PANEL, 
				     "CODPANEL=?",
				PersonaPanelEntity.class,
				p201p);
	}
	
	public List<HogarEntity> findByVivienda(String conglomerado, String vivienda) {
		return getBeans(T_HOGAR,
				     "CONGLOME=? AND VIVIENDA=?",
				     "HOGAR_ORDEN ASC",
				HogarEntity.class, conglomerado, vivienda);
	}
	
//	public List<LOG_CAPTURA_GPS> findCapturaGpsByVivienda(String conglomerado, String vivienda) {
//		return getBeans(T_CAPTURA_GPS,
//				     "CONGLOME=? AND VIVIENDA=?",
//				     LOG_CAPTURA_GPS.class, conglomerado, vivienda);
//	}
	
	
	public String findHogaByHogarOrden(String conglomerado, String vivienda, String hogarOrden) throws SQLException {
		
		String sql = " SELECT HOGAR AS N FROM CAMPO_HOGAR \n"+
				"WHERE conglome = ? AND vivienda = ? AND hogar_orden = ? ";
		
		String n = (String) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "N");
			}
		},conglomerado,vivienda,hogarOrden);

		if(n==null)
			return "0";

		return n;
	}
	
	public void actualizarHogarOrden(RegistroImpl reg) throws SQLException {
		WhereSql w = new WhereSql();
		w.and("CONGLOME=", reg.getValor("CONGLOME"));
		w.and("VIVIENDA=", reg.getValor("VIVIENDA"));
		w.and("HOGAR=",    reg.getValor("HOGAR")); 
		
		//ACTUALIZANDO
		String sql = "Update "+T_HOGAR+" Set HOGAR_ORDEN = '"+ reg.getValor("HOGAR_ORDEN")+"' "+w.getSql();
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public List<HogarEntity> findHogares() {
		return getBeans(T_HOGAR, 
				     "1",
				HogarEntity.class);
	}
	
	public List<HogarEntity> findHogaresSinOtrosDatosObligatorios() {
		return getBeans(T_HOGAR, 
				     "LENGTH(ifnull(CODENC,''))<>8",
				HogarEntity.class);
	}
	
	public AbstractVisitaEntity findVisitaEntity(SQLiteDatabase db,String conglome, String vivienda, String hogar, String visita) throws SQLException {
		String tabla;
		final AbstractVisitaEntity vis;
		if(Preferencias.getSubsistema(Aplicacion.getAplicacion().getBaseContext())==SubsistemaSistemaEntrevistas.SUPERVISION) {
			tabla = T_VISITA_SUP;
			vis = new VisitaSupervisorEntity();
		}
		else {
			tabla = T_VISITA_ENC;
			vis = new VisitaEncuestadorEntity();
		}
		
		String sql = "select * from " + tabla+
				" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND VISITA=?";
		SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				vis.conglome = SQLiteUtil.getString(cr, "CONGLOME");
				vis.vivienda = SQLiteUtil.getString(cr, "VIVIENDA");
				vis.hogar = SQLiteUtil.getString(cr, "HOGAR");
				vis.visita = SQLiteUtil.getBigDecimal(cr, "VISITA");
				vis.visita_orden = SQLiteUtil.getBigDecimal(cr, "VISITA_ORDEN");
				vis.fecha_entre = SQLiteUtil.getString(cr, "FECHA_ENTRE");
				vis.horaini_entre = SQLiteUtil.getString(cr, "HORAINI_ENTRE");
				vis.horafin_entre = SQLiteUtil.getString(cr, "HORAFIN_ENTRE");
				vis.a_fecfin_entre = SQLiteUtil.getString(cr, "A_FECFIN_ENTRE");
				vis.resultado = SQLiteUtil.getString(cr, "RESULTADO");
				return null;
			}
		}, 
		conglome,
		vivienda,
		hogar,
		visita);
		return vis;
	}
	
	/*
	public VisitaEncuestadorEntity findVisitaEncuestadorEntity(SQLiteDatabase db,String conglome, String vivienda, String hogar, String visita) throws SQLException {
		String sql = "select * from campo_visita_encuestador" +
				" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND VISITA=?";
		final VisitaEncuestadorEntity ve = new VisitaEncuestadorEntity();
		SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				ve.conglome = SQLiteUtil.getString(cr, "CONGLOME");
				ve.vivienda = SQLiteUtil.getString(cr, "VIVIENDA");
				ve.hogar = SQLiteUtil.getString(cr, "HOGAR");
				ve.visita = SQLiteUtil.getBigDecimal(cr, "VISITA");
				ve.visita_orden = SQLiteUtil.getBigDecimal(cr, "VISITA_ORDEN");
				ve.fecha_entre = SQLiteUtil.getString(cr, "FECHA_ENTRE");
				ve.horaini_entre = SQLiteUtil.getString(cr, "HORAINI_ENTRE");
				ve.horafin_entre = SQLiteUtil.getString(cr, "HORAFIN_ENTRE");
				ve.a_fecfin_entre = SQLiteUtil.getString(cr, "A_FECFIN_ENTRE");
				ve.resultado = SQLiteUtil.getString(cr, "RESULTADO");
				return null;
			}
		}, 
		conglome,
		vivienda,
		hogar,
		visita);
		return ve;
	}
	*/
	
	public List<VisitaEncuestadorEntity> findVisitaEncuestadorEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_VISITA_ENC,
				     "CONGLOME=? AND VIVIENDA=?", //AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')",
				VisitaEncuestadorEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<VisitaSupervisorEntity> findVisitaSupervisorEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_VISITA_SUP,
				     "CONGLOME=? AND VIVIENDA=?",// AND (ACTIVO = '1' OR ACTIVO IS NULL OR ACTIVO = '')",
				VisitaSupervisorEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<LOG_HOGAR_DIGITADOR> findLogHogarDigitador(ViviendaEntity v) {
		return this.getBeans(T_LOG_HOGAR_DIGITADOR,
			     "CONGLOME=? AND VIVIENDA=?",
			LOG_HOGAR_DIGITADOR.class,
			v.conglome,
			v.vivienda);
	}
	
	public List<LOG_HOGAR_CAMBIOS> findLogHogarCambios(ViviendaEntity v) {
		return this.getBeans(T_LOG_HOGAR_CAMBIOS,
			     "CONGLOME=? AND VIVIENDA=?",
			LOG_HOGAR_CAMBIOS.class,
			v.conglome,
			v.vivienda);
	}
	
	public List<LOG_TIEMPOS> findLogTiempos(ViviendaEntity v) {
		return this.getBeans(T_LOG_TIEMPOS,
			     "CONGLOME=? AND VIVIENDA=?",
			     LOG_TIEMPOS.class,
			v.conglome,
			v.vivienda);
	}
	
	public List<LOG_TIEMPOS> findLogTiemposIns(String c, String v, String h,String opcion) {
		return this.getBeans(T_LOG_TIEMPOS,
			     "CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND FRAGMENTO=?",
			     LOG_TIEMPOS.class,
			c,
			v,
			h,
			opcion);
	}
	
	public List<Cap130Entity> findCap130Entity(ViviendaEntity v) {
		return this.getBeans(Enaho01Dao.T_CAP130,
			     "CONGLOME=? AND VIVIENDA=?",
			     Cap130Entity.class,
			v.conglome,
			v.vivienda);
	}
	
	public List<CoberturaViviendaEntity> findCoberturaVivienda(String odei,String mes,String periodo, String conglomerado) throws SQLException {		
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("C.PERIODO=",periodo);	
		w1.and("C.ODEI=",odei);
		w1.and("C.MES=",mes);
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("M.CONGLOME=",conglomerado);		
		String sql = " SELECT M.NROVIVIENDA, M.CONGLOME, M.VIVIENDA, V.NROREEMPLAZO, V.NROHOGARES,  \n" +
				     " (SELECT COUNT(1) FROM CAMPO_HOGAR WHERE CONGLOME = M.CONGLOME AND VIVIENDA =  M.VIVIENDA \n" +
				     " AND COMPLETO=1) AS HOGARES  FROM CAMPO_VIVIENDA_MARCO M LEFT JOIN CAMPO_VIVIENDA V ON \n" +
				     " (M.CONGLOME= V.CONGLOME AND M.VIVIENDA = V.VIVIENDA ) LEFT JOIN CAMPO_CONGLOMERADO C ON C.CONGLOME =M.CONGLOME \n" +				
				w.getSql()+" \n" +				
				     "ORDER BY M.CONGLOME,M.NROVIVIENDA ";				
		final List<CoberturaViviendaEntity> lista = new ArrayList<CoberturaViviendaEntity>();		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaViviendaEntity c = new CoberturaViviendaEntity();				
				c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogares = SQLiteUtil.getString(obj, "HOGARES");				
				c.nroreemplazo = SQLiteUtil.getString(obj, "NROREEMPLAZO");
				c.nrohogares = SQLiteUtil.getString(obj, "NROHOGARES");				
				lista.add(c);
			}
		});		
		return lista;
	}
	
	public List<CoberturaEna01BEntity> findCobertura01B(String odei,String mes,String periodo, String conglomerado) throws SQLException {		
		WhereSql w1 = new WhereSqlDinamico();
		w1.and("a.PERIODO=",periodo);		
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		w.and("a.ODEI=",odei);
		w.and("a.MES=",mes);
		w.and("a.CONGLOME=",conglomerado);		
		String sql = " SELECT a.*, \n" +
				     " CASE WHEN a.RESFIN IN (1,2) THEN \n" +
				     " 	CASE WHEN (a.GOBERNABILIDAD='Ok') AND (a.TRANSPARENCIA='Ok') AND (a.PERCEPCION='Ok') \n" +
				     " 	THEN 'Ok' ELSE 'Pendiente' END	 \n" +
				     " 	ELSE '-' END AS ESTADO \n" +
				     " FROM ( \n" +
				     " SELECT A.PERIODO,A.CONGLOME,B.NROVIVIENDA,B.VIVIENDA,D.HOGAR,D.RESFIN,C.NROREEMPLAZO, \n" +
				     " CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     " 	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01B_A \n" +
				     " 	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')=1	 \n" +
				     " 	THEN 'Ok' ELSE 'Pendiente' END \n" +
				     " 	ELSE '-' END \n" +
				     " 	AS GOBERNABILIDAD, \n" +
				     " CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     " 	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01B_C \n" +
				     " 	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')>0	 \n" +
				     " 	THEN 'Ok' ELSE 'Pendiente' END \n" +
				     " 	ELSE '-' END \n" +
				     " 	AS TRANSPARENCIA, \n" +
				     " CASE WHEN d.RESFIN IN (1,2) THEN  \n" +
				     " 	CASE WHEN (SELECT COUNT(*) FROM CAMPOENA01B_B \n" +
				     " 	WHERE CONGLOME=a.CONGLOME AND VIVIENDA=b.VIVIENDA AND HOGAR=d.HOGAR AND COMPLETO='1')>0	 \n" +
				     " 	THEN 'Ok' ELSE 'Pendiente' END \n" +
				     " 	ELSE '-' END \n" +
				     " 	AS PERCEPCION \n" +
				     " FROM CAMPO_CONGLOMERADO A  \n" +
				     " LEFT JOIN CAMPO_VIVIENDA_MARCO B ON ( A.CONGLOME=B.CONGLOME )  \n" +
				     " LEFT JOIN CAMPO_VIVIENDA C ON ( B.CONGLOME=C.CONGLOME AND B.VIVIENDA=C.VIVIENDA )  \n" +
				     " LEFT JOIN CAMPO_HOGAR D ON ( C.CONGLOME = D.CONGLOME AND C.VIVIENDA = D.VIVIENDA )  \n" +
				     w.getSql()+" \n" +
				     " ) as a ORDER BY a.CONGLOME, a.NROVIVIENDA \n";
								
		final List<CoberturaEna01BEntity> lista = new ArrayList<CoberturaEna01BEntity>();		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaEna01BEntity c = new CoberturaEna01BEntity();				
				c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				c.nrovivienda = SQLiteUtil.getString(obj, "NROVIVIENDA");
				c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				c.hogar = SQLiteUtil.getString(obj, "HOGAR");				
				c.resfin = SQLiteUtil.getString(obj, "RESFIN");
				c.nroreemplazo = SQLiteUtil.getString(obj, "NROREEMPLAZO");				
				c.gobernabilidad = SQLiteUtil.getString(obj, "GOBERNABILIDAD");
				c.transparencia = SQLiteUtil.getString(obj, "TRANSPARENCIA");
				c.percepcion = SQLiteUtil.getString(obj, "PERCEPCION");
				c.estado = SQLiteUtil.getString(obj, "ESTADO");
				lista.add(c);
			}
		});		
		return lista;
	}
	
	public ViviendaReemplazoEntity findViviendaReemplazoEntity(String c, String v) {
		return (ViviendaReemplazoEntity) getBean(T_VIVIENDA_REEMPLAZO,
				     "CONGLOME=? AND ORDENVIV=?",
				     ViviendaReemplazoEntity.class, c,v);
	}
	
	public ViviendaReemplazoEntity findViviendaReemplazoEntityByVivienda(String c, String v) {
		return (ViviendaReemplazoEntity) getBean(T_VIVIENDA_REEMPLAZO,
				     "CONGLOME=? AND VIVIENDA=?",
				     ViviendaReemplazoEntity.class, c,v);
	}
	
	public List<VisitaEncuestadorEntity> findVisitasEncuestadorsinDatosObligatorios() throws SQLException {		
		return findVisitasEncuestadorsinDatosObligatorios(null,null);
	}
	
	public List<VisitaEncuestadorEntity> findVisitasEncuestadorsinDatosObligatorios(final String c, final String v) throws SQLException {
		final Contenedor<List<VisitaEncuestadorEntity>> co = new Contenedor<List<VisitaEncuestadorEntity>>();
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase obj) throws Exception {
				co.objeto = findVisitasEncuestadorsinDatosObligatorios(obj,c,v);
			}
		});
		return co.objeto;
	}
	
	//validacion de informante
	public List<VisitaEncuestadorEntity> findVisitasCompleta() throws SQLException {		
		return findVisitasCompleta(null,null);
	}
	
	public List<VisitaEncuestadorEntity> findVisitasCompleta(final String c, final String v) throws SQLException {
		final Contenedor<List<VisitaEncuestadorEntity>> co = new Contenedor<List<VisitaEncuestadorEntity>>();
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase obj) throws Exception {
				co.objeto = findVisitaCompleta(obj,c,v);
			}
		});
		return co.objeto;
	}
	
	//sinResultado_sinHoraFinal_sinLugar
	public List<VisitaEncuestadorEntity> findVisitasEncuestadorsinDatosObligatorios(SQLiteDatabase db, String c, String v) throws SQLException {	
		final List<VisitaEncuestadorEntity> lista = new ArrayList<VisitaEncuestadorEntity>();		
		String cond = "(RESULTADO is NULL OR HORAFIN_ENTRE is null OR LUGAR is null) AND ACTIVO=1";
		if(c!=null && v!=null) {		
			String sql = " SELECT * FROM CAMPO_VISITA_ENCUESTADOR  \n" +
					     " WHERE CONGLOME=? AND VIVIENDA=? AND "+cond;
			SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {			
				@Override
				public void execute(Cursor obj) throws Exception {
					VisitaEncuestadorEntity r = crearVisitasEncuestadorsinResultado_sinHoraFinal_sinLugar(obj);
					lista.add(r);
				}
			},c,v);
		}
		else {
			String sql = " SELECT * FROM CAMPO_VISITA_ENCUESTADOR  \n" +
				     " WHERE "+cond;
			SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {			
				@Override
				public void execute(Cursor obj) throws Exception {
					VisitaEncuestadorEntity r = crearVisitasEncuestadorsinResultado_sinHoraFinal_sinLugar(obj);
					lista.add(r);
				}
			});
		}
		return lista;
	}	
	
	public List<VisitaEncuestadorEntity> findVisitaCompleta(SQLiteDatabase db, String c, String v) throws SQLException {	
		final List<VisitaEncuestadorEntity> lista = new ArrayList<VisitaEncuestadorEntity>();		
		String cond = "RESULTADO ='1'; ";
		if(c!=null && v!=null) {		
			String sql = " SELECT * FROM CAMPO_VISITA_ENCUESTADOR  \n" +
					     " WHERE CONGLOME=? AND VIVIENDA=? AND "+cond;
			SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {			
				@Override
				public void execute(Cursor obj) throws Exception {
					VisitaEncuestadorEntity r = crearVisitasEncuestadorsinResultado_sinHoraFinal_sinLugar(obj);
					lista.add(r);
				}
			},c,v);
		}
		else {
			String sql = " SELECT * FROM CAMPO_VISITA_ENCUESTADOR  \n" +
				     " WHERE "+cond;
			SQLiteUtil.executeQuery(db, sql, new Command1<Cursor>() {			
				@Override
				public void execute(Cursor obj) throws Exception {
					VisitaEncuestadorEntity r = crearVisitasEncuestadorsinResultado_sinHoraFinal_sinLugar(obj);
					lista.add(r);
				}
			});
		}
		return lista;
	}
	
		
	private VisitaEncuestadorEntity crearVisitasEncuestadorsinResultado_sinHoraFinal_sinLugar(Cursor obj) {
		VisitaEncuestadorEntity r = new VisitaEncuestadorEntity();				
		r.conglome = SQLiteUtil.getString(obj, "CONGLOME");
		r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");				
		r.hogar = SQLiteUtil.getString(obj, "HOGAR");
		r.visita = SQLiteUtil.getBigDecimal(obj, "VISITA");
		r.visita_orden = SQLiteUtil.getBigDecimal(obj, "VISITA_ORDEN");
		r.a_fecfin_entre = SQLiteUtil.getString(obj, "A_FECFIN_ENTRE");
		r.fecha_entre = SQLiteUtil.getString(obj, "FECHA_ENTRE");
		r.horaini_entre = SQLiteUtil.getString(obj, "HORAINI_ENTRE");
		r.horafin_entre = SQLiteUtil.getString(obj, "HORAFIN_ENTRE");
		r.resultado = SQLiteUtil.getString(obj, "RESULTADO");
		r.lugar = SQLiteUtil.getInteger(obj, "LUGAR");
		r.lugar_otro = SQLiteUtil.getString(obj, "LUGAR_OTRO");
		r.dni_enc = SQLiteUtil.getString(obj, "DNI_ENC");
		return r;
	}
	
	public List<RelacionPrecioEntity> findPrecios(final String odei, String mes,String periodo, String conglomerado) throws SQLException {
		WhereSql w1 = new WhereSqlDinamico();
//		w1.and("a.PERIODO=",periodo);		
		w1.and("a.CONGLOME=",conglomerado);
//		w1.and("a.ODEI=",odei);
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		
		//w.and("a.MES=",mes);

		/*
		String sql = "SELECT * FROM CAMPOENA01_CAP_601 " +
					 "WHERE CONGLOME='" + conglomerado + "' " +
					 "ORDER BY CONGLOME,VIVIENDA,HOGAR";
		*/			 
		
		String sql = "Select CONGLOME, VIVIENDA, HOGAR, P601A, P601B," +
					 "P601A1, P601A2, P601A3, P601A4, P601A5, P601A6, " +
					 "P601A7, P601B1, P601B2, P601B3, DESCRIPCION, " +
					 "P601B4, P601C, P601D1, P601D2, P601D3, PRODUC61 " +
					 "from CAMPOENA01_CAP_601 C601, UNIDAD_MEDIDA UNI " +
					 "WHERE substr(P601A,1,2) = UNI.PRODUCTO AND P601B3 = UNI.UNIDAD_CODIGO " +
					 "AND CONGLOME='" + conglomerado + "'";
		
		final List<RelacionPrecioEntity> lista = new ArrayList<RelacionPrecioEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws SQLException {
				
				int hayProducto;
				double equivalenciaUnidad, qprecio;
				String Descripcion = ""; 
				
				hayProducto = Integer.parseInt(SQLiteUtil.getString(obj, "P601B"));
				Descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				
				if (hayProducto==1) 
				{
					RelacionPrecioEntity c = new RelacionPrecioEntity();
					
					c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
					c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
					c.hogar = SQLiteUtil.getString(obj, "HOGAR");
					
					c.p601a = SQLiteUtil.getString(obj, "P601A");
					c.p601b = SQLiteUtil.getString(obj, "P601B");
					c.p601a1 = SQLiteUtil.getString(obj, "P601A1");
					c.p601a2 = SQLiteUtil.getString(obj, "P601A2");
					c.p601a3 = SQLiteUtil.getString(obj, "P601A3");
					c.p601a4 = SQLiteUtil.getString(obj, "P601A4");
					c.p601a5 = SQLiteUtil.getString(obj, "P601A5");
					c.p601a6 = SQLiteUtil.getString(obj, "P601A6");
					c.p601a7 = SQLiteUtil.getString(obj, "P601A7");
					c.p601b1 = SQLiteUtil.getString(obj, "P601B1");
					c.p601b2 = SQLiteUtil.getString(obj, "P601B2");
					c.p601b3 = SQLiteUtil.getString(obj, "P601B3");
					c.p601b4 = SQLiteUtil.getString(obj, "P601B4");
					c.p601c = SQLiteUtil.getString(obj, "P601C");
					c.produc61 = SQLiteUtil.getString(obj, "PRODUC61");
										
					c.produc61 = f_producto(Integer.parseInt(c.p601a));
														
					if (Integer.parseInt(c.p601a1)==1) 
						{
							c.p601b1 = c.p601b1 + " " + f_frecuencia(Byte.parseByte(c.p601b1)); 
							
							equivalenciaUnidad = f_equivalenciaUnidad(Integer.parseInt(c.p601a),Integer.parseInt(c.p601b3));
							qprecio=(Integer.parseInt(c.p601c)*1000)/(Integer.parseInt(c.p601b2)*equivalenciaUnidad);

							c.p601b3 = c.p601b3 + " " + Descripcion;
							c.precio = Double.toString(qprecio);
							
							
							if (f_limitePrecios(odei,c.produc61,qprecio)){
								c.estado = "Ok.";
							}
							else {
								c.estado = "Revisar";								
							}
														
						}
					else 
						{
							c.p601b1 = " ";
							c.p601b2 = " ";
							c.p601b3 = " ";
							c.p601b4 = " ";
							
							c.p601c = " ";
							c.precio = " ";
							c.estado = " ";
						}

					lista.add(c);
				}
				
			}
		});		
		return lista;
	}
	
	public List<RelacionPrecioEntity> findPreciosHogar(final String odei, String conglome, String vivienda, String hogar) throws SQLException {
		
		/*String sql = "Select CONGLOME, VIVIENDA, HOGAR, P601A, P601B, P601A1, "+
				" P601B1, P601B2, P601B3, UNI.DESCRIPCION AS DESCRIPCION, "+ 
				" P601B4, P601C, C601.PRODUC61 AS PRODUC61,EQUIVALENCIA_GRAMO_MILILITRO as EQUIVALENCIA,PRO.DESCRIPCION AS PRODUCTO "+ 
				" from CAMPOENA01_CAP_601 C601, UNIDAD_MEDIDA UNI, PRODUCTO PRO " + 
				" WHERE substr(P601A,1,2) = UNI.PRODUCTO AND P601B3 = UNI.UNIDAD_CODIGO " + 
				" AND CONGLOME='"+conglome+"' AND VIVIENDA='"+vivienda+"' AND HOGAR='"+hogar+"' AND P601B='1'  AND PRO.CATEGORIA = SUBSTR(P601A,1,2) "+ 
				" AND CODIGO = SUBSTR(P601A,3,2)  AND P601B='1' ";
		*/
		String sql =" Select CONGLOME, VIVIENDA, HOGAR, P601A, P601B, P601A1,  P601B1, P601B2, P601B3,  \n" +
				" UNI.DESCRIPCION AS DESCRIPCION,  P601B4, P601C, C601.PRODUC61 AS PRODUC61,  \n" +
				" EQUIVALENCIA_GRAMO_MILILITRO as EQUIVALENCIA, P.DESCRIPCION as PRODUCTO  \n" +
				" from CAMPOENA01_CAP_601 C601 INNER JOIN UNIDAD_MEDIDA UNI  ON (substr(P601A,1,2) = UNI.PRODUCTO AND P601B3 = UNI.UNIDAD_CODIGO)  \n" +
				" LEFT JOIN PRECIO_EXTREMO PE ON C601.PRODUC61 = PE.PRODUCTO AND PE.ODEI = '"+odei+"'  \n" +
				" INNER JOIN  \n" +
				" (SELECT P601A as id, Nombre_otro as descripcion FROM CampoEna01_Otros_Producto  \n" +
				" WHERE conglome='"+conglome+"' AND Vivienda='"+vivienda+"' AND Hogar='"+hogar+"'	  \n" +
				" UNION ALL  \n" +
				" SELECT (categoria || codigo) as id, descripcion FROM Producto) P ON C601.P601a = P.id  \n" +
				" WHERE CONGLOME='"+conglome+"' AND VIVIENDA='"+vivienda+"' AND HOGAR='"+hogar+"'  AND P601B='1'  \n";
		
		
		final List<RelacionPrecioEntity> lista = new ArrayList<RelacionPrecioEntity>();
		
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor obj) throws SQLException {
				
				int hayProducto=0;
				String P601B;
				double equivalenciaUnidad=0, qprecio=0;
				String Descripcion = ""; 
				P601B = SQLiteUtil.getString(obj, "P601B");
				P601B = P601B == null ? "0" : P601B;
				hayProducto = Integer.parseInt(P601B);
				Descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				
				if (hayProducto==1) 
				{
					equivalenciaUnidad = Float.parseFloat(SQLiteUtil.getString(obj, "EQUIVALENCIA"));					
					
					RelacionPrecioEntity c = new RelacionPrecioEntity();
					
					c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
					c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
					c.hogar = SQLiteUtil.getString(obj, "HOGAR");
					
					c.p601a = SQLiteUtil.getString(obj, "P601A");
					c.p601b = SQLiteUtil.getString(obj, "P601B");
					c.p601a1 = SQLiteUtil.getString(obj, "P601A1");
					c.p601b1 = SQLiteUtil.getString(obj, "P601B1");
					c.p601b2 = SQLiteUtil.getString(obj, "P601B2");
					c.p601b3 = SQLiteUtil.getString(obj, "P601B3");
					c.p601b4 = SQLiteUtil.getString(obj, "P601B4");
					c.p601c = SQLiteUtil.getString(obj, "P601C");
					
					c.produc61 = SQLiteUtil.getString(obj, "PRODUC61");
					c.setProducto(SQLiteUtil.getString(obj, "PRODUCTO")) ;
					//c.produc61 = f_producto(Integer.parseInt(c.p601a));
								
					if (Integer.parseInt(c.p601a1)==1) 
						{
							c.p601b1 = c.p601b1 + " " + f_frecuencia(Byte.parseByte(c.p601b1)); 
							
							//equivalenciaUnidad = f_equivalenciaUnidad(Integer.parseInt(c.p601a),Integer.parseInt(c.p601b3));
							//qprecio=Math.round((Math.round(Double.parseDouble(c.p601c))*1000)/( Math.round(Double.parseDouble(c.p601b2))*equivalenciaUnidad));
							qprecio=round((Double.parseDouble(c.p601c)*1000)/( Double.parseDouble(c.p601b2)*equivalenciaUnidad),1);
							c.p601b3 = c.p601b3 + " " + Descripcion;
							c.precio = Double.toString(qprecio);							
							
							if (f_limitePrecios(odei,c.produc61,qprecio))
								c.estado = "Ok.";
							else c.estado = "Revisar";								  
																					
						}
					else 
						{
							c.p601b1 = " ";
							c.p601b2 = " ";
							c.p601b3 = " ";
							c.p601b4 = " ";
							
							c.p601c = " ";
							c.precio = " ";
							c.estado = " ";
						}
					if (Double.parseDouble(c.p601b2)<999999) lista.add(c);
					//lista.add(c);
				}
				
			}
		});		
		return lista;
	}

	/*
	select a.conglome, a.vivienda, a.hogar, a.p601a, b.descripcion from campoena01_cap_601 a
	inner join producto b on a.p601a = b.categoria || b.codigo
	union
	select a.conglome, a.vivienda, a.hogar, a.p601a, b.nombre_otro as descripcion from campoena01_cap_601 a
	inner join campoena01_otros_producto b on a.conglome=b.conglome and
	a.vivienda=b.vivienda and a.HOGAR=b.HOGAR and a.p601a = b.p601a
	union
	select a.conglome, a.vivienda, a.hogar, a.p601a, b.descripcion from campoena01_cap_601 a
	inner join anexo b on a.p601a = b.grupo || b.orden and trim(b.pregunta)='601';
*/
	
	public List<ConsumoPerCapitaEntity> findConsumo(final String odei, String mes,String periodo, String conglomerado) throws SQLException {
		
		WhereSql w1 = new WhereSqlDinamico();
//		w1.and("a.PERIODO=",periodo);		
		w1.and("a.CONGLOME=",conglomerado);
//		w1.and("a.ODEI=",odei);
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and(w1);
		
		//w.and("a.MES=",mes);
		
		String sql = "SELECT * FROM CAMPOENA01_CAP_601 " +
					 "WHERE CONGLOME='" + conglomerado + "' " +
					 "ORDER BY CONGLOME,VIVIENDA,HOGAR";		
		
		final List<ConsumoPerCapitaEntity> lista = new ArrayList<ConsumoPerCapitaEntity>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				
				int hayProducto, personas, p601a, p601b1, p601d1,todo;
				float canDiaCom, canDiaObt, equipro1, equipro2, c_percap, //equivalenciaUnidad, qprecio, 
				      p601b2, p601d2, o_percap;
				
				todo=0;
				
				c_percap=0.0f;
				o_percap=0.0f;
				
				canDiaCom=0; 
				canDiaObt=0;
				
				equipro1=1; 
				equipro2=1;
				personas=5;
				
				hayProducto = Integer.parseInt(SQLiteUtil.getString(obj, "P601B"));
				
				if (hayProducto==1) 
				{
					ConsumoPerCapitaEntity c = new ConsumoPerCapitaEntity();
					
					c.conglome = SQLiteUtil.getString(obj, "CONGLOME");
					c.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
					c.hogar = SQLiteUtil.getString(obj, "HOGAR");
					
					c.p601a = SQLiteUtil.getString(obj, "P601A");
					c.p601b = SQLiteUtil.getString(obj, "P601B");
					c.p601a1 = SQLiteUtil.getString(obj, "P601A1");
					c.p601a2 = SQLiteUtil.getString(obj, "P601A2");
					c.p601a3 = SQLiteUtil.getString(obj, "P601A3");
					c.p601a4 = SQLiteUtil.getString(obj, "P601A4");
					c.p601a5 = SQLiteUtil.getString(obj, "P601A5");
					c.p601a6 = SQLiteUtil.getString(obj, "P601A6");
					c.p601a7 = SQLiteUtil.getString(obj, "P601A7");
					c.p601b1 = SQLiteUtil.getString(obj, "P601B1");
					c.p601b2 = SQLiteUtil.getString(obj, "P601B2");
					c.p601b3 = SQLiteUtil.getString(obj, "P601B3");
					c.p601b4 = SQLiteUtil.getString(obj, "P601B4");
					c.p601c = SQLiteUtil.getString(obj, "P601C");
					c.p601d1 = SQLiteUtil.getString(obj, "P601D1");
					c.p601d2 = SQLiteUtil.getString(obj, "P601D2");
					c.p601d3 = SQLiteUtil.getString(obj, "P601D3");
					c.produc61 = SQLiteUtil.getString(obj, "PRODUC61");
										
					//c.produc61 = f_producto(Integer.parseInt(c.p601a));
					
					p601a = (Integer.parseInt(c.p601a)/100);
					
					p601b1 = Integer.parseInt(c.p601b1);
					p601b2 = Float.parseFloat(c.p601b2);

					p601d1 = Integer.parseInt(c.p601d1);
					p601d2 = Float.parseFloat(c.p601d2);

					if (p601b1 > 0 && p601b2 > 0 &&	equipro1 > 0)
						canDiaCom = ( total(p601b1,p601b2) ) * equipro1;
					   
					if (p601d1 > 0 && Integer.parseInt(c.p601d2) > 0 &&	equipro2 > 0)
						canDiaObt = ( total(p601d1,p601d2) ) * equipro2;
					
					if (personas > 0 && canDiaCom > 0)
						c_percap = canDiaCom / personas;

					if (personas > 0 && canDiaObt > 0)
						o_percap = canDiaObt / personas;
				 
					if ( (perCapita(todo,p601a,c_percap) == true) || perCapita( todo,p601a,o_percap ) == true) 
					{
					      if (c_percap > 0 || o_percap > 0)
					    	  todo=1;
						     //Impdetal1();
					}

					lista.add(c);
				}

			}
		});		
		return lista;
	}
	
	private float f_equivalenciaUnidad(int wprod, int wmed)
	{
		float valor = 0.00f;
		
		wprod=(wprod/100);
		
		if (wprod==1)
		{
			switch (wmed)
			{
			case 1:
				valor=30.00f;
				break;
			case 2:
				valor=1.00f;
				break;
			case 3:
				valor=750.00f;
				break;
			case 4:
				valor=500.00f;
				break;
			case 5: 
				valor=250.00f;
				break;
			case 6:
				valor=5.00f;
				break;
			case 9:
				valor=1000.00f;
				break;
			case 44:
				valor=75.00f;
				break;
			}
		}

		return valor;
	}
		
	/*
	2:  2 =>	1.00;  {GRAMOS**************}
	2:  7 =>   400.00;  {BISCOCHO*GRANDE*****}
	2:  8 =>    50.00;  {BISCOCHO*CHICO******}
	2:  9 =>  1000.00;  {KILO****************}
	2: 10 =>   250.00;  {PORCION*************}

	3:  2 =>	1.00;  {GRAMOS**************}
	3:  9 =>  1000.00;  {KILO****************}

	4:  2 =>	1.00;  {GRAMOS**************}
	4:  9 =>  1000.00;  {kilo................}
	4: 11 =>  1000.00;  {LITRO***************}
	4: 12 =>   410.00;  {LATA*GRANDE*********}
	4: 13 =>   210.00;  {LATA*CHICO**********}

	5:  2 =>	1.00;  {GRAMOS**************}
	5:  9 =>  1000.00;  {KILO****************}

	6:  2 =>	1.00;  {GRAMOS**************}
	6:  9 =>  1000.00;  {KILO****************}

	7:  2 =>	1.00;  {GRAMOS**************}
	7:  9 =>  1000.00;  {KILO****************}

	8:  2 =>	1.00;  {GRAMOS**************}
	8:  9 =>  1000.00;  {KILO****************}

	9:  2 =>	1.00;  {GRAMOS**************}
	9:  9 =>  1000.00;  {KILO****************}

	10:  2 =>	1.00;  {GRAMOS**************}
	10:  9 =>  1000.00;  {KILO****************}

	11:  2 =>	1.00;  {GRAMOS**************}
	11:  9 =>  1000.00;  {KILO****************}

	12:  2 =>	1.00;  {GRAMOS**************}
	12:  9 =>  1000.00;  {KILO****************}

	13:  2 =>	1.00;  {GRAMOS**************}
	13:  9 =>  1000.00;  {KILO****************}

	14:  2 =>	1.00;  {GRAMOS**************}
	14:  9 =>  1000.00;  {KILO****************}

	15:  2 =>	1.00;  {GRAMOS**************}
	15:  9 =>  1000.00;  {KILO****************}

	16:  2 =>	1.00;  {GRAMOS**************}
	16:  9 =>  1000.00;  {KILO****************}

	17:  2 =>	1.00;  {GRAMOS**************}
	17:  9 =>  1000.00;  {KILO****************}

	18:  2 =>	1.00;  {GRAMOS**************}
	18:  9 =>  1000.00;  {KILO****************}

	19:  2 =>	1.00;  {GRAMOS**************}
	19:  9 =>  1000.00;  {KILO****************}

	20:  2 =>	1.00;  {GRAMOS**************}
	20:  9 =>  1000.00;  {KILO****************}

	21:  2 =>	1.00;  {GRAMOS**************}
	21:  9 =>  1000.00;  {KILO****************}
	21: 14 =>   425.00;  {PORTOLA*************}
	21: 30 =>   425.00;  {LATA*GRANDE*********}
	21: 32 =>   198.00;  {LATA*CHICO**********}

	22:  2 =>	1.00;  {GRAMOS**************}
	22:  9 =>  1000.00;  {KILO****************}

	23:  2 =>	1.00;  {GRAMOS**************}
	23:  9 =>  1000.00;  {KILO****************}
	23: 11 =>  1000.00;  {LITRO***************}
	23: 15 =>  1000.00;  {BOTELLA*GRANDE******}
	23: 16 =>   500.00;  {BOTELLA*MEDIANA*****}
	23: 17 =>   250.00;  {BOTELLA*CHICO*******}

	24:  2 =>	1.00;  {GRAMOS**************}
	24:  9 =>  1000.00;  {KILO****************}

	25:  2 =>	1.00;  {GRAMOS**************}
	25:  9 =>  1000.00;  {KILO****************}

	26:  2 =>	1.00;  {GRAMOS**************}
	26:  9 =>  1000.00;  {KILO****************}

	27:  2 =>	1.00;  {GRAMOS**************}
	27: 11 =>  1000.00;  {LITRO***************}
	27: 15 =>  1000.00;  {BOTELLA*GRANDE******}
	27: 17 =>   200.00;  {BOTELLA*CHICO*******}
	27: 18 =>   500.00;  {VASO*GRANDE*********}
	27: 19 =>   150.00;  {VASO*CHICO**********}
	27: 20 =>   700.00;  {COJIN*GRANDE********}
	27: 21 =>   100.00;  {COJIN*CHICO*********}

	28:  2 =>	1.00;  {GRAMOS**************}
	28:  9 =>  1000.00;  {KILO****************}

	29:  2 =>	1.00;  {GRAMOS**************}
	29:  9 =>  1000.00;  {KILO****************}

	30:  2 =>	1.00;  {GRAMOS**************}
	30:  9 =>  1000.00;  {KILO****************}
	30: 11 =>  1000.00;  {LITRO***************}

	31:  2 =>	1.00;  {GRAMOS**************}
	31:  9 =>  1000.00;  {KILO****************}

	32:  2 =>	1.00;  {GRAMOS**************}
	32:  9 =>  1000.00;  {KILO****************}
	32: 22 =>   650.00;  {ATADO*GRANDE********}
	32: 23 =>   325.00;  {ATADO*MEDIANO*******}
	32: 24 =>   165.00;  {ATADO*CHICO*********}

	33:  2 =>	1.00;  {GRAMOS**************}
	33:  9 =>  1000.00;  {KILO****************}

	34:  1 =>   123.00;  {UNIDAD**************}
	34:  2 =>	1.00;  {GRAMOS**************}
	34:  9 =>  1000.00;  {KILO****************}
	34: 10 =>   240.00;  {PORCION*************}

	35:  1 =>   245.00;  {UNIDAD**************}
	35:  2 =>	1.00;  {GRAMOS**************}
	35:  9 =>  1000.00;  {KILO****************}

	36:  2 =>	1.00;  {GRAMOS**************}
	36:  9 =>  1000.00;  {KILO****************}

	37:  2 =>	1.00;  {GRAMOS**************}
	37:  9 =>  1000.00;  {KILO****************}
	37: 22 =>   400.00;  {ATADO*GRANDE********}
	37: 23 =>   250.00;  {ATADO*MEDIANO*******}
	37: 24 =>   150.00;  {ATADO*CHICO*********}

	38:  2 =>	1.00;  {GRAMOS**************}
	38:  9 =>  1000.00;  {KILO****************}

	39:  2 =>	1.00;  {GRAMOS**************}
	39:  9 =>  1000.00;  {KILO****************}

	40:  2 =>	1.00;  {GRAMOS**************}
	40:  9 =>  1000.00;  {KILO****************}
	40: 25 =>  1000.00;  {MANO****************}

	41:  1 =>   200.00;  {UNIDAD**************}
	41:  2 =>	1.00;  {GRAMOS**************}
	41:  9 =>  1000.00;  {KILO****************}

	42:  2 =>	1.00;  {GRAMOS**************}
	42:  9 =>  1000.00;  {KILO****************}
	42: 26 =>   200.00;  {BOLSA*GRANDE********}
	42: 27 =>    70.00;  {BOLSA CHICO*********}
	42: 28 =>	1.80;  {SOBRE***************}
	42: 29 =>	1.00;  {FILTRO,FILTRANTE****}
	42: 30 =>   500.00;  {LATA*GRANDE*********}
	42: 31 =>   200.00;  {LATA*MEDIANO********}
	42: 32 =>    50.00;  {LATA*CHICO**********}
	42: 33 =>   220.00;  {FRASCO*GRANDE*******}
	42: 34 =>   113.00;  {FRASCO*MEDIANO******}
	42: 35 =>    50.00;  {FRASCO*CHICO********}

	43:  1 =>	7.00;  {UNIDAD**************}
	43:  2 =>	1.00;  {GRAMOS**************}
	43:  9 =>  1000.00;  {KILO****************}
	43: 36 =>   250.00;  {BOLSA***************}

	44: 11 =>  1000.00;  {LITRO***************}
	44: 15 =>  1100.00;  {BOTELLA*GRANDE******}
	44: 16 =>   620.00;  {BOTELLA*MEDIANA*****}
	44: 17 =>   355.00;  {BOTELLA*CHICO*******}
	44: 37 =>   355.00;  {LATA****************}

	45: 11 =>  1000.00;  {LITRO***************}
	45: 15 =>  1100.00;  {BOTELLA*GRANDE******}
	45: 16 =>   500.00;  {BOTELLA*MEDIANA*****}
	45: 17 =>   250.00;  {BOTELLA*CHICO*******}
	45: 37 =>   355.00;  {LATA****************}

	46: 11 =>  1000.00;  {LITRO***************}
	46: 15 =>  1100.00;  {BOTELLA*GRANDE******}
	46: 16 =>   625.00;  {BOTELLA*MEDIANA*****}
	46: 17 =>   200.00;  {BOTELLA*CHICO*******}
	46: 38 => 10000.00;  {BIDON***************}

	47:  1 =>   600.00;  {UNIDAD**************}
	47:  2 =>	1.00;  {GRAMOS**************}
	47:  9 =>  1000.00;  {KILO****************}
	47: 10 =>   250.00;  {Porci¢n.............}
	47: 39 =>   600.00;  {MENU****************}

	48:  1 =>   600.00;  {UNIDAD**************}
	48:  2 =>	1.00;  {GRAMOS**************}
	48:  9 =>  1000.00;  {KILO****************}
	48: 39 =>   600.00;  {MENU****************}

	49:  2 =>	1.00;  {GRAMOS**************}
	49:  9 =>  1000.00;  {KILO****************}
	49: 45 =>   250.00;  {ATADO***************}

	50:  1 =>   222.00;  {UNIDAD**************}
	50:  2 =>	1.00;  {GRAMOS**************}
	50:  9 =>  1000.00;  {KILO****************}
	50: 10 =>   250.00;  {PORCION*************}
	50: 11 =>  1000.00;  {LITRO***************}
	50: 15 =>  1000.00;  {BOTELLA*GRANDE******}
	50: 16 =>   500.00;  {BOTELLA*MEDIANA*****}
	50: 17 =>   250.00;  {BOTELLA*CHICO*******}
	50: 37 =>   355.00;  {LATA................}
	50: 39 =>   600.00;  {MENU****************}
	:	 =>	0.00;  {MENU****************}
	ENDBOX;
end;
*/
	
	private boolean f_limitePrecios(String odei, String produc,double valor) throws SQLException	
	{
		
		String sql = "SELECT COUNT(ODEI) AS N FROM PRECIO_EXTREMO WHERE ODEI = '" + odei + "' AND PRODUCTO = '"+ produc +"' AND PRECIO_MINIMO < "+valor +
				" AND PRECIO_MAXIMO > "+valor;
				
		boolean ok=false;
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		});
				
		if(n==null)
			ok=false;
		else if(n==0)
			ok=false;
		else if(n>0)
			ok=true;
		return ok;
		
	}
	
	private String f_producto(int producto)
	{
		String codigo="";
		switch (producto)
		{
		case 101:
			codigo="110091";
		case 102:
			codigo="110076";
		case 103:	
			codigo="110074";
		case 104:	
			codigo="110093";
		case 105:	
			codigo="110068";
		case 106:	
			codigo="10063";
		case 107:	
			codigo="110062";
		}
		return codigo;
	}
		
	private boolean	perCapita( int todo, int cod, float valor )
	{
		boolean ok=false;
		
		if (todo != 2)
		   ok = true;
		else
			{
		if (cod == 1 && valor > 151.00)
			ok=true;
		if (cod == 2 && valor > 247.00)
			ok=true;
		if (cod == 3 && valor > 347.00)
			ok=true;
		if (cod == 4 && valor > 351.00)
			ok=true;
		if (cod == 5 && valor > 633.00)
			ok=true;
		if (cod == 6 && valor > 219.00)
			ok=true;
		if (cod == 7 && valor >  97.00)
			ok=true;
		if (cod == 8 && valor > 165.00)
			ok=true;
		if (cod == 9 && valor > 182.00)
			ok=true;
		if (cod == 10 && valor >  89.00)
			ok=true;
		if (cod == 11 && valor > 66.00)
		     ok=true;
		if (cod == 12 && valor > 43.00)
		     ok=true;
		if (cod == 13 && valor > 49.00)
		     ok=true;
		if (cod == 14 && valor > 68.00)
		     ok=true;
		if (cod == 15 && valor > 384.00)
		     ok=true;
		if (cod == 16 && valor > 154.00)
		     ok=true;
		if (cod == 17 && valor > 91.00)
		     ok=true;
		if (cod == 18 && valor > 79.00)
		     ok=true;
		if (cod == 19 && valor > 122.00)
		     ok=true;
		if (cod == 20 && valor > 224.00)
		     ok=true;
			}
		/*
		     21	: >  33.00 => 1;
		     22	: >  72.00 => 1;
		     23	: >  64.00 => 1;
		     24	: >  57.00 => 1;
		     25	: >  35.00 => 1;
		     26	: >  25.00 => 1;
		     27	: > 139.00 => 1;
		     28	: >  64.00 => 1;
		     29	: >  63.00 => 1;
		     30	: >  65.00 => 1;
		
		     31	: > 168.00 => 1;
		     32	: > 143.00 => 1;
		     33	: > 111.00 => 1;
		     34	: > 159.00 => 1;
		     35	: > 226.00 => 1;
		     36	: > 452.00 => 1;
		     37	: > 208.00 => 1;
		     38	: >  83.00 => 1;
		     39	: > 302.00 => 1;
		     40	: > 527.00 => 1;
		
		     41	: > 282.00 => 1;
		     42	: >  54.00 => 1;
		     43	: >  88.00 => 1;
		     44	: > 293.00 => 1;
		     45	: > 261.00 => 1;
		     46	: > 628.00 => 1;
		     47	: > 945.00 => 1;
		     48	: > 529.00 => 1;
		     49	: > 686.00 => 1;
		     50	: > 529.00 => 1;
		*/
		return ok;
	}

	private Float total(int frecuencia, float cantidad )
	{
		float valor=0.00f;
		switch (frecuencia)
		{
		case 1:
			valor = cantidad;
		case 2:
			valor = cantidad / 2;
		case 3:
			valor = cantidad / 7;
		case 4:
			valor = cantidad / 15;
		case 5:
			valor = cantidad / 30;
		case 6:
			valor = cantidad / 60;
		case 7:
			valor = cantidad / 90;
		case 8:
			valor = cantidad / 180;
		case 9:
			valor = cantidad * 0.29f;
		case 10:
			valor = cantidad * 0.43f;
		case 11:
			valor = cantidad * 0.57f;
		case 12:
			valor = cantidad / 360;
		}	
		
		return valor;
		
	}	
	
	private String f_frecuencia(byte freq)
	{
		String txtFrecuencia="";
		switch (freq)
		{
			case 1:
				txtFrecuencia="Diario";
				break;
			case 2:
				txtFrecuencia="Interdiario";
				break;
			case 3:
				txtFrecuencia="Semanal";
				break;
			case 4:
				txtFrecuencia="Quincenal";
				break;
			case 5:
				txtFrecuencia="Mensual";
				break;
			case 6:
				txtFrecuencia="Bimestral";
				break;
			case 7:
				txtFrecuencia="Trimestral";
				break;
			case 8:
				txtFrecuencia="Semestral";
				break;
			case 9:
				txtFrecuencia="2V Semana";
				break;
			case 10:
				txtFrecuencia="3V. Semana";
				break;
			case 11:
				txtFrecuencia="4V. Semana";
				break;
			case 12:
				txtFrecuencia="Anual";
				break;
		}
		
		return txtFrecuencia;
		
	}
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();
	    BigDecimal bd = new BigDecimal(value);
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}
	
	public List<CoberturaP110> findCoberturaP110(String conglomerado) throws SQLException {				
		String sql = " SELECT conglome as C, p110 as P, count(*) as T,  \n" +
				     " ROUND(CAST((count(*) * 100.0 / (SELECT count(*) FROM CAMPOENA01_CAP_100 WHERE conglome='"+conglomerado+"' GROUP BY conglome  )) AS FLOAT), 1) AS A, \n" +
				     " (SELECT count(*) FROM CAMPOENA01_CAP_100 WHERE conglome='"+conglomerado+"' GROUP BY conglome  ) as B FROM CAMPOENA01_CAP_100	\n" +				     
				     " WHERE conglome='"+conglomerado+"' GROUP BY conglome, p110 ORDER BY conglome, p110 \n";
								
		final List<CoberturaP110> lista = new ArrayList<CoberturaP110>();		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) {
				CoberturaP110 c = new CoberturaP110();				
				c.conglome = SQLiteUtil.getString(obj, "C");
				c.p110 = SQLiteUtil.getString(obj, "P");
				c.totalp110 = SQLiteUtil.getString(obj, "T");
				c.porcentp110 = SQLiteUtil.getString(obj, "A");				
				c.total = SQLiteUtil.getString(obj, "B");				
				lista.add(c);
			}
		});		
		return lista;
	}

	public String findDNIByUsuarioActivo(SQLiteDatabase db, String usuario) throws SQLException {
		String sql = "select DNI from personal where trim(USUARIO)=? AND ACTIVO=1";
		return (String) SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				// TODO Auto-generated method stub
				return SQLiteUtil.getString(cr, "DNI");
			}
		}, usuario);
	}

	public String validarSiHayVisitaIniciada(final String conglome,final String vivienda, final String hogar) throws Exception {
		final Contenedor<String> c = new Contenedor<String>();
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				String vis1 = getNumeroUltimaVisitaActiva(db,conglome,vivienda,hogar).toString();
				AbstractVisitaEntity vis = findVisitaEntity(db,conglome,vivienda,hogar,vis1);					
				if(!StringUtil.esVacioONulo(vis.horafin_entre)) {
					c.objeto = "Debe iniciar una visita para poder continuar.";
				}
			}
		});
		return c.objeto;
	}

	public Integer getNumeroUltimaVisitaActiva(
			SQLiteDatabase db, 
			String conglomerado,
			String vivienda,
			String hogar
			) throws Exception {
		
		String tabla;
		if(Preferencias.getSubsistema(Aplicacion.getAplicacion().getBaseContext())==SubsistemaSistemaEntrevistas.SUPERVISION) {
			tabla = T_VISITA_SUP;
		}
		else {
			tabla = T_VISITA_ENC;
		}
		
		String sql = "select visita from "+tabla
				+" where activo=1 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? "
				+" order by VISITA DESC";
		
		return (Integer) SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {					
			@Override
			public Object execute(Cursor cr) throws SQLException {						
				return SQLiteUtil.getInt(cr, "VISITA");
			}
		}, conglomerado,vivienda,hogar);
	}
	
	public AbstractVisitaEntity getUltimaVisitaActiva(final String c, final String v, final String h) throws SQLException {
		final Contenedor<AbstractVisitaEntity> cont = new Contenedor<AbstractVisitaEntity>();
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				Integer nvis = getNumeroUltimaVisitaActiva(db,c,v,h);
				if(nvis!=null)
					cont.objeto = findVisitaEntity(db,c,v,h,nvis.toString());
			}
		});
		return cont.objeto;
	}
	
	public Integer getNumeroUltimaVisitaActiva(final String c, final String v, final String h) throws SQLException {
		final Contenedor<Integer> cont = new Contenedor<Integer>();
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				cont.objeto = getNumeroUltimaVisitaActiva(db,c,v,h);
			}
		});
		return cont.objeto;
	}
		
	public boolean existeUltimaVisitaSupervisionIniciada(
			SQLiteDatabase db, 
			String conglomerado,
			String vivienda,
			String hogar
			) throws Exception {
		String sql = "select * from "+HogarDao.T_VISITA_SUP
				+" where activo=1 and CONGLOME=? AND VIVIENDA=? AND HOGAR=? "
				+" order by VISITA DESC";
		
		Boolean b = (Boolean) SQLiteUtil.executeQueryUnaVez(db, sql, new CommandSQLite() {					
			@Override
			public Object execute(Cursor cr) throws SQLException {
				VisitaSupervisorEntity ve = new VisitaSupervisorEntity();
				ve.horafin_entre = SQLiteUtil.getString(cr, "HORAFIN_ENTRE");				
				return StringUtil.esVacioONulo(ve.horafin_entre);
			}
		}, conglomerado,vivienda,hogar);
		if(b==null)
			return false;
		return b;
	}

	public List<SupervisionItemHogar> findSupervisionItemsHogar(ViviendaEntity v) {
		return this.getBeans(SupervisionDao.T_ITEM_HOGAR,
			     "CONGLOME=? AND VIVIENDA=?",
			SupervisionItemHogar.class,
			v.conglome,
			v.vivienda);
	}

	public List<SupervisionCap200> findSupervisionCap200(ViviendaEntity v) {
		return this.getBeans(SupervisionDao.T_PERSONA,
			     "CONGLOME=? AND VIVIENDA=?",
			SupervisionCap200.class,
			v.conglome,
			v.vivienda);
	}

	public List<SupervisionItemPersona> findSupervisionItemsPersona(ViviendaEntity v) {
		return this.getBeans(SupervisionDao.T_ITEM_PERSONA,
			     "CONGLOME=? AND VIVIENDA=?",
			SupervisionItemPersona.class,
			v.conglome,
			v.vivienda);
	}

	public List<SupervisionHogarProducto> findSupervisionProductosHogar(ViviendaEntity v) {
		return this.getBeans(SupervisionDao.T_HOGAR_PRODUCTO,
			     "CONGLOME=? AND VIVIENDA=?",
			SupervisionHogarProducto.class,
			v.conglome,
			v.vivienda);
	}
	
	public List<SupervisionHogarAnexo601> findSupervisionAnexos601Hogar(ViviendaEntity v) {
		return this.getBeans(SupervisionDao.T_HOGAR_ANEXO601,
			     "CONGLOME=? AND VIVIENDA=?",
			SupervisionHogarAnexo601.class,
			v.conglome,
			v.vivienda);
	}

	//guardando FECCRE
	public RegistroImpl guardarLogTiempo(Hogar hogar, String codperso, Map<String,String> map_clave, String fragmento) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		AbstractVisitaEntity vis = getUltimaVisitaActiva(c,v,h);
		if(vis!=null && StringUtil.esVacioONulo(vis.horafin_entre)) {//esta abierta la visita
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", c);
			r.agregar("VIVIENDA", v);
			r.agregar("HOGAR", h);
			r.agregar("FRAGMENTO", fragmento);
			r.agregar("CODPERSO", codperso);
			r.agregar("JSON_CLAVE", toJSON_CLAVE(map_clave));			
			r.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
			r.agregar("FECCRE", getFechaActualToString());			
			r.agregar("VISITA", vis.visita.toString());				
			saveOrUpdate(T_LOG_TIEMPOS, r, null);
			return r;
		}		
		return null;
	}
	
	//guardando FECREG
	public void guardarLogTiempo(RegistroImpl reg, Map<String,String> map_clave) throws SQLException {
		if(reg!=null) {
			reg.agregar("JSON_CLAVE", toJSON_CLAVE(map_clave));
			saveOrUpdate(T_LOG_TIEMPOS, reg, null);
		}
	}
	
	/**INICIO INSEGURIDAD ALIMENTARIA*/
	//GUARDAR FECCREATE INS
	public void saveOrUpdateInseguridad1(Hogar hogar, String codperso, Map<String,String> map_clave, String fragment,String fecha)
			throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		AbstractVisitaEntity vis = getUltimaVisitaActiva(c,v,h);
		String sql = "INSERT INTO CAMPO_LOG_TIEMPOS"
				   + " (CONGLOME,VIVIENDA,HOGAR,FRAGMENTO,CODPERSO,JSON_CLAVE,VISITA,USUCRE,FECCRE,USUREG,FECREG,FECENV) VALUES ("
				   + " '"+c+"','"+v+"','"+h+"','"+fragment+"','"+codperso+"','',"+vis.visita.toString()+","
				   		+ "'"+AppContext.getNombreUsuarioLogueado()+"','"+fecha+"','"+AppContext.getNombreUsuarioLogueado()+"','"+fecha+"','' "
				   + ");";
		SQLiteUtil.executeUpdate(dbh,sql);
	}	
	
	//ACTUALIZAR FECUPDATE INS
	public void saveOrUpdateInseguridad2(Hogar hogar,String codperso,String fragment,String fecha) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String sql = "UPDATE CAMPO_LOG_TIEMPOS SET FECREG='"+fecha+"',CODPERSO='"+codperso+"' WHERE "
				+ "CONGLOME='"+c+"' AND VIVIENDA='"+v+"' AND HOGAR='"+h+"' AND FRAGMENTO='"+fragment+"' ";
		SQLiteUtil.executeUpdate(dbh,sql);
	}
	/**FIN INSEGURIDAD ALIMENTARIA*/
	
	@SuppressLint("DefaultLocale")
	private String toJSON_CLAVE(Map<String,String> map_clave) {
		String json_clave;
		if(map_clave!=null) {
			StringBuilder sb = new StringBuilder();
			sb.append("{");
			for(Map.Entry<String,String> e : map_clave.entrySet()) {
				sb.append("\""+e.getKey().toUpperCase()+"\":\""+e.getValue().toUpperCase()+"\",");
			}
			sb.deleteCharAt(sb.length()-1);
			sb.append("}");
			json_clave = sb.toString();
		}
		else {
			json_clave = null;
		}
		return json_clave;
	}
	
	public void saveOrUpdateAlert(String conglome,String vivienda) throws SQLException {
		String sql = "UPDATE CAP100PANEL SET ALERT='0' WHERE CONGLOME='"+conglome+"' AND VIVIENDA='"+vivienda+"'";
		//String sql = "UPDATE CAP100PANEL SET ALERT='1' WHERE CONGLOME='015019' AND VIVIENDA='089'";

		SQLiteUtil.executeUpdate(dbh,sql);
	}
	
	public void saveOrUpdateAlert2(String conglome,String vivienda) throws SQLException {
		RegistroImpl registro = new RegistroImpl(); 
		registro.agregar("CONGLOME", conglome);
		registro.agregar("VIVIENDA", vivienda);		
		registro.agregar("ALERT", "1");		
		saveOrUpdate(T_CAP100PANEL, registro, null);
	}
	
}
	
		
