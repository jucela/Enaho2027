package gob.inei.enaho.dao;

import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.interfaces.Item;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dao.composicion.Cap700800PersonaDao;
import gob.inei.enaho.dao.composicion.EnahoDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.reporte.ReporteCap601;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.AnexoMascotaEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900A;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOMIGRACION;
import gob.inei.enaho.model.entity.Cap100AEntity;
import gob.inei.enaho.model.entity.Cap100BAguaSeguraEntity;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.model.entity.Cap118Entity;
import gob.inei.enaho.model.entity.Cap130Entity;
import gob.inei.enaho.model.entity.Cap200AdicionalEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.Cap602AEntity;
import gob.inei.enaho.model.entity.Cap602Entity;
import gob.inei.enaho.model.entity.Cap613Entity;
import gob.inei.enaho.model.entity.Cap613HEntity;
import gob.inei.enaho.model.entity.Cap603Entity;
import gob.inei.enaho.model.entity.Cap604Entity;
import gob.inei.enaho.model.entity.Cap605Entity;
import gob.inei.enaho.model.entity.Cap606DEntity;
import gob.inei.enaho.model.entity.Cap606Entity;
import gob.inei.enaho.model.entity.Cap607Entity;
import gob.inei.enaho.model.entity.Cap609Entity;
import gob.inei.enaho.model.entity.Cap610Entity;
import gob.inei.enaho.model.entity.Cap611Entity;
import gob.inei.enaho.model.entity.Cap612AEntity;
import gob.inei.enaho.model.entity.Cap612Entity;
import gob.inei.enaho.model.entity.Cap700AEntity;
import gob.inei.enaho.model.entity.Cap700BEntity;
import gob.inei.enaho.model.entity.Cap700CEntity;
import gob.inei.enaho.model.entity.Cap700DEntity;
import gob.inei.enaho.model.entity.Cap800AEntity;
import gob.inei.enaho.model.entity.Cap800BEntity;
import gob.inei.enaho.model.entity.CapMigracion200BEntity;
import gob.inei.enaho.model.entity.CapMigracion200CEntity;
import gob.inei.enaho.model.entity.Enaho01ObservacionesEntity;
import gob.inei.enaho.model.entity.Enaho01OtrosHogarEntity;
import gob.inei.enaho.model.entity.MascotaEntity;
import gob.inei.enaho.model.entity.OtroMascotaEntity;
import gob.inei.enaho.model.entity.OtroProductoEntity;
import gob.inei.enaho.model.entity.Otros603;
import gob.inei.enaho.model.entity.Otros604;
import gob.inei.enaho.model.entity.Otros605;
import gob.inei.enaho.model.entity.Otros606;
import gob.inei.enaho.model.entity.Otros606d;
import gob.inei.enaho.model.entity.Otros607;
import gob.inei.enaho.model.entity.Otros609;
import gob.inei.enaho.model.entity.Otros610;
import gob.inei.enaho.model.entity.Otros611;
import gob.inei.enaho.model.entity.OtrosVerificacionEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.TelefonoEntity;
import gob.inei.enaho.model.entity.UnidadMedidaEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho04Service;
import util.NumberUtil;
import util.Predicado2;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import util.www.sql.SelectSql;
import util.www.sql.WhereSql;

public class Enaho01Dao 
extends SQLiteWithoutIdDao {
		 
	//TABLAS HOGAR
	public static final String T_FECHAVISITA = "CAMPOENA01_FECHAVISITA";//NO USADA
	public static final String T_OBSERVACIONES = "CAMPOENA01_OBSERVACIONES";
	public static final String T_OTROS_HOGAR = "CAMPOENA01_OTROS_HOGAR";
	public static final String T_OTRO_PRODUCTO = "CAMPOENA01_OTROS_PRODUCTO";
	public static final String T_OTRO_MASCOTA = "CAMPOENA01_OTROS_MASCOTA";
	public static final String T_CAP100 = "CAMPOENA01_CAP_100";	
	public static final String T_CAP100A = "CAMPOENA01_CAP_100A";
	public static final String T_CAP130 = "CAMPOENA01_CAP_130";
	public static final String T_CAP100B_AGUA_SEGURA = "CAMPOENA01_CAP_100B";
//	public static final String T_CAP_AGUA = "CAMPOENA01_CAP_AGUA";
	public static final String T_CAP118 = "CAMPOENA01_CAP_118";
	public static final String T_CAP200 = "CAMPOENA01_CAP_200";
	public static final String T_CAP200_ADICIONAL = "CAMPOENA01_CAP_200_ADICIONAL";
	public static final String T_CAP500 = "CAMPOENA01A_CAP_500";	
	public static final String T_CAP500A = "CAMPOENA01A_CAP_500A";	
	public static final String T_CAP600 = "CAMPOENA01_CAP_600";
	public static final String T_CAP601 = "CAMPOENA01_CAP_601";
	public static final String T_CAP602 = "CAMPOENA01_CAP_602";
	public static final String T_CAP602A = "CAMPOENA01_CAP_602A";	
	public static final String T_CAP603 = "CAMPOENA01_CAP_603";
	public static final String T_CAP604 = "CAMPOENA01_CAP_604";
	public static final String T_CAP605 = "CAMPOENA01_CAP_605";
	public static final String T_CAP606 = "CAMPOENA01_CAP_606";
	public static final String T_CAP606D = "CAMPOENA01_CAP_606D";
	public static final String T_CAP607 = "CAMPOENA01_CAP_607";
	public static final String T_CAP609 = "CAMPOENA01_CAP_609";
	public static final String T_CAP610 = "CAMPOENA01_CAP_610";
	public static final String T_CAP611 = "CAMPOENA01_CAP_611";
	public static final String T_CAP612 = "CAMPOENA01_CAP_612";
	public static final String T_CAP612A = "CAMPOENA01_CAP_612A";
	public static final String T_CAP613 = "CAMPOENA01_CAP_613";
	public static final String T_CAP613H = "CAMPOENA01_CAP_613H";
	public static final String T_CAP700A = "CAMPOENA01_CAP_700A";
	public static final String T_CAP700B = "CAMPOENA01_CAP_700B";
	public static final String T_CAP700C = "CAMPOENA01_CAP_700C";
	public static final String T_CAP700D = "CAMPOENA01_CAP_700D";
	public static final String T_CAP800A = "CAMPOENA01_CAP_800A";
	public static final String T_CAP800B = "CAMPOENA01_CAP_800B";
	public static final String T_CAP900 = "CAMPOENA01_CAP_900";
	public static final String T_CAP900A = "CAMPOENA01_CAP_900A";
	public static final String T_CAP100PANEL = "CAP100PANEL";
	
	//OTRAS TABLAS
	public static final String T_UNIDAD_MEDIDA = "UNIDAD_MEDIDA";
	public static final String T_ANEXOS = "ANEXO";
	public static final String T_ANEXOS_MASCOTA = "ANEXO_MASCOTA";
			
	public static final String T_TELEFONOS = "CAMPO_TELEFONOS";
	public static final String T_MIGRACION = "CAMPO_MIGRACION";
	public static final String T_MIGRACION200B = "CAMPO_MIGRACION200B";
	public static final String T_MIGRACION200C = "CAMPO_MIGRACION200C";
	
	public String[] campos;
	
	private final Cap700800PersonaDao t700Persona;
	private final Cap700800PersonaDao t700APersona;
	private final Cap700800PersonaDao t800Persona;
	private final EnahoDao enahoDao;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();

	public Enaho01Dao(MyDatabaseHelper dbh, HogarDao hogarDao) {
		super(dbh);
		enahoDao = new EnahoDao(this,hogarDao);
		t700Persona = new Cap700800PersonaDao(enahoDao,dbh,T_CAP700B,"P702N","P702","P703");//Cap700BEntity.class
		t700APersona = new Cap700800PersonaDao(enahoDao,dbh,T_CAP700D,"P711N","P711","P712");//Cap700DEntity.class
		t800Persona = new Cap700800PersonaDao(enahoDao,dbh,T_CAP800B,"P802N","P802","P803");//Cap800BEntity.class		
	}
	
	public List<TelefonoEntity> findTelefonos(
			ViviendaEntity v) {
		return this.getBeans(T_TELEFONOS,
				"CONGLOME=? AND VIVIENDA=?",
				TelefonoEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<TelefonoEntity> findTelefonos(Cap200Entity miembro, int cap) {
		return getBeans(T_TELEFONOS, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=? AND CAP=?",
				"ORDEN asc",
				TelefonoEntity.class, miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201,cap+"");
	}
	
	public int getUltimoOrdenTelefono(Cap200Entity miembro) throws SQLException {	
		SelectSql s = new SelectSql();
		s.setSelect("select ORDEN");
		s.setFrom("from "+T_TELEFONOS);
		s.setWhereHaving("where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?");
		s.setOrderby("order by ORDEN desc");
		
		Integer i = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, s.getSql(), new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInt(cr, "ORDEN");
			}
		}, miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201);
		return i==null?0:i;
	}
	
	public void guardarTelefono(Cap200Entity miembro, int orden, int cap, String telefono) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", miembro.conglome);
		r.agregar("VIVIENDA", miembro.vivienda);
		r.agregar("HOGAR", miembro.hogar);
		r.agregar("P201", miembro.p201);
		r.agregar("ORDEN", orden+"");
		r.agregar("CAP", cap+"");
		r.agregar("TELEFONO", telefono);		
		enahoDao.saveOrUpdateConVisita(T_TELEFONOS, r,true);
	}
	
	public void eliminarTelefono(TelefonoEntity t) {		
		String sql = "delete from "+T_TELEFONOS
				+" where conglome = '"+t.conglome+"' and vivienda = '"+t.vivienda+"' and hogar = '"+t.hogar+"'"
				+" and p201 = '"+t.p201+"' and orden = "+t.orden;
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public void eliminarTelefonos(Cap200Entity miembro) throws Exception {
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_TELEFONOS+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and p201 = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public void guardarOtrosHogar(Hogar hogar, String pregunta,
			String ocurrencia, String descripcion) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		r.agregar("HOGAR", hogar.getCodigoString());
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		r.agregar("DESCRIPCION", descripcion);		
		enahoDao.saveOrUpdateConVisita(T_OTROS_HOGAR, r,true);
	}
	
	public void eliminarOtrosHogar(Hogar hogar, String pregunta,String ocurrencia) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
//		String sql = "delete from "+T_OTROS_HOGAR+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'"
//				+" and pregunta = '"+pregunta+"' and ocurrencia = '"+ocurrencia+"'";
//		SQLiteUtil.executeUpdate(dbh, sql);
		
		String sql = "delete from "+T_OTROS_HOGAR+" where conglome=? and vivienda=? and hogar=? and pregunta=? and ocurrencia=?";
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,pregunta,ocurrencia);
	}
	
	//String sql;
	
	//sql = "delete from "+T_OTRO_MASCOTA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?";		
	//SQLiteUtil.executeUpdate(dbh, sql,c,v,h,p601A);
	
	public void limpiarOtrosHogar(Cap200Entity miembro)   throws Exception {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String cp = miembro.p201;
		
		String sql = "delete from "+T_OTROS_HOGAR+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"' and ocurrencia = '"+cp+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public String findDescripcionOtrosHogarById(Hogar hogar, String pregunta,
			String ocurrencia) throws SQLException {
		if(hogar==null || ocurrencia==null || ocurrencia.isEmpty())
			return null;
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		r.agregar("HOGAR", hogar.getCodigoString());
		r.agregar("PREGUNTA", pregunta);
		r.agregar("OCURRENCIA", ocurrencia);
		String texto = SQLiteUtil.findValorByColumna(dbh, "DESCRIPCION", T_OTROS_HOGAR, r);
		return texto;
	}

	public void guardarCap100(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP100, reg,true);
	}
	
	public void guardarCap100A(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP100A, reg,true);
	}
	
	public void guardarCap130(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP130, reg,true);
	}

	public RegistroImpl findCap100ByHogar(Hogar hogar, List<String> columnas) throws SQLException {
		return findRegistroByHogar(T_CAP100, hogar, null, columnas);
	}
	
	public RegistroImpl findCap100ByHogar(String conglomerado, String vivienda, String hogar, List<String> columnas) throws SQLException {
		return findRegistroByHogar(T_CAP100, conglomerado, vivienda, hogar, null, columnas);
	}
	
	public RegistroImpl findCap100AByHogar(Hogar hogar, String p117, List<String> columnas) throws SQLException {
		Map<String,String> valores = new HashMap<String, String>();
		valores.put("P117", p117);
		return findRegistroByHogar(T_CAP100A, hogar, valores, columnas);
	}
	
	public List<Cap100AEntity> findCap100AByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		List<Cap100AEntity> lista = getBeans(T_CAP100A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? ",
				"P117 asc",
				Cap100AEntity.class, c,v,h);
		
		return lista;
	}
	
	public String findValorCap100AByColumna(Hogar hogar, String p117,String columna) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		r.agregar("HOGAR", hogar.getCodigoString());
		r.agregar("P117", p117);
		return SQLiteUtil.findValorByColumna(dbh, columna, T_CAP100A, r);
	}
	
	public Cap100Entity findCap100EntityByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (Cap100Entity) this.getBean(T_CAP100, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap100Entity.class, c,v,h);
	}
	
	public Cap130Entity findCap130EntityByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (Cap130Entity) this.getBean(T_CAP130, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap130Entity.class, c,v,h);
	}
	
	
	public List<Cap200Entity> findCap200EntityOrdenados(String conglomerado, String vivienda, String hogar) {
		return getBeans(T_CAP200,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"P201_ORDEN ASC",
				Cap200Entity.class, conglomerado,vivienda,hogar);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap130ByHogar(Hogar hogar) {
		return findPosiblesInformantesByHogar(hogar);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap700ByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P204=1 AND CAST(P208A AS INTEGER)>= 16",
				"P201_ORDEN ASC",
				Cap200Entity.class, c,v,h);
	}
	
	public List<Cap200Entity> findPosiblesInformantesByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P204=1 AND CAST(P208A AS INTEGER)>= 14", 
				"P201_ORDEN ASC",
				Cap200Entity.class, c,v,h);
	}
	
	public List<Cap200Entity> findCap200Entity() throws SQLException{		
		final List<Cap200Entity> lista = new ArrayList<Cap200Entity>();		
		String sql = " SELECT * from CAMPOENA01_CAP_200";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap200Entity r = new Cap200Entity();				
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p201 = SQLiteUtil.getString(obj, "P201");
				lista.add(r);
			}
		});		
		return lista;
	}
	
	
	public List<Cap200Entity> findCap200Entity(String conglomerado, String vivienda) throws SQLException {
		final List<Cap200Entity> lista = new ArrayList<Cap200Entity>();		
		String sql = " SELECT * from CAMPOENA01_CAP_200 where CONGLOME='"+conglomerado+"' AND VIVIENDA='"+vivienda+"'";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap200Entity r = new Cap200Entity();				
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p201 = SQLiteUtil.getString(obj, "P201");
				lista.add(r);
			}
		});		
		return lista;
	}
	
	public List<Cap200Entity> findCap200Entity(String conglomerado, String vivienda, String hogar) {
		return findCap200Entity(conglomerado, vivienda, hogar, false);
	}
	
	public List<Cap200Entity> findCap200EntitySoloMiembrosHogar(String conglomerado, String vivienda, String hogar) {
		return findCap200Entity(conglomerado, vivienda, hogar, true);
	}
	
	public List<Cap200Entity> findCap200Entity(String conglomerado, String vivienda, String hogar, boolean soloMiembrosHogar) {
		StringBuilder sb = new StringBuilder();
		if(soloMiembrosHogar) {
			sb.append(" AND P204=1");
		}

		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?"+sb.toString(),
				"P201_ORDEN ASC",
				Cap200Entity.class, conglomerado,vivienda,hogar);
	}
	
	/**INSEGURIDAD*/
	public List<Cap200Entity> findCap200InformanteEntity(String conglomerado, String vivienda) {
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR='1'",
				"P201_ORDEN ASC",
				Cap200Entity.class, conglomerado,vivienda);
	}
	
	public List<Cap200Entity> getPersonaInformanteCap200(String conglomerado,String vivienda,String hogar) throws SQLException{		
		final List<Cap200Entity> lista = new ArrayList<Cap200Entity>();	
		String sql = "SELECT CONGLOME,VIVIENDA,HOGAR,INFORMANTE \n" + 
				"FROM CAMPOENA01_CAP_200 \n" + 
				"WHERE CONGLOME = ? AND VIVIENDA = ? AND HOGAR = ? \n" + 
				"GROUP BY CONGLOME,VIVIENDA,HOGAR \n" + 
				"HAVING SUM( \n" + 
				"    CASE \n" + 
				"        WHEN INFORMANTE = '1' THEN 1 \n" + 
				"        ELSE 0 \n" + 
				"    END \n" + 
				") = 0 \n" + 
				"ORDER BY HOGAR;";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap200Entity r = new Cap200Entity();				
				r.conglome   = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda   = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar      = SQLiteUtil.getString(obj, "HOGAR");
				r.informante = SQLiteUtil.getString(obj, "INFORMANTE");	
				lista.add(r);
			}
		},conglomerado,vivienda,hogar);		
		return lista;
	}
	
	
	
	public List<Cap200Entity> findCap200EntitySoloMiembrosHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();	
		return findCap200EntitySoloMiembrosHogar(c,v,h);
	}
	
	public List<Cap200Entity> findCap200EntityByHogar(Hogar hogar, boolean soloMiembrosHogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();		
		return findCap200Entity(c,v,h);	
	}
	

	
	public List<Cap200Entity> findCap200EntityByConglome(String conglomerado) throws SQLException{		
		final List<Cap200Entity> lista = new ArrayList<Cap200Entity>();		
		String sql = " SELECT P.conglome, P.vivienda, P.hogar, P.p201_orden, P.p202a, P.p202b, P.p203, P.p203a, P.p203b, P.p204, P.p205, \n" +
				" P.p206, P.p207, P.p208a, P.p208a2, P.p209, P.p210, P.p211d, P.p215, P.p216, P.p217 \n" +
				" FROM CAMPOENA01_CAP_200 P INNER JOIN CAMPO_HOGAR H ON P.conglome = H.conglome AND P.vivienda = H.vivienda AND P.hogar = H.hogar \n" +				
				" WHERE P.conglome = ? AND H.resfin in (1,2) \n";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap200Entity r = new Cap200Entity();				
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p201_orden = SQLiteUtil.getString(obj, "P201_ORDEN");
				r.p202a = SQLiteUtil.getString(obj, "P202A");
				r.p202b = SQLiteUtil.getString(obj, "P202B");
				r.p203 = SQLiteUtil.getString(obj, "P203");
				r.p203a = SQLiteUtil.getString(obj, "P203A");
				r.p203b = SQLiteUtil.getString(obj, "P203B");
				r.p204 = SQLiteUtil.getString(obj, "P204");
				r.p205 = SQLiteUtil.getString(obj, "P205");
				r.p206 = SQLiteUtil.getString(obj, "P206");
				r.p207 = SQLiteUtil.getString(obj, "P207");
				r.p208a = SQLiteUtil.getString(obj, "P208A");
				r.p208a2 = SQLiteUtil.getString(obj, "P208A2");
				r.p209 = SQLiteUtil.getString(obj, "P209");
				r.p210 = SQLiteUtil.getString(obj, "P210");
				r.p211d = SQLiteUtil.getString(obj, "P211D");
				r.p215 = SQLiteUtil.getString(obj, "P215");
				r.p216 = SQLiteUtil.getString(obj, "P216");
				r.p217 = SQLiteUtil.getString(obj, "P217");								
				lista.add(r);
			}
		},conglomerado);		
		return lista;
	}
	
	public List<Cap200Entity> findCap200byHogarEntity(String c, String v, String h) {				
		return findCap200Entity(c,v,h);	
	}
	
	public List<Cap200Entity> findCap200Menores14ParaCap602ByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();		
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (P204=1 AND P203<>8 AND P203<>9 AND CAST(IFNULL(P208A,0) AS INTEGER)<14)", 
				Cap200Entity.class, c,v,h);
	}
	
	public List<Cap200Entity> findCap200Menores14ParaCap604ByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();		
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ((P204=1 OR (P204=2 AND P206=1)) AND (CAST(IFNULL(P208A,0) AS INTEGER)<14))", 
				Cap200Entity.class, c,v,h);
	}
	
	public List<Cap200Entity> findCap200Menores12ParaCap607ByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();		
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ((P204=1 OR (P204=2 AND P206=1)) AND (CAST(IFNULL(P208A,0) AS INTEGER)<12))", 
				Cap200Entity.class, c,v,h);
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
	
	public String getUltimoIdByHogar(Hogar hogar) throws SQLException {	
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		SelectSql s = new SelectSql();
		s.setSelect("select P201, CAST(P201 AS INTEGER) AS N201");
		s.setFrom("from "+T_CAP200);
		s.setWhereHaving("where CONGLOME=? AND VIVIENDA=? AND HOGAR=?");
		s.setOrderby("order by N201 desc");
		
		return (String) SQLiteUtil.executeQueryUnaVez(dbh, s.getSql(), new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getString(cr, "P201");
			}
		}, c,v,h);
	}

	public Cap200Entity findCap200UltimoOrdenByHogar(Hogar hogar) throws SQLException {	
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		//CAST(VM.NROVIVIENDA AS INTEGER) AS VM_NV
		//bean = clase.getConstructor().newInstance();
		//bean = (Entity) bean.fillEntity(cursor, campos);
		//listas.add((T) bean);
		
		SelectSql s = new SelectSql();
		s.setSelect("select *,CAST(P201_ORDEN AS INTEGER) AS N201");
		s.setFrom("from "+T_CAP200);
		s.setWhereHaving("where CONGLOME=? AND VIVIENDA=? AND HOGAR=?");
		s.setOrderby("order by N201 desc");
		
		return (Cap200Entity) SQLiteUtil.executeQueryUnaVez(dbh, s.getSql(), new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				Cap200Entity cap = new Cap200Entity();
				String[] campos = cap.getFieldsSaveNames();
				cap = (Cap200Entity) cap.fillEntity(cr, campos);				
				return cap;
			}
		}, c,v,h);
		
		/*
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"P201 desc",
				Cap200Entity.class, c,v,h);
				*/
	}	

	public Cap200Entity getInformanteCap200(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
				
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND INFORMANTE='1'",
				Cap200Entity.class, c,v,h);
	}
	
	public Cap200AdicionalEntity findCap200AdicionalEntity(Cap200Entity miembro) {				
		return (Cap200AdicionalEntity) getBean(T_CAP200_ADICIONAL, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?",
				Cap200AdicionalEntity.class, miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201);
	}
	
	public Cap200Entity findCap200Entity(String conglomerado, 
			String vivienda, String hogar, String p201) {
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?",
				Cap200Entity.class, conglomerado,vivienda,hogar,p201);
	}
	
	public Cap200Entity findCap200EntityByOrden(String conglomerado, 
			String vivienda, String hogar, String nroOrden) {
		
		String nroOrdenAlternativo = nroOrden;
		if(nroOrden.length()==1) {
			nroOrdenAlternativo = "0"+nroOrden;
		}
		
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (P201_ORDEN=? OR P201_ORDEN=?)",
				Cap200Entity.class, conglomerado,vivienda,hogar,nroOrden,nroOrdenAlternativo);
	}
	
	public Cap200Entity findCap200EntityByID(String conglomerado, 
			String vivienda, String hogar, String p201) {		
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?",
				Cap200Entity.class, conglomerado,vivienda,hogar,p201);
	}
	
	public List<Cap200Entity> findCap200ByHogarExcepto(Hogar hogar, Cap200Entity cap200) {
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201<>?", 
				Cap200Entity.class,
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString(),
				cap200!=null ? cap200.p201 : ""
				);
	}
	
	public void updateCap200(RegistroImpl regValores, RegistroImpl regWhere) throws SQLException {
		update(T_CAP200, regValores, regWhere);
	}
	
	
	public void completarCap200(Hogar hogar) throws SQLException {
		List<Cap200Entity> lista = findCap200EntityByHogar(hogar, false);
		
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg.agregar("HOGAR", hogar.getCodigoString());
		reg.agregar("COMPLETO", "1");
		
		for(Cap200Entity c : lista) {
			if( !(c.completo!=null && c.completo.equals("1")) ) {
				reg.agregar("P201", c.p201);
				enahoDao.saveOrUpdateConVisita(T_CAP200, reg,true);
			}
		}				
	}
	
	public void ActualizarEstadoCivilCap200(Hogar hogar, String codigo, String estadoCivil) throws SQLException {				
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg.agregar("HOGAR", hogar.getCodigoString());
		reg.agregar("P201", codigo);
		reg.agregar("P209", estadoCivil);
		enahoDao.saveOrUpdateConVisita(T_CAP200, reg,true);						
	}

	public void guardarCap200(RegistroImpl reg, boolean validarVisita) throws SQLException {
		//String p201 = reg.getValorString("P201");
		//p201 = NumberUtil.intStringToString(p201, 2);
		//reg.agregar("P201", p201);
		enahoDao.saveOrUpdateConVisita(T_CAP200, reg,validarVisita);
	}
	
	public void guardarCap200Adicional(RegistroImpl reg) throws SQLException {		
		enahoDao.saveOrUpdateConVisita(T_CAP200_ADICIONAL, reg,true);
	}
	
	public void eliminarCap200(RegistroImpl r) throws Exception {
		//ELIMINANDO
		SQLiteUtil.delete(dbh, T_CAP200, r);
		SQLiteUtil.delete(dbh, T_CAP200_ADICIONAL, r);
	}
	
	public Integer findCodInforCap300(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01A_CAP_300\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforCap300A(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01A_CAP_300_A\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforCap400(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01A_CAP_400\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforCap500(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01A_CAP_500\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforEnaho01B_A(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01B_A\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforEnaho01B_B(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01B_B\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforEnaho01B_C(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01B_C\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforCap100B(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01_CAP_100B\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforCap700A(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01_CAP_700A\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P700I=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforCap700C(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA01_CAP_700C\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}
	
	public Integer findCodInforEnaho02(Cap200Entity cap) throws Exception {
		String c = cap.conglome;
		String v = cap.vivienda;
		String h = cap.hogar;
		String codinfor  = cap.p201;
		
		String sql = "SELECT COUNT(*) AS N\n"+
				"FROM CAMPOENA02_CAP_2000\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODINFOR=? \n"+
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,codinfor);
		
		if(n==null)
			return 0;
		
		return n;
	}

	public List<Cap200Entity> findCap200EntityByHogarParentesco(Hogar hogar, String p203) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P203=?",
				Cap200Entity.class, c,v,h,p203);
	}
	
	public List<Cap200Entity> findCap200EntityByHogarNucleoFamiliar(Hogar hogar, int nucleo) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P203A=?",
				Cap200Entity.class, c,v,h,String.valueOf(nucleo));
	}
	
	public Cap200Entity findJefeHogarByNucleo(Hogar hogar, String p203a) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap200Entity) getBean(T_CAP200, 
//				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P203A=? AND P201_ORDEN='01'",
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P203A=? AND P203B='1'",
				Cap200Entity.class, c,v,h,p203a);
	}
	
	

	public void guardarObservaciones(Enaho01ObservacionesEntity obs) throws SQLException {	
		enahoDao.saveOrUpdateConVisita(T_OBSERVACIONES, obs, new String[]{"descripcion"},true);
		
		/*
		saveOrUpdate(T_OBSERVACIONES, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND MODULO=? AND OCURRENCIA=?", 
				obs,
				new String[]{"descripcion"},
				-1,-1,
				obs.conglome, obs.vivienda, obs.hogar, obs.modulo, obs.ocurrencia
				);
		*/
	}

	public Enaho01ObservacionesEntity findObservacionesEntityById(Enaho01ObservacionesEntity e) {
		return (Enaho01ObservacionesEntity) getBean(T_OBSERVACIONES, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND MODULO=? AND OCURRENCIA=?", 
				Enaho01ObservacionesEntity.class, 
				e.conglome, e.vivienda, e.hogar, e.modulo, e.ocurrencia);
	}

	public Cap100BAguaSeguraEntity findCap100AguaSeguraByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap100BAguaSeguraEntity) getBean(T_CAP100B_AGUA_SEGURA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap100BAguaSeguraEntity.class, 
				c,v,h);
	}
	
//	public CapAguaEntity findCapAguaEntity(Hogar hogar) {
//		String c = hogar.getVivienda().getConglomerado().getCodigo();
//		String v = hogar.getVivienda().getCodigo();
//		String h = hogar.getCodigoString();
//		return (CapAguaEntity) getBean(T_CAP_AGUA, 
//				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
//				CapAguaEntity.class, 
//				c,v,h);
//	}

	public void guardarCap100AguaSegura(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP100B_AGUA_SEGURA, reg,true);
	}
	
//	public void guardarCapAgua(RegistroImpl reg) throws SQLException {
//		enahoDao.saveOrUpdateConVisita(T_CAP_AGUA, reg,true);
//	}
	
	
	public void guardarCap600(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP600, reg,true);
	}
	
	public void guardarCap602G(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP613, reg,true);
	}
	
	public void guardarCap601(CAMPOENA02_REPORTE reporte2800B,RegistroImpl reg) throws SQLException, JSONException {
		if(reporte2800B!=null) {
			String c = reg.getValorString("CONGLOME");
			String v = reg.getValorString("VIVIENDA");
			String h = reg.getValorString("HOGAR");
			String p601a = reg.getValorString("P601A");
			
			Cap601Entity cap = findCap601Entity(c, v, h, p601a);
			JSONArray jcambios = new JSONArray();
			if(cap!=null) {
				setCambios(cap.p601b, reg, "P601B", jcambios);
				setCambios(cap.p601a1, reg, "P601A1", jcambios);
				setCambios(cap.p601a2, reg, "P601A2", jcambios);
				setCambios(cap.p601a3, reg, "P601A3", jcambios);
				setCambios(cap.p601a4, reg, "P601A4", jcambios);
				setCambios(cap.p601a5, reg, "P601A5", jcambios);
				setCambios(cap.p601a6, reg, "P601A6", jcambios);
				setCambios(cap.p601a7, reg, "P601A7", jcambios);
				setCambios(cap.p601b1, reg, "P601B1", jcambios);
				setCambios(cap.p601b2, reg, "P601B2", jcambios);
				setCambios(cap.p601b3, reg, "P601B3", jcambios);
				setCambios(cap.p601b4, reg, "P601B4", jcambios);
				setCambios(cap.p601c, reg, "P601C", jcambios);
				setCambios(cap.p601d1, reg, "P601D1", jcambios);
				setCambios(cap.p601d2, reg, "P601D2", jcambios);
				setCambios(cap.p601d3, reg, "P601D3", jcambios);
				setCambios(cap.produc61, reg, "PRODUC61", jcambios);
			}
			if(jcambios.length()>0) {
				RegistroImpl rLog = new RegistroImpl();
				rLog.agregar("CONGLOME", c);
				rLog.agregar("VIVIENDA", v);
				rLog.agregar("HOGAR", h);
				rLog.agregar("TABLA", T_CAP601);
				rLog.agregar("FUENTE", "CAP2800B");	
				rLog.agregar("JSON_CLAVE", getJsonClave(reporte2800B,reg));
				rLog.agregar("JSON_DIF", jcambios.toString());
				rLog.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
				rLog.agregar("FECCRE", getFechaActualToString());
				enahoDao.saveOrUpdateConVisita(HogarDao.T_LOG_HOGAR_CAMBIOS, rLog,false);
			}
		}
		
		enahoDao.saveOrUpdateConVisita(T_CAP601, reg,true);		
	}
	
	public void guardarCap118(RegistroImpl reg) throws SQLException, JSONException {
		//if(reporte2800B!=null) {
//			String c = reg.getValorString("CONGLOME");
//			String v = reg.getValorString("VIVIENDA");
//			String h = reg.getValorString("HOGAR");
//			String p601a = reg.getValorString("P601A");
//			
//			Cap601Entity cap = findCap601Entity(c, v, h, p601a);
//			JSONArray jcambios = new JSONArray();
//			if(cap!=null) {
//				setCambios(cap.p601b, reg, "P601B", jcambios);
//				setCambios(cap.p601a1, reg, "P601A1", jcambios);
//				setCambios(cap.p601a2, reg, "P601A2", jcambios);
//				setCambios(cap.p601a3, reg, "P601A3", jcambios);
//				setCambios(cap.p601a4, reg, "P601A4", jcambios);
//				setCambios(cap.p601a5, reg, "P601A5", jcambios);
//				setCambios(cap.p601a6, reg, "P601A6", jcambios);
//				setCambios(cap.p601a7, reg, "P601A7", jcambios);
//				setCambios(cap.p601b1, reg, "P601B1", jcambios);
//				setCambios(cap.p601b2, reg, "P601B2", jcambios);
//				setCambios(cap.p601b3, reg, "P601B3", jcambios);
//				setCambios(cap.p601b4, reg, "P601B4", jcambios);
//				setCambios(cap.p601c, reg, "P601C", jcambios);
//				setCambios(cap.p601d1, reg, "P601D1", jcambios);
//				setCambios(cap.p601d2, reg, "P601D2", jcambios);
//				setCambios(cap.p601d3, reg, "P601D3", jcambios);
//				setCambios(cap.produc61, reg, "PRODUC61", jcambios);
//			}
//			if(jcambios.length()>0) {
//				RegistroImpl rLog = new RegistroImpl();
//				rLog.agregar("CONGLOME", c);
//				rLog.agregar("VIVIENDA", v);
//				rLog.agregar("HOGAR", h);
//				rLog.agregar("TABLA", T_CAP601);
//				rLog.agregar("FUENTE", "CAP2800B");	
//				rLog.agregar("JSON_CLAVE", getJsonClave(reporte2800B,reg));
//				rLog.agregar("JSON_DIF", jcambios.toString());
//				rLog.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
//				rLog.agregar("FECCRE", getFechaActualToString());
//				enahoDao.saveOrUpdateConVisita(HogarDao.T_LOG_HOGAR_CAMBIOS, rLog,false);
//			}
		//}
		
		//enahoDao.saveOrUpdateConVisita(T_CAP601, reg,true);
		enahoDao.saveOrUpdateConVisita(T_CAP118, reg,true);	
	}
	
	private void setCambios(BigDecimal valor1, RegistroImpl reg2, String columna2,JSONArray json) throws JSONException {
		if(valor1!=null)
			valor1.setScale(2, RoundingMode.HALF_EVEN);
		setCambios(new Predicado2<String,String>() {
			@Override
			public boolean valor(String a, String b) {
				return b!=null && new BigDecimal(a).compareTo(new BigDecimal(b))==0;
			}
		},valor1!=null?valor1.doubleValue()+"":null,reg2,columna2,json);
	}
	
	private void setCambios(String valor1, RegistroImpl reg2, String columna2,JSONArray json) throws JSONException {
		setCambios(new Predicado2<String,String>() {			
			@Override
			public boolean valor(String a, String b) {				
				return a.equals(b);
			}
		},valor1, reg2, columna2, json);
	}
	
	private void setCambios(Predicado2<String,String> predicadoIgual, String valor1, RegistroImpl reg2, String columna2,JSONArray json) throws JSONException {
		if(reg2.isExisteValor(columna2)) {
			String valor2 = reg2.getValorString(columna2);		
			boolean dif = false;
			if(valor1==null) {
				if(valor2!=null) {
					dif = true;
				}
			}
			else {
				if(!predicadoIgual.valor(valor1, valor2)) {
					dif = true;
				}
			}
			
			if(dif) {
				JSONObject jsonDif = new JSONObject();
				JSONArray jAntesDespues = new JSONArray();
				jAntesDespues.put(valor1);
				jAntesDespues.put(valor2);
				jsonDif.put(columna2,jAntesDespues);
				json.put(jsonDif);
			}
		}
	}
	
	private String getJsonClave(CAMPOENA02_REPORTE reporte2800B, RegistroImpl reg601) throws JSONException {
		JSONObject joClave = new JSONObject();
		//2800B
		joClave.put("CODPERSO", reporte2800B.codperso);
		joClave.put("CAP", reporte2800B.cap);				
		joClave.put("P2100B", reporte2800B.p2100b);
		//601
		joClave.put("P601A", reg601.getValorString("P601A"));
		joClave.put("PRODUC61", reg601.getValorString("PRODUC61"));
		return joClave.toString();
	}
	
	public void guardarOtroProducto(CAMPOENA02_REPORTE reporte2800B,RegistroImpl reg) throws SQLException, JSONException {
		if(reporte2800B!=null) {
			String c = reg.getValorString("CONGLOME");
			String v = reg.getValorString("VIVIENDA");
			String h = reg.getValorString("HOGAR");
			String p601a = reg.getValorString("P601A");
			
			OtroProductoEntity cap = findOtroProductoByHogarCodigoProducto(c,v,h,p601a);
			JSONArray jcambios = new JSONArray();
			
			if(cap!=null) {
				setCambios(cap.nombre_otro, reg, "NOMBRE_OTRO", jcambios);
			}
			
			if(jcambios.length()>0) {
				RegistroImpl rLog = new RegistroImpl();
				rLog.agregar("CONGLOME", c);
				rLog.agregar("VIVIENDA", v);
				rLog.agregar("HOGAR", h);
				rLog.agregar("TABLA", T_OTRO_PRODUCTO);
				rLog.agregar("FUENTE", "CAP2800B");				
				rLog.agregar("JSON_CLAVE", getJsonClave(reporte2800B,reg));
				rLog.agregar("JSON_DIF", jcambios.toString());
				rLog.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
				rLog.agregar("FECCRE", getFechaActualToString());
				enahoDao.saveOrUpdateConVisita(HogarDao.T_LOG_HOGAR_CAMBIOS, rLog,false);
			}
		}
		enahoDao.saveOrUpdateConVisita(T_OTRO_PRODUCTO, reg,true);
	}
	
	public void guardarOtroMascota(RegistroImpl reg) throws SQLException, JSONException {
//		if(reporte2800B!=null) {
//			String c = reg.getValorString("CONGLOME");
//			String v = reg.getValorString("VIVIENDA");
//			String h = reg.getValorString("HOGAR");
//			String p601a = reg.getValorString("P601A");
//			
//			OtroProductoEntity cap = findOtroProductoByHogarCodigoProducto(c,v,h,p601a);
//			JSONArray jcambios = new JSONArray();
//			
//			if(cap!=null) {
//				setCambios(cap.nombre_otro, reg, "NOMBRE_OTRO", jcambios);
//			}
//			
//			if(jcambios.length()>0) {
//				RegistroImpl rLog = new RegistroImpl();
//				rLog.agregar("CONGLOME", c);
//				rLog.agregar("VIVIENDA", v);
//				rLog.agregar("HOGAR", h);
//				rLog.agregar("TABLA", T_OTRO_PRODUCTO);
//				rLog.agregar("FUENTE", "CAP2800B");				
//				rLog.agregar("JSON_CLAVE", getJsonClave(reporte2800B,reg));
//				rLog.agregar("JSON_DIF", jcambios.toString());
//				rLog.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
//				rLog.agregar("FECCRE", getFechaActualToString());
//				enahoDao.saveOrUpdateConVisita(HogarDao.T_LOG_HOGAR_CAMBIOS, rLog,false);
//			}
//		}
		enahoDao.saveOrUpdateConVisita(T_OTRO_MASCOTA, reg,true);
	}
	
	public void guardarCap602(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP602, reg,true);
	}
	
	public void guardarCap613H(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP613H, reg,true);
	}

	public Cap600Entity findCap600Entity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap600Entity) getBean(T_CAP600, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap600Entity.class, 
				c,v,h);
	}

	public Cap601Entity findCap601Entity(String c, String v, String h, String p601a) {
		return (Cap601Entity) getBean(T_CAP601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?", 
				Cap601Entity.class, 
				c,v,h,p601a);
	}
	
	public Cap118Entity findCap118Entity(String c, String v, String h, String p118a) {
		return (Cap118Entity) getBean(T_CAP118, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?", 
				Cap118Entity.class, 
				c,v,h,p118a);
	}
	
	public Cap601Entity findCap601Entity(Hogar hogar, String p601a) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return findCap601Entity(c,v,h,p601a);
	}
	
	public Cap118Entity findCap118Entity(Hogar hogar, String p601a) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return findCap118Entity(c,v,h,p601a);
	}

	public boolean tieneProductosByCategoria(Hogar hogar, String categoria) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		Object obj = getBean(T_CAP601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A like'"+categoria+"__' AND P601B='1'", 
				Cap601Entity.class, 
				c,v,h);		
		return obj!=null;
	}

	/*
	 * Usar SUBSTR en lugar de SUBSTRING
	 */
	public List<ReporteCap601> findP601bPorCategoriaByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<ReporteCap601> lista601b = new ArrayList<ReporteCap601>();
		
		String sql = "select *\n" +
				"from\n" +
				"(select\n" +
				"CATEGORIA, count(CATEGORIA) as total\n" +
				"from PRODUCTO\n" +
				"group by CATEGORIA\n" +
				") P \n" +
				"left join\n" +
				"(select\n" +
				"categoria1\n" +
				",sum(n601b_si) as n601b_si\n" +
				",sum(n601b_no) as n601b_no\n" +
				"from\n" +
				"(\n" +
				"select\n" +
				"SUBSTR(P601A,0,3) as categoria1\n" +
				",SUBSTR(P601A,3,5) as producto\n" +
				",case when P601B='1' then 1 else 0 end as n601b_si\n" +
				",case when P601B='2' then 1 else 0 end as n601b_no\n" +
				"from CAMPOENA01_CAP_601\n" +
				"where Conglome=? and Vivienda=? and Hogar=?\n" +
				"and exists (select * from PRODUCTO where CATEGORIA=categoria1 and CODIGO=producto)) P\n" +
				"group by categoria1) C\n" +
				"on P.CATEGORIA = C.categoria1";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				ReporteCap601 r = new ReporteCap601();
				r.codigo = SQLiteUtil.getString(obj, "CATEGORIA");
				r.si = SQLiteUtil.getInt(obj, "n601b_si");
				r.no = SQLiteUtil.getInt(obj, "n601b_no");				
				r.total = SQLiteUtil.getInt(obj, "total");
				
				lista601b.add(r);
			}
		},c,v,h);
		
		/*
		sql = 
				"select\n" +
				"SUBSTR(P601A,0,3) as categoria1\n" +
				",SUBSTR(P601A,3,5) as producto\n" +
				",case when P601B='1' then 1 else 0 end as n601b_si\n" +
				",case when P601B='2' then 1 else 0 end as n601b_no\n" +
				"from CAMPOENA01_CAP_601\n" +
				"where exists (select * from PRODUCTO where CATEGORIA=categoria1 and CODIGO=producto)\n" +
				"and Conglome=? and Vivienda=? and Hogar=?";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				String c = SQLiteUtil.getString(obj, "categoria1");
				String p = SQLiteUtil.getString(obj, "producto");
				 int x;
				 x = 0;
			}
		},c,v,h);
		*/
		
		return lista601b;
	}

	public List<UnidadMedidaEntity> findUnidadesByCategoria(String categoria) {
		return getBeans(T_UNIDAD_MEDIDA, 
				"PRODUCTO=?", 
				"UNIDAD_ORDEN",
				UnidadMedidaEntity.class,				
				categoria);
	}
	
	public List<AnexoEntity> findByAnexosByCategoriaOrderByOrden(String pregunta, String categoria) {
		return getBeans(T_ANEXOS, 
				"pregunta=? and GRUPO=?", 
				"ORDEN",
				AnexoEntity.class,
				pregunta,
				categoria);
	}

	public List<AnexoEntity> findByAnexosByCategoriaOrderByDescripcion(String pregunta, String categoria) {
		return getBeans(T_ANEXOS, 
				"pregunta=? and GRUPO=?", 
				//"ORDEN",//@Observacion SistemaEntrevistas - Mejorar items de cap 601.docx
				"descripcion",//@Observacion SistemaEntrevistas - Mejorar items de cap 601.docx
				AnexoEntity.class,
				pregunta,
				categoria);
	}
	
	public List<AnexoMascotaEntity> findByAnexos(String pregunta, String categoria) {
		return getBeans(T_ANEXOS_MASCOTA, 
				"pregunta=? and GRUPO=?", 
				//"ORDEN",//@Observacion SistemaEntrevistas - Mejorar items de cap 601.docx
				"descripcion",//@Observacion SistemaEntrevistas - Mejorar items de cap 601.docx
				AnexoMascotaEntity.class,
				pregunta,
				categoria);
	}
	
	public AnexoEntity findByAnexosByPregunta(String pregunta, String grupo, String orden) {
		return (AnexoEntity) getBean(T_ANEXOS, 
				"PREGUNTA=? and GRUPO=? and ORDEN=?",
				AnexoEntity.class,
				pregunta, grupo,
				orden);
	}



	
	public List<OtroProductoEntity> findOtrosProductosByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_OTRO_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				OtroProductoEntity.class, 
				c,v,h);
	}
	
	public OtroProductoEntity findOtroProductoByHogarCodigoProducto(String c, String v, String h, String p601a) {
		return (OtroProductoEntity) getBean(T_OTRO_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?", 
				OtroProductoEntity.class, 
				c,v,h,p601a);
	}	
	
	public OtroProductoEntity findOtroProductoByHogarCodigoProducto(Hogar hogar,String codigoProducto) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return findOtroProductoByHogarCodigoProducto(c,v,h,codigoProducto);
	}
	
	public List<OtroProductoEntity> findOtrosProductosByHogarCategoriaProducto(Hogar hogar,String categoriaProducto) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_OTRO_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P601A,0,3)=?", 
				OtroProductoEntity.class, 
				c,v,h,categoriaProducto);
	}
	
	public List<OtroProductoEntity> findOtrosProductosByHogarP118(Hogar hogar,String categoriaProducto) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_OTRO_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P601A,0,4)=?", 
				OtroProductoEntity.class, 
				c,v,h,categoriaProducto);
	}
	
	public List<OtroMascotaEntity> findOtrosMascotasByHogarP118(Hogar hogar,String categoriaProducto) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_OTRO_MASCOTA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P118A,0,4)=?", 
				OtroMascotaEntity.class, 
				c,v,h,categoriaProducto);
	}
	
	public void eliminarOtrosProductosByCodigo(Hogar hogar, String p601A) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
			
		String sql;
		
		sql = "delete from "+T_OTRO_PRODUCTO+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,p601A);
		
		sql = "delete from "+T_CAP601+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,p601A);
	}
	
	public void eliminarOtrosProductosByCodigo2(Hogar hogar, String p601A) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
			
		String sql;
		
		sql = "delete from "+T_OTRO_MASCOTA+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,p601A);
		
		sql = "delete from "+T_CAP118+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,p601A);
	}
	
	public void corregirP601AOtros(Hogar hogar, String categoriaProducto, HogarDao hogarDao) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String sql;
		
		ProductoEntity p = hogarDao.findUltimoProductoByCategoria(categoriaProducto);
		
		// ACTUALIZANDO P601A de OTROS subsiguientes
//		String categoria = p601A.substring(0, 2);
		String producto = p.codigo;
		
		int ordenAnterior = Integer.parseInt(producto);		
		boolean corregir = false;
		
		List<OtroProductoEntity> lista = findOtroProductoEntityByHogarCategoria(hogar,categoriaProducto);		
		for(OtroProductoEntity e: lista) {
			int orden = Integer.parseInt(e.p601a.substring(2,4));
			if(orden-ordenAnterior>1)
				corregir = true;
			
			if(corregir) {
				ordenAnterior++;
				
				String p601A_nuevo = categoriaProducto+NumberUtil.intToString(ordenAnterior,2);
				
				sql = "update "+T_OTRO_PRODUCTO+" set P601A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";
				SQLiteUtil.executeUpdate(dbh, sql,p601A_nuevo,c,v,h,e.p601a);
				
				sql = "update "+T_CAP601+" set P601A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";
				SQLiteUtil.executeUpdate(dbh, sql,p601A_nuevo,c,v,h,e.p601a);
			}
			else {
				ordenAnterior = orden;
			}
		}
	}

	public void corregirP118AOtros(Hogar hogar, String categoriaProducto, HogarDao hogarDao) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String sql;
		
//		ProductoEntity p = hogarDao.findUltimoProductoByCategoria(categoriaProducto);
//		ProductoEntity p = new ProductoEntity();
//		p.categoria   = "118";
//		p.codigo      = "02";
//		p.produc61    = "PERRO";
//		p.descripcion = "PERRITO";
		
		MascotaEntity p = hogarDao.findUltimoMascotaByCategoria(categoriaProducto);
		
		
		// ACTUALIZANDO P601A de OTROS subsiguientes
//		String categoria = p601A.substring(0, 2);
		String producto = p.codigo;
		
		int ordenAnterior = Integer.parseInt(producto);		
		boolean corregir = false;
		
		List<OtroMascotaEntity> lista = findOtroMascotaEntityByHogarCategoria(hogar,categoriaProducto);		
		for(OtroMascotaEntity e: lista) {
			int orden = Integer.parseInt(e.p118a.substring(3,5));
			if(orden-ordenAnterior>1)
				corregir = true;
			
			if(corregir) {
				ordenAnterior++;
				
				String p601A_nuevo = categoriaProducto+NumberUtil.intToString(ordenAnterior,2);
				
				sql = "update "+T_OTRO_MASCOTA+" set P118A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?";
				SQLiteUtil.executeUpdate(dbh, sql,p601A_nuevo,c,v,h,e.p118a);
				
				sql = "update "+T_CAP118+" set P118A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?";
				SQLiteUtil.executeUpdate(dbh, sql,p601A_nuevo,c,v,h,e.p118a);
			}
			else {
				ordenAnterior = orden;
			}
		}
		
//		List<OtroProductoEntity> lista = findOtroProductoEntityByHogarCategoria(hogar,categoriaProducto);		
//		for(OtroProductoEntity e: lista) {
//			int orden = Integer.parseInt(e.p601a.substring(2,4));
//			if(orden-ordenAnterior>1)
//				corregir = true;
//			
//			if(corregir) {
//				ordenAnterior++;
//				
//				String p601A_nuevo = categoriaProducto+NumberUtil.intToString(ordenAnterior,2);
//				
//				sql = "update "+T_OTRO_PRODUCTO+" set P601A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";
//				SQLiteUtil.executeUpdate(dbh, sql,p601A_nuevo,c,v,h,e.p601a);
//				
//				sql = "update "+T_CAP118+" set P118A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P118A=?";
//				SQLiteUtil.executeUpdate(dbh, sql,p601A_nuevo,c,v,h,e.p601a);
//			}
//			else {
//				ordenAnterior = orden;
//			}
//		}
	}

	
	public void eliminarOtrosProductosByHogarCategoria(Hogar hogar,String categoria) {
		List<OtroProductoEntity> lista = findOtrosProductosByHogarCategoriaProducto(hogar,categoria);
		for(OtroProductoEntity e: lista) {			
			eliminarOtrosProductosByCodigo(hogar,e.p601a);
		}		
	}

	public List<Cap601Entity> findCap601EntityByHogarCategoria(Hogar hogar,String categoria) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_CAP601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P601A,0,3)=?",
				"P601A ASC",
				Cap601Entity.class, 
				c,v,h,categoria);
	}
	
	public List<Cap601Entity> findCap601EntityByCategoria(String c, String v, String h,String categoria) {
		return getBeans(T_CAP601, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P601A,0,3)=?",
				"P601A ASC",
				Cap601Entity.class, 
				c,v,h,categoria);
	}
	
	public List<OtroProductoEntity> findOtroProductoEntityByHogarCategoria(Hogar hogar,String categoria) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_OTRO_PRODUCTO, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P601A,0,3)=?",
				"P601A ASC",
				OtroProductoEntity.class, 
				c,v,h,categoria);
	}
	
	public List<OtroMascotaEntity> findOtroMascotaEntityByHogarCategoria(Hogar hogar,String categoria) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_OTRO_MASCOTA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SUBSTR(P118A,0,4)=?",
				"P118A ASC",
				OtroMascotaEntity.class, 
				c,v,h,categoria);
	}

	public Cap602Entity findCap602Entity(Hogar hogar, String codigo) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap602Entity) getBean(T_CAP602, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P602N=?", 
				Cap602Entity.class, 
				c,v,h,codigo);
	}
	
	public Cap613Entity findCap613Entity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap613Entity) getBean(T_CAP613, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap613Entity.class, 
				c,v,h);
	}
	
	public Cap613HEntity findCap613HEntity(Hogar hogar, String p613hn) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap613HEntity) getBean(T_CAP613H, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P613HN=?", 
				Cap613HEntity.class, 
				c,v,h,p613hn);
	}

	public void guardarCap602A(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP602A, reg,true);
	}

	public Cap602AEntity findCap602AEntity(Hogar hogar, String codigo) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap602AEntity) getBean(T_CAP602A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P602AN=?", 
				Cap602AEntity.class, 
				c,v,h,codigo);
	}

	public void guardarCap603(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP603, reg,true);
	}

	public void guardarCap604(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP604, reg,true);
	}
	
	public Cap603Entity findCap603Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap603Entity) getBean(T_CAP603, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P603N=? AND P603N1=?", 
				Cap603Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap604Entity findCap604Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap604Entity) getBean(T_CAP604, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P604N=? AND P604N1=?", 
				Cap604Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap605Entity findCap605Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap605Entity) getBean(T_CAP605, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P605N=? AND P605N1=?", 
				Cap605Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap606Entity findCap606Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap606Entity) getBean(T_CAP606, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P606N=? AND P606N1=?", 
				Cap606Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap606DEntity findCap606DEntity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap606DEntity) getBean(T_CAP606D, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P606DN=? AND P606DN1=?", 
				Cap606DEntity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap607Entity findCap607Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap607Entity) getBean(T_CAP607, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P607N=? AND P607N1=?", 
				Cap607Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap609Entity findCap609Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap609Entity) getBean(T_CAP609, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P609N=? AND P609N1=?", 
				Cap609Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap610Entity findCap610Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap610Entity) getBean(T_CAP610, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P610N=? AND P610N1=?", 
				Cap610Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap611Entity findCap611Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap611Entity) getBean(T_CAP611, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P611N=? AND P611N1=?", 
				Cap611Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public Cap612Entity findCap612Entity(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap612Entity) getBean(T_CAP612, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P612N=? AND P612N1=?", 
				Cap612Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public List<Cap603Entity> findCap603List(Hogar hogar, String codigo1, String codigo2) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getBeans(T_CAP603, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P603N=? AND P603N1<>?", 
				Cap603Entity.class, 
				c,v,h,codigo1,codigo2);
	}
	
	public List<Otros603> findCap603ListOtros(Hogar hogar, String pregunta, String P603N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros603> lista = new ArrayList<Otros603>();		
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p603n, o.p603n1, o.p603, o.p603a1 \n" +
				" , o.p603a2, o.p603a3, o.p603a4, o.p603a5 , o.p603a6, o.p603a7, o.p603a8 , o.p603b, o.p603c, o.p603c2 \n" +
				" , o.p603c3, o.p603c4, o.p603c5, o.p603c6, o.p603c7 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_603 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P603N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P603N=?) \n"+
				" WHERE o.p603n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros603 r = new Otros603();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p603n = SQLiteUtil.getString(obj, "P603N");
				r.p603n1 = SQLiteUtil.getString(obj, "P603N1");
				r.p603 = SQLiteUtil.getString(obj, "P603");
				r.p603a1 = SQLiteUtil.getString(obj, "P603A1");
				r.p603a2 = SQLiteUtil.getString(obj, "P603A2");
				r.p603a3 = SQLiteUtil.getString(obj, "P603A3");
				r.p603a4 = SQLiteUtil.getString(obj, "P603A4");
				r.p603a5 = SQLiteUtil.getString(obj, "P603A5");
				r.p603a6 = SQLiteUtil.getString(obj, "P603A6");
				r.p603a7 = SQLiteUtil.getString(obj, "P603A7");
				r.p603a8 = SQLiteUtil.getString(obj, "P603A8");
				r.p603b = SQLiteUtil.getBigDecimal(obj, "P603B");
				r.p603c = SQLiteUtil.getBigDecimal(obj, "P603C");
				r.p603c2 = SQLiteUtil.getString(obj, "P603C2");
				r.p603c3 = SQLiteUtil.getString(obj, "P603C3");
				r.p603c4 = SQLiteUtil.getString(obj, "P603C4");
				r.p603c5 = SQLiteUtil.getString(obj, "P603C5");
				r.p603c6 = SQLiteUtil.getString(obj, "P603C6");
				r.p603c7 = SQLiteUtil.getString(obj, "P603C7");				
				lista.add(r);
			}
		},pregunta, P603N, codigo,c,v,h);		
		return lista;
	}
	
	public List<Otros604> findCap604ListOtros(Hogar hogar, String pregunta, String P604N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros604> lista = new ArrayList<Otros604>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p604n, o.p604n1, o.p604, o.p604a1 \n" +
				" , o.p604a2, o.p604a3, o.p604a4, o.p604a5 , o.p604a6, o.p604a7, o.p604a8 , o.p604b, o.p604c, o.p604c2 \n" +
				" , o.p604c3, o.p604c4, o.p604c5, o.p604c6, o.p604c7 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_604 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P604N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P604N=?) \n"+
				" WHERE o.p604n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros604 r = new Otros604();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p604n = SQLiteUtil.getString(obj, "P604N");
				r.p604n1 = SQLiteUtil.getString(obj, "P604N1");
				r.p604 = SQLiteUtil.getString(obj, "P604");
				r.p604a1 = SQLiteUtil.getString(obj, "P604A1");
				r.p604a2 = SQLiteUtil.getString(obj, "P604A2");
				r.p604a3 = SQLiteUtil.getString(obj, "P604A3");
				r.p604a4 = SQLiteUtil.getString(obj, "P604A4");
				r.p604a5 = SQLiteUtil.getString(obj, "P604A5");
				r.p604a6 = SQLiteUtil.getString(obj, "P604A6");
				r.p604a7 = SQLiteUtil.getString(obj, "P604A7");
				r.p604a8 = SQLiteUtil.getString(obj, "P604A8");
				r.p604b = SQLiteUtil.getBigDecimal(obj, "P604B");
				r.p604c = SQLiteUtil.getBigDecimal(obj, "P604C");
				r.p604c2 = SQLiteUtil.getString(obj, "P604C2");
				r.p604c3 = SQLiteUtil.getString(obj, "P604C3");
				r.p604c4 = SQLiteUtil.getString(obj, "P604C4");
				r.p604c5 = SQLiteUtil.getString(obj, "P604C5");
				r.p604c6 = SQLiteUtil.getString(obj, "P604C6");
				r.p604c7 = SQLiteUtil.getString(obj, "P604C7");				
				lista.add(r);
			}
		},pregunta, P604N, codigo,c,v,h);		
		return lista;
	}
	
	public List<Otros605> findCap605ListOtros(Hogar hogar, String pregunta, String P605N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros605> lista = new ArrayList<Otros605>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p605n, o.p605n1, o.p605, o.p605a1 \n" +
				" , o.p605a2, o.p605a3, o.p605a4, o.p605a5 , o.p605a6, o.p605b, o.p605c, o.p605c2 \n" +
				" , o.p605c3, o.p605c4, o.p605c5 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_605 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P605N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P605N=?) \n"+
				" WHERE o.p605n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros605 r = new Otros605();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p605n = SQLiteUtil.getString(obj, "P605N");
				r.p605n1 = SQLiteUtil.getString(obj, "P605N1");
				r.p605 = SQLiteUtil.getString(obj, "P605");
				r.p605a1 = SQLiteUtil.getString(obj, "P605A1");
				r.p605a2 = SQLiteUtil.getString(obj, "P605A2");
				r.p605a3 = SQLiteUtil.getString(obj, "P605A3");
				r.p605a4 = SQLiteUtil.getString(obj, "P605A4");
				r.p605a5 = SQLiteUtil.getString(obj, "P605A5");
				r.p605a6 = SQLiteUtil.getString(obj, "P605A6");
				
				r.p605b = SQLiteUtil.getBigDecimal(obj, "P605B");
				r.p605c = SQLiteUtil.getBigDecimal(obj, "P605C");
				r.p605c2 = SQLiteUtil.getString(obj, "P605C2");
				r.p605c3 = SQLiteUtil.getString(obj, "P605C3");
				r.p605c4 = SQLiteUtil.getString(obj, "P605C4");
				r.p605c5 = SQLiteUtil.getString(obj, "P605C5");
								
				lista.add(r);
			}
		},pregunta, P605N, codigo,c,v,h);
		return lista;
	}

	public List<Otros606> findCap606ListOtros(Hogar hogar, String pregunta, String P606N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros606> lista = new ArrayList<Otros606>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p606n, o.p606n1, o.p606, o.p606a1 \n" +
				" , o.p606a2, o.p606a3, o.p606a4, o.p606a5 , o.p606a6, o.p606a7, o.p606a8 , o.p606b, o.p606c, o.p606c2 \n" +
				" , o.p606c3, o.p606c4, o.p606c5, o.p606c6, o.p606c7 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_606 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P606N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P606N=?) \n"+
				" WHERE o.p606n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros606 r = new Otros606();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p606n = SQLiteUtil.getString(obj, "P606N");
				r.p606n1 = SQLiteUtil.getString(obj, "P606N1");
				r.p606 = SQLiteUtil.getString(obj, "P606");
				r.p606a1 = SQLiteUtil.getString(obj, "P606A1");
				r.p606a2 = SQLiteUtil.getString(obj, "P606A2");
				r.p606a3 = SQLiteUtil.getString(obj, "P606A3");
				r.p606a4 = SQLiteUtil.getString(obj, "P606A4");
				r.p606a5 = SQLiteUtil.getString(obj, "P606A5");
				r.p606a6 = SQLiteUtil.getString(obj, "P606A6");
				r.p606a7 = SQLiteUtil.getString(obj, "P606A7");
				r.p606a8 = SQLiteUtil.getString(obj, "P606A8");
				r.p606b = SQLiteUtil.getBigDecimal(obj, "P606B");
				r.p606c = SQLiteUtil.getBigDecimal(obj, "P606C");
				r.p606c2 = SQLiteUtil.getString(obj, "P606C2");
				r.p606c3 = SQLiteUtil.getString(obj, "P606C3");
				r.p606c4 = SQLiteUtil.getString(obj, "P606C4");
				r.p606c5 = SQLiteUtil.getString(obj, "P606C5");
				r.p606c6 = SQLiteUtil.getString(obj, "P606C6");
				r.p606c7 = SQLiteUtil.getString(obj, "P606C7");				
				lista.add(r);
			}
		},pregunta, P606N, codigo,c,v,h);		
		return lista;
	}
	
	public List<Otros606d> findCap606DListOtros(Hogar hogar, String pregunta, String P606DN, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros606d> lista = new ArrayList<Otros606d>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p606dn, o.p606dn1, o.p606d, o.p606e1 \n" +
				" , o.p606e2, o.p606e3, o.p606e4, o.p606e5 , o.p606e6, o.p606e7, o.p606e8 , o.p606f, o.p606g, o.p606g2 \n" +
				" , o.p606g3, o.p606g4, o.p606g5, o.p606g6, o.p606g7 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_606D o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P606DN1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P606DN=?) \n"+
				" WHERE o.p606dn1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros606d r = new Otros606d();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p606dn = SQLiteUtil.getString(obj, "P606DN");
				r.p606dn1 = SQLiteUtil.getString(obj, "P606DN1");
				r.p606d = SQLiteUtil.getString(obj, "P606D");
				r.p606e1 = SQLiteUtil.getString(obj, "P606E1");
				r.p606e2 = SQLiteUtil.getString(obj, "P606E2");
				r.p606e3 = SQLiteUtil.getString(obj, "P606E3");
				r.p606e4 = SQLiteUtil.getString(obj, "P606E4");
				r.p606e5 = SQLiteUtil.getString(obj, "P606E5");
				r.p606e6 = SQLiteUtil.getString(obj, "P606E6");
				r.p606e7 = SQLiteUtil.getString(obj, "P606E7");
				r.p606e8 = SQLiteUtil.getString(obj, "P606E8");
				r.p606f = SQLiteUtil.getBigDecimal(obj, "P606F");
				r.p606g = SQLiteUtil.getBigDecimal(obj, "P606G");
				r.p606g2 = SQLiteUtil.getString(obj, "P606G2");
				r.p606g3 = SQLiteUtil.getString(obj, "P606G3");
				r.p606g4 = SQLiteUtil.getString(obj, "P606G4");
				r.p606g5 = SQLiteUtil.getString(obj, "P606G5");
				r.p606g6 = SQLiteUtil.getString(obj, "P606G6");
				r.p606g7 = SQLiteUtil.getString(obj, "P606G7");				
				lista.add(r);
			}
		},pregunta, P606DN, codigo,c,v,h);		
		return lista;
	}

	
	public List<Otros607> findCap607ListOtros(Hogar hogar, String pregunta, String P607N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros607> lista = new ArrayList<Otros607>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p607n, o.p607n1, o.p607, o.p607a1 \n" +
				" , o.p607a2, o.p607a3, o.p607a4, o.p607a5 , o.p607a6, o.p607a7, o.p607a8 , o.p607b, o.p607c, o.p607c2 \n" +
				" , o.p607c3, o.p607c4, o.p607c5, o.p607c6, o.p607c7 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_607 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P607N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P607N=?) \n"+
				" WHERE o.p607n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros607 r = new Otros607();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p607n = SQLiteUtil.getString(obj, "P607N");
				r.p607n1 = SQLiteUtil.getString(obj, "P607N1");
				r.p607 = SQLiteUtil.getString(obj, "P607");
				r.p607a1 = SQLiteUtil.getString(obj, "P607A1");
				r.p607a2 = SQLiteUtil.getString(obj, "P607A2");
				r.p607a3 = SQLiteUtil.getString(obj, "P607A3");
				r.p607a4 = SQLiteUtil.getString(obj, "P607A4");
				r.p607a5 = SQLiteUtil.getString(obj, "P607A5");
				r.p607a6 = SQLiteUtil.getString(obj, "P607A6");
				r.p607a7 = SQLiteUtil.getString(obj, "P607A7");
				r.p607a8 = SQLiteUtil.getString(obj, "P607A8");
				r.p607b = SQLiteUtil.getBigDecimal(obj, "P607B");
				r.p607c = SQLiteUtil.getBigDecimal(obj, "P607C");
				r.p607c2 = SQLiteUtil.getString(obj, "P607C2");
				r.p607c3 = SQLiteUtil.getString(obj, "P607C3");
				r.p607c4 = SQLiteUtil.getString(obj, "P607C4");
				r.p607c5 = SQLiteUtil.getString(obj, "P607C5");
				r.p607c6 = SQLiteUtil.getString(obj, "P607C6");
				r.p607c7 = SQLiteUtil.getString(obj, "P607C7");				
				lista.add(r);
			}
		},pregunta, P607N, codigo,c,v,h);		
		return lista;
	}

	public List<Otros609> findCap609ListOtros(Hogar hogar, String pregunta, String P609N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros609> lista = new ArrayList<Otros609>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p609n, o.p609n1, o.p609, o.p609a \n" +				
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_609 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P609N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P609N=?) \n"+
				" WHERE o.p609n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros609 r = new Otros609();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p609n = SQLiteUtil.getString(obj, "P609N");
				r.p609n1 = SQLiteUtil.getString(obj, "P609N1");
				r.p609 = SQLiteUtil.getString(obj, "P609");
				r.p609a = SQLiteUtil.getBigDecimal(obj, "P609A");
				lista.add(r);
			}
		},pregunta, P609N, codigo,c,v,h);		
		return lista;
	}
	
	public List<Otros610> findCap610ListOtros(Hogar hogar, String pregunta, String P610N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros610> lista = new ArrayList<Otros610>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p610n, o.p610n1, o.p610, o.p610a1 \n" +
				" , o.p610a2, o.p610a3, o.p610a4, o.p610a5 , o.p610a6, o.p610a7, o.p610a8 , o.p610b, o.p610c, o.p610c2 \n" +
				" , o.p610c3, o.p610c4, o.p610c5, o.p610c6, o.p610c7 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_610 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P610N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P610N=?) \n"+
				" WHERE o.p610n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros610 r = new Otros610();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p610n = SQLiteUtil.getString(obj, "P610N");
				r.p610n1 = SQLiteUtil.getString(obj, "P610N1");
				r.p610 = SQLiteUtil.getString(obj, "P610");
				r.p610a1 = SQLiteUtil.getString(obj, "P610A1");
				r.p610a2 = SQLiteUtil.getString(obj, "P610A2");
				r.p610a3 = SQLiteUtil.getString(obj, "P610A3");
				r.p610a4 = SQLiteUtil.getString(obj, "P610A4");
				r.p610a5 = SQLiteUtil.getString(obj, "P610A5");
				r.p610a6 = SQLiteUtil.getString(obj, "P610A6");
				r.p610a7 = SQLiteUtil.getString(obj, "P610A7");
				r.p610a8 = SQLiteUtil.getString(obj, "P610A8");
				r.p610b = SQLiteUtil.getBigDecimal(obj, "P610B");
				r.p610c = SQLiteUtil.getBigDecimal(obj, "P610C");
				r.p610c2 = SQLiteUtil.getString(obj, "P610C2");
				r.p610c3 = SQLiteUtil.getString(obj, "P610C3");
				r.p610c4 = SQLiteUtil.getString(obj, "P610C4");
				r.p610c5 = SQLiteUtil.getString(obj, "P610C5");
				r.p610c6 = SQLiteUtil.getString(obj, "P610C6");
				r.p610c7 = SQLiteUtil.getString(obj, "P610C7");				
				lista.add(r);
			}
		},pregunta, P610N, codigo,c,v,h);		
		return lista;
	}
	
	public List<Otros611> findCap611ListOtros(Hogar hogar, String pregunta, String P611N, String codigo) throws SQLException{
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Otros611> lista = new ArrayList<Otros611>();
		String sql = "SELECT p.descripcion, p.ocurrencia , o.conglome, o.vivienda, o.hogar, o.p611n, o.p611n1, o.p611, o.p611a1 \n" +
				" , o.p611a2, o.p611a3, o.p611a4, o.p611a5 , o.p611a6, o.p611a7 , o.p611b, o.p611c, o.p611c2 \n" +
				" , o.p611c3, o.p611c4, o.p611c5, o.p611c6 \n" +
				" FROM campoena01_otros_hogar p  inner join  campoena01_cap_611 o \n" +
				" ON (o.vivienda = p.vivienda AND o.conglome = p.conglome AND o.hogar = p.hogar AND o.P611N1 = p.ocurrencia  \n" +
				" AND p.pregunta=? AND o.P611N=?) \n"+
				" WHERE o.p611n1<>? AND o.conglome=? AND o.vivienda=? AND o.hogar=? \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Otros611 r = new Otros611();
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.p611n = SQLiteUtil.getString(obj, "P611N");
				r.p611n1 = SQLiteUtil.getString(obj, "P611N1");
				r.p611 = SQLiteUtil.getString(obj, "P611");
				r.p611a1 = SQLiteUtil.getString(obj, "P611A1");
				r.p611a2 = SQLiteUtil.getString(obj, "P611A2");
				r.p611a3 = SQLiteUtil.getString(obj, "P611A3");
				r.p611a4 = SQLiteUtil.getString(obj, "P611A4");
				r.p611a5 = SQLiteUtil.getString(obj, "P611A5");
				r.p611a6 = SQLiteUtil.getString(obj, "P611A6");
				r.p611a7 = SQLiteUtil.getString(obj, "P611A7");				
				r.p611b = SQLiteUtil.getBigDecimal(obj, "P611B");
				r.p611c = SQLiteUtil.getBigDecimal(obj, "P611C");
				r.p611c2 = SQLiteUtil.getString(obj, "P611C2");
				r.p611c3 = SQLiteUtil.getString(obj, "P611C3");
				r.p611c4 = SQLiteUtil.getString(obj, "P611C4");
				r.p611c5 = SQLiteUtil.getString(obj, "P611C5");
				r.p611c6 = SQLiteUtil.getString(obj, "P611C6");								
				lista.add(r);
			}
		},pregunta, P611N, codigo,c,v,h);		
		return lista;
	}

	
	public String findSiguienteNumero60XN1(Hogar hogar, String codigo, String preg, String cap) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p = preg;
		
		String sql = "SELECT CAST("+codigo+" AS INTEGER) AS N\n"+
				"FROM CAMPOENA01_CAP_"+cap+ "\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P"+cap+"N=? \n"+ 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h,p);
		
		if(n==null)
			return "01";
		return NumberUtil.intToString(n+1, 2);
	}
	
	public void eliminar603Otros(Hogar hogar, String P603N, String P603N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P603N1);
		
		sql = "delete from "+T_CAP603+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P603N=? AND P603N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P603N, P603N1);
	}
	
	public void eliminar603OtrosAll(Hogar hogar, String P603N, String P603N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP603+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P603N=? AND P603N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P603N, P603N1);
	}
	
	public void eliminar604Otros(Hogar hogar, String P604N, String P604N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P604N1);
		
		sql = "delete from "+T_CAP604+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P604N=? AND P604N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P604N, P604N1);
	}
	
	public void eliminar604OtrosAll(Hogar hogar, String P604N, String P604N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP604+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P604N=? AND P604N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P604N, P604N1);
	}
	
	public void eliminar605Otros(Hogar hogar, String P605N, String P605N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P605N1);
		
		sql = "delete from "+T_CAP605+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P605N=? AND P605N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P605N, P605N1);
	}
	
	public void eliminar605OtrosAll(Hogar hogar, String P605N, String P605N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP605+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P605N=? AND P605N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P605N, P605N1);
	}
	
	public void eliminar606Otros(Hogar hogar, String P606N, String P606N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P606N1);
		
		sql = "delete from "+T_CAP606+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P606N=? AND P606N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P606N, P606N1);
	}
	
	public void eliminar606OtrosAll(Hogar hogar, String P606N, String P606N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP606+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P606N=? AND P606N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P606N, P606N1);
	}
	
	public void eliminar606DOtros(Hogar hogar, String P606DN, String P606DN1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P606DN1);
		
		sql = "delete from "+T_CAP606D+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P606DN=? AND P606DN1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P606DN, P606DN1);
	}
	
	public void eliminar606DOtrosAll(Hogar hogar, String P606DN, String P606DN1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP606D+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P606DN=? AND P606DN1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P606DN, P606DN1);
	}
	
	public void eliminar607Otros(Hogar hogar, String P607N, String P607N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P607N1);
		
		sql = "delete from "+T_CAP607+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P607N=? AND P607N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P607N, P607N1);
	}
	
	public void eliminar607OtrosAll(Hogar hogar, String P607N, String P607N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP607+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P607N=? AND P607N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P607N, P607N1);
	}
	
	public void eliminar609Otros(Hogar hogar, String P609N, String P609N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P609N1);
		
		sql = "delete from "+T_CAP609+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P609N=? AND P609N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P609N, P609N1);
	}
	
	public void eliminar609OtrosAll(Hogar hogar, String P609N, String P609N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP609+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P609N=? AND P609N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P609N, P609N1);
	}
	
	public void eliminar610Otros(Hogar hogar, String P610N, String P610N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P610N1);
		
		sql = "delete from "+T_CAP610+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P610N=? AND P610N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P610N, P610N1);
	}
	
	public void eliminar610OtrosAll(Hogar hogar, String P610N, String P610N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		
		sql = "delete from "+T_CAP610+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P610N=? AND P610N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P610N, P610N1);
	}
	
	public void eliminar611Otros(Hogar hogar, String P611N, String P611N1, String Pregunta) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta, P611N1);
		
		sql = "delete from "+T_CAP611+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P611N=? AND P611N1=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P611N, P611N1);
	}
	
	public void eliminar611OtrosAll(Hogar hogar, String P611N, String P611N1, String Pregunta , String Pregunta2, String Ocurrencia) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql;
		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta);
		
		//sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? ";		
		sql = "delete from "+T_OTROS_HOGAR+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=? AND OCURRENCIA=?";
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2, Ocurrencia);
		//SQLiteUtil.executeUpdate(dbh, sql,c,v,h,Pregunta2);
		
		sql = "delete from "+T_CAP611+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P611N=? AND P611N1<>?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,P611N, P611N1);
	}
	
	public boolean isCompletoCap601(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return !SQLiteUtil.existe(dbh, T_CAP601, "WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND COMPLETO<>1",c,v,h);
	}
	
	public boolean isCompletoCap602(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return !SQLiteUtil.existe(dbh, T_CAP602, "WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND COMPLETO<>1",c,v,h);
	}
	
	public boolean isCompletoCap603(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return !SQLiteUtil.existe(dbh, T_CAP603, "WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND COMPLETO<>1",c,v,h);
	}

	public void guardarCap605(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP605, reg,true);
	}

	public void guardarCap606(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP606, reg,true);
	}

	public void guardarCap606D(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP606D, reg,true);
	}

	public void guardarCap607(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP607, reg,true);
	}

	public void guardarCap609(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP609, reg,true);
	}

	public void guardarCap610(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP610, reg,true);
	}

	public void guardarCap611(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP611, reg,true);
	}

	public void guardarCap612(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP612, reg,true);
	}

	public Cap612AEntity findCap612IByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap612AEntity) getBean(T_CAP612A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap612AEntity.class, 
				c,v,h);
	}

	public void guardarCap612I(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP612A, reg,true);
	}
	
	/*
	private <T extends Item> List<T> findCap600Entity(Hogar hogar, String tabla, final Class<T> clase, final Command2<Cursor,T> comando) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<T> lista = new ArrayList<T>();
		String sql = "select * from "+tabla+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				T c = clase.newInstance();
				comando.execute(obj, c);
				lista.add(c);
			}
		}, c,v,h);
		
		return lista;
	}
	*/

	public List<Cap602Entity> findCap602Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap602Entity> lista = new ArrayList<Cap602Entity>();
		String sql = "select * from "+T_CAP602+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap602Entity c = new Cap602Entity();
				c.p602n = SQLiteUtil.getString(obj,"P602N");
				c.p602 = SQLiteUtil.getString(obj,"P602");				
				lista.add(c);
			}
		}, c,v,h);
		return lista;
		
	}
	
	public List<Cap613HEntity> findCap613HEntity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap613HEntity> lista = new ArrayList<Cap613HEntity>();
		String sql = "select * from "+T_CAP613H+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap613HEntity c = new Cap613HEntity();
				c.p613hn = SQLiteUtil.getString(obj,"P613HN");
				c.p613h = SQLiteUtil.getString(obj,"P613H");				
				lista.add(c);
			}
		}, c,v,h);
		return lista;		
	}

	public List<Cap602AEntity> findCap602AEntity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap602AEntity> lista = new ArrayList<Cap602AEntity>();
		String sql = "select * from "+T_CAP602A+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap602AEntity c = new Cap602AEntity();
				c.p602an = SQLiteUtil.getString(obj,"P602AN");
				c.p602a1 = SQLiteUtil.getString(obj,"P602A1");
				lista.add(c);
			}
		}, c,v,h);		
		return lista;
	}

	public List<Cap603Entity> findCap603Entity(Hogar hogar, String p603N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap603Entity> lista = new ArrayList<Cap603Entity>();
		String sql = "select * from "+T_CAP603+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p603N!=null) {
			sql=sql+" AND P603N='"+p603N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap603Entity c = new Cap603Entity();
				c.p603n = SQLiteUtil.getString(obj,"P603N");
				c.p603n1 = SQLiteUtil.getString(obj,"P603N1");
				c.p603 = SQLiteUtil.getString(obj,"P603");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap604Entity> findCap604Entity2(Hogar hogar, String p604N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap604Entity> lista = new ArrayList<Cap604Entity>();
		String sql = "select * from "+T_CAP604+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p604N!=null) {
			sql=sql+" AND P604N='"+p604N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap604Entity c = new Cap604Entity();
				c.p604n = SQLiteUtil.getString(obj,"P604N");
				c.p604n1 = SQLiteUtil.getString(obj,"P604N1");
				c.p604 = SQLiteUtil.getString(obj,"P604");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap605Entity> findCap605Entity2(Hogar hogar, String p605N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap605Entity> lista = new ArrayList<Cap605Entity>();
		String sql = "select * from "+T_CAP605+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p605N!=null) {
			sql=sql+" AND P605N='"+p605N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap605Entity c = new Cap605Entity();
				c.p605n = SQLiteUtil.getString(obj,"P605N");
				c.p605n1 = SQLiteUtil.getString(obj,"P605N1");
				c.p605 = SQLiteUtil.getString(obj,"P605");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap606Entity> findCap606Entity2(Hogar hogar, String p606N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap606Entity> lista = new ArrayList<Cap606Entity>();
		String sql = "select * from "+T_CAP606+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p606N!=null) {
			sql=sql+" AND P606N='"+p606N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap606Entity c = new Cap606Entity();
				c.p606n = SQLiteUtil.getString(obj,"P606N");
				c.p606n1 = SQLiteUtil.getString(obj,"P606N1");
				c.p606 = SQLiteUtil.getString(obj,"P606");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap606DEntity> findCap606DEntity2(Hogar hogar, String p606DN) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap606DEntity> lista = new ArrayList<Cap606DEntity>();
		String sql = "select * from "+T_CAP606D+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p606DN!=null) {
			sql=sql+" AND P606DN='"+p606DN+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap606DEntity c = new Cap606DEntity();
				c.p606dn = SQLiteUtil.getString(obj,"P606DN");
				c.p606dn1 = SQLiteUtil.getString(obj,"P606DN1");
				c.p606d = SQLiteUtil.getString(obj,"P606D");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap607Entity> findCap607Entity2(Hogar hogar, String p607N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap607Entity> lista = new ArrayList<Cap607Entity>();
		String sql = "select * from "+T_CAP607+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p607N!=null) {
			sql=sql+" AND P607N='"+p607N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap607Entity c = new Cap607Entity();
				c.p607n = SQLiteUtil.getString(obj,"P607N");
				c.p607n1 = SQLiteUtil.getString(obj,"P607N1");
				c.p607 = SQLiteUtil.getString(obj,"P607");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap609Entity> findCap609Entity2(Hogar hogar, String p609N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap609Entity> lista = new ArrayList<Cap609Entity>();
		String sql = "select * from "+T_CAP609+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p609N!=null) {
			sql=sql+" AND P609N='"+p609N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap609Entity c = new Cap609Entity();
				c.p609n = SQLiteUtil.getString(obj,"P609N");
				c.p609n1 = SQLiteUtil.getString(obj,"P609N1");
				c.p609 = SQLiteUtil.getString(obj,"P609");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap610Entity> findCap610Entity2(Hogar hogar, String p610N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap610Entity> lista = new ArrayList<Cap610Entity>();
		String sql = "select * from "+T_CAP610+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p610N!=null) {
			sql=sql+" AND P610N='"+p610N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap610Entity c = new Cap610Entity();
				c.p610n = SQLiteUtil.getString(obj,"P610N");
				c.p610n1 = SQLiteUtil.getString(obj,"P610N1");
				c.p610 = SQLiteUtil.getString(obj,"P610");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap611Entity> findCap611Entity2(Hogar hogar, String p611N) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap611Entity> lista = new ArrayList<Cap611Entity>();
		String sql = "select * from "+T_CAP611+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		if(p611N!=null) {
			sql=sql+" AND P611N='"+p611N+"'";
		}		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap611Entity c = new Cap611Entity();
				c.p611n = SQLiteUtil.getString(obj,"P611N");
				c.p611n1 = SQLiteUtil.getString(obj,"P611N1");
				c.p611 = SQLiteUtil.getString(obj,"P611");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap604Entity> findCap604Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap604Entity> lista = new ArrayList<Cap604Entity>();
		String sql = "select * from "+T_CAP604+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap604Entity c = new Cap604Entity();
				c.p604n = SQLiteUtil.getString(obj,"P604N");
				c.p604 = SQLiteUtil.getString(obj,"P604");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap605Entity> findCap605Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap605Entity> lista = new ArrayList<Cap605Entity>();
		String sql = "select * from "+T_CAP605+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap605Entity c = new Cap605Entity();
				c.p605n = SQLiteUtil.getString(obj,"P605N");
				c.p605 = SQLiteUtil.getString(obj,"P605");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap606Entity> findCap606Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap606Entity> lista = new ArrayList<Cap606Entity>();
		String sql = "select * from "+T_CAP606+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap606Entity c = new Cap606Entity();
				c.p606n = SQLiteUtil.getString(obj,"P606N");
				c.p606 = SQLiteUtil.getString(obj,"P606");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap606DEntity> findCap606DEntity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap606DEntity> lista = new ArrayList<Cap606DEntity>();
		String sql = "select * from "+T_CAP606D+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap606DEntity c = new Cap606DEntity();
				c.p606dn = SQLiteUtil.getString(obj,"P606DN");
				c.p606d = SQLiteUtil.getString(obj,"P606D");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap607Entity> findCap607Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap607Entity> lista = new ArrayList<Cap607Entity>();
		String sql = "select * from "+T_CAP607+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap607Entity c = new Cap607Entity();
				c.p607n = SQLiteUtil.getString(obj,"P607N");
				c.p607 = SQLiteUtil.getString(obj,"P607");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap609Entity> findCap609Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap609Entity> lista = new ArrayList<Cap609Entity>();
		String sql = "select * from "+T_CAP609+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap609Entity c = new Cap609Entity();
				c.p609n = SQLiteUtil.getString(obj,"P609N");
				c.p609 = SQLiteUtil.getString(obj,"P609");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap610Entity> findCap610Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap610Entity> lista = new ArrayList<Cap610Entity>();
		String sql = "select * from "+T_CAP610+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap610Entity c = new Cap610Entity();
				c.p610n = SQLiteUtil.getString(obj,"P610N");
				c.p610 = SQLiteUtil.getString(obj,"P610");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap611Entity> findCap611Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap611Entity> lista = new ArrayList<Cap611Entity>();
		String sql = "select * from "+T_CAP611+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap611Entity c = new Cap611Entity();
				c.p611n = SQLiteUtil.getString(obj,"P611N");
				c.p611 = SQLiteUtil.getString(obj,"P611");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}
	
	public List<Cap612Entity> findCap612Entity(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<Cap612Entity> lista = new ArrayList<Cap612Entity>();
		String sql = "select * from "+T_CAP612+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				Cap612Entity c = new Cap612Entity();
				c.p612n = SQLiteUtil.getString(obj,"P612N");
				c.p612 = SQLiteUtil.getString(obj,"P612");
				lista.add(c);
			}
		}, c,v,h);
		return lista;
	}

	public void guardarCap700(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP700A, reg,true);
	}
	
	public void guardarCap700_persona(RegistroImpl reg) throws SQLException {
		t700Persona.guardar(reg);
	}
	
	public void guardarCap700A(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP700C, reg,true);
	}
	
	public void guardarCap700A_persona(RegistroImpl reg) throws SQLException {
		t700APersona.guardar(reg);
	}
	
	public void guardarCap800(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP800A, reg,true);
	}
	
	public void guardarCap800_persona(RegistroImpl reg) throws SQLException {
		t800Persona.guardar(reg);
	}

//	public Cap700AEntity findCap700Entity(Hogar hogar) {
//		String c = hogar.getVivienda().getConglomerado().getCodigo();
//		String v = hogar.getVivienda().getCodigo();
//		String h = hogar.getCodigoString();
//		return (Cap700AEntity) getBean(T_CAP700A, 
//				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
//				Cap700AEntity.class, 
//				c,v,h);
//	}
	
	public Cap700AEntity findCap700AEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap700AEntity) getBean(T_CAP700A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap700AEntity.class, 
				c,v,h);
	}
	
	public Cap700CEntity findCap700CEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap700CEntity) getBean(T_CAP700C, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap700CEntity.class, 
				c,v,h);
	}
	
	public Cap700CEntity findCap700AEntity(String conglome, String vivienda, String hogar) {
		return (Cap700CEntity) getBean(T_CAP700C,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap700CEntity.class,
				conglome,vivienda,hogar);
	}
	
	
	
	public Cap800AEntity findCap800Entity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap800AEntity) getBean(T_CAP800A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				Cap800AEntity.class, 
				c,v,h);
	}

	private String findSiguienteNumeroPersonaCap700_800(Hogar hogar, String nombreTabla, String columnaCodigo) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT CAST("+columnaCodigo+" AS INTEGER) AS N\n"+
				"FROM "+nombreTabla+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=?\n"+ 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},c,v,h);
		
		
		if(n==null)
			return "01";
		
		return NumberUtil.intToString(n+1, 2);
	}
	
	public String findSiguienteNumeroPersonaCap700(Hogar hogar) throws SQLException {		
		return findSiguienteNumeroPersonaCap700_800(hogar,T_CAP700B,"P702N");
	}

	public Cap700BEntity findCap700PersonaEntity(Hogar hogar, String p702, String p703) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap700BEntity) getBean(T_CAP700B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P702=? AND P703=?", 
				Cap700BEntity.class, 
				c,v,h,p702,p703);
	}

	public List<Cap700BEntity> findCap700PersonaEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		List<Cap700BEntity> lista =  getBeans(T_CAP700B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P702N ASC, P702 ASC, P703 ASC", //cambiando el orden de acuerdo a la observacion 2 - Cap700,Otro,703
				Cap700BEntity.class, 
				c,v,h);
		for(Cap700BEntity e : lista) {
			e.p702Bean = findCap200EntityByID(c, v, h, e.p702);
		}
		return lista;
	}
	
	
	private <T extends Entity & Item> void eliminarCapHogar(Hogar hogar, String nombreTabla, String columnaCodigo, 
			String codigo, Class<T> claseEntity) throws Exception {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
			
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar(columnaCodigo, codigo);
	    
		SQLiteUtil.delete(dbh, nombreTabla, r);		
	
		int n = Integer.parseInt(codigo);
		List<Item> lista =  getBeans(nombreTabla, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				columnaCodigo+" ASC",
				claseEntity, 
				c,v,h);
		
		int n_anterior = 0;
		for(Item e : lista) {
			int ne = Integer.parseInt(e.getCodigo());
			if(ne>n) {
				r.agregar(columnaCodigo, e.getCodigo());
				
				RegistroImpl reg = new RegistroImpl();
				n_anterior++;
				reg.agregar(columnaCodigo, NumberUtil.intToString(n_anterior, 2));
				update(nombreTabla,reg,r);
			}
			else {
				n_anterior = ne;
			}
			
		}
	}
	
	public void eliminarCap700PersonaHogar(Hogar hogar, String p702, String p702N, String p703) throws Exception {
		t700Persona.eliminarCap700(hogar, p702N, p702, p703);
	}
	
	public void eliminarCap700Persona(Hogar hogar, String p702n) throws Exception {		
		eliminarCapHogar(hogar,T_CAP700B,"P702N",p702n, Cap700BEntity.class);
	}
	public void eliminarCap700APersona(Hogar hogar, String P711, String P711N, String P712) throws Exception {
		t700APersona.eliminarCap700(hogar, P711N, P711, P712);
	}	
	public void eliminarCap800Persona(Hogar hogar, String P802, String P802N, String P803) throws Exception {
		t800Persona.eliminarCap700(hogar, P802N, P802, P803);
	}

	public String findSiguienteNumeroPersonaCap700A(Hogar hogar) throws SQLException {
		return findSiguienteNumeroPersonaCap700_800(hogar, T_CAP700D, "P711N");
	}

	public List<Cap700DEntity> findCap700APersonaEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		List<Cap700DEntity> lista =  getBeans(T_CAP700D, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P711N ASC, P711 ASC, P712 ASC", //cambiando el orden de acuerdo a la observacion 3 - Cap700,Otro
				Cap700DEntity.class, 
				c,v,h);
		for(Cap700DEntity e : lista) {
			e.p711Bean = findCap200EntityByID(c, v, h, e.p711);
		}
		return lista;
	}
	
	public Cap700DEntity findCap700APersonaEntity(
			String conglome, String vivienda, String hogar,
			String c711, String c712) {
		return (Cap700DEntity) getBean(T_CAP700D, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P711=? AND P712=?", 
				Cap700DEntity.class, 
				conglome,vivienda,hogar,c711,c712);
	}

	public Cap700DEntity findCap700APersonaEntity(Hogar hogar, String c711,	String c712) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return findCap700APersonaEntity(c,v,h,c711,c712);
	}

	public Cap800BEntity findCap800PersonaEntity(Hogar hogar, String p802,String p803) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (Cap800BEntity) getBean(T_CAP800B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P802=? AND P803=?", 
				Cap800BEntity.class, 
				c,v,h,p802,p803);
	}

	public List<Cap800BEntity> findCap800PersonaEntity(Hogar hogar) throws SQLException {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		List<Cap800BEntity> lista =  getBeans(T_CAP800B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P802N ASC, P802 ASC, P803 ASC", //cambiando el orden de acuerdo a la observacion 5 - Cap800,Otro
				Cap800BEntity.class, 
				c,v,h);
		for(Cap800BEntity e : lista) {
			e.p802Bean = findCap200EntityByID(c, v, h, e.p802);
		}
		return lista;
	}

	public String findSiguienteNumeroPersonaCap800(Hogar hogar) throws SQLException {
		return findSiguienteNumeroPersonaCap700_800(hogar, T_CAP800B, "P802N");
	}
	
	public List<Cap200Entity> findCap200EntityParaRecabarTelefonos(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		List<Cap200Entity> lista = getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CAST(P208A AS INTEGER) >= 14", 
				"P201_ORDEN",
				Cap200Entity.class, 
				c,v,h);
		
		for(Cap200Entity m : lista) {
			m.telefono1 = enaho01AService.findDescripcionOtrosPersonaById(m, "TELEFONO1", "0");
			m.telefono2 = enaho01AService.findDescripcionOtrosPersonaById(m, "TELEFONO2", "0");
		}
		
		return lista;
	}

	public List<Cap200Entity> findCap200EntityParaEnaho01A(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return  getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (P212='1' OR P213='1' OR P214='1')", 
				"P201_ORDEN",
				Cap200Entity.class, 
				c,v,h);
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho02(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
			  
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT A.* ").append(" FROM  ")
		.append(T_CAP200).append(" A, ").append(T_CAP500)
		.append(" B, ").append(T_CAP500A).append(" C ")
		.append(" WHERE (A.Conglome=B.Conglome)")
		.append(" And (A.Vivienda=B.Vivienda) And (A.Hogar=B.hogar) And (A.p201=B.Codperso) And ")
		.append(" (A.Conglome=C.Conglome) And (A.Vivienda=C.Vivienda) And (A.Hogar=C.hogar) And ") 
		.append(" (A.p201=C.Codperso) And ( ( (p507='1' Or p507='2') And P5118='8' ) ")
		.append(" Or ( (p517='1' Or p517='2') And p5378='8') ) ")
		.append("And A.Conglome = '").append(c).append("' And A.Vivienda= '").append(v).append("' And A.Hogar = '").append(h).append("' ")
		.append("ORDER BY A.Conglome, A.Vivienda, A.Hogar, A.P201_ORDEN").append(" ");
		Query query = new Query(sb.toString());
		Entity bean;
		try {
			bean = Cap200Entity.class.getConstructor().newInstance();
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
		
		List<Cap200Entity> lista = getBeans(query, Cap200Entity.class, campos); 
		
		/////////////// AGREGANDO EXISTENTE que no cumple para ENAHO 04/////////////
		
		for(Cap200Entity cap:lista) {
			cap.completoModulo2 = "";
		}
		
		String sql = " select B.* from CampoEna02_Cap_2000 A \n" +
				"  INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n" +
				" WHERE A.Conglome = '"+c+"' and A.vivienda = '"+v+"' and A.HOGAR = '"+h+"'";
		Query q = new Query(sql);
		List<Cap200Entity> listaExistentes = getBeans(q, Cap200Entity.class, campos);
		for(Cap200Entity cap:listaExistentes) {
			boolean esta = false; 
			for(Cap200Entity cap1:lista) {
				if(cap1.p201.equals(cap.p201)) {
					esta = true;
					break;
				}
			}
			if(!esta)
				lista.add(cap);
		}
	
		return lista;		
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho01B(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return  getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? And ( CAST(P208A AS INTEGER) >= 18 Or ( CAST(P208A AS INTEGER) >= 17 And P203='1')) And P204='1'", 
				"P201_ORDEN",
				Cap200Entity.class, 
				c,v,h);
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho01BJefeConyuge(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return  getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? And ( P203='1' or P203='2')", 
				"P201",
				Cap200Entity.class, 
				c,v,h);
	}

	
	public List<Cap200Entity> findCap200EntityParaEnaho04(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
			  
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT A.*").append(" FROM  ")
		.append(T_CAP200).append(" A INNER JOIN ").append(T_CAP500)
		.append(" B ON A.Conglome=B.Conglome And A.Vivienda=B.Vivienda And A.Hogar=B.hogar And A.p201=B.Codperso")
		//.append(" INNER JOIN ").append(T_CAP500A)
		//.append(" C ON B.Conglome=C.Conglome And B.Vivienda=C.Vivienda And B.Hogar=C.hogar And B.Codperso=C.Codperso")
		.append(" WHERE ").append("(((B.p507='1' Or B.p507='2') And (B.P510a='2' Or B.p510b='2') And B.P5117='7') ")  //para cambiar cuando P5117 este en char(1) 
		.append(" Or ((B.p517='1' Or B.p517='2') And (B.P517b='2' Or B.p517c='2') ))")
		.append(" AND A.Conglome = '").append(c).append("' And A.Vivienda= '").append(v).append("' And A.Hogar = '").append(h).append("' ")
		.append("ORDER BY A.Conglome, A.Vivienda, A.Hogar, A.P201_ORDEN").append(" ");
		Query query = new Query(sb.toString());
        
		Entity bean;
		//String[] campos;
		try {
			bean = Cap200Entity.class.getConstructor().newInstance();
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
		List<Cap200Entity> lista = getBeans(query, Cap200Entity.class, campos);
		List<Cap200Entity> lista_actividad = new ArrayList<Cap200Entity>();
		
		for(Cap200Entity cap:lista) {
						
			if(!enaho01AService.noCorrespondeCap10ActividadPrincipal1A(cap)) {
				Cap200Entity cap200 = new Cap200Entity();
				cap200 = (Cap200Entity) cap.clone();
				cap200.activ="1";
				CAMPOENA04_CAP_1 cap4_1 =  enaho04Service.findCap1Entity(cap200,"1");
				String completo="";
				if(cap4_1!=null)
					completo = cap4_1.completo == null ? "" : cap4_1.completo;
				
				if(completo.equals("1"))
					cap200.completoModulo4 = "1";
				else 					
					cap200.completoModulo4 = "";
					
				lista_actividad.add(cap200);
			}
			
			if(!enaho01AService.noCorrespondeCap10ActividadSecundaria1A(cap) && enaho01AService.correspondeActividadSecundaria537(cap)) {
				Cap200Entity cap200a = new Cap200Entity();
				cap200a = (Cap200Entity) cap.clone();
				cap200a.activ="2";
				CAMPOENA04_CAP_1 cap4_1 =  enaho04Service.findCap1Entity(cap200a,"2");
				String completo = "";
				if(cap4_1!=null)
					completo = cap4_1.completo == null ? "" : cap4_1.completo;
				
				if(completo.equals("1"))
					cap200a.completoModulo4 = "1";
				else 					
					cap200a.completoModulo4 = "";
				lista_actividad.add(cap200a);			
			}
			
		}
		
		/////////////// AGREGANDO EXISTENTE que no cumple para ENAHO 04/////////////
		
		String sql = " select B.* from CampoEna04_Cap_1 A \n" +
				"  INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n" +
				" WHERE A.Conglome = '"+c+"' and A.vivienda = '"+v+"' and A.HOGAR = '"+h+"'";
		Query q = new Query(sql);
		List<Cap200Entity> listaExistentes = getBeans(q, Cap200Entity.class, campos);
		for(Cap200Entity cap:listaExistentes) {
			boolean esta = false; 
			for(Cap200Entity cap1:lista_actividad) {
				if(cap1.p201.equals(cap.p201)) {
					esta = true;
					break;
				}
			}
			if(!esta)
				lista_actividad.add(cap);
		}
		
		return lista_actividad;
		
	}

	
	public Cap200Entity findPosibleInformante(Cap200Entity miembro, String codinfor) {
		
		String c = miembro.conglome;
		String v = miembro.vivienda;
		String h = miembro.hogar;
		String p201 = codinfor;
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?", 
				Cap200Entity.class, 
				c,v,h,p201);
	}
	
	public Cap200Entity findPosibleInformante(Hogar hogar, String codinfor) {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String p201 = codinfor;
		return (Cap200Entity) getBean(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P201=?", 
				Cap200Entity.class, 
				c,v,h,p201);
	}
	
	public String findInformanteCap700(Hogar hogar)  throws SQLException{
		// TODO Auto-generated method stub
		if(hogar==null)
			return null;		
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		r.agregar("HOGAR",    hogar.getCodigoString());
		//r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "P700I", T_CAP700A, r);
	}
	
	public String findInformanteCap700A(Hogar hogar)  throws SQLException{
		// TODO Auto-generated method stub
		if(hogar==null)
			return null;		
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		r.agregar("HOGAR",    hogar.getCodigoString());
		//r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "CODINFOR", T_CAP700C, r);
	}
	
	public String findInformanteCap800(Hogar hogar)  throws SQLException{
		// TODO Auto-generated method stub
		if(hogar==null)
			return null;		
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		r.agregar("HOGAR",    hogar.getCodigoString());
		//r.agregar("CODPERSO", miembro.p201);

		return SQLiteUtil.findValorByColumna(dbh, "P800I", T_CAP800A, r);
	}
	
	public void eliminarCap602G(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "delete from "+T_CAP613+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminar700A(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		//String cp = miembro.p201;
		
		String sql = "delete from "+T_CAP700A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminar700B(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "delete from "+T_CAP700B+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminar700C(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "delete from "+T_CAP700C+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminar700D(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "delete from "+T_CAP700D+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminar800A(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "delete from "+T_CAP800A+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void eliminar800B(Hogar hogar) throws Exception {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "delete from "+T_CAP800B+" where conglome = '"+c+"' and vivienda = '"+v+"' and hogar = '"+h+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap300(Cap200Entity miembro) {
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (CAST(P208A AS INTEGER)>= 14 OR (P208A in ('12','13') AND P201=?)) AND ( P204=1 OR ( P204=2 AND P206=1 ))", //ENAHO2019, yamile 04/01/2017 
				//"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CAST(P208A AS INTEGER)>= 12 AND ( P204=1 )",
				"P201_ORDEN",
				Cap200Entity.class,
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar,
				miembro.p201
				);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap300A(
			Cap200Entity miembro) {
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (CAST(P208A AS INTEGER)>= 14 OR (P208A in ('12','13') AND P201=?)) AND ( P204=1 OR ( P204=2 AND P206=1 ))",
				"P201_ORDEN",
				Cap200Entity.class,
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar,
				miembro.p201
				);
	}

	public List<Cap200Entity> findPosiblesInformantesParaCap400(Cap200Entity miembro) {
		return this.getBeans(T_CAP200,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (CAST(P208A AS INTEGER)>= 14 OR (P208A in ('12','13') AND P201=?)) AND ( P204=1 OR ( P204=2 AND P206=1 ))",//ENAHO2019  
				//"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CAST(P208A AS INTEGER)>= 12 AND ( P204=1 )",yamile 04/01/2016
				"P201_ORDEN",
				Cap200Entity.class,
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar,
				miembro.p201);
	}

	public List<Cap200Entity> findPosiblesInformantesParaCap500(
			Cap200Entity miembro) {
		return this.getBeans(T_CAP200,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND (CAST(P208A AS INTEGER)>= 14 OR (P208A in ('12','13') AND P201=?)) AND ( P204=1 OR ( P204=2 AND P206=1 ))",//ENAHO2019 
				//"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CAST(P208A AS INTEGER)>= 12 AND ( P204=1 )",yamile 04/01/2016
				"P201_ORDEN",
				Cap200Entity.class,
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar,
				miembro.p201);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap10(Cap200Entity miembro) {
		return this.getBeans(T_CAP200, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CAST(P208A AS INTEGER)>= 14 AND ( P204=1 OR ( P204=2 AND P206=1 ))", 
				"P201_ORDEN",
				Cap200Entity.class,
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar);
	}

	//si no se coloca hogar, entonces busca en todos los hogares
	public Cap200Entity getMiembroAsignado(PersonaPanelEntity personaPanelSeleccionada, String hogar, boolean comoJefeHogar, String diferente_a_P201) {
		StringBuilder sb = new StringBuilder();		
//		sb.append("CONGLOME=? AND VIVIENDA=? AND P215=?");
		sb.append("P201P=?");		
		
		if(hogar!=null)
			sb.append(" AND HOGAR='"+hogar+"'");
		
		if(diferente_a_P201!=null)
			sb.append(" AND P201<>'"+diferente_a_P201+"'");
		
		if(comoJefeHogar)
			sb.append(" AND CAST(P203 AS INTEGER)=1");	
		
		String where = sb.toString();
		
		if(personaPanelSeleccionada!=null) {
			Cap200Entity c = (Cap200Entity) this.getBean(T_CAP200,
					where,
					Cap200Entity.class,
//					personaPanelSeleccionada.conglome,
//					personaPanelSeleccionada.vivienda,
//					personaPanelSeleccionada.p201
					personaPanelSeleccionada.codpanel
					);
			if(c!=null) {
				return c;
			}
		}
		return null;
	}

	public List<Integer> findNucleosByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		String sql = "SELECT distinct P203A AS N\n"+
				"FROM "+T_CAP200+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=?\n" 
				//"ORDER BY P203A"
				;
		
		final List<Integer> lista = new ArrayList<Integer>();
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				String v = SQLiteUtil.getString(obj, "N");				
				try {
					lista.add(Integer.parseInt(v));
				}
				catch(Exception e) {
					
				}
			}
		}, c,v,h);
		
		return lista;
	}
	
	public List<CAMPOENA01_FECHAVISITA> findFechaVisitaEntityByVivienda(
			ViviendaEntity v) {
		return this.getBeans(T_FECHAVISITA,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01_FECHAVISITA.class,
				v.conglome,
				v.vivienda);
	}

	public List<Enaho01ObservacionesEntity> findObservacionesEntityByVivienda(
			ViviendaEntity v) {
		return this.getBeans(T_OBSERVACIONES,
				"CONGLOME=? AND VIVIENDA=?",
				Enaho01ObservacionesEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Enaho01OtrosHogarEntity> findOtrosHogarEntity(
			Hogar h, String pregunta) {
		return this.getBeans(T_OTROS_HOGAR,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND PREGUNTA=?",
				Enaho01OtrosHogarEntity.class,
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString(),
				pregunta
				);
	}

	public List<Enaho01OtrosHogarEntity> findOtrosHogarEntityByVivienda(
			ViviendaEntity v) {
		return this.getBeans(T_OTROS_HOGAR,
				"CONGLOME=? AND VIVIENDA=?",
				Enaho01OtrosHogarEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	//Nuevo 2025
	
	public List<Enaho01OtrosHogarEntity> getDataObservacionesOtrosHogar(String conglomerado,String vivienda, String hogar) {		
		return getBeans(T_OTROS_HOGAR, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				"VISITA",
				Enaho01OtrosHogarEntity.class, conglomerado,vivienda,hogar);
	}
	
	
	

	public List<OtroProductoEntity> findOtroProductoEntityByVivienda(
			ViviendaEntity v) {
		return this.getBeans(T_OTRO_PRODUCTO,
				"CONGLOME=? AND VIVIENDA=?",
				OtroProductoEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<OtroMascotaEntity> findOtroMascotaEntityByVivienda(
			ViviendaEntity v) {
		return this.getBeans(T_OTRO_MASCOTA,
				"CONGLOME=? AND VIVIENDA=?",
				OtroMascotaEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap100Entity> findCap100EntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP100,
				"CONGLOME=? AND VIVIENDA=?",
				Cap100Entity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap100AEntity> findCap100AEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP100A,
				"CONGLOME=? AND VIVIENDA=?",
				Cap100AEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap100BAguaSeguraEntity> findCap100BEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP100B_AGUA_SEGURA,
				"CONGLOME=? AND VIVIENDA=?",
				Cap100BAguaSeguraEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap118Entity> findCap118EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP118,
				"CONGLOME=? AND VIVIENDA=?",
				Cap118Entity.class,
				v.conglome,
				v.vivienda);
	}
	
	
//	public List<CapAguaEntity> findCapAguaEntityByVivienda(ViviendaEntity v) {
//		List<CapAguaEntity> lista = this.getBeans(T_CAP_AGUA,
//				"CONGLOME=? AND VIVIENDA=?",
//				CapAguaEntity.class,
//				v.conglome,
//				v.vivienda); 
//		return lista;
//	}
	
	public List<Cap200Entity> findCap200EntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP200,
				"CONGLOME=? AND VIVIENDA=?",
				Cap200Entity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap200AdicionalEntity> findCap200AdicionalEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP200_ADICIONAL,
				"CONGLOME=? AND VIVIENDA=?",
				Cap200AdicionalEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap600Entity> findCap600EntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP600,
				"CONGLOME=? AND VIVIENDA=?",
				Cap600Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap601Entity> findCap601EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP601,
				"CONGLOME=? AND VIVIENDA=?",
				Cap601Entity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap602Entity> findCap602EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP602,
				"CONGLOME=? AND VIVIENDA=?",
				Cap602Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap602AEntity> findCap602AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP602A,
				"CONGLOME=? AND VIVIENDA=?",
				Cap602AEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap613Entity> findCap613EntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP613,
				"CONGLOME=? AND VIVIENDA=?",
				Cap613Entity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Cap613HEntity> findCap613HEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_CAP613H,
				"CONGLOME=? AND VIVIENDA=?",
				Cap613HEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap603Entity> findCap603EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP603,
				"CONGLOME=? AND VIVIENDA=?",
				Cap603Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap604Entity> findCap604EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP604,
				"CONGLOME=? AND VIVIENDA=?",
				Cap604Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap605Entity> findCap605EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP605,
				"CONGLOME=? AND VIVIENDA=?",
				Cap605Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap606Entity> findCap606EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP606,
				"CONGLOME=? AND VIVIENDA=?",
				Cap606Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap606DEntity> findCap606DEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP606D,
				"CONGLOME=? AND VIVIENDA=?",
				Cap606DEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap607Entity> findCap607EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP607,
				"CONGLOME=? AND VIVIENDA=?",
				Cap607Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap609Entity> findCap609EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP609,
				"CONGLOME=? AND VIVIENDA=?",
				Cap609Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap610Entity> findCap610EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP610,
				"CONGLOME=? AND VIVIENDA=?",
				Cap610Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap611Entity> findCap611EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP611,
				"CONGLOME=? AND VIVIENDA=?",
				Cap611Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap612Entity> findCap612EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP612,
				"CONGLOME=? AND VIVIENDA=?",
				Cap612Entity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap612AEntity> findCap612AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP612A,
				"CONGLOME=? AND VIVIENDA=?",
				Cap612AEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap700AEntity> findCap700AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP700A,
				"CONGLOME=? AND VIVIENDA=?",
				Cap700AEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap700BEntity> findCap700BEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP700B,
				"CONGLOME=? AND VIVIENDA=?",
				Cap700BEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap700CEntity> findCap700CEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP700C,
				"CONGLOME=? AND VIVIENDA=?",
				Cap700CEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public Cap700CEntity findCap700CEntity(String conglome, String vivienda, String hogar) {
		return (Cap700CEntity)this.getBean(T_CAP700C,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				Cap700CEntity.class,
				conglome,
				vivienda,
				hogar
				);
	}

	public List<Cap700DEntity> findCap700DEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP700D,
				"CONGLOME=? AND VIVIENDA=?",
				Cap700DEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap800AEntity> findCap800AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP800A,
				"CONGLOME=? AND VIVIENDA=?",
				Cap800AEntity.class,
				v.conglome,
				v.vivienda);
	}

	public List<Cap800BEntity> findCap800BEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP800B,
				"CONGLOME=? AND VIVIENDA=?",
				Cap800BEntity.class,
				v.conglome,
				v.vivienda);
	}

	public void guardarFechaVisita(RegistroImpl regFecha, boolean validarVisita) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_FECHAVISITA, regFecha,validarVisita);
	}

	public CAMPOENA01_FECHAVISITA findFechaVisitaEntityByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01_FECHAVISITA) getBean(T_FECHAVISITA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOENA01_FECHAVISITA.class, 
				c,v,h);
	}

//	public static void eliminarTablas(SQLiteDatabase db, DeleteSql delete) {
//
//		db.execSQL(delete.getSql(HogarDao.T_HOGAR));		
//		db.execSQL(delete.getSql(HogarDao.T_VISITA_ENC));
//		db.execSQL(delete.getSql(HogarDao.T_VISITA_SUP));
//		
//		db.execSQL(delete.getSql(Enaho01Dao.T_FECHAVISITA));
//		db.execSQL(delete.getSql(Enaho01Dao.T_OBSERVACIONES));
//		db.execSQL(delete.getSql(Enaho01Dao.T_OTROS_HOGAR));
//		db.execSQL(delete.getSql(Enaho01Dao.T_OTRO_PRODUCTO));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP100));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP100A));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP100B_AGUA_SEGURA));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP_AGUA));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP200));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP200_ADICIONAL));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP600));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP601));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP602));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP602A));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP603));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP604));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP605));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP606));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP606D));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP607));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP609));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP610));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP611));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP612));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP612A));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP700A));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP700B));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP700C));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP700D));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP800A));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP800B));				
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP900));
//		db.execSQL(delete.getSql(Enaho01Dao.T_CAP900A));
//	}
	
	public void guardarCap900(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP900, reg,true);
	}
	
	public void guardarCap900A(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_CAP900A, reg,true);
	}
	
	public CAMPOENA01A_CAP_900 findCap900Entity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01A_CAP_900) getBean(T_CAP900, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOENA01A_CAP_900.class, 
				c,v,h);
	}
	
	public CAMPOENA01A_CAP_900A findCap900AEntity(Hogar hogar, String p903) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();		
		return (CAMPOENA01A_CAP_900A) getBean(T_CAP900A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P903=?", 
				CAMPOENA01A_CAP_900A.class, 
				c,v,h,p903);
	}
	
	public List<CAMPOENA01A_CAP_900A> findListaCap900AEntity(Hogar hogar) throws SQLException {
		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		List<CAMPOENA01A_CAP_900A> lista =  getBeans(T_CAP900A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				"P903 ASC", 
				CAMPOENA01A_CAP_900A.class, 
				c,v,h);		
		return lista;
	}
	
	public void eliminarCap900A(Hogar hogar, String persona) throws Exception {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql = "delete from "+T_CAP900A+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P903=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,persona);
		actualizarN(c,v,h);
	}
	
	public void eliminarCap900A(Hogar hogar) throws Exception {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();			
		String sql = "delete from "+T_CAP900A+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";		
		SQLiteUtil.executeUpdate(dbh, sql,c,v,h);		
	}

	
	public void actualizarN(final String conglome, final String vivienda, final String hogar) throws SQLException {		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				String sql = 
						" select P903 from CAMPOENA01_CAP_900A"									
						+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?"
						+" order by P903 ASC "
					;				
				Cursor cursor = db.rawQuery(sql, new String[]{conglome,vivienda,hogar});
				int n=1;
				while(cursor.moveToNext()) {
					String vn = NumberUtil.intToString(n++, 2);
					String v1 = SQLiteUtil.getString(cursor, "P903");										
					String update = "update CAMPOENA01_CAP_900A set P903 "+"='"+vn+"'" +
							" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P903=? ";					
					db.execSQL(update, new String[]{conglome,vivienda,hogar,v1});
					
				}
			}
		});
	}
	
	public List<CAMPOENA01A_CAP_900> findCap900EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP900,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_900.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CAMPOENA01A_CAP_900A> findCap900AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_CAP900A,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01A_CAP_900A.class,
				v.conglome,
				v.vivienda);
	}
	
	public Cap100PanelEntity findCap100PanelByHogar(Hogar hogar, String year) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		return (Cap100PanelEntity) this.getBean(T_CAP100PANEL, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND ANHO=?", 
				Cap100PanelEntity.class, c,v,h,year);
	}
	
	
	public Integer findP601aSiByHogar(Hogar hogar, String categoria) throws SQLException {		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String sql = " SELECT count(*) as N FROM CAMPOENA01_CAP_601 WHERE Substr(p601A,1,2) =  '"+categoria+"' "
					+" and conglome= '"+c+"' and vivienda ='"+v+"' and hogar='"+h+"' "
					+" and p601b=1";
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
	
	public Integer findP601aNoByHogar(Hogar hogar, String categoria) throws SQLException {		
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		String sql = " SELECT count(*) as N FROM CAMPOENA01_CAP_601 WHERE Substr(p601A,1,2) =  '"+categoria+"' "
					+" and conglome= '"+c+"' and vivienda ='"+v+"' and hogar='"+h+"' "
					+" and p601b=2"
					+" AND P601A IN ('0101','0102','0103','0104','0105','0106', '0107','0201','0202','0203','0204','0205','0301','0302','0303','0304','0401','0402','0403','0404','0405' "
					+" ,'0406','0501','0502','0503','0504','0505','0601','0602','0701','0702','0703','0801','0802','0803','0804','0805','0806','0807','0808','0809','0901','0902' "
					+" ,'0903','0904','0905','0906','1001','1101','1102','1103','1104','1105','1106','1201','1301','1401','1402','1403','1501','1502','1503','1504','1505' "
					+" ,'1601','1602','1603','1604','1605','1606','1607','1608','1701','1702','1801','1802','1803','1901','1902','1903','1904','2001','2002','2003','2004','2005' "
					+" ,'2006','2007','2008','2009','2010','2101','2102','2103','2104','2201','2202','2203','2204','2301','2302','2303','2304','2401','2402','2403','2404' "
					+" ,'2501','2502','2601','2602','2701','2702','2801','2802','2803','2901','2902','2903','3001','3002','3003','3004','3005','3006','3007','3008','3009' "
					+" ,'3101','3102','3103','3104','3105','3201','3202','3203','3301','3302','3303','3401','3402','3403','3501','3502','3601','3602','3603','3604','3605' "
					+" ,'3701','3702','3703','3704','3705','3706','3707','3708','3709','3801','3901','3902','3903','4001','4002','4101','4102','4103','4104','4105','4106' "
					+" ,'4201','4202','4203','4204','4301','4302','4303','4304','4401','4402','4403','4404','4405','4501','4601','4602','4701','4702','4703','4704','4705' "
					+" ,'4801','4802','4803','4804','4805','4901','4902','4903','5001','5002','5003','5004') ";
		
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
	
	public List<OtrosVerificacionEntity> findOtrosEntityByConglome(String conglomerado) throws SQLException{
	
		final List<OtrosVerificacionEntity> lista = new ArrayList<OtrosVerificacionEntity>();		
		String sql =
				" SELECT conglome as CONGLOME, vivienda as VIVIENDA, hogar as HOGAR, codperso as CODPERSO, " +
				" cuestionario as CUESTIONARIO, pregunta as PREGUNTA, ocurrencia as OCURRENCIA, actividad as ACTIVIDAD, descripcion as DESCRIPCION FROM ( \n" +
				" SELECT conglome, vivienda, hogar, codperso, '01A' as CUESTIONARIO, pregunta, ocurrencia, '' as actividad, descripcion FROM CAMPOENA01A_OTROS_PERSONA \n" +
				" WHERE conglome = ? AND pregunta not like '%-%' \n" +
				" UNION \n" +
				" SELECT conglome, vivienda, hogar, '' as codperso,  \n" +
				" CASE WHEN pregunta IN ('P2','P4','P8','P21','P22','P22B2','P34','P40A','P42A') THEN '01B' ELSE '01' END as CUESTIONARIO \n" +
				" , pregunta, ocurrencia,'' as actividad, descripcion FROM CAMPOENA01_OTROS_HOGAR \n" +
				" WHERE conglome = ? AND pregunta not like '%-%' \n" +
//				" UNION \n" +
//				" SELECT conglome, vivienda, hogar, codperso, '01A' as cuestionario, '558D' as pregunta, '' as ocurrencia,'' as actividad, P558D1 as descripcion FROM CAMPOENA01A_CAP_500D \n" +
//				" WHERE conglome = ? AND P558D1 is not null \n" +
				" UNION \n" +
				" SELECT conglome, vivienda, hogar, codperso, '01A' as CUESTIONARIO, '301' as pregunta, '' as ocurrencia,'' as actividad, P301A1 as descripcion FROM CAMPOENA01A_CAP_300 \n" +
				" WHERE conglome = ? AND P301A1 is not null \n" +
				" UNION \n" +
				" SELECT conglome, vivienda, hogar, codperso, '01A' as CUESTIONARIO, '3011' as pregunta, '' as ocurrencia,'' as actividad, P301B1 as descripcion FROM CAMPOENA01A_CAP_300 \n" +
				" WHERE conglome = ? AND P301B1 is not null \n" +
				" UNION \n" +
				" SELECT conglome, vivienda, hogar, codperso, '02' as CUESTIONARIO, pregunta,'' as actividad, ocurrencia, descripcion FROM CAMPOENA02_OTROS \n" +
				" WHERE conglome = ?  \n" +
				" UNION \n" +
				" SELECT conglome, vivienda, hogar, codperso, '04' as CUESTIONARIO, pregunta, ocurrencia, activid as actividad, descripcion FROM CAMPOENA04_OTROS \n" +
				" WHERE conglome = ? AND pregunta not like '%-%' ) \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				OtrosVerificacionEntity r = new OtrosVerificacionEntity();
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");				
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.codperso = SQLiteUtil.getString(obj, "CODPERSO");
				r.cuestionario = SQLiteUtil.getString(obj, "CUESTIONARIO");
				r.pregunta = SQLiteUtil.getString(obj, "PREGUNTA");
				r.ocurrencia = SQLiteUtil.getString(obj, "OCURRENCIA");
				r.actividad = SQLiteUtil.getString(obj, "ACTIVIDAD");
				r.descripcion = SQLiteUtil.getString(obj, "DESCRIPCION");				
				lista.add(r);
			}
		},conglomerado,conglomerado,conglomerado,conglomerado,conglomerado,conglomerado);		
		return lista;
	}
	
	public void actualizarP601Verificar(String c, String v, String h,String cod, String codNuevo) {		
		String sql;
		sql = "update "+T_OTRO_PRODUCTO+" set P601A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";
		SQLiteUtil.executeUpdate(dbh, sql,codNuevo,c,v,h,cod);				
		sql = "update "+T_CAP601+" set P601A=? where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";
		SQLiteUtil.executeUpdate(dbh, sql,codNuevo,c,v,h,cod);	
//		sql = "delete from "+T_OTRO_PRODUCTO+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P601A=?";		
//		SQLiteUtil.executeUpdate(dbh, sql,c,v,h,cod);
	}

	public void guardarCapMigracion(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_MIGRACION, reg,true);
	}

	public CAMPOMIGRACION findCapMigracion(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOMIGRACION) getBean(T_MIGRACION, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOMIGRACION.class, 
				c,v,h);
	}
	
	//////////////////////////////////////////////
	
	public void guardarCapMigracion200B(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_MIGRACION200B, reg,true);
	}

	public CapMigracion200BEntity findCapMigracion200B(CapMigracion200BEntity e) {
		return (CapMigracion200BEntity) getBean(T_MIGRACION200B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODIGO=?", 
				CapMigracion200BEntity.class, 
				e.conglome,
				e.vivienda,
				e.hogar,
				e.codigo
				);
	}	

	public String findSiguienteCodigo(CapMigracion200BEntity e) throws SQLException {		
		String sql = "SELECT CAST(CODIGO AS INTEGER) AS N\n"+
				"FROM "+T_MIGRACION200B+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=?\n"+ 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},e.conglome,e.vivienda,e.hogar);
		
		
		if(n==null)
			return "01";
		
		return NumberUtil.intToString(n+1, 2);
	}

	public List<CapMigracion200BEntity> findCapMigracion200B(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return this.getBeans(T_MIGRACION200B,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				CapMigracion200BEntity.class,
				c,v,h);
	}

	public void eliminarCapMigracion200B(CapMigracion200BEntity entity) {
		String sql = "delete from "+T_MIGRACION200B
				+" where conglome = '"+entity.conglome+"' and vivienda = '"+entity.vivienda+"' and hogar = '"+entity.hogar+"'"
				+" and codigo = '"+entity.codigo+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	//////////////////
	public void guardarCapMigracion200C(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_MIGRACION200C, reg,true);
	}

	public CapMigracion200CEntity findCapMigracion200C(CapMigracion200CEntity e) {
		return (CapMigracion200CEntity) getBean(T_MIGRACION200C, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND CODIGO=?", 
				CapMigracion200CEntity.class, 
				e.conglome,
				e.vivienda,
				e.hogar,
				e.codigo
				);
	}	

	public String findSiguienteCodigo(CapMigracion200CEntity e) throws SQLException {		
		String sql = "SELECT CAST(CODIGO AS INTEGER) AS N\n"+
				"FROM "+T_MIGRACION200C+"\n"+
				"WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR=?\n"+ 
				"ORDER BY N DESC";
		
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		},e.conglome,e.vivienda,e.hogar);
		
		
		if(n==null)
			return "01";
		
		return NumberUtil.intToString(n+1, 2);
	}

	public List<CapMigracion200CEntity> findCapMigracion200C(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return this.getBeans(T_MIGRACION200C,
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?",
				CapMigracion200CEntity.class,
				c,v,h);
	}

	public void eliminarCapMigracion200C(CapMigracion200CEntity entity) {
		String sql = "delete from "+T_MIGRACION200C
				+" where conglome = '"+entity.conglome+"' and vivienda = '"+entity.vivienda+"' and hogar = '"+entity.hogar+"'"
				+" and codigo = '"+entity.codigo+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
	}

	public List<CAMPOMIGRACION> findCampoMigracion(ViviendaEntity v) {
		return this.getBeans(T_MIGRACION,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOMIGRACION.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CapMigracion200BEntity> findCampoMigracion200B(ViviendaEntity v) {
		return this.getBeans(T_MIGRACION200B,
				"CONGLOME=? AND VIVIENDA=?",
				CapMigracion200BEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CapMigracion200CEntity> findCampoMigracion200C(ViviendaEntity v) {
		return this.getBeans(T_MIGRACION200C,
				"CONGLOME=? AND VIVIENDA=?",
				CapMigracion200CEntity.class,
				v.conglome,
				v.vivienda);
	}

	public boolean tieneMiembros(String c, String v, String h) throws SQLException {
		String sql = "select * from "+T_CAP200
				+" where CONGLOME=? AND VIVIENDA=? AND HOGAR=?";
		return SQLiteUtil.queryTieneResultados(dbh, sql,c,v,h);
	}
}
