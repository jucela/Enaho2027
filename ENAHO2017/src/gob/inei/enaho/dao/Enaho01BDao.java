package gob.inei.enaho.dao;

import gob.inei.enaho.dao.composicion.EnahoDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.CAMPOENA01B_A_221;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.CAMPOENA01B_C;
import gob.inei.enaho.model.entity.CAMPOENA01B_PERSONA;
import gob.inei.enaho.model.entity.Enaho01BObservacionesEntity;
import gob.inei.enaho.model.entity.Enaho01BOtrosEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MiembrosAptos01B;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import android.database.Cursor;

public class Enaho01BDao 
extends SQLiteWithoutIdDao {
		 
	public static final String T_PERSONA = "CAMPOENA01B_PERSONA";
	public static final String T_01B_A = "CAMPOENA01B_A";
	public static final String T_01B_A_221 = "CAMPOENA01B_A_221";
	public static final String T_01B_B = "CAMPOENA01B_B";
	public static final String T_01B_C = "CAMPOENA01B_C";
	public static final String T_OBSERVACIONES = "CAMPOENA01B_OBSERVACIONES";
	public static final String T_OTROS = "CAMPOENA01B_OTROS";
	
	private final EnahoDao enahoDao;

	public Enaho01BDao(MyDatabaseHelper dbh, HogarDao hogarDao) {
		super(dbh);
		this.enahoDao = new EnahoDao(this,hogarDao);
	}
	
	public void guardarCap1BA(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_01B_A, reg,true);
	}
	
	public void guardarCap1BA221(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_01B_A_221, reg,true);
	}
	
	public void guardarCap1BB(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_01B_B, reg,true);
	}
	
	public void guardarCap1BC(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_01B_C, reg,true);
	}
	
	public void guardar01BPersona(RegistroImpl reg, boolean validarVisita) throws SQLException {
		enahoDao.saveOrUpdateConVisita(T_PERSONA, reg,validarVisita);
	}
	
	/*
	public CAMPOENA01B_PERSONA getSeleccionado01B(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
				
		return (CAMPOENA01B_PERSONA) getBean(T_PERSONA, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND SELECCION='1'",
				CAMPOENA01B_PERSONA.class, c,v,h);
	}*/
	
	public CAMPOENA01B_PERSONA getSeleccionado01B(Hogar hogar)  throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<CAMPOENA01B_PERSONA> lista = new ArrayList<CAMPOENA01B_PERSONA>();		
		String sql = " Select b.CONGLOME, b.VIVIENDA, b.HOGAR, b.CODPERSO, b.DIANAC, b.MESNAC, b.SELECCION, b.VISITA From CampoEna01_Cap_200 A \n" +
				" inner join CampoEna01B_Persona B On (A.Conglome=B.Conglome) And (A.Vivienda=B.Vivienda) And (A.Hogar=B.Hogar) And (A.P201=B.CodPerso) And \n" +				
				" B.Conglome=? And B.Vivienda=? And B.Hogar=? And b.SELECCION = 1 And ( CAST(a.P208A AS INTEGER) >= 18 Or ( CAST(a.P208A AS INTEGER) >= 17 And a.P203='1')) And a.P204='1' ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CAMPOENA01B_PERSONA r = new CAMPOENA01B_PERSONA();
				r.conglome = SQLiteUtil.getString(obj, "CONGLOME");
				r.vivienda = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar = SQLiteUtil.getString(obj, "HOGAR");
				r.codperso = SQLiteUtil.getString(obj, "CODPERSO");
				r.dianac = SQLiteUtil.getString(obj, "DIANAC");
				r.mesnac = SQLiteUtil.getString(obj, "MESNAC");
				r.seleccion = SQLiteUtil.getString(obj, "SELECCION");
				lista.add(r);
			}
		},c,v,h);
		if (lista.isEmpty()) return null;
		else return lista.get(0);
	}
	
	
	public CAMPOENA01B_A findCap01BAEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01B_A) getBean(T_01B_A, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOENA01B_A.class, 
				c,v,h);
	}
	
	public CAMPOENA01B_A_221 findCap01BA221Entity(Hogar hogar, String p221n) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01B_A_221) getBean(T_01B_A_221, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND P221N=?", 
				CAMPOENA01B_A_221.class, 
				c,v,h,p221n);
	}
	
	public CAMPOENA01B_B findCap01BBEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01B_B) getBean(T_01B_B, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOENA01B_B.class, 
				c,v,h);
	}
	
	public CAMPOENA01B_C findCap01BCEntity(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return (CAMPOENA01B_C) getBean(T_01B_C, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				CAMPOENA01B_C.class, 
				c,v,h);
	}
	
	public void eliminarCap01BA(CAMPOENA01B_A cap) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap.conglome);
		r.agregar("VIVIENDA", cap.vivienda);
		r.agregar("HOGAR", cap.hogar);
		SQLiteUtil.delete(dbh, T_01B_A, r);		
	}
	
	public void eliminarCap01BB(CAMPOENA01B_B cap) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap.conglome);
		r.agregar("VIVIENDA", cap.vivienda);
		r.agregar("HOGAR", cap.hogar);
		SQLiteUtil.delete(dbh, T_01B_B, r);		
	}
	
	public void eliminarCap01BC(CAMPOENA01B_C cap) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap.conglome);
		r.agregar("VIVIENDA", cap.vivienda);
		r.agregar("HOGAR", cap.hogar);
		SQLiteUtil.delete(dbh, T_01B_C, r);		
	}
	
	public void eliminarCap01BPersona(RegistroImpl r) throws Exception {
		SQLiteUtil.delete(dbh, T_PERSONA, r);
	}
	
//	public void guardarObservaciones(Enaho01ObservacionesEntity obs) throws SQLException {	
//		saveOrUpdate(T_OBSERVACIONES, obs, new String[]{"descripcion"});
//	}
//
//	public Enaho01ObservacionesEntity findObservacionesEntityById(Enaho01ObservacionesEntity e) {
//		return (Enaho01ObservacionesEntity) getBean(T_OBSERVACIONES, 
//				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND MODULO=? AND OCURRENCIA=?", 
//				Enaho01ObservacionesEntity.class, 
//				e.conglome, e.vivienda, e.hogar, e.modulo, e.ocurrencia);
//	}

	public List<CAMPOENA01B_PERSONA> findPersonaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_PERSONA,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01B_PERSONA.class,
				v.conglome,
				v.vivienda);
	}
	public List<CAMPOENA01B_A> findCap01B_AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_01B_A,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01B_A.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<CAMPOENA01B_A_221> findCap01B_A_221EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_01B_A_221,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01B_A_221.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01B_B> findCap01B_BEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_01B_B,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01B_B.class,
				v.conglome,
				v.vivienda);
	}

	public List<CAMPOENA01B_C> findCap01B_CEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return this.getBeans(T_01B_C,
				"CONGLOME=? AND VIVIENDA=?",
				CAMPOENA01B_C.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<MiembrosAptos01B> listaMiembros01B(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		final List<MiembrosAptos01B> lista = new ArrayList<MiembrosAptos01B>();		
		String sql = " Select P201, P201_ORDEN, P202A, P202B, P208A, DIANAC, MESNAC, SELECCION From CampoEna01_Cap_200 A \n" +
				" inner join CampoEna01B_Persona B On (A.Conglome=B.Conglome) And (A.Vivienda=B.Vivienda) And (A.Hogar=B.Hogar) And (A.P201=B.CodPerso) And \n" +				
				" B.Conglome=? And B.Vivienda=? And B.Hogar=? And ( CAST(P208A AS INTEGER) >= 18 Or ( CAST(P208A AS INTEGER) >= 17 And P203='1')) And P204='1' ORDER BY P201_ORDEN ";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				MiembrosAptos01B r = new MiembrosAptos01B();
				r.p201 = SQLiteUtil.getString(obj, "P201");
				r.p201_orden = SQLiteUtil.getString(obj, "P201_ORDEN");
				r.p202a = SQLiteUtil.getString(obj, "P202A");
				r.p202b = SQLiteUtil.getString(obj, "P202B");				
				r.p208a = SQLiteUtil.getString(obj, "P208A");				
				r.dianac = SQLiteUtil.getString(obj, "DIANAC");
				r.mesnac = SQLiteUtil.getString(obj, "MESNAC");
				r.seleccion = SQLiteUtil.getString(obj, "SELECCION");
				lista.add(r);
			}
		},c,v,h);				
		return lista;
	}
		
	public List<MiembrosAptos01B> listaMiembros200Para01B(String c, String v, String h) throws SQLException {
		final List<MiembrosAptos01B> lista = new ArrayList<MiembrosAptos01B>();		
		String sql = " Select P201, P201_ORDEN, P202a, P202b, P208a, P400A1, P400A2, P400A3 From CampoEna01_Cap_200 A  \n" +
				" left join CampoEna01A_Cap_400 B On ((A.Conglome=B.Conglome) And (A.Vivienda=B.Vivienda) And (A.Hogar=B.Hogar) AND (A.P201=B.CODPERSO)) \n" +				
				" WHERE  A.Conglome=? And A.Vivienda=? And A.Hogar=? And ( CAST(P208A AS INTEGER) >= 18 Or ( CAST(P208A AS INTEGER) >= 17 And P203='1')) And P204='1'" +
				" ORDER BY P201_ORDEN";
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				MiembrosAptos01B r = new MiembrosAptos01B();
				r.p201 = SQLiteUtil.getString(obj, "P201");
				r.p201_orden = SQLiteUtil.getString(obj, "P201_ORDEN");
				r.p202a = SQLiteUtil.getString(obj, "P202A");
				r.p202b = SQLiteUtil.getString(obj, "P202B");				
				r.p208a = SQLiteUtil.getString(obj, "P208A");				
				r.dianac = SQLiteUtil.getString(obj, "P400A1");
				r.mesnac = SQLiteUtil.getString(obj, "P400A2");
				r.seleccion = SQLiteUtil.getString(obj, "P400A3");
				lista.add(r);
			}
		},c,v,h);
		return lista;
	}

	public List<Enaho01BObservacionesEntity> findObservacionesEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_OBSERVACIONES,
				"CONGLOME=? AND VIVIENDA=?",
				Enaho01BObservacionesEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public List<Enaho01BOtrosEntity> findOtrosEntityByVivienda(ViviendaEntity v) {
		return this.getBeans(T_OTROS,
				"CONGLOME=? AND VIVIENDA=?",
				Enaho01BOtrosEntity.class,
				v.conglome,
				v.vivienda);
	}
	
	public void guardarObservaciones(Enaho01BObservacionesEntity obs) throws SQLException {	
		enahoDao.saveOrUpdateConVisita(T_OBSERVACIONES, obs, new String[]{"descripcion"},true);
	}

	public Enaho01BObservacionesEntity findObservacionesEntityById(Enaho01BObservacionesEntity e) {
		return (Enaho01BObservacionesEntity) getBean(T_OBSERVACIONES, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND MODULO=? AND OCURRENCIA=?", 
				Enaho01BObservacionesEntity.class, 
				e.conglome, e.vivienda, e.hogar, e.modulo, e.ocurrencia);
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
		String texto = SQLiteUtil.findValorByColumna(dbh, "DESCRIPCION", T_OTROS, r);
		return texto;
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
		enahoDao.saveOrUpdateConVisita(T_OTROS, r,true);
	}

}
