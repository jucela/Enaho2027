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
import gob.inei.enaho.fragment.enaho01.dialog.P611Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap611Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.RegistroImpl;

public class Cap611Fragment 
extends Enaho01Fragment {

	private static final String FRAGMENTO = "611";
	private RegistroImpl rlt;
	
	GridFormComponent gf611;
	LinearLayout ly611;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 611";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
//		boolean reducir = EnahoUtil.aplicarCuestionarioReducido(this.parent,hogar);
		
		gf611 = new GridFormComponent(this, altoComponente, 600, P611Dialog.class);
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap611Entity> lista = enaho01Service.findCap611Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap611Entity c : lista) {
				if("02".equals(c.p611n1) && c.p611n.matches("(01|10)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf611.agregarTitulo("VERSION AGRUPADA");
				gf611.agregar("01","02", "OTROS BIENES Y SERVICIOS (ARTÍCULOS DE JOYERÍA, MATRIMONIOS, SERVICIOS FINANCIEROS, VETERINARIOS, MONEDEROS, LLAVEROS, ETC.)?");
				gf611.agregarTitulo("EN EL MES ANTERIOR");
				gf611.agregar("10","02", "¿ PARQUEO, TABACO?");				
				
				gf611.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		
		gf611.agregar("01","01", "¿Artículos de joyería?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "01")));
		gf611.agregar("02","01", "¿Matrimonios, funerales y otras ceremonias?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "02")));
		gf611.agregar("03","01", "¿Servicios financieros?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "03")));
		gf611.agregar("04","01", "¿Servicios veterinarios?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "04")));		
		gf611.agregar("05","01", "¿Arbitrios municipales?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "05")));
	
		gf611.agregar("06","01","¿Monederos, llaveros, paraguas, ganchos y adornos para el cabello?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "06")));
		gf611.agregar("07","01", "¿Denuncias (especies valoradas, etc.)?");
		gf611.agregar("08","01", "¿Gastos en hoteles y hostales?");
		
		gf611.agregarEspecifiqueSoloLectura("09","00", "¿Otros bienes y servicios?                      ");
		gf611.agregarTitulo("EN EL MES ANTERIOR");
		gf611.agregar("10","01", "¿Parqueo?",new OpcionesGridForm().setBoton(crearBotonSondeo("611", "10")));
		gf611.agregar("11","01", "¿Tabaco?");
		
				
		gf611.setRequerido(true);
		gf611.setOmitible(false);
		
		gf611.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<Cap611Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap611Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P611", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P611N", item.getCodigo());
				reg.agregar("P611N1", item.getSubCodigo());
				reg.agregar("P611", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P611A1", null);
				reg.agregar("P611A2", null);
				reg.agregar("P611A3", null);
				reg.agregar("P611A4", null);
				reg.agregar("P611A5", null);
				reg.agregar("P611A6", null);
				reg.agregar("P611A7", null);
				reg.agregar("P611_A1", null);
				reg.agregar("P611B", null);
				reg.agregar("P611C", null);
				reg.agregar("P611C2", null);
				reg.agregar("P611C3", null);
				reg.agregar("P611C4", null);
				reg.agregar("P611C5", null);
				reg.agregar("P611C6", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar611OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P611-"+item.getCodigo(),"P611",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap611(reg);
			}

		});
				
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c611_tit));
		contenedor.addView(ly611 = createQuestionSection(R.string.p611, gf611.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);
		Periodo interv = DateUtil.getUltimosMeses(12,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly611, Util.getListHashMap("$", a+" a "+b));
		
		gf611.setValue(new OnItemSetValue(enaho01Service.findCap611Entity2(hogar,null)) {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P611", it.getCodigo()+it.getSubCodigo());
			}
		});
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf611.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf611.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "611", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf611.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P611", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}	
}
