package gob.inei.enaho.service;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONException;

import android.content.Context;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.reporte.ReporteCap601;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.AnexoMascotaEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900A;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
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
import gob.inei.enaho.model.entity.HogarEntity;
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
import util.NumberUtil;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;

public class Enaho01Service 
extends AbstractService<Enaho01Dao> {
	
	private SegmentacionService segmentacionService;
	private HogarService hogarService;
	private ViviendaService viviendaService;
	private Enaho01AService enaho01AService;
	
	public List<TelefonoEntity> findTelefonos(ViviendaEntity v) {
		return getDao().findTelefonos(v);
	}
	
	public List<TelefonoEntity> findTelefonos(Cap200Entity cap200, int cap) {
		return getDao().findTelefonos(cap200,cap);
	}
	
	public void guardarTelefono(Cap200Entity miembro, int cap, String telefono) throws SQLException {
		int ord = getDao().getUltimoOrdenTelefono(miembro);
		getDao().guardarTelefono(miembro,ord+1,cap,telefono);
	}
	
	public void guardarTelefono(Cap200Entity miembro, int orden, int cap, String telefono) throws SQLException {
		getDao().guardarTelefono(miembro,orden,cap,telefono);
	}
	
	public boolean isCompletoAperturaHogar(Hogar hogar) throws SQLException {
		if(hogar==null || hogar.getCodigo()==null)
			return false;
		String completo = hogarService.findValorHogarByColumna(hogar, "COMPLETO");
		return completo!=null && completo.equals("1");
	}
	
	public boolean isCompletoCap100(Hogar hogar) {
		if(hogar==null || hogar.getCodigo()==null)
			return false;
		Cap100Entity c100 = findCap100EntityByHogar(hogar);
		return c100!=null && c100.completo!=null && c100.completo.equals("1");
	}
	
	public boolean isCompletoCap100Agua(Hogar hogar) {
		if(hogar==null || hogar.getCodigo()==null)
			return false;
		Cap100BAguaSeguraEntity c100Agua = findCap100AguaSeguraByHogar(hogar);
		return c100Agua!=null && c100Agua.completo!=null && c100Agua.completo.equals("1");
	}
	
	public boolean isCompletoCapMigracion(Hogar hogar) {
		if(hogar==null || hogar.getCodigo()==null)
			return false;
		CAMPOMIGRACION c = findCapMigracion(hogar);
		return c!=null && "1".equals(c.completo);
	}
	
	public boolean isCompletoCap200(Hogar hogar) {
		if(hogar==null || hogar.getCodigo()==null)
			return false;
		
		List<Cap200Entity> lista = findCap200ByHogar(hogar);
		
		if(lista.isEmpty())
			return false;
		
		for(Cap200Entity c : lista) {
			if(!(c.completo!=null && c.completo.equals("1"))) {
				return false;
			}			
		}
		
		return true;
	}
	
	public boolean isCompletoCap200(String c, String v, String h) {
		if(c==null || v==null || h==null)
			return false;		
		List<Cap200Entity> lista = findCap200ByHogarEntity(c, v, h);
		if(lista.isEmpty())
			return false;
		for(Cap200Entity cap : lista) {
			if(!(cap.completo!=null && cap.completo.equals("1"))) {
				return false;
			}			
		}
		return true;
	}

	public boolean isCompletoCap600(Hogar hogar) {
		if(hogar==null || hogar.getCodigo()==null)
			return false;
		
		Cap600Entity c = findCap600Entity(hogar);
		return c!=null && c.completo!=null && c.completo.equals("1"); 
	}
	
	public void actualizarP201P_p215_216(Cap200Entity miembro, PersonaPanelEntity personaSeleccionada, boolean usarPersonaPanelAlmacenada) throws SQLException {
		//Linea 422 de Modulo_200_9B
		//String c216 = r.getValorString("P216");
		//int n216 = c216!=null ? Integer.parseInt(c216) : 0;
		
		if(usarPersonaPanelAlmacenada) {
			if(personaSeleccionada==null) {
				//Para el caso que se modifica un jefe panel ya creado
	//			Cap200Entity cap200 = findCap200Entity(he.conglome, he.vivienda, he.hogar, p201_orden);
	//			if(cap200!=null)			
				personaSeleccionada = hogarService.findPersonaPanel(miembro);
			}
		}
		
		Conglomerado cong = segmentacionService.findConglomeradoById(miembro.conglome);
		boolean esPanel = cong.isPanel();
		
		miembro.p215 = null;
		miembro.p216 = null;		
		if(personaSeleccionada!=null && personaSeleccionada.p201!=null) {
			if(esPanel) {
				miembro.p215 = personaSeleccionada.p201;
				miembro.p216 = "0";
			}			 
			//miembro.p201p = personaSeleccionada.codpanel.substring(0,13) + miembro.p201_orden;
			miembro.p201p = personaSeleccionada.codpanel;
		}
		else {
			if(esPanel) {
				miembro.p215 = null;//o "00"
				miembro.p216 = "1";
			}
			
			String c201_orden = NumberUtil.intStringToString(miembro.p201_orden, 2);
			HogarEntity he = hogarService.findHogarEntity(miembro.conglome, miembro.vivienda, miembro.hogar);					
			String h_orden = he.hogar_orden;		
			int nh = viviendaService.findNroHogaresFromTablaVivienda(miembro.conglome, miembro.vivienda);				
			String hogar_panel = h_orden+nh;
			
			miembro.p201p = Configuracion.nANHO + miembro.conglome + miembro.vivienda + hogar_panel + c201_orden;
		}

	}
	
	public void actualizarP201P_p215_216_insertar(Cap200Entity miembro, PersonaPanelEntity personaSeleccionada, boolean usarPersonaPanelAlmacenada) throws SQLException {
		//Linea 422 de Modulo_200_9B
		//String c216 = r.getValorString("P216");
		//int n216 = c216!=null ? Integer.parseInt(c216) : 0;
		
		if(usarPersonaPanelAlmacenada) {
			if(personaSeleccionada==null) {
				//Para el caso que se modifica un jefe panel ya creado
	//			Cap200Entity cap200 = findCap200Entity(he.conglome, he.vivienda, he.hogar, p201_orden);
	//			if(cap200!=null)			
				personaSeleccionada = hogarService.findPersonaPanel(miembro);
			}
		}
		
		Conglomerado cong = segmentacionService.findConglomeradoById(miembro.conglome);
		boolean esPanel = cong.isPanel();
		
		miembro.p215 = null;
		miembro.p216 = null;		
		if(personaSeleccionada!=null && personaSeleccionada.p201!=null) {
			if(esPanel) {
				miembro.p215 = personaSeleccionada.p201;
				miembro.p216 = "0";
			}
			//String codigo =  personaSeleccionada.codpanel.substring(0, 13) ;			
			miembro.p201p = personaSeleccionada.codpanel;
		}
		else {
			if(esPanel) {
				miembro.p215 = null;//o "00"
				miembro.p216 = "1";
			}			
			//String c201_orden = NumberUtil.intStringToString(String.valueOf(Integer.valueOf(miembro.p201_orden)+1), 2);
			HogarEntity he = hogarService.findHogarEntity(miembro.conglome, miembro.vivienda, miembro.hogar);					
			String h_orden = he.hogar_orden;		
			int nh = viviendaService.findNroHogaresFromTablaVivienda(miembro.conglome, miembro.vivienda);				
			String hogar_panel = h_orden+nh;			
			miembro.p201p = Configuracion.nANHO + miembro.conglome + miembro.vivienda + hogar_panel + miembro.p201_orden;
		}		
	}
	
//	public String getP201P__(RegistroImpl r) throws SQLException {
//		Cap200Entity miembro = new Cap200Entity();		
//		miembro.conglome = r.getValorString("CONGLOME");
//		miembro.vivienda = r.getValorString("VIVIENDA");
//		miembro.p215 = r.getValorString("P215");
//		miembro.p201_orden = r.getValorString("P201_ORDEN");
//		miembro.hogar = r.getValorString("HOGAR");
//		return getP201P(miembro);
//	}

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
	
	public void eliminarOtrosHogar(Hogar hogar, String pregunta, String ocurrencia) throws SQLException {
		getDao().eliminarOtrosHogar(hogar,pregunta,ocurrencia);
	}
	
	public void limpiarOtrosHogar(Cap200Entity miembro) throws Exception{
		getDao().limpiarOtrosHogar(miembro);
	}
	

	public String findDescripcionOtrosHogarById(Hogar hogar, String pregunta, String ocurrencia) throws SQLException {
		return getDao().findDescripcionOtrosHogarById(hogar, pregunta, ocurrencia);
	}

	public void guardarCap100(RegistroImpl reg) throws SQLException {		
		getDao().guardarCap100(reg);
	}

	public RegistroImpl findCap100ByHogar(Hogar hogar, List<String> columnas) throws SQLException {
		return getDao().findCap100ByHogar(hogar,columnas);
	}
	
	public RegistroImpl findCap100AByHogar(Hogar hogar, String p117, List<String> columnas) throws SQLException {
		return getDao().findCap100AByHogar(hogar,p117,columnas);
	}
	
	public List<Cap100AEntity> findCap100AByHogar(Hogar hogar) throws SQLException {
		return getDao().findCap100AByHogar(hogar);
	}

	public String findValorCap100AByColumna(Hogar hogar, String p117, String columna) throws SQLException {
		return getDao().findValorCap100AByColumna(hogar,p117,columna);
	}
	
	public String findCap100ValorByColumna(Hogar hogar, String columna) throws SQLException {
		List<String> columnas = new ArrayList<String>();
		columnas.add(columna);		
		RegistroImpl r = getDao().findCap100ByHogar(hogar,columnas);
		return r.getValorString(columna);
	}
	
	public String findCap100ValorByColumna(String conglomerado, String vivienda, String hogar, String columna) throws SQLException {
		List<String> columnas = new ArrayList<String>();
		columnas.add(columna);		
		RegistroImpl r = getDao().findCap100ByHogar(conglomerado, vivienda,hogar,columnas);
		return r.getValorString(columna);
	}

	public void guardarCap100A(RegistroImpl reg) throws SQLException {
		getDao().guardarCap100A(reg);
	}

	public Cap100Entity findCap100EntityByHogar(Hogar hogar) {
		return getDao().findCap100EntityByHogar(hogar);
	}
	
	public Cap130Entity findCap130EntityByHogar(Hogar hogar) {
		return getDao().findCap130EntityByHogar(hogar);
	}

	public List<Cap200Entity> findCap200ByHogar(Hogar hogar) {
		return getDao().findCap200EntityByHogar(hogar,false);
	}
	
	/**INSEGURIDAD*/
	public List<Cap200Entity> findCap200InformanteByHogar(String conglomerado, String vivienda) {
		return getDao().findCap200InformanteEntity(conglomerado, vivienda);
	}
	
	public List<Cap200Entity> getPersonaInformanteCap200(String conglomerado,String vivienda,String hogar) throws SQLException {
		return getDao().getPersonaInformanteCap200(conglomerado, vivienda,hogar);
	}
	/**/
	
	public List<Cap200Entity> findCap200Entity() throws SQLException {
		return getDao().findCap200Entity();
	}
	
	public List<Cap200Entity> findCap200ByConglome(String conglome) throws SQLException {
		return getDao().findCap200EntityByConglome(conglome);
	}
	
	public List<Cap200Entity> findCap200ByHogarEntity(String c, String v, String h) {
		return getDao().findCap200byHogarEntity(c,v,h);
	}
	
	public List<Cap200Entity> findCap200EntitySoloMiembrosHogar(Hogar hogar) {
		return getDao().findCap200EntitySoloMiembrosHogar(hogar);
	}
	
	public List<Cap200Entity> findCap200EntitySoloMiembrosHogar(String conglomerado, String vivienda, String hogar) {
		return getDao().findCap200Entity(conglomerado, vivienda, hogar);
	}
	
	public List<Cap200Entity> findCap200Entity(String conglomerado, String vivienda) throws SQLException {
		return getDao().findCap200Entity(conglomerado, vivienda);
	}
		
	public List<Cap200Entity> findCap200Entity(String conglomerado, String vivienda, String hogar) {
		return getDao().findCap200Entity(conglomerado, vivienda, hogar);
	}
	
	public List<Cap200Entity> findCap200ByHogarExcepto(Hogar hogar, Cap200Entity cap200) {
		return getDao().findCap200ByHogarExcepto(hogar,cap200);
	}
	
	public List<Cap200Entity> findCap200Menores14ParaCap602ByHogar(Hogar hogar) {
		return getDao().findCap200Menores14ParaCap602ByHogar(hogar);
	}
	
	public List<Cap200Entity> findCap200Menores14ParaCap604ByHogar(Hogar hogar) {
		return getDao().findCap200Menores14ParaCap604ByHogar(hogar);
	}
	
	public List<Cap200Entity> findCap200Menores12ParaCap607ByHogar(Hogar hogar) {
		return getDao().findCap200Menores12ParaCap607ByHogar(hogar);
	}
	
	public final void crearModificarJefeHogar(Hogar hogar, PersonaPanelEntity p, Context context) throws SQLException {
		Cap200Entity jefe = findJefeHogar(hogar);		
		
		RegistroImpl r = new RegistroImpl();
		HogarEntity he = hogarService.findHogarEntityByHogar(hogar);
		r.agregar("CONGLOME", he.conglome);
		r.agregar("VIVIENDA", he.vivienda);
		r.agregar("HOGAR", he.hogar);		
				
		r.agregar("P202A", he.nombre_jefe);
		r.agregar("P202B", he.apellido_jefe);
		r.agregar("P202C", he.apellido2_jefe);
		
		if(jefe==null) {			
			jefe = new Cap200Entity();
			jefe.p201 = "01";
			jefe.p201_orden = "01";
			
			jefe.conglome = he.conglome;
			jefe.vivienda = he.vivienda;
			jefe.hogar = he.hogar;
			
			r.agregar("P203", "1");
			
			//1. Yamile: En la identificacion de nucleos, el hecho de que la primera persona este identificada con el nucleo 1,  ya que se obvia identificar bien a que nucleo va a prtenecer	El núcleo de la primera persona debería estar en blanco para que el encuestador lo ponga
			//2. SE DESCARTÓ 1.
			
			if(!EnahoUtil.aplicarSubsistemaReentrevista(context)) {
				r.agregar("P203A","1");			
				r.agregar("P203B","1");
			}
		}
		
		
		actualizarP201P_p215_216(jefe, p, true);				
		
		r.agregar("P215",jefe.p215);
		r.agregar("P216",jefe.p216);
		r.agregar("P201P", jefe.p201p);
		
		r.agregar("P201", jefe.p201);
		r.agregar("P201_ORDEN", jefe.p201_orden);
		
		guardarCap200(r,false);		
		
	}
	
	public Cap200Entity findCap200Entity(String conglomerado, String vivienda, String hogar, String p201) {
		return getDao().findCap200Entity(conglomerado, vivienda, hogar, p201);
	}
	
	public Cap200Entity findCap200EntityByOrden(String conglomerado,String vivienda, String hogar, String nroOrden) {
		return getDao().findCap200EntityByOrden(conglomerado,vivienda,hogar,nroOrden);
	}
	
	public Cap200Entity findMiembroAnterior(Hogar hogar, int nroOrden) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		for(int i=nroOrden-1;i>=1;i--) {
			Cap200Entity miem = getDao().findCap200EntityByOrden(c,v,h,nroOrden+"");
			if(miem!=null)
				return miem;
		}
		return null;
	}
	
	public Cap200Entity findMiembroPosterior(Hogar hogar, int nroOrden) throws SQLException {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		Cap200Entity ultimo = findCap200UltimoOrdenByHogar(hogar);
		int nUltimoOrden = StringUtil.StringtoInt(ultimo.p201_orden);
		for(int i=nroOrden+1;i<=nUltimoOrden;i++) {
			Cap200Entity miem = getDao().findCap200EntityByOrden(c,v,h,nroOrden+"");
			if(miem!=null)
				return miem;
		}
		return null;
	}
	
	public Cap200Entity findCap200EntityByOrden(Hogar hogar, String nroOrden) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findCap200EntityByOrden(c,v,h,nroOrden);
	}
	
	public Cap200Entity findCap200EntityByID(Hogar hogar, String p201) {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findCap200EntityByID(c,v,h,p201);
	}
	
	public Cap200Entity findCap200EntityByID(Cap200Entity miembro) {
		return getDao().findCap200EntityByID(miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201);
	}

	public Cap200Entity findCap200UltimoOrdenByHogar(Hogar hogar) throws SQLException {
		return getDao().findCap200UltimoOrdenByHogar(hogar);
	}
	
	public String getUltimoIdByHogar(Hogar hogar) throws SQLException {
		return getDao().getUltimoIdByHogar(hogar);
	}
	
	public void completarCap200(Hogar hogar) throws SQLException {
		getDao().completarCap200(hogar);
	}

	public void guardarCap200(RegistroImpl reg, boolean validarVisita) throws SQLException {
		getDao().guardarCap200(reg,validarVisita);
	}

	public void eliminarCap200(RegistroImpl r) throws Exception {
		getDao().eliminarCap200(r);	
		corregirDataMiembro(r);
		
		Cap200Entity miembro = new Cap200Entity();
		miembro.conglome = r.getValorString("CONGLOME");
		miembro.vivienda = r.getValorString("VIVIENDA");
		miembro.hogar = r.getValorString("HOGAR");
		miembro.p201 = r.getValorString("P201");
		enaho01AService.eliminarCap200Relacionados(miembro);
	}
	
	public void eliminarCap602G(Hogar hogar) throws Exception {
		getDao().eliminarCap602G(hogar);
	}
	
	
	public Integer findCodInforCap300(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap300(c);
	}
	
	public Integer findCodInforCap300A(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap300A(c);
	}
	
	public Integer findCodInforCap400(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap400(c);
	}
	
	public Integer findCodInforCap500(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap500(c);
	}
	
	public Integer findCodInforEnaho01B_A(Cap200Entity c) throws Exception {
		return getDao().findCodInforEnaho01B_A(c);
	}
	
	public Integer findCodInforEnaho01B_B(Cap200Entity c) throws Exception {
		return getDao().findCodInforEnaho01B_B(c);
	}
	
	public Integer findCodInforEnaho01B_C(Cap200Entity c) throws Exception {
		return getDao().findCodInforEnaho01B_C(c);
	}
	
	public Integer findCodInforCap100B(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap100B(c);
	}
	
	public Integer findCodInforCap700A(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap700A(c);
	}
	
	public Integer findCodInforCap700C(Cap200Entity c) throws Exception {
		return getDao().findCodInforCap700C(c);
	}
	
	public Integer findCodInforEnaho02(Cap200Entity c) throws Exception {
		return getDao().findCodInforEnaho02(c);
	}
	
	public void insertarCap200(RegistroImpl r, Hogar hogar) throws Exception {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CONGLOME", r.getValorString("CONGLOME"));
		reg.agregar("VIVIENDA", r.getValorString("VIVIENDA"));
		reg.agregar("HOGAR", r.getValorString("HOGAR"));
		String p201Ultimo = getUltimoIdByHogar(hogar);		
		reg.agregar("P201", NumberUtil.intStringToString(String.valueOf(Integer.valueOf(p201Ultimo)+1),2));		
		reg.agregar("P201_ORDEN", r.getValorString("P201_ORDEN"));
		//if ((r.getValorString("P201_ORDEN").equals("01"))) reg.agregar("P203", "1"); 
		corregirDataMiembroInsertar(r);
		getDao().guardarCap200(reg,true);		
	}
	
	private void corregirDataMiembro(RegistroImpl r) throws SQLException {
		//CORRIGIENDO EL ORDEN DE LAS PERSONAS POSTERIORES
		String c = r.getValorString("CONGLOME");
		String v = r.getValorString("VIVIENDA");
		String h = r.getValorString("HOGAR");
		
		int p201_orden = Integer.parseInt(r.getValorString("P201_ORDEN"));
		
		List<Cap200Entity> lista = getDao().findCap200EntityOrdenados(c,v,h);
		
		int c201_orden_anterior = 0;
		for(Cap200Entity c200: lista) {
			int c201_orden = Integer.parseInt(c200.p201_orden);
			if(c201_orden>p201_orden) {
				r.agregar("P201", c200.p201);
				
				RegistroImpl reg = new RegistroImpl();
				c201_orden_anterior++;
				
				c200.p201_orden = NumberUtil.intToString(c201_orden_anterior, 2);
				
				if(c201_orden_anterior==1)
					reg.agregar("P203", "1");//El que será orden 1 siempre será JEFE DEL HOGAR

				//Corrigiendo el NRO DE ORDEN
				reg.agregar("P201_ORDEN", c200.p201_orden);
				
				actualizarP201P_p215_216(c200, null, true);
				
				//Corrigiendo el CODIGO PANEL
				reg.agregar("P201P", c200.p201p);
				
				getDao().updateCap200(reg,r);
			}
			else {
				c201_orden_anterior = c201_orden;
			}			
		}
	}
	
	private void corregirDataMiembroInsertar(RegistroImpl r) throws SQLException {
		//CORRIGIENDO EL ORDEN DE LAS PERSONAS POSTERIORES
		String c = r.getValorString("CONGLOME");
		String v = r.getValorString("VIVIENDA");
		String h = r.getValorString("HOGAR");
		
		int p201_orden = Integer.parseInt(r.getValorString("P201_ORDEN"));
		
		List<Cap200Entity> lista = getDao().findCap200EntityOrdenados(c,v,h);
		
		int c201_orden_anterior = 1;
		for(Cap200Entity c200: lista) {
			int c201_orden = Integer.parseInt(c200.p201_orden);
			if(c201_orden>=p201_orden) {
				r.agregar("P201", c200.p201);
				
				RegistroImpl reg = new RegistroImpl();
				
				if(c201_orden_anterior==1) {
					reg.agregar("P203", "0");//El que será orden 1 siempre será JEFE DEL HOGAR
					reg.agregar("P203B", "0");
				}
				
				c201_orden_anterior=c201_orden_anterior + 1;
				//c201_orden_anterior=2;
				c200.p201_orden = NumberUtil.intToString(c201_orden_anterior, 2);

				//Corrigiendo el NRO DE ORDEN
				reg.agregar("P201_ORDEN", c200.p201_orden);
				
				actualizarP201P_p215_216_insertar(c200, null, true);
				
				//Corrigiendo el CODIGO PANEL
				reg.agregar("P201P", c200.p201p);
				
				getDao().updateCap200(reg,r);
			}
			else {
				c201_orden_anterior = c201_orden+1;
			}			
		}
	}

	public List<Cap200Entity> findCap200EntityByHogarParentesco(Hogar hogar, String p203) {
		return getDao().findCap200EntityByHogarParentesco(hogar,p203);
	}
	
	public Cap200Entity findJefeHogarByNucleo(Hogar hogar, String p203a) {
		return getDao().findJefeHogarByNucleo(hogar,p203a);
	}

	public SegmentacionService getSegmentacionService() {
		return segmentacionService;
	}

	public void setSegmentacionService(SegmentacionService segmentacionService) {
		this.segmentacionService = segmentacionService;
	}

	public HogarService getHogarService() {
		return hogarService;
	}

	public void setHogarService(HogarService hogarService) {
		this.hogarService = hogarService;
	}

	public void guardarObservaciones(Enaho01ObservacionesEntity obs) throws SQLException {
		getDao().guardarObservaciones(obs);
	}

	public Enaho01ObservacionesEntity findObservacionesEntityById(Enaho01ObservacionesEntity e) {
		return getDao().findObservacionesEntityById(e);
	}

	public Cap200Entity getInformanteCap200(Hogar hogar) {
		return getDao().getInformanteCap200(hogar);
	}

	public Cap200Entity findJefeHogar(Hogar hogar) {
		List<Cap200Entity> lista = findCap200EntityByHogarParentesco(hogar,"1");
		if(!lista.isEmpty()) {
			return lista.get(0);
		}
		return null;
	}
	
	public List<Cap200Entity> findPosiblesInformantes(Hogar hogar) {
		/*
		List<Cap200Entity> lista = new ArrayList<Cap200Entity>();		
		List<Cap200Entity> lista200 = findCap200EntityByHogar(hogar);		
		for(Cap200Entity c : lista200) {
			int n204 = StringUtil.StringtoInt(c.p204);
			int n208a = StringUtil.StringtoInt(c.p208a);
			if(n204==1 && n208a>=14) 
				lista.add(c);
		}
		*/
		List<Cap200Entity> lista = getDao().findPosiblesInformantesByHogar(hogar);
		
		if(lista.isEmpty()) {
			lista.add(findJefeHogar(hogar));
		}
		
		return lista;
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap700ByHogar(Hogar hogar) {
		return getDao().findPosiblesInformantesParaCap700ByHogar(hogar);
	}

	public List<Cap200Entity> findPosiblesInformantesParaSpinner(Hogar hogar) {
		List<Cap200Entity> lista = findPosiblesInformantes(hogar);
		
		/*
		if(lista.size()>0) {
			Cap200Entity c = new Cap200Entity();
			c.p201 = "";
			c.p202a = "";
			c.p202b = "";
			lista.add(0,c);
		}
		*/
		return lista;
	}

	public Cap100BAguaSeguraEntity findCap100AguaSeguraByHogar(Hogar hogar) {
		return getDao().findCap100AguaSeguraByHogar(hogar);
	}

	public void guardarCap100AguaSegura(RegistroImpl reg) throws SQLException {
		getDao().guardarCap100AguaSegura(reg);
	}
	
//	public CapAguaEntity findCapAguaEntity(Hogar hogar) {
//		return getDao().findCapAguaEntity(hogar);
//	}
//	
//	public void guardarCapAgua(RegistroImpl reg) throws SQLException {
//		getDao().guardarCapAgua(reg);
//	}

	public void guardarCap600(RegistroImpl reg) throws SQLException {
		getDao().guardarCap600(reg);
	}
	
	public void guardarCap602G(RegistroImpl reg) throws SQLException {
		getDao().guardarCap602G(reg);
	}
	
	public void limpiarCap601(CAMPOENA02_REPORTE reporte2800B, Hogar hogar, String codigo) throws SQLException, JSONException {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg.agregar("HOGAR", hogar.getCodigoString());
		reg.agregar("P601A", codigo);
		reg.agregar("P601B", "2");
		
		reg.agregar("P601A1", null);
		reg.agregar("P601A2", null);
		reg.agregar("P601A3", null);
		reg.agregar("P601A4", null);
		reg.agregar("P601A5", null);
		reg.agregar("P601A6", null);
		reg.agregar("P601A7", null);
		
		reg.agregar("P601B1", null);
		reg.agregar("P601B2", null);
		reg.agregar("P601B3", null);
		reg.agregar("P601B4", null);
		
		reg.agregar("P601C", null);
		
		reg.agregar("P601D1", null);
		reg.agregar("P601D2", null);
		reg.agregar("P601D3", null);
		
		ProductoEntity p = hogarService.findProductoByCategoriaCodigo(codigo);
		if(p!=null)
			reg.agregar("PRODUC61", p.produc61);
		
		reg.agregar("COMPLETO", "1");
		
		guardarCap601(reporte2800B,reg);
	}
	
	public void guardarCap601(CAMPOENA02_REPORTE reporte2800B,RegistroImpl reg) throws SQLException, JSONException {
		String p601b = reg.getValorString("P601B");
		if("1".equals(p601b)) {
			String c = reg.getValorString("CONGLOME");
			String v = reg.getValorString("VIVIENDA");
			String h = reg.getValorString("HOGAR");
			Integer vis = hogarService.getNumeroUltimaVisitaActiva(c,v,h);
			if(vis!=null)
				reg.agregar("VISITA", vis.toString());
		}
		getDao().guardarCap601(reporte2800B,reg);
	}
	
	public void guardarCap601(CAMPOENA02_REPORTE reporte2800B, RegistroImpl reg, Pregunta pregunta, Hogar hogar, String valor) throws SQLException, JSONException {
		reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg.agregar("HOGAR", hogar.getCodigoString());
		reg.agregar("P601A", pregunta.getCodigo());				
		//reg.agregar("P601B", item.getValor());
		reg.agregar("P601B", valor);		
		reg.agregar("COMPLETO", "1");
		
		guardarCap601(reporte2800B,reg);
		
		if(pregunta.isEspecifique()) {
			reg = new RegistroImpl();
			reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
			reg.agregar("HOGAR", hogar.getCodigoString());
			reg.agregar("P601A", pregunta.getCodigo());
			reg.agregar("NOMBRE_OTRO", pregunta.getNombre());
			guardarOtroProducto(reporte2800B,reg);
		}
	}
	
	public void limpiarCap118(Hogar hogar, String codigo) throws SQLException, JSONException {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg.agregar("HOGAR", hogar.getCodigoString());
		reg.agregar("P118A", codigo);
		reg.agregar("P118B", "2");
		
		reg.agregar("P119A", null);
		reg.agregar("P119B", null);
		reg.agregar("P119C", null);
		reg.agregar("P120A", null);
		reg.agregar("P120B", null);
		reg.agregar("P121A", null);
		reg.agregar("P121B", null);
		reg.agregar("P122", null);
		reg.agregar("P123", null);
		
		
		//ProductoEntity p = hogarService.findProductoByCategoriaCodigo(codigo);
		//if(p!=null)
		//	reg.agregar("PRODUC61", p.produc61);
		
		MascotaEntity p = hogarService.findMascotaByCategoriaCodigo(codigo);
		if(p!=null)
			reg.agregar("MASC118", p.masc118);
		
		reg.agregar("COMPLETO", "1");
		
		guardarCap118(reg);
	}
	
	public void guardarCap118(RegistroImpl reg) throws SQLException, JSONException {
		String p601b = reg.getValorString("P118B");
		if("1".equals(p601b)) {
			String c = reg.getValorString("CONGLOME");
			String v = reg.getValorString("VIVIENDA");
			String h = reg.getValorString("HOGAR");
			Integer vis = hogarService.getNumeroUltimaVisitaActiva(c,v,h);
			if(vis!=null)
				reg.agregar("VISITA", vis.toString());
		}
		getDao().guardarCap118(reg);
	}
	
	public void guardarCap118(RegistroImpl reg, Pregunta pregunta, Hogar hogar, String valor) throws SQLException, JSONException {
		reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg.agregar("HOGAR", hogar.getCodigoString());
		reg.agregar("P118A", pregunta.getCodigo());				
		//reg.agregar("P601B", item.getValor());
		reg.agregar("P118B", valor);		
		reg.agregar("COMPLETO", "1");
		
		guardarCap118(reg);
		
		if(pregunta.isEspecifique()) {
			reg = new RegistroImpl();
			reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
			reg.agregar("HOGAR", hogar.getCodigoString());
			reg.agregar("P118A", pregunta.getCodigo());
			reg.agregar("NOMBRE_OTRO", pregunta.getNombre());
			guardarOtroMascota(reg);
		}
	}
	
	public void guardarCap602(RegistroImpl reg) throws SQLException {
		getDao().guardarCap602(reg);
	}
	
	public void guardarCap613H(RegistroImpl reg) throws SQLException {
		getDao().guardarCap613H(reg);
	}

	public Cap600Entity findCap600Entity(Hogar hogar) {
		return getDao().findCap600Entity(hogar);
	}

	public Cap601Entity findCap601Entity(Hogar hogar, String key) {
		return getDao().findCap601Entity(hogar,key);
	}
	
	public Cap118Entity findCap118Entity(Hogar hogar, String key) {
		return getDao().findCap118Entity(hogar,key);
	}
	
	public boolean tieneProductosByCategoria(Hogar hogar, String categoria) {
		return getDao().tieneProductosByCategoria(hogar,categoria);
	}

	public List<ReporteCap601> findP601bPorCategoriaByHogar(Hogar hogar) throws SQLException {
		return getDao().findP601bPorCategoriaByHogar(hogar);
	}

	public List<UnidadMedidaEntity> findUnidadesByCategoriaProducto(String categoria, String producto) {
		List<UnidadMedidaEntity> lista = getDao().findUnidadesByCategoria(categoria);
		
		//PREGUNTA: P601B3 ¿CON QUÉ FRECUENCIA COMPRÓ EL (LA)…CUAL FUE LA CANTIDAD COMPRADA Y DONDE LO COMPRÓ EN ESE PERIODO? – UNIDAD MEDIDA.
		int p = StringUtil.StringtoInt(producto);		
		Map<String,String> unidadesProhibidas = new HashMap<String, String>();		
		
		if(categoria.equals("04")) {
			if(p==2)
				unidadesProhibidas.put("11", "");
			else if(p==3) {
				unidadesProhibidas.put("02", "");
				unidadesProhibidas.put("09", "");	
			}
		}
		else if(categoria.equals("23")) {
			if(p>=1 && p<=4) {
				unidadesProhibidas.put("02", "");
				unidadesProhibidas.put("09", "");
			}
		}
		else if(categoria.equals("30")) {
			if(p>=1 && p<=9)
				unidadesProhibidas.put("11", "");
		}
			
		if(!unidadesProhibidas.isEmpty()) {
			List<UnidadMedidaEntity> lista1 = new ArrayList<UnidadMedidaEntity>();
			for(UnidadMedidaEntity u : lista) {
				if(unidadesProhibidas.get(u.unidad_codigo)!=null)
					continue;
				
				lista1.add(u);
			}
			return lista1;
		}	
		
		return lista;
	}
	
	public List<AnexoEntity> findByAnexosByCategoriaOrderByOrden(String pregunta, String categoria) {
		return getDao().findByAnexosByCategoriaOrderByOrden(pregunta,categoria);
	}

	public List<AnexoEntity> findByAnexosByCategoriaOrderByDescripcion(String pregunta, String categoria) {
		return getDao().findByAnexosByCategoriaOrderByDescripcion(pregunta,categoria);
	}
	
	public List<AnexoMascotaEntity> findByAnexosMascota(String pregunta, String categoria) {
		return getDao().findByAnexos(pregunta,categoria);
	}
	
	public AnexoEntity findByAnexosByPregunta(String pregunta, String grupo, String orden) {
		return getDao().findByAnexosByPregunta(pregunta, grupo, orden);
	}

	public void guardarOtroProducto(CAMPOENA02_REPORTE reporte2800B,RegistroImpl reg) throws SQLException, JSONException {
		getDao().guardarOtroProducto(reporte2800B,reg);
	}
	
	public void guardarOtroMascota(RegistroImpl reg) throws SQLException, JSONException {
		getDao().guardarOtroMascota(reg);
	}

	public OtroProductoEntity findOtroProductoByHogarProducto(Hogar hogar, String codigoProducto) {
		return getDao().findOtroProductoByHogarCodigoProducto(hogar,codigoProducto);
	}
	
	public List<OtroProductoEntity> findOtrosProductosByHogarCategoriaProducto(Hogar hogar, String categoriaProducto) {
		return getDao().findOtrosProductosByHogarCategoriaProducto(hogar,categoriaProducto);
	}
	
	public List<OtroProductoEntity> findOtrosProductosByHogarCategoriaP118(Hogar hogar, String categoriaProducto) {
		return getDao().findOtrosProductosByHogarP118(hogar,categoriaProducto);
	}
	
	public List<OtroMascotaEntity> findOtrosMascotasByHogarCategoriaP118(Hogar hogar, String categoriaProducto) {
		return getDao().findOtrosMascotasByHogarP118(hogar,categoriaProducto);
	}

	public void eliminarOtrosProductosByCodigo(Hogar hogar, String p601A) {
		getDao().eliminarOtrosProductosByCodigo(hogar,p601A);		
	}
	
	public void eliminarOtrosProductosByCodigo2(Hogar hogar, String p601A) {
		getDao().eliminarOtrosProductosByCodigo2(hogar,p601A);		
	}
	
	public void eliminarOtrosProductosByHogarCategoria(Hogar hogar, String categoria) {
		getDao().eliminarOtrosProductosByHogarCategoria(hogar,categoria);		
	}

	public List<OtroProductoEntity> findOtrosProductosByHogar(Hogar hogar) {
		return getDao().findOtrosProductosByHogar(hogar);
	}

	public List<Cap601Entity> findCap601EntityByHogarCategoria(Hogar hogar,String categoria) {
		return getDao().findCap601EntityByHogarCategoria(hogar,categoria);
	}
	
	public List<Cap601Entity> findCap601EntityByCategoria(String c, String v, String h,String categoria) {
		return getDao().findCap601EntityByCategoria(c, v, h, categoria);
	}

	public Cap602Entity findCap602Entity(Hogar hogar, String codigo) {
		return getDao().findCap602Entity(hogar,codigo);
	}
	
	public Cap613Entity findCap613Entity(Hogar hogar) {
		return getDao().findCap613Entity(hogar);
	}
	
	public Cap613HEntity findCap613HEntity(Hogar hogar, String codigo) {
		return getDao().findCap613HEntity(hogar,codigo);
	}

	public void guardarCap602A(RegistroImpl reg) throws SQLException {
		getDao().guardarCap602A(reg);
	}
	
	public Cap602AEntity findCap602AEntity(Hogar hogar, String codigo) {
		return getDao().findCap602AEntity(hogar, codigo);
	}

	public void guardarCap603(RegistroImpl reg) throws SQLException {
		getDao().guardarCap603(reg);
	}

	public void guardarCap604(RegistroImpl reg) throws SQLException {
		getDao().guardarCap604(reg);
	}
	
	public void guardarCap605(RegistroImpl reg) throws SQLException {
		getDao().guardarCap605(reg);
	}

	public Cap603Entity findCap603Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap603Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap604Entity findCap604Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap604Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap605Entity findCap605Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap605Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap606Entity findCap606Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap606Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap606DEntity findCap606DEntity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap606DEntity(hogar,codigo1,codigo2);		
	}
	
	public Cap607Entity findCap607Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap607Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap609Entity findCap609Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap609Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap610Entity findCap610Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap610Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap611Entity findCap611Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap611Entity(hogar,codigo1,codigo2);		
	}
	
	public Cap612Entity findCap612Entity(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap612Entity(hogar,codigo1,codigo2);		
	}
	
	
	public List<Cap603Entity> findCap603List(Hogar hogar, String codigo1, String codigo2) {
		return getDao().findCap603List(hogar,codigo1,codigo2);
	}
	
	public List<Otros603> findCap603ListOtros(Hogar hogar, String pregunta, String P603N, String codigo) throws SQLException{
		return getDao().findCap603ListOtros(hogar, pregunta, P603N, codigo);
	}
	
	public List<Otros604> findCap604ListOtros(Hogar hogar, String pregunta, String P604N, String codigo) throws SQLException{
		return getDao().findCap604ListOtros(hogar, pregunta, P604N, codigo);
	}
	
	public List<Otros605> findCap605ListOtros(Hogar hogar, String pregunta, String P605N, String codigo) throws SQLException{
		return getDao().findCap605ListOtros(hogar, pregunta, P605N, codigo);
	}
	
	public List<Otros606> findCap606ListOtros(Hogar hogar, String pregunta, String P606N, String codigo) throws SQLException{
		return getDao().findCap606ListOtros(hogar, pregunta, P606N, codigo);
	}
	
	public List<Otros606d> findCap606DListOtros(Hogar hogar, String pregunta, String P606DN, String codigo) throws SQLException{
		return getDao().findCap606DListOtros(hogar, pregunta, P606DN, codigo);
	}
	
	public List<Otros607> findCap607ListOtros(Hogar hogar, String pregunta, String P607N, String codigo) throws SQLException{
		return getDao().findCap607ListOtros(hogar, pregunta, P607N, codigo);
	}
	
	public List<Otros609> findCap609ListOtros(Hogar hogar, String pregunta, String P609N, String codigo) throws SQLException{
		return getDao().findCap609ListOtros(hogar, pregunta, P609N, codigo);
	}
	
	public List<Otros610> findCap610ListOtros(Hogar hogar, String pregunta, String P610N, String codigo) throws SQLException{
		return getDao().findCap610ListOtros(hogar, pregunta, P610N, codigo);
	}
	
	public List<Otros611> findCap611ListOtros(Hogar hogar, String pregunta, String P611N, String codigo) throws SQLException{
		return getDao().findCap611ListOtros(hogar, pregunta, P611N, codigo);
	}
	
	public void eliminar603Otros(Hogar hogar, String P603N, String P603N1, String Pregunta) {
		getDao().eliminar603Otros(hogar,P603N,P603N1,Pregunta);
	}
	
	public void eliminar603OtrosAll(Hogar hogar, String P603N, String P603N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar603OtrosAll(hogar,P603N,P603N1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar604Otros(Hogar hogar, String P604N, String P604N1, String Pregunta) {
		getDao().eliminar604Otros(hogar,P604N,P604N1,Pregunta);
	}
	
	public void eliminar604OtrosAll(Hogar hogar, String P604N, String P604N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar604OtrosAll(hogar,P604N,P604N1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar605Otros(Hogar hogar, String P605N, String P605N1, String Pregunta) {
		getDao().eliminar605Otros(hogar,P605N,P605N1,Pregunta);
	}
	
	public void eliminar605OtrosAll(Hogar hogar, String P605N, String P605N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar605OtrosAll(hogar,P605N,P605N1,Pregunta, Pregunta2, Ocurrencia);
	}

	public void eliminar606Otros(Hogar hogar, String P606N, String P606N1, String Pregunta) {
		getDao().eliminar606Otros(hogar,P606N,P606N1,Pregunta);
	}
	
	public void eliminar606OtrosAll(Hogar hogar, String P606N, String P606N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar606OtrosAll(hogar,P606N,P606N1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar606DOtros(Hogar hogar, String P606DN, String P606DN1, String Pregunta) {
		getDao().eliminar606DOtros(hogar,P606DN,P606DN1,Pregunta);
	}
	
	public void eliminar606DOtrosAll(Hogar hogar, String P606DN, String P606DN1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar606DOtrosAll(hogar,P606DN,P606DN1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar607Otros(Hogar hogar, String P607N, String P607N1, String Pregunta) {
		getDao().eliminar607Otros(hogar,P607N,P607N1,Pregunta);
	}
	
	public void eliminar607OtrosAll(Hogar hogar, String P607N, String P607N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar607OtrosAll(hogar,P607N,P607N1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar609Otros(Hogar hogar, String P609N, String P609N1, String Pregunta) {
		getDao().eliminar609Otros(hogar,P609N,P609N1,Pregunta);
	}
	
	public void eliminar609OtrosAll(Hogar hogar, String P609N, String P609N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar609OtrosAll(hogar,P609N,P609N1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar610Otros(Hogar hogar, String P610N, String P610N1, String Pregunta) {
		getDao().eliminar610Otros(hogar,P610N,P610N1,Pregunta);
	}
	
	public void eliminar610OtrosAll(Hogar hogar, String P610N, String P610N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar610OtrosAll(hogar,P610N,P610N1,Pregunta, Pregunta2, Ocurrencia);
	}
	
	public void eliminar611Otros(Hogar hogar, String P611N, String P611N1, String Pregunta) {
		getDao().eliminar611Otros(hogar,P611N,P611N1,Pregunta);
	}
	
	public void eliminar611OtrosAll(Hogar hogar, String P611N, String P611N1, String Pregunta, String Pregunta2, String Ocurrencia) {
		getDao().eliminar611OtrosAll(hogar,P611N,P611N1,Pregunta, Pregunta2, Ocurrencia);
	}




	public boolean isCompletoCap601(Hogar hogar) {
		return getDao().isCompletoCap601(hogar);
	}
	
	public boolean isCompletoCap602(Hogar hogar) {
		return getDao().isCompletoCap602(hogar);
	}
	
	public boolean isCompletoCap603(Hogar hogar) {
		return getDao().isCompletoCap603(hogar);
	}

	public void guardarCap606(RegistroImpl reg) throws SQLException {
		getDao().guardarCap606(reg);
	}

	public void guardarCap606D(RegistroImpl reg) throws SQLException {
		getDao().guardarCap606D(reg);		
	}

	public void guardarCap607(RegistroImpl reg) throws SQLException {
		getDao().guardarCap607(reg);		
	}

	public void guardarCap609(RegistroImpl reg) throws SQLException {
		getDao().guardarCap609(reg);
	}

	public void guardarCap610(RegistroImpl reg) throws SQLException {
		getDao().guardarCap610(reg);
	}

	public void guardarCap611(RegistroImpl reg) throws SQLException {
		getDao().guardarCap611(reg);
	}

	public void guardarCap612(RegistroImpl reg) throws SQLException {
		getDao().guardarCap612(reg);
	}

	public Cap612AEntity findCap612IByHogar(Hogar hogar) {
		return getDao().findCap612IByHogar(hogar);
	}

	public void guardarCap612I(RegistroImpl reg) throws SQLException {
		getDao().guardarCap612I(reg);
	}

	public List<Cap602Entity> findCap602Entity(Hogar hogar) throws SQLException {
		return getDao().findCap602Entity(hogar);
	}
	
	public List<Cap613HEntity> findCap613HEntity(Hogar hogar) throws SQLException {
		return getDao().findCap613HEntity(hogar);
	}
	
	public List<Cap602AEntity> findCap602AEntity(Hogar hogar) throws SQLException {
		return getDao().findCap602AEntity(hogar);
	}

	public List<Cap603Entity> findCap603Entity(Hogar hogar,String p603N) throws SQLException {
		return getDao().findCap603Entity(hogar,p603N);
	}
	
	public List<Cap604Entity> findCap604Entity2(Hogar hogar,String p604N) throws SQLException {
		return getDao().findCap604Entity2(hogar,p604N);
	}
	
	public List<Cap605Entity> findCap605Entity2(Hogar hogar,String p605N) throws SQLException {
		return getDao().findCap605Entity2(hogar,p605N);
	}
	
	public List<Cap606Entity> findCap606Entity2(Hogar hogar,String p606N) throws SQLException {
		return getDao().findCap606Entity2(hogar,p606N);
	}
	
	public List<Cap606DEntity> findCap606DEntity2(Hogar hogar,String p606DN) throws SQLException {
		return getDao().findCap606DEntity2(hogar,p606DN);
	}
	
	public List<Cap607Entity> findCap607Entity2(Hogar hogar,String p607N) throws SQLException {
		return getDao().findCap607Entity2(hogar,p607N);
	}
	
	public List<Cap609Entity> findCap609Entity2(Hogar hogar,String p609N) throws SQLException {
		return getDao().findCap609Entity2(hogar,p609N);
	}
	
	public List<Cap610Entity> findCap610Entity2(Hogar hogar,String p610N) throws SQLException {
		return getDao().findCap610Entity2(hogar,p610N);
	}
	
	public List<Cap611Entity> findCap611Entity2(Hogar hogar,String p611N) throws SQLException {
		return getDao().findCap611Entity2(hogar,p611N);
	}
	
	public List<Cap604Entity> findCap604Entity(Hogar hogar) throws SQLException {
		return getDao().findCap604Entity(hogar);
	}
	
	public List<Cap605Entity> findCap605Entity(Hogar hogar) throws SQLException {
		return getDao().findCap605Entity(hogar);
	}
	
	public List<Cap606Entity> findCap606Entity(Hogar hogar) throws SQLException {
		return getDao().findCap606Entity(hogar);
	}
	
	public List<Cap606DEntity> findCap606DEntity(Hogar hogar) throws SQLException {
		return getDao().findCap606DEntity(hogar);
	}
	
	public List<Cap607Entity> findCap607Entity(Hogar hogar) throws SQLException {
		return getDao().findCap607Entity(hogar);
	}
	
	public List<Cap609Entity> findCap609Entity(Hogar hogar) throws SQLException {
		return getDao().findCap609Entity(hogar);
	}
	
	public List<Cap610Entity> findCap610Entity(Hogar hogar) throws SQLException {
		return getDao().findCap610Entity(hogar);
	}
	
	public List<Cap611Entity> findCap611Entity(Hogar hogar) throws SQLException {
		return getDao().findCap611Entity(hogar);
	}	
	
	public List<Cap612Entity> findCap612Entity(Hogar hogar) throws SQLException {
		return getDao().findCap612Entity(hogar);
	}

	public void guardarCap700(RegistroImpl reg) throws SQLException {
		getDao().guardarCap700(reg);		
	}	
	
	public void guardarCap700Personas(RegistroImpl reg) throws SQLException {
		getDao().guardarCap700_persona(reg);		
	}
	
	public void guardarCap700A(RegistroImpl reg) throws SQLException {
		getDao().guardarCap700A(reg);		
	}	
	
	public void guardarCap700APersonas(RegistroImpl reg) throws SQLException {
		getDao().guardarCap700A_persona(reg);		
	}
	
	public void guardarCap800(RegistroImpl reg) throws SQLException {
		getDao().guardarCap800(reg);		
	}
	
	public void guardarCap800Personas(RegistroImpl reg) throws SQLException {
		getDao().guardarCap800_persona(reg);		
	}

	public String findSiguienteNumeroPersonaCap700(Hogar hogar) throws SQLException {
		return getDao().findSiguienteNumeroPersonaCap700(hogar);
	}

	public Cap700BEntity findCap700PersonaEntity(Hogar hogar, String p702,
			String p703) {
		return getDao().findCap700PersonaEntity(hogar,p702,p703);
	}

	public List<Cap700BEntity> findCap700PersonaEntity(Hogar hogar) {
		return getDao().findCap700PersonaEntity(hogar);
	}

	public void eliminarCap700Persona(Hogar hogar, String p702n) throws Exception {
		getDao().eliminarCap700Persona(hogar,p702n);
	}
	
	public void eliminarCap700PersonaHogar(Hogar hogar, String p702, String p702n, String p703) throws Exception {
		getDao().eliminarCap700PersonaHogar(hogar,p702, p702n,p703);
	}


	public List<Cap700DEntity> findCap700APersonaEntity(Hogar hogar) {
		return getDao().findCap700APersonaEntity(hogar);
	}

	public Cap700DEntity findCap700APersonaEntity(Hogar hogar, String c711,String c712) {
		return getDao().findCap700APersonaEntity(hogar,c711,c712);
	}
	
	public Cap700DEntity findCap700APersonaEntity(String conglome, String vivienda, String hogar, String c711,String c712) {
		return getDao().findCap700APersonaEntity(conglome,vivienda,hogar,c711,c712);
	}

	public String findSiguienteNumeroPersonaCap700A(Hogar hogar) throws SQLException {
		// TODO Auto-generated method stub
		return getDao().findSiguienteNumeroPersonaCap700A(hogar);
	}

	public Cap700CEntity findCap700CEntity(Hogar hogar) throws SQLException {
		Cap700CEntity c = getDao().findCap700CEntity(hogar);
		if(c!=null) {
			c.p71016 = findDescripcionOtrosHogarById(hogar,"P71016", "0");
			c.p71017 = findDescripcionOtrosHogarById(hogar,"P71017", "0");
			c.p71018 = findDescripcionOtrosHogarById(hogar,"P71018", "0");
			c.p71019 = findDescripcionOtrosHogarById(hogar,"P71019", "0");
			c.p71020 = findDescripcionOtrosHogarById(hogar,"P71020", "0");
			c.p71021 = findDescripcionOtrosHogarById(hogar,"P71021", "0");
			c.p71022 = findDescripcionOtrosHogarById(hogar,"P71022", "0");
		}
		return c;
	}
	
	public Cap700AEntity findCap700AEntity(Hogar hogar) throws SQLException {
		Cap700AEntity c = getDao().findCap700AEntity(hogar);
		if(c!=null) {
			c.p70110 = findDescripcionOtrosHogarById(hogar,"P70110", "0");
		}
		return c;
	}
	
//	public Cap700AEntity findCap700Entity(Hogar hogar) {
//		return getDao().findCap700Entity(hogar);
//	}
		
	public Cap700CEntity findCap700AEntity(String conglome, String vivienda, String hogar) {
		return getDao().findCap700AEntity(conglome,vivienda,hogar);
	}

	public void eliminarCap700APersona(Hogar hogar, String P711, String P711N, String P712) throws Exception {
		getDao().eliminarCap700APersona(hogar, P711, P711N, P712);
	}

	public Cap800BEntity findCap800PersonaEntity(Hogar hogar, String p802, String p803) {
		return getDao().findCap800PersonaEntity(hogar,p802,p803);
	}

	public List<Cap800BEntity> findCap800PersonaEntity(Hogar hogar) throws SQLException {
		return getDao().findCap800PersonaEntity(hogar);
	}

	public String findSiguienteNumeroPersonaCap800(Hogar hogar) throws SQLException {
		return getDao().findSiguienteNumeroPersonaCap800(hogar);
	}
	
	public String findSiguienteNumero60XN1(Hogar hogar, String codigo, String preg, String cap) throws SQLException {
		return getDao().findSiguienteNumero60XN1(hogar,codigo, preg, cap);
	}	

	public Cap800AEntity findCap800Entity(Hogar hogar) {
		return getDao().findCap800Entity(hogar);
	}

	public void eliminarCap800Persona(Hogar hogar,String codigoPersona, String codigo, String grupo) throws Exception {
		getDao().eliminarCap800Persona(hogar, codigoPersona, codigo, grupo);
	}

	public ViviendaService getViviendaService() {
		return viviendaService;
	}

	public void setViviendaService(ViviendaService viviendaService) {
		this.viviendaService = viviendaService;
	}
	
	public List<Cap200Entity> findCap200EntityParaRecabarTelefonos(Hogar hogar) throws SQLException {
		return getDao().findCap200EntityParaRecabarTelefonos(hogar);
	}

	public List<Cap200Entity> findCap200EntityParaEnaho01A(Hogar hogar) {
		return getDao().findCap200EntityParaEnaho01A(hogar);
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho02(Hogar hogar) {
		return getDao().findCap200EntityParaEnaho02(hogar);
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho01B(Hogar hogar) {
		return getDao().findCap200EntityParaEnaho01B(hogar);
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho01BJefeConyuge(Hogar hogar) {
		return getDao().findCap200EntityParaEnaho01BJefeConyuge(hogar);
	}
	
	public List<Cap200Entity> findCap200EntityParaEnaho04(Hogar hogar) {
		return getDao().findCap200EntityParaEnaho04(hogar);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap130(Hogar hogar) {
		return getDao().findPosiblesInformantesParaCap130ByHogar(hogar);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap300(Cap200Entity miembro) {
		return getDao().findPosiblesInformantesParaCap300(miembro);
	}
	
	public Cap200Entity findPosibleInformante(Cap200Entity miembro, String codinfor) {
		return getDao().findPosibleInformante(miembro, codinfor);
	}
	
	public Cap200Entity findPosibleInformante(Hogar hogar, String codinfor) {
		return getDao().findPosibleInformante(hogar, codinfor);
	}
		
	public String findInformanteCap700(Hogar hogar) throws SQLException {
		return getDao().findInformanteCap700(hogar);
	}
	
	public String findInformanteCap700A(Hogar hogar) throws SQLException {
		return getDao().findInformanteCap700A(hogar);
	}
	
	public String findInformanteCap800(Hogar hogar) throws SQLException {
		return getDao().findInformanteCap800(hogar);
	}

	public void eliminar700A(Hogar hogar) throws Exception {
		getDao().eliminar700A(hogar);
	}
	
	public void eliminar700B(Hogar hogar) throws Exception {
		getDao().eliminar700B(hogar);
	}
	
	public void eliminar700C(Hogar hogar) throws Exception {
		getDao().eliminar700C(hogar);
	}
	
	public void eliminar700D(Hogar hogar) throws Exception {
		getDao().eliminar700D(hogar);
	}
	
	public void eliminar800A(Hogar hogar) throws Exception {
		getDao().eliminar800A(hogar);
	}
	
	public void eliminar800B(Hogar hogar) throws Exception {
		getDao().eliminar800B(hogar);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap300A(Cap200Entity miembro) {
		return getDao().findPosiblesInformantesParaCap300A(miembro);
	}

	public List<Cap200Entity> findPosiblesInformantesParaCap400(Cap200Entity miembro) {
		return getDao().findPosiblesInformantesParaCap400(miembro);
	}

	public List<Cap200Entity> findPosiblesInformantesParaCap500(
			Cap200Entity miembro) {
		return getDao().findPosiblesInformantesParaCap500(miembro);
	}
	
	public List<Cap200Entity> findPosiblesInformantesParaCap10(Cap200Entity miembro) {
		return getDao().findPosiblesInformantesParaCap10(miembro);
	}

	public HogarEntity getHogarAsignadoComoJefeHogar(PersonaPanelEntity jefePanelSeleccionado, String hogar) {
		return getHogarByMiembro(getDao().getMiembroAsignado(jefePanelSeleccionado, hogar, true, null));
	}
	
	public HogarEntity getHogarAsignado(PersonaPanelEntity jefePanelSeleccionado, String hogar, String diferente_a_P201) {
		return getHogarByMiembro(getDao().getMiembroAsignado(jefePanelSeleccionado, hogar, false, diferente_a_P201));
	}
	
	private HogarEntity getHogarByMiembro(Cap200Entity m) {
		if(m!=null) {
			return hogarService.findHogarEntity(m.conglome, m.vivienda, m.hogar);
		}
		return null;
	}
	
	public List<Cap200Entity> findCap200EntityByHogarNucleoFamiliar(Hogar hogar,int nucleo) {
		return getDao().findCap200EntityByHogarNucleoFamiliar(hogar,nucleo);
	}

	public List<Integer> findNucleosByHogar(Hogar hogar) throws SQLException {
		return getDao().findNucleosByHogar(hogar);
	}

	public void corregirP601AOtros(Hogar hogar, String categoria) {
		getDao().corregirP601AOtros(hogar,categoria,hogarService.getDao());
	}
	
	public void corregirP118AOtros(Hogar hogar, String categoria) {
		getDao().corregirP118AOtros(hogar,categoria,hogarService.getDao());
	}

	public List<Cap100Entity> findCap100EntityByVivienda(ViviendaEntity v) {
		return getDao().findCap100EntityByVivienda(v);
	}
	
	public List<Cap100AEntity> findCap100AEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap100AEntityByVivienda(v);
	}
	
	public List<Cap100BAguaSeguraEntity> findCap100BEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap100BEntityByVivienda(v);
	}
	
	public List<Cap118Entity> findCap118EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap118EntityByVivienda(v);
	}
	
//	public List<CapAguaEntity> findCapAguaEntityByVivienda(ViviendaEntity v) {
//		return getDao().findCapAguaEntityByVivienda(v);
//	}

	public List<CAMPOENA01_FECHAVISITA> findFechaVisitaEntityByVivienda(
			ViviendaEntity v) {
		return getDao().findFechaVisitaEntityByVivienda(v);
	}

	public List<Enaho01ObservacionesEntity> findObservacionesEntityByVivienda(
			ViviendaEntity v) {
		return getDao().findObservacionesEntityByVivienda(v);
	}

	public List<Enaho01OtrosHogarEntity> findOtrosHogarEntity(Hogar h, String pregunta) {
		return getDao().findOtrosHogarEntity(h, pregunta);
	}
	
	public List<Enaho01OtrosHogarEntity> findOtrosHogarEntityByVivienda(
			ViviendaEntity v) {
		return getDao().findOtrosHogarEntityByVivienda(v);
	}
	
    public List<Enaho01OtrosHogarEntity> getDataOtrosHogar(String conglomerado,String vivienda,String hogar) {
        return getDao().getDataObservacionesOtrosHogar(conglomerado, vivienda, hogar);
    }

	public List<OtroProductoEntity> findOtroProductoEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findOtroProductoEntityByVivienda(v);
	}
	
	public List<OtroMascotaEntity> findOtroMascotaEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findOtroMascotaEntityByVivienda(v);
	}

	public List<Cap200Entity> findCap200EntityByVivienda(ViviendaEntity v) {
		return getDao().findCap200EntityByVivienda(v);
	}
	
	public List<Cap200AdicionalEntity> findCap200AdicionalEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap200AdicionalEntityByVivienda(v);
	}

	public List<Cap600Entity> findCap600EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap600EntityByVivienda(v);
	}

	public List<Cap601Entity> findCap601EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap601EntityByVivienda(v);
	}	

	public List<Cap602Entity> findCap602EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap602EntityByVivienda(v);
	}

	public List<Cap602AEntity> findCap602AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap602AEntityByVivienda(v);
	}
	
	public List<Cap613Entity> findCap613EntityByVivienda(ViviendaEntity v) {
		return getDao().findCap613EntityByVivienda(v);
	}
	
	public List<Cap613HEntity> findCap613HEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap613HEntityByVivienda(v);
	}

	public List<Cap603Entity> findCap603EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap603EntityByVivienda(v);
	}

	public List<Cap604Entity> findCap604EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap604EntityByVivienda(v);
	}

	public List<Cap605Entity> findCap605EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap605EntityByVivienda(v);
	}

	public List<Cap606Entity> findCap606EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap606EntityByVivienda(v);
	}

	public List<Cap606DEntity> findCap606DEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap606DEntityByVivienda(v);
	}

	public List<Cap607Entity> findCap607EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap607EntityByVivienda(v);
	}

	public List<Cap609Entity> findCap609EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap609EntityByVivienda(v);
	}

	public List<Cap610Entity> findCap610EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap610EntityByVivienda(v);
	}

	public List<Cap611Entity> findCap611EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap611EntityByVivienda(v);
	}

	public List<Cap612Entity> findCap612EntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap612EntityByVivienda(v);
	}

	public List<Cap612AEntity> findCap612AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap612AEntityByVivienda(v);
	}

	public List<Cap700AEntity> findCap700AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap700AEntityByVivienda(v);
	}

	public List<Cap700BEntity> findCap700BEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap700BEntityByVivienda(v);
	}

	public List<Cap700CEntity> findCap700CEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap700CEntityByVivienda(v);
	}
	
	public Cap700CEntity findCap700CEntity(String conglome, String vivienda, String hogar) {
		return getDao().findCap700CEntity(conglome,vivienda,hogar);
	}
		
	public List<Cap700DEntity> findCap700DEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap700DEntityByVivienda(v);
	}

	public List<Cap800AEntity> findCap800AEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap800AEntityByVivienda(v);
	}

	public List<Cap800BEntity> findCap800BEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap800BEntityByVivienda(v);
	}

	public void guardarFechaVisita(RegistroImpl regFecha,boolean validarVisita) throws SQLException {
		getDao().guardarFechaVisita(regFecha,validarVisita);
	}

	public CAMPOENA01_FECHAVISITA findFechaVisitaEntityByHogar(Hogar hogar) {
		return getDao().findFechaVisitaEntityByHogar(hogar);
	}
	
	public void guardarFecha100(Context context, Hogar hogar, String fecha) throws SQLException, ParseException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if (fecha==null) {
			if(fv==null || StringUtil.esVacioONulo(fv.fecha100)) {
				RegistroImpl regFecha = new RegistroImpl();
				regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
				regFecha.agregar("HOGAR", hogar.getCodigoString());
				regFecha.agregar("FECHA100", hogarService.getFechaReferenciaParaRecuperacionesString(context,hogar) );
				guardarFechaVisita(regFecha,true);
			} 
		} else {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA100", fecha);
			guardarFechaVisita(regFecha,true);
		}
	}
	
	public Date findFecha100_Dig(Hogar hogar) throws ParseException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if(fv==null || StringUtil.esVacioONulo(fv.fecha100)) {
			return FechaCapituloUtil.getFecha();
		}
		else {
			return FechaCapituloUtil.getFecha(fv.fecha100);
		}
	}

	public Date findFecha100(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);	
		if(fv==null || StringUtil.esVacioONulo(fv.fecha100)) {
			return hogarService.getFechaReferenciaParaRecuperaciones(context,hogar);
		}
		else {
			return FechaCapituloUtil.getFecha(fv.fecha100);
		}
		
	}

	public void guardarFecha200(Context context, Hogar hogar, String fecha) throws SQLException, ParseException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if (fecha==null) {
		if(fv==null || StringUtil.esVacioONulo(fv.fecha200)) {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA200", hogarService.getFechaReferenciaParaRecuperacionesString(context,hogar));
			guardarFechaVisita(regFecha,true);
		}
		} else {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA200", fecha);
			guardarFechaVisita(regFecha,true);
		}
	}

	//FALTARIA: Colocar columna fecha200 en tabla CampoEna01_Cap_200
	public Date findFecha200(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if(fv==null || StringUtil.esVacioONulo(fv.fecha200)) {
			//return FechaCapituloUtil.getFecha();
			return hogarService.getFechaReferenciaParaRecuperaciones(context,hogar);
		}
		else {
			return FechaCapituloUtil.getFecha(fv.fecha200);
		}
	}
	
	/*
	public Date findFecha600(Hogar hogar) throws ParseException {
		Cap600Entity cap = findCap600Entity(hogar);
		if (cap==null) return new Date();
		Date f = FechaCapituloUtil.getFecha(cap.fecha600); 
		if(f==null) return new Date();
		return f;
	}
	*/
	
	public Date findFecha601(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
		Cap600Entity cap = findCap600Entity(hogar);
		if(cap!=null)
			return FechaCapituloUtil.getFecha(cap.fecha600);
		
		return hogarService.getFechaReferenciaParaRecuperaciones(context,hogar);//si no hay, retorna fecha de visita
	}
	
	public Date findFecha602_612(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
		Date f = findFecha100(context,hogar);
		if(f==null)
			f = hogarService.findFechaEntrevista(hogar);//si no hay, retorna fecha de visita
		return f;
	}
	
	public void guardarFecha700(Context context, Hogar hogar, String fecha) throws SQLException, ParseException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if (fecha==null) {
		if(fv==null || StringUtil.esVacioONulo(fv.fecha700)) {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA700", hogarService.getFechaReferenciaParaRecuperacionesString(context,hogar));
			guardarFechaVisita(regFecha,true);
		}
		} else {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA700", fecha);
			guardarFechaVisita(regFecha,true);
		}
	}
	
	public Date findFecha700(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
//		String fecha = fv!=null ? fv.fecha700 : null;		
		if(fv==null || StringUtil.esVacioONulo(fv.fecha700)) {
			//return FechaCapituloUtil.getFecha();
			return hogarService.getFechaReferenciaParaRecuperaciones(context,hogar);
		}
		else {
			return FechaCapituloUtil.getFecha(fv.fecha700);
		}
	}
	
	public void guardarFecha700A(Context context, Hogar hogar, String fecha) throws SQLException, ParseException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if (fecha==null) {
		if(fv==null || StringUtil.esVacioONulo(fv.fecha700a)) {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA700A", hogarService.getFechaReferenciaParaRecuperacionesString(context,hogar));
			guardarFechaVisita(regFecha,true);
		}
		} else {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA700A", fecha);
			guardarFechaVisita(regFecha,true);
		}
	}
	
	public Date findFecha700A(Context context,Hogar hogar) throws ParseException, SQLException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if(fv==null || StringUtil.esVacioONulo(fv.fecha700a)) {
			return hogarService.getFechaReferenciaParaRecuperaciones(context, hogar);
		}
		else {
			return FechaCapituloUtil.getFecha(fv.fecha700a);
		}
	}

	public void guardarFecha800(Context context, Hogar hogar, String fecha) throws SQLException, ParseException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if (fecha==null) {
		if(fv==null || StringUtil.esVacioONulo(fv.fecha800)) {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA800", hogarService.getFechaReferenciaParaRecuperacionesString(context,hogar));
			guardarFechaVisita(regFecha,true);
		}
		} else {
			RegistroImpl regFecha = new RegistroImpl();
			regFecha.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			regFecha.agregar("VIVIENDA", hogar.getVivienda().getCodigo());				
			regFecha.agregar("HOGAR", hogar.getCodigoString());
			regFecha.agregar("FECHA800", fecha);
			guardarFechaVisita(regFecha,true);
		}
	}
	
	public Date findFecha800(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
		CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);
		if(fv==null || StringUtil.esVacioONulo(fv.fecha800)) {
			//return FechaCapituloUtil.getFecha();
			return hogarService.getFechaReferenciaParaRecuperaciones(context, hogar);
		}
		else {
			return FechaCapituloUtil.getFecha(fv.fecha800);
		}
	}
	
	public void ActualizarEstadoCivilCap200(Hogar hogar, String codigo, String estadoCivil) throws SQLException {
		getDao().ActualizarEstadoCivilCap200(hogar, codigo, estadoCivil);
	}
	
	public void guardarCap900(RegistroImpl reg) throws SQLException {		
		getDao().guardarCap900(reg);
	}
	
	public void guardarCap900A(RegistroImpl reg) throws SQLException {		
		getDao().guardarCap900A(reg);
	}
	
	public CAMPOENA01A_CAP_900 findCap900Entity(Hogar hogar) {
		return getDao().findCap900Entity(hogar);
	}
	
	public CAMPOENA01A_CAP_900A findCap900AEntity(Hogar hogar, String persona) {
		return getDao().findCap900AEntity(hogar, persona);
	}
		
	public List<CAMPOENA01A_CAP_900A> findListaCap900AEntity(Hogar hogar) throws SQLException {
		return getDao().findListaCap900AEntity(hogar);
	}
	
	public void eliminarCap900A(Hogar hogar,String persona) throws Exception {		
		getDao().eliminarCap900A(hogar, persona);		
	}
	
	public void eliminarCap900A(Hogar hogar) throws Exception {		
		getDao().eliminarCap900A(hogar);		
	}
	
	public List<CAMPOENA01A_CAP_900> findCap900EntityByVivienda(ViviendaEntity v) {
		return getDao().findCap900EntityByVivienda(v);
	}
	
	public List<CAMPOENA01A_CAP_900A> findCap900AEntityByVivienda(ViviendaEntity v) {
		return getDao().findCap900AEntityByVivienda(v);
	}
	
	public Cap100PanelEntity findCap100PanelByHogar(Hogar hogar, String year) {
		return getDao().findCap100PanelByHogar(hogar, year);
	}
	
	public Integer findP601aSiByHogar(Hogar hogar, String categoria) throws SQLException {
		return getDao().findP601aSiByHogar(hogar, categoria);
	}

	public Integer findP601aNoByHogar(Hogar hogar, String categoria) throws SQLException {
		return getDao().findP601aNoByHogar(hogar, categoria);
	}
	
	public List<OtrosVerificacionEntity> findOtrosEntityByConglome(String conglome) throws SQLException {
		return getDao().findOtrosEntityByConglome(conglome);
	}
	
	public void actualizarP601Verificar(String c, String v, String h,String cod, String codNuevo) {
		getDao().actualizarP601Verificar(c, v, h, cod, codNuevo);
	}

	public void guardarCap200Adicional(RegistroImpl reg) throws SQLException {
		getDao().guardarCap200Adicional(reg);
	}

	public Cap200AdicionalEntity findCap200AdicionalEntity(Cap200Entity miembro) {
		return getDao().findCap200AdicionalEntity(miembro);
	}

	public Enaho01AService getEnaho01AService() {
		return enaho01AService;
	}

	public void setEnaho01AService(Enaho01AService enaho01aService) {
		enaho01AService = enaho01aService;
	}

	public void eliminarTelefono(TelefonoEntity t) {
		getDao().eliminarTelefono(t);
	}

	public void eliminarTelefonos(Cap200Entity miembro) throws Exception {
		getDao().eliminarTelefonos(miembro);
	}
	
	public void guardarCapMigracion(RegistroImpl reg) throws SQLException {
		getDao().guardarCapMigracion(reg);
	}
	
	public CAMPOMIGRACION findCapMigracion(Hogar hogar) {
		return getDao().findCapMigracion(hogar);
	}
	
	///////////////////////////////
	
	public void guardarCapMigracion200B(RegistroImpl reg) throws SQLException {
		getDao().guardarCapMigracion200B(reg);
	}
	
	public CapMigracion200BEntity findCapMigracion200B(CapMigracion200BEntity e) {
		return getDao().findCapMigracion200B(e);
	}

	public String findSiguienteCodigo(CapMigracion200BEntity c) throws SQLException {
		return getDao().findSiguienteCodigo(c);
	}

	public List<CapMigracion200BEntity> findCapMigracion200B(Hogar hogar) {
		return getDao().findCapMigracion200B(hogar);
	}

	public void eliminarCapMigracion200B(CapMigracion200BEntity entity) {
		getDao().eliminarCapMigracion200B(entity);
	}

	/////////////////////////////////////
	
	public void guardarCapMigracion200C(RegistroImpl reg) throws SQLException {
		getDao().guardarCapMigracion200C(reg);
	}
	
	public CapMigracion200CEntity findCapMigracion200C(CapMigracion200CEntity e) {
		return getDao().findCapMigracion200C(e);
	}

	public String findSiguienteCodigo(CapMigracion200CEntity c) throws SQLException {
		return getDao().findSiguienteCodigo(c);
	}

	public List<CapMigracion200CEntity> findCapMigracion200C(Hogar hogar) {
		return getDao().findCapMigracion200C(hogar);
	}

	public void eliminarCapMigracion200C(CapMigracion200CEntity entity) {
		getDao().eliminarCapMigracion200C(entity);
	}

	public List<CAMPOMIGRACION> findCampoMigracion(ViviendaEntity v) {
		return getDao().findCampoMigracion(v);
	}
	
	public List<CapMigracion200BEntity> findCampoMigracion200B(ViviendaEntity v) {
		return getDao().findCampoMigracion200B(v);
	}
	
	public List<CapMigracion200CEntity> findCampoMigracion200C(ViviendaEntity v) {
		return getDao().findCampoMigracion200C(v);
	}

	public boolean tieneMiembros(String c, String v, String h) throws SQLException {
		return getDao().tieneMiembros(c,v,h);
	}
	
	public void guardarCap130(RegistroImpl reg) throws SQLException {		
		getDao().guardarCap130(reg);
	}
}
