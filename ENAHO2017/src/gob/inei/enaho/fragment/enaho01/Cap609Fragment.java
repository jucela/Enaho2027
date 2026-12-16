package gob.inei.enaho.fragment.enaho01;

import java.util.Date;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P609Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap609Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.RegistroImpl;

public class Cap609Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "609";
	private RegistroImpl rlt;

	GridFormComponent gf609;
	LinearLayout ly609;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	List<Cap200Entity> lista14;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 609";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
//		boolean reducir = EnahoUtil.aplicarCuestionarioReducido(this.parent,hogar);
		
		gf609 = new GridFormComponent(this, altoComponente, 600, P609Dialog.class);
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap609Entity> lista = enaho01Service.findCap609Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap609Entity c : lista) {
				if("02".equals(c.p609n1) && c.p609n.matches("(01|02)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf609.agregarTitulo("VERSION AGRUPADA");
				gf609.agregar("01","02", "¿PENSIÓN POR ALIMENTOS, PROPINAS A MENORES DE 14 MIEMBROS DEL HOGAR, PROPINAS A PERSONAS FUERA DEL HOGAR, REMESAS A OTROS FAMILIARES QUE NO RESIDAN EN LA VIVIENDA, LIMOSNAS, AUTOVALÚO, ETC.?");
				gf609.agregar("07","02", "¿PAGO DE SEGURO DE VIDA Y OTROS SEGUROS (seguro facultativo, S.O.A.T., etc.)?");
				
				gf609.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		gf609.agregar("01","01", "¿Pensión por alimentos, etc.?");
		gf609.agregar("02","01", "¿Propinas a menores de 14 años miembros del hogar?");
		gf609.agregar("03","01", "¿Propinas a personas fuera del hogar?");
		gf609.agregar("04","01", "¿Donaciones a instituciones: Iglesia (limosnas), Cáritas, etc.?");		
		gf609.agregar("05","01", "¿Remesas, donaciones o regalos a miembros del hogar que están fuera de él?");		
		gf609.agregar("06","01", "¿Impuestos directos (rentas, autovalúo, etc.)?");
		gf609.agregar("07","01", "¿Pago de seguro de vida y otros seguros (seguro facultativo, S.O.A.T., etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("609", "07")));
		
		gf609.agregar("08","01", "¿Remesas periódicas a otros familiares que no residan en la vivienda?");
		gf609.agregarEspecifiqueSoloLectura("09","00","¿Otros gastos?                      ");	
				
		gf609.setRequerido(true);
		gf609.setOmitible(false);
		
		gf609.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap609Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap609Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P609", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P609N", item.getCodigo());
				reg.agregar("P609N1", item.getSubCodigo());
				reg.agregar("P609", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P609A", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar609OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P609-"+item.getCodigo(),"P609",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap609(reg);
			}

		});
		
		gf609.setRestriccionInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				if(codigo.equals("02"))
					if (valor==Valor.SI && lista14.isEmpty())  
						return Configuracion.MSJ_CAP600_MENORES_14;
				return null;
			}
		});
		
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c609_tit));
		contenedor.addView(ly609 = createQuestionSection(R.string.p609, gf609.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		
		Periodo interv = DateUtil.getUltimosMeses(3,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly609, Util.getListHashMap("$", a+" a "+b));
		
		lista14 = enaho01Service.findCap200Menores14ParaCap604ByHogar(hogar);
//		if(lista14.isEmpty()) {
//			gf609.setRelevancia("2", false);
//		}
		
		gf609.setValue(new OnItemSetValue(enaho01Service.findCap609Entity2(hogar,null)) {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P609", it.getCodigo()+it.getSubCodigo());
			}
		});	
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf609.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf609.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "609", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf609.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P609", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
	
	
}
