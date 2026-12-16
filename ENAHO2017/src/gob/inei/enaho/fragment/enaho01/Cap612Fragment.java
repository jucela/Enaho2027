package gob.inei.enaho.fragment.enaho01;

import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P612Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.model.entity.Cap612Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;

import java.util.List;

import util.StringUtil;
import util.form.respuesta.RegistroImpl;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TableRow;

public class Cap612Fragment 
extends Enaho01Fragment {

	private static final String FRAGMENTO = "612";
	private RegistroImpl rlt;
	
	GridFormComponent gf612;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	public RadioGroupOtherField rg22;
	RadioGroupOtherFieldInput in22;
	TextField textField22;
	public RadioGroupOtherField rg23;
	RadioGroupOtherFieldInput in23;
	TextField textField23;
	public RadioGroupOtherField rg24;
	RadioGroupOtherFieldInput in24;
	TextField textField24;
	public RadioGroupOtherField rg25;
	RadioGroupOtherFieldInput in25;
	TextField textField25;
	public RadioGroupOtherField rg26;
	RadioGroupOtherFieldInput in26;
	TextField textField26;
	public RadioGroupOtherField rg27;
	RadioGroupOtherFieldInput in27;
	TextField textField27;
	
	public RadioGroupOtherField rg10;
	RadioGroupOtherFieldInput in10;
	
	public ConglomeradoEntity conglomerado;
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 612";
	}
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		boolean reducir = EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar);
		conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		int mes = StringUtil.StringtoInt(conglomerado.mes);
		
		gf612 = new GridFormComponent(this, altoComponente, 600, P612Dialog.class);
		gf612.setMostrarValorSiNo(true);
		gf612.agregar("01", "Radio?");		
		gf612.agregar("02", "TV a color?");
		if(!reducir) {
			gf612.agregar("03", "TV blanco y negro?");
		}
		gf612.agregar("04", "Equipo de sonido?");		
		gf612.agregar("05", "DVD?");
		if(!reducir) {
			gf612.agregar("06", "Video grabadora?");
		}
		gf612.agregar("07", "Computadora/Laptop?");
		gf612.agregar("08", "Plancha eléctrica?");
		gf612.agregar("09", "Licuadora?");
		rg10 = gf612.agregar("10", "Cocina a gas?");
		if(!reducir) {
			gf612.agregar("11", "Cocina a kerosene?");
		}
		gf612.agregar("12", "Refrigeradora/congeladora?");
		gf612.agregar("13", "Lavadora de ropa?");
		gf612.agregar("14", "Horno microondas?");
		if(!reducir) {
			gf612.agregar("15", "Máquina de coser?");
		}
		gf612.agregar("16", "Bicicleta?");
		gf612.agregar("17", "Auto, camioneta?");
		gf612.agregar("18", "Motocicleta?");
		
		if(!reducir) {
			gf612.agregar("19", "Triciclo?");
		}
		
		gf612.agregar("20", "Mototaxi?");
		
		if(!reducir) {
			gf612.agregar("21", "Camión?");
		}
		
		if(Configuracion.nANHO>2022 || (Configuracion.nANHO==2022 && mes>=5)) {
			gf612.agregar("28", "Tablet?");
		}
		
		rg22 = gf612.agregarEspecifique("22", "Otro?").radioGroup;
		rg23 = gf612.agregarEspecifique("23", "Otro?").radioGroup;
		rg24 = gf612.agregarEspecifique("24", "Otro?").radioGroup;
		rg25 = gf612.agregarEspecifique("25", "Otro?").radioGroup;
		
		if(!reducir) {			
			rg26 = gf612.agregarEspecifique("26", "Otro?").radioGroup;
			if(Configuracion.nANHO>2022 || (Configuracion.nANHO==2022 && mes>=5)) {
				rg27 = gf612.agregarEspecifique("27", "Otro?").radioGroup;
			}
		}
		//textField23 = ((TextField)((LinearLayout)((TableRow)gf612.getFila(24)).getChildAt(1)).getChildAt(0));
		
        //System.out.println(className);
//        Class setClass2 = ((TableRow)gf612.getFila(21)).getChildAt(1).getClass();
//        String className2 = setClass2.getName();
//        Log.d("gf612","gf612: getchild(1)"+className2);
//        
//        Class setClass3 = ((LinearLayout)((TableRow)gf612.getFila(21)).getChildAt(1)).getChildAt(0).getClass();
//        String className3 = setClass3.getName();
//        Log.d("gf612","gf612: getchild(1).getchild(0)"+className3);
		
		//GridFormComponent.Data d = gf612.agregarEspecifique("22", "Otro?"); 		
//		d.radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {			
//			@Override
//			public void onCheckedChanged(RadioGroup arg0, int arg1) {
//				int x;
//				x = 1;
//			}
//		});
		
		
		gf612.setRequerido(true);
		gf612.setOmitible(false);
				
		gf612.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<Cap612Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap612Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					enaho01Service.guardarOtrosHogar(hogar, "P612", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P612N", item.getCodigo());
				reg.agregar("P612N1", P612Dialog.SUBCODIGO);
				reg.agregar("P612", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P612A", null);
				reg.agregar("P612B", null);
				reg.agregar("P612C", null);
				reg.agregar("P612C1", null);
				reg.agregar("P612G", null);
				reg.agregar("P612H", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				enaho01Service.guardarCap612(reg);
			}

		});
		
		gf612.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
								
				if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(),hogar)) {
					Integer valor22 = Integer.parseInt(rg22.getTagSelected("0").toString());				
					Integer valor23 = Integer.parseInt(rg23.getTagSelected("0").toString());				
					Integer valor24 = Integer.parseInt(rg24.getTagSelected("0").toString());
					Integer valor25 = Integer.parseInt(rg25.getTagSelected("0").toString());
					Integer valor26 = Integer.parseInt(rg26.getTagSelected("0").toString());
					//Integer valor27 = Integer.parseInt(rg27.getTagSelected("0").toString());
					
					if (codigo.equals("22") && valor== Valor.NO)  {
						if (valor23==0) { rg23.setTagSelected("2"); textField23.setEnabled(false); textField23.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
						if (valor24==0) { rg24.setTagSelected("2"); textField24.setEnabled(false); textField24.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
						if (valor25==0) { rg25.setTagSelected("2"); textField25.setEnabled(false); textField25.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
						if (valor26==0) { rg26.setTagSelected("2"); textField26.setEnabled(false); textField26.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
					}
					
					if (codigo.equals("23") && valor== Valor.SI)  {
						if (valor22 != 1) return "Debe completar los valores previos"; 
					} 
					
					if (codigo.equals("23") && valor== Valor.NO)  {
						if (valor24==0) { rg24.setTagSelected("2"); textField24.setEnabled(false); textField24.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
						if (valor25==0) { rg25.setTagSelected("2"); textField25.setEnabled(false); textField25.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
						if (valor26==0) { rg26.setTagSelected("2"); textField26.setEnabled(false); textField26.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
					}
					
					if (codigo.equals("24") && valor== Valor.SI)  {
						if (valor22 !=1 || valor23 != 1) return "Debe completar los valores previos"; 
					}
					
					if (codigo.equals("24") && valor== Valor.NO)  {				
						if (valor25==0) { rg25.setTagSelected("2"); textField25.setEnabled(false); textField25.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
						if (valor26==0) { rg26.setTagSelected("2"); textField26.setEnabled(false); textField26.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
					}
					
					if (codigo.equals("25") && valor== Valor.SI)  {
						if (valor22 !=1 || valor23 != 1 || valor24 != 1) return "Debe completar los valores previos"; 
					}
					
					if (codigo.equals("25") && valor== Valor.NO)  {
						if (valor26==0) { rg26.setTagSelected("2"); textField26.setEnabled(false); textField26.setBackgroundColor(getResources().getColor(R.color.griscabece)); }
					}
					
					if (codigo.equals("26") && valor== Valor.SI)  {
						if (valor22 !=1 || valor23 != 1 || valor24 != 1 || valor25 != 1) return "Debe completar los valores previos"; 
					}
					
					if (codigo.equals("27") && valor== Valor.SI)  {
						if (valor26 != 1) return "Debe completar los valores previos"; 
					}
				}
				return null;
			}
		});
		/*
		gf612.setAdvertenciaInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, Valor valor) throws Exception {
				Cap100Entity c = enaho01Service.findCap100EntityByHogar(getActivityParent().getHogar());
				if (codigo.equals("10") && valor== Valor.NO)  {
					if ((c.p113_2!=null && !c.p113_2.equals("2")) || (c.p113_3!=null && !c.p113_3.equals("3")) ) 
						return "Verificar respuesta en P612 ítem 10 (NO TIENE COCINA A GAS?),  si en Pgta. 113 (combustible para cocinar) registro código 1: (Gas GLP) o 2: (Gas natural)";
					else return null;
				} else return null;
			}
		});
		*/
		
		rg10.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(RadioGroup arg0, int arg1) {
				boolean isChecked = false;
				RadioButton checkedRadioButton = (RadioButton)arg0.findViewById(arg1);
				if (checkedRadioButton!=null) {
					isChecked = checkedRadioButton.isChecked();
					Cap100Entity c = enaho01Service.findCap100EntityByHogar(getActivityParent().getHogar());
					if (isChecked && checkedRadioButton.getText().toString().contains("No"))  {
						if ((c.p113_2!=null && !c.p113_2.equals("2")) || (c.p113_3!=null && !c.p113_3.equals("3")) ) 
							getCuestionarioContext().mostrarMensaje("Verificar respuesta en P612 ítem 10 (NO TIENE COCINA A GAS?),  si en Pgta. 113 (combustible para cocinar) registro código 1: (Gas GLP) o 2: (Gas natural)");					
					}
				}
				
				
			}
		});
		/*
		in10.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				Cap100Entity c = enaho01Service.findCap100EntityByHogar(getActivityParent().getHogar());
				if (valor!=null && valor.equals("2"))  {
					if ((c.p113_2!=null && !c.p113_2.equals("2")) || (c.p113_3!=null && !c.p113_3.equals("3")) ) 
						getCuestionarioContext().mostrarMensaje("Verificar respuesta en P612 ítem 10 (NO TIENE COCINA A GAS?),  si en Pgta. 113 (combustible para cocinar) registro código 1: (Gas GLP) o 2: (Gas natural)");					
				}				
			}
		});
		*/
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c612_tit));
		contenedor.addView(createQuestionSection(R.string.p612, gf612.component() ));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		gf612.setValue(new OnItemSetValue(enaho01Service.findCap612Entity(hogar)) {			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P612", it.getCodigo());
			}
		});
		
		if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(),hogar)) {
			textField22 = ((TextField)((LinearLayout)((LinearLayout)((TableRow)gf612.getFila(22)).getChildAt(0)).getChildAt(0)).getChildAt(1));
			textField23 = ((TextField)((LinearLayout)((LinearLayout)((TableRow)gf612.getFila(23)).getChildAt(0)).getChildAt(0)).getChildAt(1));
			textField24 = ((TextField)((LinearLayout)((LinearLayout)((TableRow)gf612.getFila(24)).getChildAt(0)).getChildAt(0)).getChildAt(1));
			textField25 = ((TextField)((LinearLayout)((LinearLayout)((TableRow)gf612.getFila(25)).getChildAt(0)).getChildAt(0)).getChildAt(1));
			textField26 = ((TextField)((LinearLayout)((LinearLayout)((TableRow)gf612.getFila(26)).getChildAt(0)).getChildAt(0)).getChildAt(1));
			
			if(rg27!=null)
				textField27 = ((TextField)((LinearLayout)((LinearLayout)((TableRow)gf612.getFila(27)).getChildAt(0)).getChildAt(0)).getChildAt(1));
		}
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf612.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf612.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "612", "1", this);
	}
	
	
}
