package gob.inei.enaho.service;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.json.JSONException;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dao.HogarDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.persona.ResultadoEntrevistaHogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.domain.tiempo.PeriodoTrabajo;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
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
import gob.inei.enaho.model.entity.Enaho01OtrosHogarEntity;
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
import util.NumberUtil;
import util.StringUtil;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;

public class HogarService 
extends AbstractService<HogarDao> {
	
	private SegmentacionService segmentacionService;
	private CopiaBDService copiaBDService;
	private ViviendaService viviendaService;
	private Enaho01Service enaho01Service;
		
	public void corregirData() throws SQLException {
		List<HogarEntity> hogares = findHogares();
		for(HogarEntity he: hogares) {
			corregirData(he);
		}
	}
	
	public List<HogarEntity> findHogaresSinOtrosDatosObligatorios() {
		return getDao().findHogaresSinOtrosDatosObligatorios();
	}
	
	public Date getFechaCierreAutomatico(String conglome, String vivienda,String hogar, String visita) throws SQLException {		
		return getDao().getFechaCierreAutomatico(conglome,vivienda,hogar,visita);
	}	
	
	private List<HogarEntity> findHogares() {
		return getDao().findHogares();
	}

	public void corregirData(String conglomerado, String vivienda, String hogar) throws SQLException {
		HogarEntity he = getDao().findHogarEntityByHogar(conglomerado, vivienda, hogar);		
		corregirData(he);
	}
	
	public void corregirNroHogares(String conglomerado, String vivienda) throws SQLException {
		ViviendaEntity v = viviendaService.findVivienda(conglomerado,vivienda);
		//if(v!=null) {
			List<HogarEntity> hogares = findByVivienda(v);
			int nh = hogares.size();
			int nhv = StringUtil.StringtoInt(v.nrohogares);
			
			if(StringUtil.esVacioONulo(v.nrohogares) || (nh>0 && nh!=nhv)) {
				RegistroImpl r = new RegistroImpl();
				r.agregar("CONGLOME", v.conglome);
				r.agregar("VIVIENDA", v.vivienda);
				
				r.agregar("NROHOGARES", nh+"");	
				viviendaService.saveOrUpdate(r);
			}
		//}
	}
	
	public void corregirData(HogarEntity he) throws SQLException {
		calcularColumnasOrden_P201P(he);
		
		trasladarColumnasCap100aVivienda(he);
	}
		
	//sin importar en qué hogar estan esos valores, estos seran copiados a la tabla vivienda
	private void trasladarColumnasCap100aVivienda(HogarEntity he) throws SQLException {		
		ViviendaEntity v = viviendaService.findVivienda(he.conglome, he.vivienda);
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", he.conglome);
		r.agregar("VIVIENDA", he.vivienda);
				
		if(StringUtil.esVacioONulo(v.p101)) {
			agregarColumnaCap100aVivienda(he,r,"P101");
		}
		
		if(StringUtil.esVacioONulo(v.p102a)) {
			agregarColumnaCap100aVivienda(he,r,"P102A");
		}
		
		if(StringUtil.esVacioONulo(v.p103)) {
			agregarColumnaCap100aVivienda(he,r,"P103");
		}
		
		if(StringUtil.esVacioONulo(v.p103a)) {
			agregarColumnaCap100aVivienda(he,r,"P103A");
		}
		
		if(v.p104==null) {
			agregarColumnaCap100aVivienda(he,r,"P104");
		}
		
		if(v.p104a==null) {
			agregarColumnaCap100aVivienda(he,r,"P104A");
		}
		
		if(StringUtil.esVacioONulo(v.p104b1)) {
			agregarColumnaCap100aVivienda(he,r,"P104B1");
		}
		
		if(StringUtil.esVacioONulo(v.p104b2)) {
			agregarColumnaCap100aVivienda(he,r,"P104B2");
		}
		
		if(r.tamanho()>2) {//conglome, vivienda
			viviendaService.saveOrUpdate(r);
		}
		
	}
	
	private void agregarColumnaCap100aVivienda(HogarEntity he, RegistroImpl r, String columna) throws SQLException {
		String valor = enaho01Service.findCap100ValorByColumna(he.conglome, he.vivienda, he.hogar, columna);		
		if(!StringUtil.esVacioONulo(valor))
			r.agregar(columna, valor);			
	}

	private void calcularColumnasOrden_P201P(HogarEntity he) throws SQLException {	
		
		if(StringUtil.esVacioONulo(he.hogar_orden)) {
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", he.conglome);
			r.agregar("VIVIENDA", he.vivienda);
			r.agregar("HOGAR", he.hogar);
			r.agregar("HOGAR_ORDEN", he.hogar);
			saveOrUpdateHogar(r);
		}
		
		List<Cap200Entity> miembros = enaho01Service.findCap200Entity(he.conglome,he.vivienda,he.hogar);
		for (Cap200Entity m : miembros) {
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", he.conglome);
			r.agregar("VIVIENDA", he.vivienda);
			r.agregar("HOGAR", he.hogar);
			r.agregar("P201", m.p201);
			
			if(StringUtil.esVacioONulo(m.p201_orden)) {
				String p201_orden = m.p201;
				r.agregar("P201_ORDEN", p201_orden);
				m.p201_orden = p201_orden;
			}
			else {
				
			}
			
			enaho01Service.actualizarP201P_p215_216(m, null, true);
			
			r.agregar("P201P", m.p201p);
			
			enaho01Service.guardarCap200(r,true);
			
		}
	}
	
	private List<HogarEntity> beansToEntities(List<Hogar> lista) {
		List<HogarEntity> listaE = new ArrayList<HogarEntity>();
		for(Hogar h: lista) {
			HogarEntity he = new HogarEntity();
			he.setHogarBean(h);
			listaE.add(he);
		}
		return listaE;
	}
	
	
	/**
	 * Crea los hogares indicados por la tabla vivienda
	 * @param conglomerado
	 * @param vivienda
	 * @throws SQLException
	 */
	public void crearHogares(String conglomerado, String vivienda) throws SQLException {
		Integer n = viviendaService.findNroHogaresFromTablaVivienda(conglomerado, vivienda);		
		getDao().crearHogaresFaltantes(conglomerado, vivienda, n);
	}
	
	public List<HogarEntity> findReporteHome(String odei, String mes,
		String periodo, String conglomerado, String vivienda, ViviendaMarcoEntity viviendaMarcoEntity) throws SQLException {
		List<Hogar> lista = getDao().findReporteHome(odei,mes,periodo,conglomerado,vivienda,viviendaMarcoEntity);
		return beansToEntities(lista);
	}
	
	public List<ViviendaReemplazoEntity> findReporteReemplazo(String odei, String mes,
			String periodo, String conglomerado) throws SQLException {
			List<ViviendaReemplazoEntity> lista = getDao().findReporteReemplazo(odei,mes,periodo,conglomerado);
			return lista;
		}
	
	public Integer findNroOrdenViviendaReemplazo(String odei, String mes, String periodo, String conglomerado) throws Exception { 
			return getDao().findNroOrdenViviendaReemplazo(odei, mes, periodo, conglomerado);
	}
	
	
	public List<CoberturaEntity> findCobertura(String odei,String mes,String periodo, String conglomerado) throws SQLException {
		List<CoberturaEntity> lista = getDao().findCobertura(odei,mes,periodo,conglomerado);
		return lista;
	}
	
	public List<CoberturaEnaho02Entity> findCoberturaEnaho02(String odei, String mes, String periodo, String conglomerado) throws SQLException {
		List<CoberturaEnaho02Entity> lista = getDao().findCoberturaEnaho02(odei, mes, periodo,conglomerado);
		return lista;
	}
	
	public List<CoberturaEnaho01AEntity> findCoberturaEnaho01A(String odei,String mes,String periodo, String conglomerado) throws SQLException {
		List<CoberturaEnaho01AEntity> lista = getDao().findCoberturaEnaho01A(odei,mes,periodo,conglomerado);
		return lista;
	}
	
	public List<CoberturaEna04Entity> findCoberturaEna04(String odei, String mes, String periodo, String conglomerado) throws SQLException {
		List<CoberturaEna04Entity> lista = getDao().findCoberturaEna04(odei, mes,periodo,conglomerado);
		return lista;
	}
	
	
	public List<CoberturaEna01AProductosEntity> findCoberturaEnaho01AProductos(String odei,String mes,String periodo, String conglomerado) throws SQLException {	
		List<CoberturaEna01AProductosEntity> lista = getDao().findCoberturaEnaho01AProductos(odei, mes, periodo, conglomerado);
		return lista;
	}

	
	public List<CoberturaViviendaEntity> findCoberturaVivienda(String odei,String mes,String periodo, String conglomerado) throws SQLException {
		return getDao().findCoberturaVivienda(odei,mes,periodo, conglomerado);
	}
	
	public List<CoberturaEna01BEntity> findCobertura01B(String odei, String mes,String periodo, String conglomerado) throws SQLException {
		return getDao().findCobertura01B(odei,mes,periodo, conglomerado);
	}	
	
	public List<Hogar> findByViviendaParaListaEnApertura(String conglomerado, String vivienda) throws SQLException {
		Vivienda v = new Vivienda();
		Conglomerado c = new Conglomerado();
		c.setCodigo(conglomerado);
		v.setConglomerado(c);
		v.setCodigo(vivienda);
		//Integer n = viviendaService.findNroHogaresById(conglomerado, vivienda);
		//v.setNroHogares(n!=null? n+"" : null);
		return getDao().findByViviendaParaListaEnApertura(v);
	}
	
	public List<HogarEntity> findEntitiesByViviendaParaListaEnApertura(String conglomerado, String vivienda) throws SQLException {
		return beansToEntities(findByViviendaParaListaEnApertura(conglomerado, vivienda));
	}

	public ViviendaService getViviendaService() {
		return viviendaService;
	}

	public void setViviendaService(ViviendaService viviendaService) {
		this.viviendaService = viviendaService;
	}


	public List<VisitaEncuestadorEntity> findVisitasEncuestador(Hogar h) {
		return getDao().findVisitasEncuestadorOrdenDescendente(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	
	public boolean existeVisitaEncuestadorSinOrden(Hogar h) {
		return getDao().existeVisitaEncuestadorSinOrden(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	
	public void actualizaVisitaEncuestadorSinOrden(Hogar h) {
		getDao().actualizaVisitaEncuestadorSinOrden(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	
	
	public Integer findVisitasActivasSinAperturar(Hogar h) throws SQLException {
		return getDao().findVisitasActivasSinAperturar(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}	
	

	public void actualizarVisitaEncuestador(Context context,RegistroImpl registro) throws SQLException, ParseException {
		getDao().actualizarVisitaEncuestador(context,registro);
	}
	
	public void actualizarDni(RegistroImpl registro) throws SQLException, ParseException {
		getDao().actualizarHogar(registro);		
	}
	
	public void actualizarVisitaLugarOtro(VisitaEncuestadorEntity vise, String lugarOtro) throws SQLException {
		getDao().actualizarVisitaLugarOtro(vise,lugarOtro);		
	}
	public void actualizarVisitaLugarOtro(VisitaSupervisorEntity vise, String lugarOtro) throws SQLException {
		getDao().actualizarVisitaLugarOtro(vise,lugarOtro);		
	}
	
	public String findLugarOtroByVisita (AbstractVisitaEntity ve) {
		return getDao().findLugarOtroByVisita(ve);		
	}
	
	
	public void eliminar(Context context, VisitaEncuestadorEntity v) throws SQLException, ParseException {
		getDao().eliminar(context,v);
		
	}
	
	public boolean ultimoResultadoEsRechazado(Hogar hogar) throws SQLException {
		ResultadoEntrevistaHogar res = findResultadoFinalSiUltimaVisitaEsCerrada(hogar);
		return res!=null && res==ResultadoEntrevistaHogar.RECHAZADA;
	}
		
	private ResultadoEntrevistaHogar findResultadoFinalSiUltimaVisitaEsCerrada(Hogar hogar) throws SQLException {
		
		VisitaEncuestadorEntity vis = findUltimaVisitaEncuestadorByHogar(hogar);		
		if(vis!=null) {
			if(vis.isCerrada()) {				
				/*
				//equivalente
				return getDao().getResultadoFinalHogarCalculado(
						hogar.getVivienda().getConglomerado().getCodigo(), 
						hogar.getVivienda().getCodigo(), 
						hogar.getCodigoString());
				*/
				
				HogarEntity he = findHogarEntityByHogar(hogar);
				if(he!=null)
					return ResultadoEntrevistaHogar.getEnum(he.resfin);
			}
		}		
		return null;
	}
	
	/**
	 * 
	 * @param hogar
	 * @return 
	 * NULL: SI puede diligenciar
	 * "": Se va al marco
	 * "...": NO puede y si muestra mensaje
	 * @throws SQLException
	 */
	public String puedeDiligenciarCuestionarios(Hogar hogar, Context context) throws SQLException {
		ResultadoEntrevistaHogar r = null;		
		
		AbstractVisitaEntity vis;
		if(Preferencias.getSubsistema(context)==SubsistemaSistemaEntrevistas.SUPERVISION) {
			vis= findUltimaVisitaSupervisorByHogar(hogar);
		}
		else {
			vis= findUltimaVisitaEncuestadorByHogar(hogar);
		}
		
//		if(vis!=null)
//			r = ResultadoEntrevistaHogar.getEnum(vis.resultado);
		
		HogarEntity he = findHogarEntityByHogar(hogar);
		if(he!=null)
			r = ResultadoEntrevistaHogar.getEnum(he.resfin);
		
		if(r!=null) {
			if(vis!=null && !vis.isCerrada())
				return null;
			else {
				switch(r) {
				case COMPLETA:
				case INCOMPLETA:
					break;
				default:	
					return "";
				}		
			}
		}
		else {
			if(vis==null || vis.horafin_entre!=null) {
				return "Antes de continuar debe iniciar una visita.";
			}
		}
		
		return null;
	}
	


	public VisitaEncuestadorEntity findUltimaVisitaEncuestadorByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findUltimaVisitaEncuestadorByHogar(c,v,h);
	}
	
	public VisitaSupervisorEntity findUltimaVisitaSupervisorByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findUltimaVisitaSupervisorByHogar(c,v,h);
	}
	
	public VisitaEncuestadorEntity findUltimaVisitaActivasInactivasEncuestadorByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findUltimaVisitaActivasInactivasEncuestadorByHogar(c,v,h);
	}
	
	public Integer findUltimaVisitaEncuestadorTipo2(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findUltimaVisitaEncuestadorTipo2(c,v,h);
	}
	
	public Date findFechaEntrevista(Hogar hogar) throws ParseException {		
		return getDao().findFechaEntrevista(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
	
	public Date findFechaEntrevistaUltima(Hogar hogar) throws ParseException {		
		return getDao().findFechaEntrevista(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
	
	public Date findFechaEntrevistaAnterior(Hogar hogar) throws ParseException {		
		return getDao().findFechaEntrevistaAnterior(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
	
	public Date findFechaEntrevistaPrimera(Hogar hogar) throws ParseException {		
		return getDao().findFechaEntrevistaPrimera(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
	
	public String findHoraEntrevista(Hogar hogar) throws ParseException {		
		return getDao().findHoraEntrevista(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
	
	public String findHoraEntrevistaUltima(Hogar hogar) throws ParseException {		
		return getDao().findHoraEntrevista(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
	
	public String findHoraEntrevistaPrimera(Hogar hogar) throws ParseException {		
		return getDao().findHoraEntrevistaPrimera(
				hogar.getVivienda().getConglomerado().getCodigo(),
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()				
				);		
	}
		
	public Date findFechaEntrevista(Cap200Entity miembro) throws ParseException {		
		return getDao().findFechaEntrevista(
				miembro.conglome,
				miembro.vivienda,
				miembro.hogar				
				);		
	}

	public void actualizarVisitaSupervisor(Context context,RegistroImpl reg) throws SQLException, ParseException {
		getDao().actualizarVisitaSupervisor(context,reg);
	}
	
	public List<VisitaSupervisorEntity> findVisitasSupervisorOrdenAscendiente(Hogar h) throws SQLException {
		return getDao().findVisitasSupervisorOrdenAscendiente(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	
	public VisitaSupervisorEntity findAlgunaVisitasSupervisorParaObservacion(Hogar h) throws SQLException {
		List<VisitaSupervisorEntity> lista = findVisitasSupervisorOrdenAscendiente(h);
		for(VisitaSupervisorEntity vis:lista) {
			if("1".equals(vis.tarea))
				return vis;
		}
		return null;
	}
	
	public List<VisitaSupervisorEntity> findVisitasSupervisorOrdenAscendienteByTarea(Hogar hogar, int tarea) throws SQLException {
		List<VisitaSupervisorEntity> lista = findVisitasSupervisorOrdenAscendiente(hogar);
		List<VisitaSupervisorEntity> lista1 = new ArrayList<VisitaSupervisorEntity>();
		for(VisitaSupervisorEntity v : lista) {
			if(StringUtil.StringtoInt(v.tarea)==tarea)
				lista1.add(v);
		}
		return lista1;
	}

	public List<VisitaSupervisorEntity> findVisitasSupervisorOrdenDescendiente(Hogar h) throws SQLException {
		return getDao().findVisitasSupervisorOrdenDescendiente(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	
	public boolean existeVisitaSupervisorSinOrden(Hogar h) {
		return getDao().existeVisitaSupervisorSinOrden(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	
	public void actualizaVisitaSupervisorSinOrden(Hogar h) {
		getDao().actualizaVisitaSupervisorSinOrden(
				h.getVivienda().getConglomerado().getCodigo(),
				h.getVivienda().getCodigo(),
				h.getCodigoString()
				);
	}
	


	public VisitaSupervisorEntity findUltimaSupervisionByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findUltimaSupervisionByHogar(c,v,h);
	}
	
	public VisitaSupervisorEntity findUltimaSupervisionTodosByHogar(Hogar hogar) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findUltimaSupervisionTodosByHogar(c,v,h);
	}

	public void eliminar(Context context,VisitaSupervisorEntity v) throws SQLException, ParseException {
		getDao().eliminar(context,v);
	}


	public void actualizarHogar(RegistroImpl r) throws SQLException {
		getDao().actualizarHogar(r);
	}


	public String findValorHogarByColumna(Hogar hogar, String columna) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findValorHogarByColumna(c,v,h, columna);
	}


	public HogarEntity findHogarEntityByHogar(Hogar hogar) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findHogarEntityByHogar(c,v,h);
	}
	
	public HogarEntity findHogarEntity(String c, String v, String h) {
		return getDao().findHogarEntityByHogar(c,v,h);
	}


	public void saveOrUpdateHogar(RegistroImpl reg) throws SQLException {
		getDao().saveOrUpdateHogar(reg);		
	}

	public void saveOrUpdateViviendaReemplazo(RegistroImpl reg) throws SQLException {
		getDao().saveOrUpdateViviendaReemplazo(reg);	
	}

	public boolean saveOrUpdate(PersonaPanelEntity p, SQLiteDatabase dbTX) throws SQLException {
		return getDao().saveOrUpdates(p,dbTX);
	}
	
	public boolean saveOrUpdate(Cap100PanelEntity c, SQLiteDatabase dbTX) throws SQLException {
		return getDao().saveOrUpdates(c,dbTX);
	}
	
	public PersonaPanelEntity findPersonaPanel(Cap200Entity miembro) {
		if(miembro==null)
			return null;
		return getDao().findPersonaPanelByCodigoPanel(miembro.p201p);
	}
	
//	public PersonaPanelEntity findPersonaPanelByCap200(String conglomerado,	String vivienda, String p215) {
//		return getDao().findPersonaPanel(conglomerado,vivienda, p215);
//	}

	public List<PersonaPanelEntity> findPersonasPanel(String conglomerado,String vivienda) throws SQLException {
		return getDao().findPersonasPanel(conglomerado,vivienda);
	}

	@SuppressWarnings("unused")
	private List<PersonaPanelEntity> findPersonasPanelNoAsignados(String conglomerado,String vivienda, String hogar) throws SQLException {
		return getDao().findPersonasPanelNoAsignados(conglomerado,vivienda,hogar);
	}

	public List<CategoriaProductoEntity> findCategoriaProductos() {
		return getDao().findCategoriaProductos();
	}
	
	public List<ProductoEntity> findProductosByCategoria(String categoria) {
		return getDao().findProductosByCategoria(categoria);
	}
	
	public List<MascotaEntity> findMascotasByCategoria(String categoria) {
		return getDao().findMascotasByCategoria(categoria);
	}
	
	public ProductoEntity findProductoByCategoriaCodigo(String codigo) {
		return getDao().findProductoByCategoriaCodigo(codigo);
	}
	
	public MascotaEntity findMascotaByCategoriaCodigo(String codigo) {
		return getDao().findMascotaByCategoriaCodigo(codigo);
	}
	
	private void generarCopiaBD(Activity activity) throws IOException { 
		String archivo = copiaBDService.crearNombreCopiaBDAutomatica(activity);
		copiaBDService.generarEnMemoriaInterna(activity,archivo);
		copiaBDService.generarEnSDExterna(activity,archivo);
	}
	
	public void eliminarHogar(Activity activity, Hogar h) throws Exception {
		generarCopiaBD(activity);
		getDao().eliminarHogar(h);
		
		String c = h.getVivienda().getConglomerado().getCodigo();
		String v = h.getVivienda().getCodigo();
		getDao().corregirNroOrdenHogares(c,v);
		corregirNroHogares(c, v);
	}
	
	public void eliminarEnaho04(Activity activity, Cap200Entity miembro) throws SQLException, IOException {
		generarCopiaBD(activity);
		getDao().eliminarEnaho04(miembro);
	}
	
	public void eliminarEnaho02(Activity activity, Cap200Entity miembro) throws SQLException, IOException {
		generarCopiaBD(activity);
		getDao().eliminarEnaho02(miembro);
	}

	public boolean conglomeradoTieneViviendasParaReemplazar(String cong) {
		return getDao().conglomeradoTieneViviendasParaReemplazar(cong);
	}
	
	public PeriodoTrabajo findPeriodoTrabajo(String conglomerado) throws SQLException {
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglomerado);
		PeriodoTrabajo pt = new PeriodoTrabajo();
		pt.anho = Configuracion.nANHO;
		pt.mes = Integer.parseInt(c.mes);
		return pt;
	}


	public SegmentacionService getSegmentacionService() {
		return segmentacionService;
	}


	public void setSegmentacionService(SegmentacionService segmentacionService) {
		this.segmentacionService = segmentacionService;
	}

	public List<HogarEntity> findViviendasReemplazables(String conglomerado) {
		return getDao().findViviendasReemplazables(conglomerado);
	}
	
	public List<HogarReemplazo> findHogarByReemplazo(Context context,String conglomerado,String vivienda) throws SQLException {
		return getDao().findHogarByReemplazo(context,conglomerado,vivienda);
	}
	
	public List<HogarReemplazo> findHogarIsReemplazo(String conglomerado, String vivienda) throws SQLException {
		return getDao().findHogarIsReemplazo(conglomerado, vivienda);
	} 


	public List<HogarEntity> findByVivienda(ViviendaEntity ve) {
		return getDao().findByVivienda(ve.conglome,ve.vivienda);
	}
	
	public List<HogarEntity> findByVivienda(String conglome, String vivienda) {
		return getDao().findByVivienda(conglome,vivienda);
	}
	
//	public List<LOG_CAPTURA_GPS> findCapturaGpsByVivienda(ViviendaEntity ve) {
//		return getDao().findCapturaGpsByVivienda(ve.conglome,ve.vivienda);
//	}
	
	public List<HogarEntity> findHogarOrdenByHogar(Hogar hogar) {
		return getDao().findByVivienda(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo());
	}
	
	public String findHogaByHogarOrden(Hogar hogar, String j) throws SQLException {
		return getDao().findHogaByHogarOrden(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(), j);
	}
	
	public void actualizarHogarOrden(RegistroImpl reg) throws SQLException {
		getDao().actualizarHogarOrden(reg);
	}

	public Enaho01Service getEnaho01Service() {
		return enaho01Service;
	}


	public void setEnaho01Service(Enaho01Service enaho01Service) {
		this.enaho01Service = enaho01Service;
	}
	
	public Integer getResultadoFinalHogarCalculado(Context context, String conglomerado, String vivienda, String hogar) throws SQLException {
		return getDao().getResultadoFinalHogarCalculado(context, conglomerado, vivienda, hogar);
	}

	public List<VisitaEncuestadorEntity> findVisitaEncuestadorEntityByVivienda(ViviendaEntity v) {
		return getDao().findVisitaEncuestadorEntityByVivienda(v);
	}

	public List<VisitaSupervisorEntity> findVisitaSupervisorEntityByVivienda(ViviendaEntity v) {
		return getDao().findVisitaSupervisorEntityByVivienda(v);
	}
	
	public List<LOG_HOGAR_DIGITADOR> findLogHogarDigitador(ViviendaEntity v) {
		return getDao().findLogHogarDigitador(v);
	}
	
	public List<LOG_HOGAR_CAMBIOS> findLogHogarCambios(ViviendaEntity v) {
		return getDao().findLogHogarCambios(v);
	}
	
	public List<LOG_TIEMPOS> findLogTiempos(ViviendaEntity v) {
		return getDao().findLogTiempos(v);
	}	
	
	public List<LOG_TIEMPOS> findLogTiemposIns(String c, String v, String h,String opcion) {
		return getDao().findLogTiemposIns(c,v,h,opcion);
	}

	public Integer getNumeroUltimaVisitaActiva(String c, String v, String h) throws SQLException {
		return getDao().getNumeroUltimaVisitaActiva(c,v,h);
	}

	public List<SupervisionItemHogar> findSupervisionItemsHogar(ViviendaEntity v) {
		return getDao().findSupervisionItemsHogar(v);
	}

	public List<SupervisionCap200> findSupervisionCap200(ViviendaEntity v) {
		return getDao().findSupervisionCap200(v);
	}

	public List<SupervisionItemPersona> findSupervisionItemsPersona(ViviendaEntity v) {
		return getDao().findSupervisionItemsPersona(v);
	}
	
	public List<SupervisionHogarProducto> findSupervisionProductosHogar(ViviendaEntity v) {
		return getDao().findSupervisionProductosHogar(v);
	}
	
	public List<SupervisionHogarAnexo601> findSupervisionAnexos601Hogar(ViviendaEntity v) {
		return getDao().findSupervisionAnexos601Hogar(v);
	}

	public List<RelacionPrecioEntity> findPrecios(String odei,String mes,String periodo, String conglomerado) throws SQLException {
		List<RelacionPrecioEntity> lista = getDao().findPrecios(odei,mes,periodo,conglomerado);
		return lista;
	}

	public List<RelacionPrecioEntity> findPreciosHogar(String odei,String conglome,String vivienda, String hogar) throws SQLException {
		List<RelacionPrecioEntity> lista = getDao().findPreciosHogar(odei,conglome,vivienda,hogar);
		return lista;
	}

	public ViviendaReemplazoEntity findViviendaReemplazoEntity(String c, String v) {
		return getDao().findViviendaReemplazoEntity(c,v);
	}
	
	public HogarEntity findHogarEntityCompletoIncompletoByVivienda(String c, String v) {
		return getDao().findHogarEntityCompletoIncompletoByVivienda(c, v);
	}
	
	public ViviendaReemplazoEntity findViviendaReemplazoEntityByVivienda(String c, String v) {
		return getDao().findViviendaReemplazoEntityByVivienda(c, v);
	}	

	public List<VisitaEncuestadorEntity> findVisitasEncuestadorsinDatosObligatorios() throws SQLException {
		return getDao().findVisitasEncuestadorsinDatosObligatorios();
	}
	
	public List<VisitaEncuestadorEntity> findVisitasCompletas(String c, String v) throws SQLException {
		return getDao().findVisitasCompleta(c,v);
	}
	
	public List<VisitaEncuestadorEntity> findVisitasEncuestadorsinDatosObligatorios(String c, String v) throws SQLException {
		return getDao().findVisitasEncuestadorsinDatosObligatorios(c,v);
	}
	
//	public void saveorupdateCaptura(RegistroImpl registro) throws SQLException {
//		getDao().saveorupdateCaptura(registro);
//	}
	
	public List<CoberturaP110> findCoberturaP110(String conglomerado) throws SQLException {
		return getDao().findCoberturaP110(conglomerado);
	}
	
	
	
	///////////////////////////////////////////////////////////////////////////////////
	//PERIODO DE RECUPERACIONES
	//RE Periodos de Referencia para las viviendas que se recuperan en un mes diferente al que fue programado.msg
	
	public final String getFechaReferenciaParaRecuperacionesString(Context context, Hogar hogar) throws SQLException, ParseException, JSONException {
		return FechaCapituloUtil.getFechaString(getFechaReferenciaParaRecuperaciones(context,hogar));
	}
	
	public final Date getFechaReferenciaParaRecuperaciones(Context context, Hogar hogar) throws SQLException, ParseException, JSONException {
		return getFechaReferenciaParaRecuperaciones(
				context,
				hogar.getVivienda().getConglomerado().getCodigo(),				
				hogar.getVivienda().getCodigo(),
				hogar.getCodigoString()
				);
	}
	
	//Para #recuperaciones
	public final Date getFechaReferenciaParaRecuperaciones(Context context, String conglome, String vivienda, String hogar) throws SQLException, ParseException, JSONException {
		
		Date hoy = new Date();
		
//		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(conglome);
		
		boolean seDebeConsiderarFechaActual = true;
		if(EnahoUtil.aplicarCuestionarioCovidReducido(context, conglome, vivienda)) {			
//			if(hoy.after(DateUtil.StringToDate("01/05/2020")) && hoy.before(DateUtil.StringToDate("08/05/2020")) ) {
//				seDebeConsiderarFechaActual = false;
//			}			
//			int mes = StringUtil.StringtoInt(c.mes);
//			if(Configuracion.nANHO==2020 && mes==4) {
//				seDebeConsiderarFechaActual = false;
//			}
		}
		
		//REGLA1: Si esta dentro de mes programado o hasta el 6 del mes siguiente
		if(fechaEstaDentroMesProgramado(hoy, conglome) && seDebeConsiderarFechaActual) {//Se considera: NO ES RECUPERACION
			return hoy;
		}
		else {//Se considera: ES RECUPERACION
			List<VisitaEncuestadorEntity> lista = getDao().findVisitasEncuestadorOrdenAscendente(conglome,vivienda,hogar);
			
			//REGLA2: Busca primera visita con resultado 2 trabajada dentro del mes programado
			for(VisitaEncuestadorEntity v : lista) {				
				if(v.fecha_entre!=null && v.horaini_entre!=null) {					
					if("2".equals(v.resultado)) {
						String fecha = v.fecha_entre.trim()+" "+v.horaini_entre.trim()+":00"; 
						Date dFecha = FechaCapituloUtil.getFecha(fecha);
						if(fechaEstaDentroMesProgramado(dFecha, conglome)) {
							return dFecha;
						}
					}
				}
			}
			
			//REGLA3: Sino retorna la primera visita en general
			for(VisitaEncuestadorEntity v : lista) {				
				if(v.fecha_entre!=null && v.horaini_entre!=null) {
					String fecha = v.fecha_entre.trim()+" "+v.horaini_entre.trim()+":00"; 
					Date dFecha = FechaCapituloUtil.getFecha(fecha);
					return dFecha;
				}
			}
			
			if(EnahoUtil.aplicarSubsistemaSupervision(context)) {
				List<VisitaSupervisorEntity> lista2 = getDao().findVisitasSupervisorOrdenAscendiente(conglome,vivienda,hogar);
				for(VisitaSupervisorEntity v : lista2) {				
					if(v.fecha_entre!=null && v.horaini_entre!=null) {
						String fecha = v.fecha_entre.trim()+" "+v.horaini_entre.trim()+":00"; 
						Date dFecha = FechaCapituloUtil.getFecha(fecha);
						return dFecha;
					}
				}
			}
			
			return null;
		}
		
		
	}
	
	public boolean fechaEstaDentroMesProgramado(Date fecha, String conglome) throws SQLException, ParseException {
		ConglomeradoEntity e = segmentacionService.findConglomeradoEntity(conglome);
		String fechaFinMesProgramado;
		
		final int diaFinalSiguienteMes = 6;
		
		int nMes = Integer.parseInt(e.mes);
		String dia = NumberUtil.intToString(diaFinalSiguienteMes+1, 2);
		String mes;
		String anho;
		if(nMes==12) {
			mes = "01";
			anho = (Integer.parseInt(e.anho)+1)+"";
		}
		else {
			 mes = NumberUtil.intToString(nMes+1, 2);
			 anho = e.anho;
		}
		
		fechaFinMesProgramado = dia+"/"+mes+"/"+anho;		
		Date fFinMes = DateUtil.StringToDate(fechaFinMesProgramado, "dd/MM/yyyy");
		return fecha.compareTo(fFinMes) < 0;
	}
	//////////////////////////////////////////////////////////////////////////

	public CopiaBDService getCopiaBDService() {
		return copiaBDService;
	}

	public void setCopiaBDService(CopiaBDService copiaBDService) {
		this.copiaBDService = copiaBDService;
	}

	public String validarSiHayVisitaIniciada(String conglome,String vivienda,String hogar) throws Exception {	
		return getDao().validarSiHayVisitaIniciada(conglome,vivienda,hogar);
	}



	public List<CategoriaProductoEntity> findProductosP601_R2ParaSeleccionar(Hogar hogar) {
		List<CategoriaProductoEntity> lista = new ArrayList<CategoriaProductoEntity>();
		List<CategoriaProductoEntity> seleccionados = findProductosP601_R2Seleccionados(hogar);
		List<CategoriaProductoEntity> categorias = findCategoriaProductos();
		for(CategoriaProductoEntity c : categorias) {
			if(seleccionados.contains(c))
				continue;
			lista.add(c);
		}		
		return lista;
	}
	
	
	public List<CategoriaProductoEntity> findProductosP601_R2Seleccionados(Hogar hogar) {
		List<CategoriaProductoEntity> lista1 = new ArrayList<CategoriaProductoEntity>();
		List<Enaho01OtrosHogarEntity> lista = enaho01Service.findOtrosHogarEntity(hogar,"P601_R2");
		for(Enaho01OtrosHogarEntity oe : lista) {
			CategoriaProductoEntity c = new CategoriaProductoEntity();
			c.codigo = oe.ocurrencia.trim();
			c.descripcion = oe.descripcion;
			lista1.add(c);
		}		
		return lista1;
	}

	public List<Cap130Entity> findCap130Entity(ViviendaEntity v) {
		return getDao().findCap130Entity(v);
	}

	@SuppressLint("DefaultLocale")
	public RegistroImpl guardarLogTiempo(Hogar hogar, String codperso, Map<String,String> map_clave, String fragmento) throws SQLException {		
		return getDao().guardarLogTiempo(hogar,codperso,map_clave,fragmento);
	}
    
	/**INICIO INSEGURIDAD ALIMENTARIA*/
	public void saveOrUpdateInseguridad1(Hogar hogar, String codperso, Map<String,String> map_clave, String fragmento,String fecha) 
			throws SQLException {
		getDao().saveOrUpdateInseguridad1(hogar,codperso,map_clave,fragmento,fecha);
	}
	
	public void saveOrUpdateInseguridad2(Hogar hogar,String codperso,String fragment,String fecha)
			throws SQLException {
		getDao().saveOrUpdateInseguridad2(hogar,codperso,fragment,fecha);
	}
	/**FIN INSEGURIDAD ALIMENTARIA*/

	public void guadarLogTiempo(RegistroImpl reg) throws SQLException {
		getDao().guardarLogTiempo(reg,null);
	}

	public void guardarLogTiempo(RegistroImpl reg, Map<String,String> map_clave) throws SQLException {
		getDao().guardarLogTiempo(reg,map_clave);
	}
	
	public void saveOrUpdateAlert(String conglome,String vivienda) throws SQLException {
		getDao().saveOrUpdateAlert(conglome, vivienda);
	}
	
	public void saveOrUpdateAlert2(String conglome,String vivienda) throws SQLException {
		getDao().saveOrUpdateAlert2(conglome,vivienda);		
	}
	
	
}
