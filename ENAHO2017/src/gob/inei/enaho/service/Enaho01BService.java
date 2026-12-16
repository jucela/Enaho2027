package gob.inei.enaho.service;

import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.dao.Enaho01BDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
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
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import util.form.respuesta.RegistroImpl;

public class Enaho01BService 
extends AbstractService<Enaho01BDao> {

	public void guardarCap1BA(RegistroImpl reg) throws SQLException {
		getDao().guardarCap1BA(reg);		
	}
	
	public void guardarCap1BA221(RegistroImpl reg) throws SQLException {
		getDao().guardarCap1BA221(reg);		
	}
	
	public void guardarCap1BB(RegistroImpl reg) throws SQLException {
		getDao().guardarCap1BB(reg);		
	}
	
	public void guardarCap1BC(RegistroImpl reg) throws SQLException {
		getDao().guardarCap1BC(reg);		
	}
	
	public void guardar01BPersona(RegistroImpl reg, boolean validarVisita) throws SQLException {
		getDao().guardar01BPersona(reg,validarVisita);
	}
	
//	public void guardarObservaciones(Enaho01ObservacionesEntity obs) throws SQLException {
//		getDao().guardarObservaciones(obs);
//	}
//	
//	public Enaho01ObservacionesEntity findObservacionesEntityById(Enaho01ObservacionesEntity e) {
//		return getDao().findObservacionesEntityById(e);
//	}
	
	public CAMPOENA01B_A findCap01BAEntity(Hogar hogar) {
		return getDao().findCap01BAEntity(hogar);
	}
	
	public CAMPOENA01B_A_221 findCap01BA221Entity(Hogar hogar, String p221n) {
		return getDao().findCap01BA221Entity(hogar,p221n);
	}
	
	public CAMPOENA01B_B findCap01BBEntity(Hogar hogar) {
		return getDao().findCap01BBEntity(hogar);
	}
	
	public CAMPOENA01B_C findCap01BCEntity(Hogar hogar) {
		return getDao().findCap01BCEntity(hogar);
	}
	
	public Date getFechaCap01BC(Hogar hogar) throws ParseException {
		CAMPOENA01B_C e = findCap01BCEntity(hogar);
		//if(e.NoTieneFechaCap1B())
		//	return null;
		//return DateUtil.StringToDate(e.dia+"/"+e.mes+"/"+e.año, DateUtil.dateFormatFecha);
		return FechaCapituloUtil.getFecha(e.fecha01b_c);
	}
	
	public Date getFechaCap01BB(Hogar hogar) throws ParseException {
		CAMPOENA01B_B e = findCap01BBEntity(hogar);
		//if(e.NoTieneFechaCap1B())
		//	return null;
		//return DateUtil.StringToDate(e.dia+"/"+e.mes+"/"+e.año, DateUtil.dateFormatFecha);
		return FechaCapituloUtil.getFecha(e.fecha01b_b);
	}
	
	public Date getFechaCap01BA(Hogar hogar) throws ParseException {
		CAMPOENA01B_A e = findCap01BAEntity(hogar);
		if(e.NoTieneFechaCap1B())
			return null;
		return FechaCapituloUtil.getFecha(e.fecha01b_a);
		//return DateUtil.StringToDate(e.dia+"/"+e.mes+"/"+e.año, DateUtil.dateFormatFecha);
	}

	public List<CAMPOENA01B_A> findCap01B_AEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap01B_AEntityByVivienda(v);
	}
	
	public List<CAMPOENA01B_A_221> findCap01B_A_221EntityByVivienda(ViviendaEntity v) {
		return getDao().findCap01B_A_221EntityByVivienda(v);
	}
	
	public CAMPOENA01B_PERSONA getSeleccionado01B(Hogar hogar) throws SQLException {
		return getDao().getSeleccionado01B(hogar);
	}

	public List<CAMPOENA01B_B> findCap01B_BEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap01B_BEntityByVivienda(v);
	}

	public List<CAMPOENA01B_C> findCap01B_CEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap01B_CEntityByVivienda(v);
	}

	public List<CAMPOENA01B_PERSONA> findPersonaEntityByVivienda(ViviendaEntity v) {
		return getDao().findPersonaEntityByVivienda(v);
	}
	
	public List<MiembrosAptos01B> listaMiembros01B(Hogar hogar) throws SQLException {
		return getDao().listaMiembros01B(hogar);
	}
	
	public List<MiembrosAptos01B> listaMiembros200Para01B(HogarEntity hogar) throws SQLException {
		return getDao().listaMiembros200Para01B(hogar.conglome,hogar.vivienda,hogar.hogar);
	}
	
	public List<MiembrosAptos01B> listaMiembros200Para01B(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().listaMiembros200Para01B(c,v,h);
	}
	
	public void eliminarCap01BA(CAMPOENA01B_A cap) throws Exception {
		getDao().eliminarCap01BA(cap);
	}
	
	public void eliminarCap01BB(CAMPOENA01B_B cap) throws Exception {
		getDao().eliminarCap01BB(cap);
	}
	
	public void eliminarCap01BC(CAMPOENA01B_C cap) throws Exception {
		getDao().eliminarCap01BC(cap);
	}
	
	public void eliminarCap01BPersona(RegistroImpl r) throws Exception {
		getDao().eliminarCap01BPersona(r);
	}

	public List<Enaho01BObservacionesEntity> findObservacionesEntityByVivienda(ViviendaEntity v) {
		return getDao().findObservacionesEntityByVivienda(v);
	}
	
	public List<Enaho01BOtrosEntity> findOtrosEntityByVivienda(ViviendaEntity v) {
		return getDao().findOtrosEntityByVivienda(v);
	}
	
	public void guardarObservaciones(Enaho01BObservacionesEntity obs) throws SQLException {
		getDao().guardarObservaciones(obs);
	}

	public Enaho01BObservacionesEntity findObservacionesEntityById(Enaho01BObservacionesEntity e) {
		return getDao().findObservacionesEntityById(e);
	}
	
	public String findDescripcionOtrosHogarById(Hogar hogar, String pregunta, String ocurrencia) throws SQLException {
		return getDao().findDescripcionOtrosHogarById(hogar, pregunta, ocurrencia);
	}
	
	public void guardarOtrosHogar(Hogar hogar, String pregunta, String ocurrencia, String descripcion) throws SQLException {
		boolean guardar = false;
		String d = findDescripcionOtrosHogarById(hogar,pregunta,ocurrencia);
		if(d==null) {
			if(descripcion!=null && !descripcion.trim().isEmpty())
				guardar = true;
		}
		else {
			guardar = true;
		}
			
		if(guardar)	
			getDao().guardarOtrosHogar(hogar,pregunta,ocurrencia,descripcion);		
	}

	public boolean tieneEnaho01b_A_C_Completos(HogarEntity h) {
		Conglomerado c = new Conglomerado();
		c.setCodigo(h.conglome);
		Vivienda v = new Vivienda();
		v.setCodigo(h.vivienda);
		v.setConglomerado(c);
		Hogar hogar = new Hogar();
		hogar.setCodigo(h.hogar);
		hogar.setVivienda(v);
		CAMPOENA01B_A ba = findCap01BAEntity(hogar);
		CAMPOENA01B_C bc = findCap01BCEntity(hogar);		
		return ba!=null && "1".equals(ba.completo) && bc!=null && "1".equals(bc.completo);
	}
}
