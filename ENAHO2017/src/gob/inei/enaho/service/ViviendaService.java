package gob.inei.enaho.service;

import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dao.ViviendaDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.domain.ubicacion.ViviendaMarco;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.IncentivoEntity;
import gob.inei.enaho.model.entity.IntercambioViviendasEntity;
import gob.inei.enaho.model.entity.UbicacionUsuario;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import rmdl.util.libs.json.JSONObjectDecorator;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import util.StringUtil;
import util.android.sqlite.OnSaveOrUpdateListener;
import util.form.respuesta.RegistroImpl;
import android.app.Activity;
import android.content.Context;
import android.support.v4.app.FragmentActivity;

public class ViviendaService 
extends AbstractService<ViviendaDao> {
		
	private HogarService hogarService;
	private Enaho01Service enaho01Service;
	private Enaho01AService enaho01AService;
	private MarcoService marcoService;
	private SegmentacionService segmentacionService; 
	private CopiaBDService copiaBDService;


	public ViviendaEntity findViviendaConDireccion(String conglomerado, String vivienda) {
		return getDao().findViviendaConDireccion(conglomerado, vivienda);
	}
	
	public ViviendaEntity findVivienda(String conglomerado, String vivienda) throws SQLException {
		ViviendaEntity v = getDao().findVivienda(conglomerado,vivienda);
//		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglomerado);
//		v.anho = c.anho;
		return v;
	}
		
	
	public List<IntercambioViviendasEntity> findIntercambioViviendas(String conglome, String vivienda) {
		return getDao().findIntercambioViviendas(conglome,vivienda);
	}
	
	public List<IncentivoEntity> findIncentivos(String conglome, String vivienda) {
		return getDao().findIncentivos(conglome,vivienda);
	}
	
	public void intercambioViviendasCampo(Context context,String viv,String conglome,String antviv) throws SQLException { 
		getDao().intercambioViviendasCampo(context,viv, conglome, antviv);
	}
	
	public List<ViviendaEntity> findViviendasCampoParaTraslado(String conglomerado) throws SQLException { 
		return getDao().findViviendasCampoParaTraslado(conglomerado);
	}
	
	public boolean viviendaFueEntrevistadaAnhoPasado(Vivienda viv) throws SQLException {
		return getDao().viviendaFueEntrevistadaAnhoPasado(viv);
	}
	
	public Integer findNroHogaresFromTablaVivienda(String conglomerado, String vivienda) throws SQLException {
		return getDao().findNroHogaresFromTablaVivienda(conglomerado, vivienda);
	}
	
	//Se inicializa copiando data de Vivienda_Marco a Vivienda
	public void aperturarVivienda(Context context, String conglomerado, String vivienda) throws SQLException {	
		
		ViviendaEntity v = new ViviendaEntity();
		v.conglome = conglomerado;
		v.vivienda = vivienda;
								
		ViviendaMarcoEntity vm = marcoService.getViviendaMarco(conglomerado,vivienda);
		
		v.esreemplazo = "2";
		
		if(vm!=null) {			
			ViviendaMarco vmDomain = new ViviendaMarco();
			vmDomain.setTipoVivienda(vm.tipovivienda);
			
			if(vmDomain.isReemplazo())
				v.esreemplazo = "1";			
						
			v.nrovivienda = vm.nrovivienda;
			v.tipovivienda = vm.tipovivienda;
			v.codccpp = vm.codccpp;
			v.nomccpp = vm.nomccpp;
			v.manzana = vm.manzana;
			v.catvia = vm.catvia;
			v.nombrevia = vm.nombrevia;
			v.puerta = vm.puerta;
			v.nroblock = vm.nroblock;
			v.interior = vm.interior;
			v.piso = vm.piso;
			v.mz = vm.mz;
			v.lote = vm.lote;
			v.km = vm.km;	
		}
		
		JSONObject obj = new JSONObject();					     
        try {
			obj.put("cuestionario", EnahoUtil.aplicarCuestionario(context, conglomerado, vivienda).ordinal());
		} catch (JSONException e) {
			throw new SQLException(e);
		}
        v.movil = obj.toString();
				
		this.getDao().guardarViviendaSiNoExiste(v);
	}
		

	public MarcoService getMarcoService() {
		return marcoService;
	}

	public void setMarcoService(MarcoService marcoService) {
		this.marcoService = marcoService;
	}

	public void saveOrUpdate(RegistroImpl reg) throws SQLException {
		this.getDao().saveOrUpdate(reg);		
	}
	
	public void saveOrUpdate(RegistroImpl reg, OnSaveOrUpdateListener onSaveOrUpdateListener) throws SQLException {
		this.getDao().saveOrUpdate(reg,onSaveOrUpdateListener);
	}
	
	public void saveOrUpdateIncentivo(RegistroImpl reg) throws SQLException {
		this.getDao().saveOrUpdateIncentivo(reg);		
	}

	public void setearNumeroHogares(Vivienda v) throws SQLException {
		String conglomerado = v.getConglomerado().getCodigo();
		String vivienda = v.getCodigo();
				
		Integer n = findNroHogaresFromTablaVivienda(conglomerado, vivienda);
		v.setNroHogares(n!=null? n+"" : null);
	}

	public List<HogarEntity> findViviendasReemplazables(String conglomerado) {		
		return hogarService.findViviendasReemplazables(conglomerado);
	}	
	

	public HogarService getHogarService() {
		return hogarService;
	}

	public void setHogarService(HogarService hogarService) {
		this.hogarService = hogarService;
	}

	public List<ViviendaEntity> findViviendas() {
		return getDao().findViviendas();
	}
	
	public List<ViviendaEntity> findViviendas(String odei, String mes, String periodo, String conglomerado) throws SQLException {		
		return getDao().findViviendas(odei, mes, periodo, conglomerado);
	}
	
	public ViviendaEntity findVivienda(Hogar hogar) {
		return getDao().findVivienda(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo());
	}
	
	public ViviendaEntity findViviendaByNroVivienda(String conglomerado, String vivienda) {
		return getDao().findViviendaByNroVivienda(conglomerado, vivienda);
	}
	
	public List<ViviendaMarcoEntity> findViviendasSinReemplazo(String c) throws SQLException {
		return getDao().findViviendasSinReemplazo(c);
	}
	
	public void eliminarVivienda(Activity activity, ViviendaEntity vivienda) throws Exception {
		String archivo = copiaBDService.crearNombreCopiaBDAutomatica(activity);
		copiaBDService.generarEnMemoriaInterna(activity,archivo);
		copiaBDService.generarEnSDExterna(activity,archivo);
		getDao().eliminarVivienda(vivienda);
	}
	
	public SegmentacionService getSegmentacionService() {
		return segmentacionService;
	}

	public void setSegmentacionService(SegmentacionService segmentacionService) {
		this.segmentacionService = segmentacionService;
	}

	public CopiaBDService getCopiaBDService() {
		return copiaBDService;
	}

	public void setCopiaBDService(CopiaBDService copiaBDService) {
		this.copiaBDService = copiaBDService;
	}

	public IncentivoEntity findIncentivoEntity(String conglomerado,	String vivienda) {
		return getDao().findIncentivoEntity(conglomerado,vivienda);
	}
	
	public List<IncentivoEntity> findIncentivos() {
		return getDao().findIncentivos();
	}

	public void cerrarVisitasNoCerradas() throws SQLException, ParseException {
		getDao().cerrarVisitasNoCerradas();
	}

	public String guardarDataInicialReentrevista(FragmentActivity activity, String conglomerado, String vivienda,
			JSONObject json) throws SQLException, JSONException {
		aperturarVivienda(activity,conglomerado, vivienda);
		JSONArray jh = new JSONArray(json.getString("chogar"));
		if(jh.length()==0)
			return "No existen datos para vivienda "+conglomerado+"-"+vivienda;
		for(int i=0; i<jh.length(); i++) {
			JSONObject j = new JSONObject(jh.getString(i));
			JSONObjectDecorator jd = new JSONObjectDecorator(j);
			{
			RegistroImpl reg = new RegistroImpl();
			//reg.agregar("ANHO", j.getString("ANHO"));
			reg.agregar("CONGLOME", j.getString("CONGLOME"));
			reg.agregar("VIVIENDA", j.getString("VIVIENDA"));
			reg.agregar("HOGAR", j.getString("HOGAR"));
			reg.agregar("HOGAR_ORDEN", jd.getString("HOGAR_ORDEN",null));
			reg.agregar("NOMBRE_JEFE", jd.getString("NOMBRE_JEFE",null));
			reg.agregar("APELLIDO_JEFE", jd.getString("APELLIDO_JEFE",null));
			reg.agregar("APELLIDO2_JEFE", jd.getString("APELLIDO2_JEFE",null));
			hogarService.saveOrUpdateHogar(reg);
			}
			
			{
			RegistroImpl reg = new RegistroImpl();
			//reg.agregar("ANHO", j.getString("ANHO"));
			reg.agregar("CONGLOME", j.getString("CONGLOME"));
			reg.agregar("VIVIENDA", j.getString("VIVIENDA"));
			reg.agregar("HOGAR", j.getString("HOGAR"));
			reg.agregar("FECHA100", jd.getString("FECHA100",null));
			reg.agregar("FECHA200", jd.getString("FECHA200",null));
			reg.agregar("FECHA700", jd.getString("FECHA700",null));
			reg.agregar("FECHA700A", jd.getString("FECHA700A",null));
			reg.agregar("FECHA800", jd.getString("FECHA800",null));
			enaho01Service.guardarFechaVisita(reg,false);
			}
			
		}
		
		JSONArray jh1 = new JSONArray(json.getString("c200"));
		for(int i=0; i<jh1.length(); i++) {
			JSONObject j = new JSONObject(jh1.getString(i));
			JSONObjectDecorator jd = new JSONObjectDecorator(j) ;
			{
			RegistroImpl reg = new RegistroImpl();
			//reg.agregar("ANHO", j.getString("ANHO"));
			reg.agregar("CONGLOME", j.getString("CONGLOME"));
			reg.agregar("VIVIENDA", j.getString("VIVIENDA"));
			reg.agregar("HOGAR", j.getString("HOGAR"));
			reg.agregar("P201", j.getString("P201"));
			reg.agregar("P201_ORDEN", j.getString("P201_ORDEN"));
			reg.agregar("P201P", jd.getString("P201P",null));
			reg.agregar("P202A", StringUtil.trim(jd.getString("P202A",null)));
			reg.agregar("P202B", StringUtil.trim(jd.getString("P202B",null)));
			reg.agregar("P202C", StringUtil.trim(jd.getString("P202C",null)));
			reg.agregar("P203", jd.getString("P203",null));
			reg.agregar("P207", jd.getString("P207",null));
			reg.agregar("P208A", jd.getString("P208A",null));
			reg.agregar("P208B", jd.getString("P208B",null));
			enaho01Service.guardarCap200(reg, false);
			}
			
			{
			RegistroImpl reg = new RegistroImpl();
			//reg.agregar("ANHO", j.getString("ANHO"));
			reg.agregar("CONGLOME", j.getString("CONGLOME"));
			reg.agregar("VIVIENDA", j.getString("VIVIENDA"));
			reg.agregar("HOGAR", j.getString("HOGAR"));
			reg.agregar("CODPERSO", j.getString("P201"));
			reg.agregar("FECHA300", jd.getString("FECHA300",null));
			enaho01AService.guardarCap300(reg,false);
			}
			
			{
			RegistroImpl reg = new RegistroImpl();
			//reg.agregar("ANHO", j.getString("ANHO"));
			reg.agregar("CONGLOME", j.getString("CONGLOME"));
			reg.agregar("VIVIENDA", j.getString("VIVIENDA"));
			reg.agregar("HOGAR", j.getString("HOGAR"));
			reg.agregar("CODPERSO", j.getString("P201"));
			reg.agregar("FECHA400", jd.getString("FECHA400",null));
			enaho01AService.guardarCap400(reg,false);
			}
			
			{
			RegistroImpl reg = new RegistroImpl();
			//reg.agregar("ANHO", j.getString("ANHO"));
			reg.agregar("CONGLOME", j.getString("CONGLOME"));
			reg.agregar("VIVIENDA", j.getString("VIVIENDA"));
			reg.agregar("HOGAR", j.getString("HOGAR"));
			reg.agregar("CODPERSO", j.getString("P201"));
			reg.agregar("FECHA500", jd.getString("FECHA500",null));
			enaho01AService.guardarCap500(reg,false);
			}
			
		}
		
		return "Vivienda "+conglomerado+"-"+vivienda+" importada del servidor";
	}
	
	public void saveLocationUser(RegistroImpl reg) {
		try {
			marcoService.saveOrUpdateUbicacion(reg);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void updateLocationUser(String usuario,String fecha) {
		try {
			marcoService.updateUbicacionUsuario(usuario,fecha);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public List<UbicacionUsuario> getListPointsNoEnviados(String usuario) {
		 List<UbicacionUsuario> lista = new ArrayList<UbicacionUsuario>();	
			try {
				lista = marcoService.getListPointNoEnviados(usuario);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
         return lista;
	}
	
	
	

	public Enaho01Service getEnaho01Service() {
		return enaho01Service;
	}

	public void setEnaho01Service(Enaho01Service enaho01Service) {
		this.enaho01Service = enaho01Service;
	}

	public Enaho01AService getEnaho01AService() {
		return enaho01AService;
	}

	public void setEnaho01AService(Enaho01AService enaho01aService) {
		enaho01AService = enaho01aService;
	}

}
