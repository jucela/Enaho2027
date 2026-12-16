package gob.inei.enaho.service;

import gob.inei.enaho.dao.Enaho04Dao;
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
import java.util.List;

import util.form.respuesta.RegistroImpl;

public class Enaho04Service 
extends AbstractService<Enaho04Dao> {

	public Cap1Entity findCap1(Hogar hogar, String p201) {
		return getDao().findCap1(hogar,p201);
	}
	
	public void guardarObservaciones(CAMPOENA04_OBSERVACION e) throws SQLException {
		getDao().guardarObservaciones(e);
	}
	
	public CAMPOENA04_OBSERVACION findObservacionesEntityById(CAMPOENA04_OBSERVACION e) {
		return getDao().findObservacionesEntityById(e);
	}
	
	public void guardarCap10(RegistroImpl reg) throws SQLException {
		getDao().guardarCap10(reg);		
	}

	public void guardarCap20(RegistroImpl reg) throws SQLException {
		getDao().guardarCap20(reg);		
	}
	
	public void guardarCap30(RegistroImpl reg) throws SQLException {
		getDao().guardarCap30(reg);		
	}
	
	public void guardarCap40(RegistroImpl reg) throws SQLException {
		getDao().guardarCap40(reg);		
	}
	
	public void guardarFechaVisita(RegistroImpl reg) throws SQLException {
		getDao().guardarFechaVisita(reg);	
	}
	
	public String findInformanteCap10(Cap200Entity miembro, String actividad) throws SQLException {
		return getDao().findInformanteCap10(miembro, actividad);
	}
	
	public void EliminarCap10(Cap200Entity miembro, String actividad) throws Exception {
		getDao().EliminarCap10(miembro, actividad);
	}
	
	public void EliminarCap20(Cap200Entity miembro, String actividad) throws Exception {
		getDao().EliminarCap20(miembro, actividad);
	}
	
	public void EliminarCap30(Cap200Entity miembro, String actividad) throws Exception {
		getDao().EliminarCap30(miembro, actividad);
	}
	
	public void EliminarCap40(Cap200Entity miembro, String actividad) throws Exception {
		getDao().EliminarCap40(miembro, actividad);
	}
	
	public void eliminarFechaVisita(Cap200Entity miembro, String actividad)   throws Exception {
		getDao().eliminarFechaVisita(miembro, actividad);
	}
	
	public CAMPOENA04_CAP_1 findCap1Entity(Cap200Entity miembro) {
		return getDao().findCap1Entity(miembro);
	}
	
	public CAMPOENA04_CAP_1 findCap1Entity(Cap200Entity miembro,String actividad) {
		return getDao().findCap1Entity(miembro,actividad);
	}
	
	public CAMPOENA04_FECHAVISITA findFechaVisita(Cap200Entity miembro,String actividad) {
		return getDao().findFechaVisita(miembro,actividad);
	}
	
	public List<CAMPOENA04_CAP_3> findCap3Entity(Cap200Entity miembro) {
		return getDao().findCap3Entity(miembro);
	}
	
	public List<CAMPOENA04_CAP_3> findCap3Entity(Cap200Entity miembro,String actividad) {
		return getDao().findCap3Entity(miembro,actividad);
	}
	
	public CAMPOENA04_CAP_3 findCap3Entities(Cap200Entity miembro,String activid,String codigo) {
		return getDao().findCap3Entities(miembro,activid,codigo);
	}
	
	public CAMPOENA04_CAP_3 findCap3Entities(Cap200Entity miembro,String activid,String codigo, String subcodigo) {
		return getDao().findCap3Entities(miembro,activid,codigo, subcodigo);
	}
	
	public CAMPOENA04_CAP_2 findCap2Entity(Hogar hogar, String activid,String codperso,String modulo,String norden) {
		return getDao().findCap2Entity(hogar,activid,codperso,modulo,norden);
	}
	
	public CAMPOENA04_CAP_4 findCap4Entity(CAMPOENA04_CAP_1 cap1,String e24a) {
		return getDao().findCap4Entity(cap1, e24a);
	}
	
	public CAMPOENA04_CAP_2 findCap2Entity(CAMPOENA04_CAP_1 cap1,String modulo,String norden ) {
		return getDao().findCap2Entity(cap1,modulo,norden);
	}
	
	public boolean existeCap2Modulos(CAMPOENA04_CAP_1 cap4_1,String... modulos) {
		return getDao().existeCap2Modulos(cap4_1,modulos);
	}
	public CAMPOENA04_CAP_1 findCap2Entity(Cap200Entity miembro) {
		return getDao().findCap1Entity(miembro);
	}
	
	public int findCantidadProductoCap20(CAMPOENA04_CAP_1 cap4_1, String modulo) throws SQLException {
		return getDao().findCantidadProductoCap20(cap4_1,modulo);
	}
	
	public int findCantidadPersonasCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return getDao().findCantidadPersonasCap50_24a(cap4_1);
	}
	
	
	public int findMontoTotalProductoCap20(CAMPOENA04_CAP_1 cap4_1, String modulo) throws SQLException {
		return getDao().findMontoTotalProductoCap20(cap4_1,modulo);
	}
	
	public int findMontoTotalProductosCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return getDao().findMontoTotalProductosCap50_24a(cap4_1);
	}
	
	public int findMontoTotalProductosCap50_24(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return getDao().findMontoTotalProductosCap50_24(cap4_1);
	}
	
	public int findMontoTotalProductosCap50_23(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return getDao().findMontoTotalProductosCap50_23(cap4_1);
	}					
	
	public String findSiguienteNumeroC50_23(Hogar hogar, String codigo, String preg, String cap, String codPerso, String actividad) throws SQLException {
		return getDao().findSiguienteNumeroC50_23(hogar, codigo, preg, cap, codPerso, actividad);
	}
	
	public void eliminar23AOtros(Hogar hogar, String E23N, String E23N1, String Pregunta, String codPerso, String actividad) {
		getDao().eliminar23AOtros(hogar, E23N, E23N1, Pregunta, codPerso, actividad);
	}
	
	public List<Otros23A> findCap3ListOtros(Hogar hogar, String pregunta, String P609N, String codigo, String codPerso, String actividad) throws SQLException{
		return getDao().findCap3ListOtros(hogar, pregunta, P609N, codigo, codPerso, actividad);
	}
	
	public void eliminar23AOtrosAll(Hogar hogar, String E23N, String E23N1, String Pregunta , String Pregunta2, String Ocurrencia, String codPerso, String actividad) {
		getDao().eliminar23AOtrosAll(hogar, E23N, E23N1, Pregunta, Pregunta2, Ocurrencia, codPerso, actividad);
	}
	
	public String findSiguienteNumeroProductoCap20(CAMPOENA04_CAP_1 cap4_1, String modulo) throws SQLException {
		return getDao().findSiguienteNumeroProductoCap20(cap4_1,modulo);
	}
	
	public String findSiguienteNumeroPersonaCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return getDao().findSiguienteNumeroPersonaCap50_24a(cap4_1);
	}
	
	
	
	public List<CAMPOENA04_CAP_2> findCap20ProductosEntity(CAMPOENA04_CAP_1 cap, String modulo) {
		return getDao().findCap20ProductosEntity(cap, modulo);
	}
	
	public List<CAMPOENA04_CAP_4> findCap50PersonasEntity(CAMPOENA04_CAP_1 cap) {
		return getDao().findCap50PersonasEntity(cap);
	}
	
	
	public void eliminarCap20Producto(CAMPOENA04_CAP_2 cap) throws Exception {
		getDao().eliminarCap20ProductoDetalle(cap);
	}
	
	
	public void eliminarCap4DetalleCalculo()   throws Exception {
		getDao().eliminarCap4DetalleCalculo();
	}
	
	public void eliminarCap50Persona(CAMPOENA04_CAP_4 cap) throws Exception {
		getDao().eliminarCap50PersonaDetalle(cap);
	}
	
	
	public void eliminarCap20Modulo(CAMPOENA04_CAP_1 cap4_1, String... modulos) throws Exception {
		getDao().eliminarCap20Modulo(cap4_1,modulos);
	}
	
	
	public void eliminarCap50Modulo24(CAMPOENA04_CAP_1 cap4_1) throws Exception {
		getDao().eliminarCap50Modulo24(cap4_1);
	}
	
	public void eliminarCap10(CAMPOENA04_CAP_1 cap4_1) throws Exception {
		getDao().eliminarCap10(cap4_1);
	}
	
	
	public void actualizaCap10LimpiaCampos(CAMPOENA04_CAP_1 cap4_1, String... campos) throws Exception {
		getDao().actualizaCap10LimpiaCampos(cap4_1,campos);
	}

	public List<CAMPOENA04_FECHAVISITA> findFechaVisitaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findFechaVisitaEntityByVivienda(v);
	}
	
	

	public List<CAMPOENA04_OBSERVACION> findObservacionesEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findObservacionesEntityByVivienda(v);
	}

	public List<CAMPOENA04_OTROS> findOtrosIngresosEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findOtrosIngresosEntityByVivienda(v);
	}

	public List<CAMPOENA04_CAP_1> findCap1EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap1EntityByVivienda(v);
	}
	
	public List<CAMPOENA04_DETALLECALCULO> findDetalleCalculoEntityByVivienda(ViviendaEntity v) {
		return getDao().findDetalleCalculoEntityByVivienda(v);
	}

	public List<CAMPOENA04_CAP_2> findCap2EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2EntityByVivienda(v);
	}

	public List<CAMPOENA04_CAP_3> findCap3EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap3EntityByVivienda(v);
	}

	public List<CAMPOENA04_CAP_4> findCap4EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap4EntityByVivienda(v);
	}
	
	public String findDescripcionOtrosIngresosById(CAMPOENA04_CAP_1 cap1,	String pregunta, String ocurrencia) throws SQLException {		
		return getDao().findDescripcionOtrosIngresosById(cap1,pregunta,ocurrencia);
	}

	public void guardarOtrosIngresos(CAMPOENA04_CAP_1 cap1, String pregunta, String ocurrencia, String descripcion) throws SQLException {
		boolean guardar = false;
		String d = findDescripcionOtrosIngresosById(cap1,pregunta,ocurrencia);
		if(d==null) {
			if(descripcion!=null && !descripcion.trim().isEmpty())
				guardar = true;
		}
		else {
			guardar = true;
		}
			
		if(guardar)	
			getDao().guardarOtrosIngreso(cap1,pregunta,ocurrencia,descripcion);	
	}
	
	public int findCantidadPersonasRemuneradosDetCap50_24a(CAMPOENA04_CAP_1 cap4_1,String e24a) throws SQLException {
		return getDao().findCantidadPersonasRemuneradosDetCap50_24a(cap4_1, e24a);
	}
	
	public int findCantidadPersonasNoRemuneradosDetCap50_24a(CAMPOENA04_CAP_1 cap4_1,String e24a) throws SQLException {
		return getDao().findCantidadPersonasNoRemuneradosDetCap50_24a(cap4_1, e24a);
	}

	public void insertarCalculos(Cap200Entity miembro, String activid, String modulo, Integer orden, Integer codOp,Double cantidad,Double valoruni,String frecuencia)   throws Exception {
		 getDao().insertarCalculos( miembro,  activid,  modulo,  orden,  codOp, cantidad, valoruni, frecuencia);
	}
	
	public void deleteCalculos(Cap200Entity miembro, String activid, String modulo, Integer orden)   throws Exception {
		 getDao().deleteCalculos( miembro,  activid,  modulo,  orden);
	}
	
	public void deleteCalculosModulo(Cap200Entity miembro, String activid, String modulo)   throws Exception {
		getDao().deleteCalculosModulo( miembro,  activid,  modulo);
	}
	
	public List<CAMPOENA04_DETALLECALCULO> findDetalleCalculo(Cap200Entity miembro, String activid, String modulo, String orden)  {
		return  getDao().findDetalleCalculo( miembro,  activid,  modulo,  orden);	
	}
	
	public void limpiarObservacion(Cap200Entity miembro,String act) throws Exception {
		getDao().limpiarObservacion(miembro,act);
	}
	
	public void limpiarOtros(Cap200Entity miembro, String act)   throws Exception {
		getDao().limpiarOtros(miembro,act);
	}
	
	public Integer countCap10(Cap200Entity miembro,String act) throws SQLException {
		return getDao().countCap10(miembro,act);
	}
}
