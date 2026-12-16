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
import gob.inei.enaho.fragment.enaho01.dialog.P607Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap607Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.RegistroImpl;

public class Cap607Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "607";
	private RegistroImpl rlt;

	GridFormComponent gf607;
	LinearLayout ly607;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	List<Cap200Entity> lista14;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 607";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
//		boolean reducir = EnahoUtil.aplicarCuestionarioReducido(this.parent,hogar);
		
		gf607 = new GridFormComponent(this, altoComponente, 600, P607Dialog.class);	
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap607Entity> lista = enaho01Service.findCap607Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap607Entity c : lista) {
				if("02".equals(c.p607n1) && c.p607n.matches("(01)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf607.agregarTitulo("VERSION AGRUPADA");
				gf607.agregar("01","02", "¿TELAS, PRENDAS DE VESTIR PARA ADULTOS Y NIÑOS, CALZADO PARA ADULTOS Y NIÑOS, REPARACIÓN, ETC?");
				
				gf607.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		
		gf607.agregar("01","01", "¿Telas?");
		gf607.agregar("02","01", "¿Prendas de vestir para adultos?",new OpcionesGridForm().setBoton(crearBotonSondeo("607", "02")));
		gf607.agregar("03","01", "¿Prendas de vestir para niños?",new OpcionesGridForm().setBoton(crearBotonSondeo("607", "03")));
		gf607.agregar("04","01", "¿Calzado para adultos (incluye zapatillas)?",new OpcionesGridForm().setBoton(crearBotonSondeo("607", "04")));		
		gf607.agregar("05","01", "¿Calzado para niños (incluye zapatillas)?",new OpcionesGridForm().setBoton(crearBotonSondeo("607", "05")));
		gf607.agregar("06","01", "¿Reparación de calzado?",new OpcionesGridForm().setBoton(crearBotonSondeo("607", "06")));
		gf607.agregarEspecifiqueSoloLectura("07","00","¿Otros gastos (confección, etc.)?");	
		
		gf607.setRequerido(true);
		gf607.setOmitible(false);
		
		gf607.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<Cap607Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap607Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P607", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P607N", item.getCodigo());
				reg.agregar("P607N1", item.getSubCodigo());
				reg.agregar("P607", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P607A1", null);
				reg.agregar("P607A2", null);
				reg.agregar("P607A3", null);
				reg.agregar("P607A4", null);
				reg.agregar("P607A5", null);
				reg.agregar("P607A6", null);
				reg.agregar("P607A7", null);
				reg.agregar("P607A8", null);
				reg.agregar("P607_A1", null);
				reg.agregar("P607B", null);
				reg.agregar("P607C", null);
				reg.agregar("P607C2", null);
				reg.agregar("P607C3", null);
				reg.agregar("P607C4", null);
				reg.agregar("P607C5", null);
				reg.agregar("P607C6", null);
				reg.agregar("P607C7", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar607OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P607-"+item.getCodigo(),"P607",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap607(reg);
			}

		});
		
		gf607.setRestriccionInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				if(codigo.equals("03") || codigo.equals("05"))
					if (valor==Valor.SI && lista14.isEmpty())  
						return Configuracion.MSJ_CAP600_MENORES_14;
				return null;
			}
		});
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c607_tit));
		contenedor.addView(ly607 = createQuestionSection(R.string.p607, gf607.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		
		Periodo interv = DateUtil.getUltimosMeses(3,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly607, Util.getListHashMap("$", a+" a "+b));
		
		lista14 = enaho01Service.findCap200Menores14ParaCap604ByHogar(hogar);
//		if(lista14.isEmpty()) {
//			gf607.setRelevancia("3",false);
//			gf607.setRelevancia("5",false);
//		}
		
		gf607.setValue(new OnItemSetValue(enaho01Service.findCap607Entity2(hogar,null)) {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P607", it.getCodigo()+it.getSubCodigo());
			}
		});			
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		return gf607.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf607.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "607", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf607.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P607", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
	
}
