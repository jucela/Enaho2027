package gob.inei.enaho.fragment.enaho01;

import java.util.Date;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P605Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap605Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;

public class Cap605Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "605";
	private RegistroImpl rlt;

	GridFormComponent gf605;
	LinearLayout ly605;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 605";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		hogar = this.getActivityParent().getHogar();
		
//		boolean reducir = EnahoUtil.aplicarCuestionarioReducido(this.getActivityParent(),hogar);
		
		gf605 = new GridFormComponent(this, altoComponente, 600, P605Dialog.class);
		
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap605Entity> lista = enaho01Service.findCap605Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap605Entity c : lista) {
				if("02".equals(c.p605n1) && c.p605n.matches("(01)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf605.agregarTitulo("VERSION AGRUPADA");
				gf605.agregar("01","02", "¿SERVICIOS A LA VIVIENDA (COCHERA,SERVICIO DOMÉSTICO, MANTENIMIENTO DE EDIFICIO, ETC.?");
				gf605.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		
		gf605.agregar("01","01", "¿Cochera?",new OpcionesGridForm().setBoton(crearBotonSondeo("605", "01")));
		gf605.agregar("02","01", "¿Guardianía?",new OpcionesGridForm().setBoton(crearBotonSondeo("605", "02")));
		gf605.agregar("03","01", "¿Servicio doméstico?",new OpcionesGridForm().setBoton(crearBotonSondeo("605", "03")));
		gf605.agregar("04","01", "¿Servicio comunitario?",new OpcionesGridForm().setBoton(crearBotonSondeo("605", "04")));		
		gf605.agregar("05","01", "¿Vigilancia vecinal (serenazgo)?");		
		gf605.agregar("06","01", "¿Mantenimiento de edificio?");		
		gf605.agregar("07","01", "¿Recojo privado de basura (triciclo, carretilla, camión, etc.)?");			
		gf605.agregarEspecifiqueSoloLectura("08","00","¿Otro?                      ",new OpcionesGridForm().setBoton(crearBotonSondeo("605", "8")));
		
		gf605.setRequerido(true);
		gf605.setOmitible(false);
		
		gf605.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap605Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap605Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P605", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P605N", item.getCodigo());
				reg.agregar("P605N1", item.getSubCodigo());
				reg.agregar("P605", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P605A1", null);
				reg.agregar("P605A2", null);
				reg.agregar("P605A3", null);
				reg.agregar("P605A4", null);
				reg.agregar("P605A5", null);
				reg.agregar("P605A6", null);
				reg.agregar("P605B", null);
				reg.agregar("P605C", null);
				reg.agregar("P605C2", null);
				reg.agregar("P605C3", null);
				reg.agregar("P605C4", null);
				reg.agregar("P605C5", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar605OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P605-"+item.getCodigo(),"P605",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap605(reg);
			}
		});
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c605_tit));
		contenedor.addView(ly605 = createQuestionSection(R.string.p605, gf605.component()));
		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);
		replaceText(ly605, Util.getListHashMap("$", DateUtil.getMesAnhoAnterior(fecha)));
		gf605.setValue(new OnItemSetValue(enaho01Service.findCap605Entity2(hogar,null)) {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P605", it.getCodigo()+it.getSubCodigo());
			}
		});			
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf605.guardar();
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf605.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "605", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf605.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P605", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
	
	
}
