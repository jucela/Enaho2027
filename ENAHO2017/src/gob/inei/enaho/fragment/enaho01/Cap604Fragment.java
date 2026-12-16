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
import gob.inei.enaho.fragment.enaho01.dialog.P604Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap604Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;

public class Cap604Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "604";
	private RegistroImpl rlt;

	GridFormComponent gf604;
	LinearLayout ly604;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	List<Cap200Entity> lista14;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 604";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		
		gf604 = new GridFormComponent(this, altoComponente, 600, P604Dialog.class);
		gf604.setMostrarValorSiNo(true);
		
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap604Entity> lista = enaho01Service.findCap604Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap604Entity c : lista) {
				if("02".equals(c.p604n1) && c.p604n.matches("(01|02)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf604.agregarTitulo("VERSION AGRUPADA");
				gf604.agregar("01","02", "TRANSPORTES (Gasolina, petróleo, reparación de vehículos, viaje por estudio o trabajo, etc.");
				gf604.agregar("02","02", "COMUNICACIONES (Teléfono público para menores de 14 años, compra de equipo móvil y accesorios, etc.)");
				gf604.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		
		gf604.agregarTitulo("TRANSPORTES");
		gf604.agregar("01","01", "¿Gasolina?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "01")));
		gf604.agregar("02","01", "¿Petróleo?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "02")));
		gf604.agregar("03","01", "¿Reparación y conservación de vehículo (lavado, cambio de aceite, etc.)?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "03")));
		gf604.agregar("04","01", "¿Transporte público urbano e interurbano para menores de 14 años?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "04")));
		
		gf604.agregar("05","01", "¿Viaje por estudio o trabajo (Nivel nacional e internacional)?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "05")));
		gf604.agregar("06","01", "¿Viaje por turismo (Nacional e internacional)?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "06")));		
		gf604.agregar("07","01", "¿Viaje por motivo familiar?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "07")));
	
		gf604.agregar("08","01", "¿Transporte en mototaxi para menores de 14 años?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "08")));		
		gf604.agregarEspecifiqueSoloLectura("09","00","¿Otros?                      ");
				
		gf604.agregarTitulo("COMUNICACIONES");
		gf604.agregar("10","01", "¿Teléfono público para menores de 14 años (monedero,locutorio,etc.)?", new OpcionesGridForm().setBoton(crearBotonSondeo("604", "10")));
		gf604.agregar("11","01", "¿Correo?");
		//gf604.agregar("12","01", "¿Servicio de FAX?");
		//gf604.agregar("14","01", "¿Internet móvil prepago?");
		gf604.agregarEspecifiqueSoloLectura("13","00","¿Otros (accesorios para celulares, compra de equipo telefónico móvil, etc.)?");
		
		
		gf604.setRequerido(true);
		gf604.setOmitible(false);
		
		gf604.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<Cap604Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap604Entity2(hogar,null);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {			
				
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P604N", item.getCodigo());
				reg.agregar("P604N1", item.getSubCodigo());
				reg.agregar("P604", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P604A1", null);
				reg.agregar("P604A2", null);
				reg.agregar("P604A3", null);
				reg.agregar("P604A4", null);
				reg.agregar("P604A5", null);
				reg.agregar("P604A6", null);
				reg.agregar("P604A7", null);
				reg.agregar("P604A8", null);
				reg.agregar("P604_A1", null);
				reg.agregar("P604B", null);				
				reg.agregar("P604C", null);
				reg.agregar("P604C2", null);
				reg.agregar("P604C3", null);
				reg.agregar("P604C4", null);
				reg.agregar("P604C5", null);
				reg.agregar("P604C6", null);
				reg.agregar("P604C7", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar604OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P604-"+item.getCodigo(),"P604",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap604(reg);
			}
		});
		
		gf604.setRestriccionInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				if(codigo.equals("04") || codigo.equals("08") || codigo.equals("10"))
					if (valor==Valor.SI && lista14.isEmpty())  
						return Configuracion.MSJ_CAP600_MENORES_14;
				/*
				if(codigo.equals("14")) {
					Cap100Entity c = enaho01Service.findCap100EntityByHogar(getActivityParent().getHogar());
					if ("3".equals(c.p114b_3)) {
						if (valor==Valor.NO) {
							return "Item 14 si corresponde";
						}
					}
					else {
						if (valor==Valor.SI) {
							return "Item 14 no corresponde";
						}
					}
				}
				*/
				return null;
			}
		});		
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c604_tit));
		contenedor.addView(ly604 = createQuestionSection(R.string.p604, gf604.component()));		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		replaceText(ly604, Util.getListHashMap("$", DateUtil.getMesAnhoAnterior(fecha)));		
		lista14 = enaho01Service.findCap200Menores14ParaCap604ByHogar(hogar);		
		gf604.setValue(new OnItemSetValue(enaho01Service.findCap604Entity2(hogar,null)) {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P604", it.getCodigo()+it.getSubCodigo());
			}
		});
		
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf604.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf604.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "604", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf604.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P604", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
		
}
