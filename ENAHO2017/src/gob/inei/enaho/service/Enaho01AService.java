package gob.inei.enaho.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import gob.inei.enaho.dao.Enaho01ADao;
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
import gob.inei.enaho.model.entity.CarreraSuperior.NivelEducativo;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.DiccionarioActividad;
import gob.inei.enaho.model.entity.MiembrosAptos01B;
import gob.inei.enaho.model.entity.NivelMedioBasico;
import gob.inei.enaho.model.entity.NivelSuperior;
import gob.inei.enaho.model.entity.Otros311;
import gob.inei.enaho.model.entity.Otros414;
import gob.inei.enaho.model.entity.ViviendaEntity;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;

public class Enaho01AService 
extends AbstractService<Enaho01ADao> {
	
	private Enaho01Service enaho01Service;
	private SegmentacionService segmentacionService;
	
	public CAMPOENA01A_CAP_300 findCap300(Hogar hogar, String p201) {
		return getDao().findCap300(hogar,p201);
	}

	public List<CAMPOENA01A_CAP_300> findCap300(Hogar hogar) {
		return getDao().findCap300(hogar);
	}
	
	public List<CAMPOENA01A_CAP_400> findCap400(Hogar hogar) {
		return getDao().findCap400(hogar);
	}
	
	public CAMPOENA01A_CAP_500 findCap500(Cap200Entity miembro) {
		return getDao().findCap500(miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201);
	}

	public CAMPOENA01A_CAP_500 findCap500(Hogar hogar, String p201) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findCap500(c,v,h,p201);
	}

	public void guardarObservaciones(CAMPOENA01A_OBSERVACIONES_PERSONA e) throws SQLException {
		getDao().guardarObservaciones(e);
	}
	
	public CAMPOENA01A_OBSERVACIONES_PERSONA findObservacionesEntityById(CAMPOENA01A_OBSERVACIONES_PERSONA e) {
		return getDao().findObservacionesEntityById(e);
	}

	public void guardarCap300(RegistroImpl reg, boolean validarVisita) throws SQLException {
		getDao().guardarCap300(reg,validarVisita);
	}
	
	public String findInformanteCap300(Cap200Entity miembro) throws SQLException {
		return getDao().findInformanteCap300(miembro);
	}
	
	public String findInformanteCap400(Cap200Entity miembro) throws SQLException {
		return getDao().findInformanteCap400(miembro);
	}
	
	public String findInformanteCap500(Cap200Entity miembro) throws SQLException {
		return getDao().findInformanteCap500(miembro);
	}
	
	public void EliminarCap300(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap300(miembro);
	}
	
	public void EliminarCap300A(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap300A(miembro);
	}
	
	public void EliminarCap300_A(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap300_A(miembro);
	}
	
	public void EliminarCap400(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap400(miembro);
	}
	
	public void EliminarCap400A(Cap200Entity miembro)   throws Exception {
		getDao().EliminarCap400A(miembro);
	}
	
	public void EliminarCap500(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap500(miembro);
	}
	
	public void EliminarCap500A(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap500A(miembro);
	}
	
	public void EliminarCap500B(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap500B(miembro);
	}
	
//	public void EliminarCap556(Cap200Entity miembro) throws Exception {
//		getDao().EliminarCap556(miembro);
//	}
//	
//	public void EliminarCap557(Cap200Entity miembro) throws Exception {
//		getDao().EliminarCap557(miembro);
//	}
//	
//	public void EliminarCap558(Cap200Entity miembro) throws Exception {
//		getDao().EliminarCap558(miembro);
//	}
	
	public void EliminarCap500C(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap500C(miembro);
	}
	
	public void EliminarCap500D(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap500D(miembro);
	}

	public void EliminarCap500E(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap500E(miembro);
	}
	
	public CAMPOENA01A_CAP_300 findCap300Entity(Cap200Entity miembro) {
		return getDao().findCap300Entity(miembro);
	}
	
	public String findNivelCap300Entity(Cap200Entity miembro) throws SQLException {
		return getDao().findNivelCap300Entity(miembro);
	}
	
	public String findAnoCap300Entity(Cap200Entity miembro) throws SQLException {
		return getDao().findAnoCap300Entity(miembro);
	}
	
	public String findGradoCap300Entity(Cap200Entity miembro) throws SQLException {
		return getDao().findGradoCap300Entity(miembro);
	}


	public String findDescripcionOtrosPersonaById(Cap200Entity miembro,	String pregunta, String ocurrencia) throws SQLException {		
		return getDao().findDescripcionOtrosPersonaById(miembro,pregunta,ocurrencia);
	}

	public void guardarOtrosPersona(Cap200Entity miembro, String pregunta, String ocurrencia, String descripcion) throws SQLException {
		boolean guardar = false;
		String d = findDescripcionOtrosPersonaById(miembro,pregunta,ocurrencia);
		if(d==null) {
			if(descripcion!=null && !descripcion.trim().isEmpty())
				guardar = true;
		}
		else {
			guardar = true;
		}
			
		if(guardar)	
			getDao().guardarOtrosPersona(miembro,pregunta,ocurrencia,descripcion);	
	}
    
	public List<CarreraSuperior> findCarreraSuperiorByCadena(String cadena, CarreraSuperior.NivelEducativo nivel ) {
		return getDao().findCarreraSuperiorByCadena(cadena,nivel);
	}

	public List<CarreraSuperior> findCarreraSuperiorByNivel(NivelEducativo nivel) {
		return getDao().findCarreraSuperiorByCadena(null,nivel);
	}
	
	public List<ActividadEconomica> findActividadEconomica(String filtro) {
		return getDao().findActividadEconomica(filtro);
	}
	
	public List<DiccionarioActividad> findDiccionarioActividad() {
		return getDao().findDiccionarioActividad();
	}
	
	public NivelSuperior findNivelSuperior(String codigo) {
		return getDao().findNivelSuperior(codigo);
	}
		
	public List<NivelSuperior> findNivelSuperiorByNivelTipo(String sNivel, String sTipo) {
		return getDao().findNivelSuperiorByNivelTipo(null,sNivel,sTipo);
	}

	public List<NivelSuperior> findNivelSuperiorByNivelTipo(String cadena, String sNivel, String sTipo) {
		return getDao().findNivelSuperiorByNivelTipo(cadena,sNivel,sTipo);
	}

	public List<CarreraMedioBasico> findCarreraMedioBasicoByNivel(String nivel) {
		return getDao().findCarreraMedioBasicoByNivel(nivel);
	}

	public List<NivelMedioBasico> findNivelMedioBasico() {
		return getDao().findNivelMedioBasico();
	}
	
	public List<NivelMedioBasico> findNivelMedioBasicoByCadena(String cadena) {
		return getDao().findNivelMedioBasicoByCadena(cadena);
	}

	public void guardarCap311(RegistroImpl reg) throws SQLException {
		getDao().guardarCap311(reg);
	}

	public CAMPOENA01A_CAP_300A findCap311(Cap200Entity miembro, String codigo) {
		return getDao().findCap311(miembro,codigo);
	}
	
	public List<CAMPOENA01A_CAP_300A> findCap311Entity(Hogar hogar, String p311N) throws SQLException {
		return getDao().findCap311Entity(hogar, p311N);
	}
	
	public CAMPOENA01A_CAP_300A findCap311(Cap200Entity miembro, String codigo1, String codigo2) {
		return getDao().findCap311(miembro,codigo1, codigo2);
	}

	public boolean corresponde300A(Cap200Entity miembro) throws SQLException {
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(miembro.conglome);
		return getDao().corresponde300A(miembro,c);
	}

	public CAMPOENA01A_CAP_300_A findCap300AEntity(Cap200Entity miembro) {
		return getDao().findCap300AEntity(miembro);
	}

	public void guardarCap300A(RegistroImpl reg) throws SQLException {
		getDao().guardarCap300A(reg);
	}

	public void guardarCap400(RegistroImpl reg, boolean validarVisita) throws SQLException {
		getDao().guardarCap400(reg,validarVisita);
	}

	public CAMPOENA01A_CAP_400 findCap400Entity(Cap200Entity miembro) {
		return getDao().findCap400Entity(miembro);
	}
	
	public void eliminar311Otros(Hogar hogar, String P311N, String P311N1, String Pregunta, String codPerso) {
		getDao().eliminar311Otros(hogar,P311N,P311N1,Pregunta, codPerso);
	}
	
	public void eliminar311OtrosAll(Hogar hogar, String P311N, String P311N1, String Pregunta, String Pregunta2, String Ocurrencia, String codPerso) {
		getDao().eliminar311OtrosAll(hogar,P311N,P311N1,Pregunta, Pregunta2, Ocurrencia, codPerso);
	}
	
	public void eliminar414Otros(Hogar hogar, String P414N, String P414N1, String Pregunta, String codPerso) {
		getDao().eliminar414Otros(hogar,P414N,P414N1,Pregunta, codPerso);
	}
	
	public void eliminar414OtrosAll(Hogar hogar, String P414N, String P414N1, String Pregunta, String Pregunta2, String Ocurrencia, String codPerso) {
		getDao().eliminar414OtrosAll(hogar,P414N,P414N1,Pregunta, Pregunta2, Ocurrencia, codPerso);
	}
	
	public List<Otros311> findCap311ListOtros(Hogar hogar, String pregunta, String P311N, String codigo, String codPerso) throws SQLException{
		return getDao().findCap311ListOtros(hogar, pregunta, P311N, codigo, codPerso);
	}
	
	public List<Otros414> findCap414ListOtros(Hogar hogar, String pregunta, String P414N, String codigo, String codPerso) throws SQLException{
		return getDao().findCap414ListOtros(hogar, pregunta, P414N, codigo, codPerso);
	}
	
	public String findSiguienteNumero30XN1(Hogar hogar, String codigo, String preg, String cap, String codPerso) throws SQLException {
		return getDao().findSiguienteNumero30XN1(hogar, codigo, preg, cap, codPerso);
	}
	
	public String findSiguienteNumero40XN1(Hogar hogar, String codigo, String preg, String cap, String codPerso) throws SQLException {
		return getDao().findSiguienteNumero40XN1(hogar, codigo, preg, cap, codPerso);
	}

	public void eliminarCap300(Cap200Entity miembro) throws Exception {
		getDao().eliminarCap300(miembro);
	}

	public void eliminarCap400(Cap200Entity miembro) throws Exception {
		getDao().eliminarCap400(miembro);		
	}

	public void eliminarCap500(Cap200Entity miembro) throws Exception {
		getDao().eliminarCap500(miembro);		
	}

	public void guardarCap414(RegistroImpl reg) throws SQLException {
		getDao().guardarCap414(reg);
	}
	
	public CAMPOENA01A_CAP_400A findCap414(Cap200Entity miembro, String codigo1, String codigo2) {
		return getDao().findCap414(miembro,codigo1, codigo2);
	}

	public CAMPOENA01A_CAP_400A findCap414Entity(Cap200Entity miembro, String codigo) {
		return getDao().findCap414Entity(miembro, codigo);
	}

	public List<CAMPOENA01A_CAP_400A> findCap414Entity(Cap200Entity miembro) {
		return getDao().findCap414Entity(miembro);
	}

	public void guardarCap500(RegistroImpl reg, boolean validarVisita) throws SQLException {
		getDao().guardarCap500(reg,validarVisita);
	}

	public void guardarCap500D(RegistroImpl reg) throws SQLException {
		getDao().guardarCap500d(reg);
	}

	public CAMPOENA01A_CAP_500 findCap500Entity(Cap200Entity miembro) {
		return getDao().findCap500Entity(miembro);
	}
	
	public void limpiar300A(Cap200Entity miembro) throws Exception {
		getDao().limpiar300A(miembro);
	}

	public void limpiar505_544(Cap200Entity miembro) throws Exception {
		getDao().limpiar505_544(miembro);
	}
	
	public void limpiar516_518(Cap200Entity miembro) throws SQLException {
		getDao().limpiar516_518(miembro);
	}

	public void limpiar523_544(Cap200Entity miembro) throws Exception {
		getDao().limpiar523_544(miembro);
	}
	
	public void limpiar523_529(Cap200Entity miembro) throws Exception {
		getDao().limpiar523_529(miembro);
	}
	
	public void limpiar523_524(Cap200Entity miembro) throws Exception {
		getDao().limpiar523_524(miembro);
	}

	public void limpiar523_555(Cap200Entity miembro) throws Exception {
		getDao().limpiar523_555(miembro);
	}
	
	public void limpiar530_536(Cap200Entity miembro) throws SQLException {
		getDao().limpiar530_536(miembro);
	}
	
	public void limpiar530_555(Cap200Entity miembro) throws Exception {
		getDao().limpiar530_555(miembro);
	}
	
	public void limpiar537_543(Cap200Entity miembro) throws Exception {
		getDao().limpiar537_543(miembro);
	}
	
	public void limpiar523_543(Cap200Entity miembro) throws Exception {
		getDao().limpiar523_543(miembro);		
	}
	
	public void limpiar523_536(Cap200Entity miembro) throws Exception {
		getDao().limpiar523_536(miembro);
	}
	
	public void limpiar538_540(Cap200Entity miembro) throws SQLException {
		getDao().limpiar538_540(miembro);
	}
	
	public void limpiar538_543(Cap200Entity miembro) throws SQLException {
		getDao().limpiar538_543(miembro);
	}

	public void limpiar544(Cap200Entity miembro) throws SQLException {
		getDao().limpiar544(miembro);
	}
	
	public void limpiar545_555(Cap200Entity miembro) throws Exception {
		getDao().limpiar545_555(miembro);
	}
	
	public void limpiar545a_551(Cap200Entity miembro) throws Exception {
		getDao().limpiar545a_551(miembro);
	}

	public CAMPOENA01A_CAP_500A findCap500AEntity(Cap200Entity miembro) {
		return getDao().findCap500AEntity(miembro);
	}

	public CAMPOENA01A_CAP_500B findCap500BEntity(Cap200Entity miembro) {
		return getDao().findCap500BEntity(miembro);
	}

	public CAMPOENA01A_CAP_500D findCap500DEntity(Cap200Entity miembro) {
		return getDao().findCap500DEntity(miembro);
	}

	public CAMPOENA01A_CAP_500C findCap500CEntity(Cap200Entity miembro, String codigo) {
		return getDao().findCap500CEntity(miembro, codigo);
	}
	
	public List<CAMPOENA01A_CAP_500C> findCap500CEntity(Cap200Entity miembro, boolean soloOtros) throws SQLException {
		Integer p559N =  soloOtros? CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO : null;
		List<CAMPOENA01A_CAP_500C> lista = getDao().findCap500CEntity(miembro, p559N);
		for(CAMPOENA01A_CAP_500C c : lista) {
			setearOtroNombreCap500C(c);
		}
		return lista;
	}
	
	private void setearOtroNombreCap500C(CAMPOENA01A_CAP_500C c500c) throws SQLException {
		Cap200Entity c200 = new Cap200Entity();
		c200.conglome = c500c.conglome;
		c200.vivienda = c500c.vivienda;
		c200.hogar = c500c.hogar;
		c200.p201 = c500c.codperso;
		c500c.nombreOtro = findDescripcionOtrosPersonaById(c200, "P559", c500c.getCodigo());
	}

	public CAMPOENA01A_CAP_500E findCap500EEntity(Cap200Entity miembro, String codigo) {
		return getDao().findCap500EEntity(miembro, codigo);
	}
	
	public List<CAMPOENA01A_CAP_500E> findCap500EEntity(Cap200Entity miembro) {
		return getDao().findCap500EEntity(miembro);
	}
	
	public void guardarCap500A(RegistroImpl reg) throws SQLException {
		getDao().guardarCap500A(reg);
	}

	public List<CAMPOENA01A_OBSERVACIONES_PERSONA> findObservacionesPersonaEntityByVivienda(
			ViviendaEntity v) {	
		return getDao().findObservacionesPersonaEntityByVivienda(v);
	}
	
	public List<CAMPOENA01A_OBSERVACIONES_PERSONA> findObservacionesPersonaEntityByConglome(
			String conglome) throws SQLException {	
		return getDao().findObservacionesPersonaEntityByConglome(conglome);
	}

	public List<CAMPOENA01A_OTROS_PERSONA> findOtrosPersonaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findOtrosPersonaEntityByVivienda(v);
	}
	
	public List<CAMPOENA01A_CAP_300> findCap300EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap300EntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_300A> findCap300AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap300AEntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_300_A> findCap300_AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap300_AEntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_400> findCap400EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap400EntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_400A> findCap400AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap400AEntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_500> findCap500EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap500EntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_500A> findCap500AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap500AEntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_500B> findCap500BEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap500BEntityByVivienda(v);
	}
	
//	public List<CAMPOENA01A_CAP_556> findCap556EntityByVivienda(ViviendaEntity v) {		
//		return getDao().findCap556EntityByVivienda(v);
//	}
//	
//	public List<CAMPOENA01A_CAP_557> findCap557EntityByVivienda(ViviendaEntity v) {		
//		return getDao().findCap557EntityByVivienda(v);
//	}
//	
//	public List<CAMPOENA01A_CAP_558> findCap558EntityByVivienda(ViviendaEntity v) {		
//		return getDao().findCap558EntityByVivienda(v);
//	}

	public List<CAMPOENA01A_CAP_500C> findCap500CEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap500CEntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_500D> findCap500DEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap500DEntityByVivienda(v);
	}

	public List<CAMPOENA01A_CAP_500E> findCap500EEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap500EEntityByVivienda(v);
	}

	public void guardarCap500B(RegistroImpl reg) throws SQLException {
		getDao().guardarCap500B(reg);
	}

	public void guardarCap500C(RegistroImpl reg) throws SQLException {
		getDao().guardarCap500C(reg);
	}

	public void guardarCap500E(RegistroImpl reg) throws SQLException {
		getDao().guardarCap500E(reg);
	}

	public boolean noCorrespondeCap10ActividadPrincipal1A(Cap200Entity miembro){
		return getDao().noCorrespondeCap10ActividadPrincipal1A(miembro);
	}
	
	public boolean noCorrespondeCap10ActividadSecundaria1A(Cap200Entity miembro){
		return getDao().noCorrespondeCap10ActividadSecundaria1A(miembro);
	}

	public boolean correspondeInclusionFinanciera(Cap200Entity miembro) throws ParseException {
		return getEdadParaInclusionFinanciera(miembro) >=18 ;
	}
	
	public boolean correspondeActividadSecundaria537(Cap200Entity miembro) {
		return getDao().correspondeActividadSecundaria537(miembro) ;
	}
	
	public int getEdadParaInclusionFinanciera(Cap200Entity miembro) throws ParseException {
		CAMPOENA01A_CAP_400 c400 = findCap400Entity(miembro);		
		int edad; 
		if(c400!=null && c400.p400a2!=null && !c400.p400a2.equals("99") && c400.p400a3!=null 
				&& (!c400.p400a3.equals("99") || !c400.p400a3.equals("9999"))) {//Mes y Año
			CAMPOENA01A_CAP_500 c500 = findCap500Entity(miembro);	
			Date fechaNacimiento = c400.getFechaNacimientoDate();
			Date f500 = c500.getFechaEntrevistaCapitulo();
			edad = DateUtil.getEdad(fechaNacimiento,f500);			
		}
		else {
			Cap200Entity c200 = enaho01Service.findCap200EntityByOrden(miembro.conglome, miembro.vivienda, miembro.hogar, miembro.p201_orden);			
			edad = c200.getEdadAños();
		}
		return edad;
	}
	
	public boolean existeEsSaludCap414Entity(Cap200Entity miembro) { 
		return getDao().existeEsSaludCap414Entity(miembro);
	}

	public Enaho01Service getEnaho01Service() {
		return enaho01Service;
	}

	public void setEnaho01Service(Enaho01Service enaho01Service) {
		this.enaho01Service = enaho01Service;
	}

	public Date findFecha500(Cap200Entity miembro) throws ParseException {
		CAMPOENA01A_CAP_500 c = findCap500(miembro);
		return c.getFechaEntrevistaCapitulo();
	}

	public void eliminarCap500C_Otros(Cap200Entity miembro, String ocurrencia) throws SQLException {
		getDao().eliminarCap500C_Otros(miembro,ocurrencia);
	}
	
	public void eliminarOtrosPersona(Cap200Entity miembro, String pregunta,String ocurrencia) throws Exception {
		getDao().eliminarOtrosPersona(miembro,pregunta,ocurrencia);
	}

	public void eliminarOtrosPersonaModuloCompleto(Cap200Entity miembro,String modulo)   throws Exception {
		getDao().eliminarOtrosPersonaModuloCompleto(miembro,modulo);
	}
	
	public void eliminarOtrosPersonaOcurrenciaMayorIgual(Cap200Entity miembro, String modulo, int ocurrencia) throws SQLException {		
		getDao().eliminarOtrosPersonaOcurrenciaMayorIgual(miembro,modulo,ocurrencia);
	}
	
	public void EliminarObservacionesPersona(Cap200Entity miembro,String modulo)   throws Exception {
		getDao().EliminarObservacionesPersona(miembro,modulo);
	}

	public void EliminarObservacionesOcurrencia(Cap200Entity miembro,String modulo, String ocurrencia)   throws Exception {
		getDao().EliminarObservacionesOcurrencia(miembro,modulo, ocurrencia);
	}
	
	public void corregirP500C_Otros(Cap200Entity miembro) throws SQLException {
		getDao().corregirP500C_Otros(miembro);
	}
	
//	public void corregirP500C_OtrosItem4() throws SQLException {
//		boolean existe = getDao().existeOcurrenciaOtrosPersona("P559",4);
//		if(existe) {
//			List<Cap200Entity> lista = enaho01Service.findCap200Entity();
//			for(Cap200Entity m :lista) {
//				getDao().corregirP500C_Otros_Item4(m);
//			}			
//		}
//	}
	
	public void corregirP500C_OtrosItem4(String conglome, String vivienda) throws SQLException {
		boolean existe = getDao().existeOcurrenciaOtrosPersona(conglome, vivienda,"P559",4);
		if(existe) {
			List<Cap200Entity> lista = enaho01Service.findCap200Entity(conglome,vivienda);
			for(Cap200Entity m :lista) {
				getDao().corregirP500C_Otros_Item4(m);
			}			
		}
	}


	public SegmentacionService getSegmentacionService() {
		return segmentacionService;
	}

	public void setSegmentacionService(SegmentacionService segmentacionService) {
		this.segmentacionService = segmentacionService;
	}

	public CAMPOENA01A_OTROS_PERSONA findOcurrenciaOtrosPersona(Cap200Entity miembro, String modulo,	int ocurrencia) throws SQLException {		
		return getDao().findOcurrenciaOtrosPersona(miembro,modulo,ocurrencia);
	}

	public void eliminarCap200Relacionados(Cap200Entity miembro) throws Exception {
		getDao().eliminarOtrosPersona(miembro, "TELEFONO1","0");
		getDao().eliminarOtrosPersona(miembro, "TELEFONO2","0");
	}
	
	
	public List<CAMPOENA01A_OTROS_PERSONA> findOtrosPersonaDesde(Cap200Entity miembro,	String pregunta, int ocurrencia) {
		return getDao().findOtrosPersonaDesde(miembro,pregunta,ocurrencia);
	}

	public int findSiguienteOcurrenciaOtrosPersonaDesde(Cap200Entity miembro, String modulo, int ocurrencia) {
		List<CAMPOENA01A_OTROS_PERSONA> lista = getDao().findOtrosPersonaDesde(miembro, modulo, ocurrencia);
		if(lista.isEmpty())
			return ocurrencia;
		else {
			int oc = Integer.parseInt(lista.get(lista.size()-1).ocurrencia);			
			return oc+1;
		}
	}

	public boolean tieneCap300Completo(Hogar hogar, MiembrosAptos01B m) {		
		CAMPOENA01A_CAP_300 c300 = findCap300(hogar, m.p201);		
		Cap200Entity miembro = new Cap200Entity();
		miembro.conglome = hogar.getVivienda().getConglomerado().getCodigo();
		miembro.vivienda = hogar.getVivienda().getCodigo();
		miembro.hogar = hogar.getCodigoString();
		miembro.p201 = m.p201;
		CAMPOENA01A_CAP_300_A c300_A = findCap300AEntity(miembro);
		return c300!=null && "1".equals(c300.completo) 
				&& (c300_A==null || (c300_A!=null && "1".equals(c300_A.completo)));
	}

	public boolean tieneCap400Completo(Hogar hogar,MiembrosAptos01B m) {
		Cap200Entity miembro = new Cap200Entity();
		miembro.conglome = hogar.getVivienda().getConglomerado().getCodigo();
		miembro.vivienda = hogar.getVivienda().getCodigo();
		miembro.hogar = hogar.getCodigoString();
		miembro.p201 = m.p201;
		CAMPOENA01A_CAP_400 c400 = findCap400Entity(miembro);
		return c400!=null && "1".equals(c400.completo);
	}

	public boolean tieneCap500Completo(Hogar hogar,MiembrosAptos01B m) {
		Cap200Entity miembro = new Cap200Entity();
		miembro.conglome = hogar.getVivienda().getConglomerado().getCodigo();
		miembro.vivienda = hogar.getVivienda().getCodigo();
		miembro.hogar = hogar.getCodigoString();
		miembro.p201 = m.p201;
		List<CAMPOENA01A_CAP_500E> lista =  findCap500EEntity(miembro);
		for(CAMPOENA01A_CAP_500E c : lista) {
			if(!"1".equals(c.completo))
				return false;
		}
		return true;
	}

}
