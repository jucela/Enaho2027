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
import gob.inei.enaho.fragment.enaho01.dialog.P610Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap610Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.RegistroImpl;

public class Cap610Fragment 
extends Enaho01Fragment {

	private static final String FRAGMENTO = "610";
	private RegistroImpl rlt;
	
	GridFormComponent gf610;
	LinearLayout ly610;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 610";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
//		boolean reducir = EnahoUtil.aplicarCuestionarioReducido(this.parent,hogar);
		
		gf610 = new GridFormComponent(this, altoComponente, 600, P610Dialog.class);
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap610Entity> lista = enaho01Service.findCap610Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap610Entity c : lista) {
				if("02".equals(c.p610n1) && c.p610n.matches("(01)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf610.agregarTitulo("VERSION AGRUPADA");
				gf610.agregar("01","02", "MUEBLES Y ENSERES (REPARACIÓN DE: MUEBLES DEL HOGAR APARATOS ELECTRODOMÉSTICOS, ARTÍCULOS DE TELA PARA EL HOGAR, VAJILLA, COMPRA DE MUEBLES,ETC.)?");
				
				gf610.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		gf610.agregar("01","01", "¿Repararon muebles del hogar (cama, mesa, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("610", "01")));
		gf610.agregar("02","01", "¿Repararon aparatos electrodomésticos (radio, TV, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("610", "02")));
		gf610.agregar("03","01", "¿Tejidos, artículos de tela para el hogar (cortinas, sábanas, toallas, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("610", "03")));
		gf610.agregar("04","01", "¿Cristalería, vajilla y utensilios domésticos?",new OpcionesGridForm().setBoton(crearBotonSondeo("610", "04")));
		gf610.agregar("05","01", "¿Compraron muebles del hogar (muebles de sala, dormitorio, cocina, armarios, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("610", "05")));
		gf610.agregarEspecifiqueSoloLectura("06","00","¿Otros gastos?                      ");	
					
		gf610.setRequerido(true);
		gf610.setOmitible(false);
		
		gf610.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<Cap610Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap610Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P610", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P610N", item.getCodigo());
				reg.agregar("P610N1", item.getSubCodigo());
				reg.agregar("P610", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P610A1", null);
				reg.agregar("P610A2", null);
				reg.agregar("P610A3", null);
				reg.agregar("P610A4", null);
				reg.agregar("P610A5", null);
				reg.agregar("P610A6", null);
				reg.agregar("P610A7", null);
				reg.agregar("P610A8", null);
				reg.agregar("P610_A1", null);
				reg.agregar("P610B", null);
				reg.agregar("P610C", null);
				reg.agregar("P610C2", null);
				reg.agregar("P610C3", null);
				reg.agregar("P610C4", null);
				reg.agregar("P610C5", null);
				reg.agregar("P610C6", null);
				reg.agregar("P610C7", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar610OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P610-"+item.getCodigo(),"P610",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap610(reg);
			}

		});
				
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c610_tit));
		contenedor.addView(ly610 = createQuestionSection(R.string.p610, gf610.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		
		Periodo interv = DateUtil.getUltimosMeses(12,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly610, Util.getListHashMap("$", a+" a "+b));
		
		gf610.setValue(new OnItemSetValue(enaho01Service.findCap610Entity2(hogar,null)) {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P610", it.getCodigo()+it.getSubCodigo());
			}
		});		
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf610.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf610.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "610", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf610.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P610", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
	
}
