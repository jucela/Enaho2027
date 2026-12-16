package gob.inei.enaho.fragment.enaho01a;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.util.Date;

import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

//PREGUNTA 545
public class Cap500Fragment_010_P544 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_10";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	GridFormComponent grid544;
	GridFormComponentInput inP544;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP5441;	
	
	@FieldAnnotation(orderIndex=2) 
	public IntegerField inP5441;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP5442;
	
	@FieldAnnotation(orderIndex=4) 
	public IntegerField inP5442;
	
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rgP5443;
	
	@FieldAnnotation(orderIndex=6) 
	public IntegerField inP5443;
	
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rgP5444;
	
	@FieldAnnotation(orderIndex=8) 
	public IntegerField inP5444;
	
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rgP5445;
	
	@FieldAnnotation(orderIndex=10) 
	public IntegerField inP5445;
	
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rgP5446;
	
	@FieldAnnotation(orderIndex=12) 
	public IntegerField inP5446;
	
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP5447;
	
	@FieldAnnotation(orderIndex=14) 
	public IntegerField inP5447;
	
	//@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rgP5448;
	
	//@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rgP5449;	
	
	//@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rgP54410;	
	
	@FieldAnnotation(orderIndex=15) 
	public RadioGroupOtherField rgP54411;
	
	@FieldAnnotation(orderIndex=16) 
	public IntegerField inP54411;
	
	
	//@FieldAnnotation(orderIndex=14) 
	public TextField txtP54411;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500A cap;
	private CAMPOENA01A_CAP_500 cap500;
	public LinearLayout ly544;
	
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				reg.agregar("COMPLETO", "1");
				
				enaho01AService.guardarCap500A(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
				
		// TODO Inicializar componentes aquí
		/////////////////////////////////////
		grid544 = new GridFormComponent(this,altoComponente,430,null,false,1);
		grid544.setAnchoRadioGroup(210);
		inP544 = new GridFormComponentInput(grid544);
		miembro = getActivityParent().getMiembro();
		cap500 = enaho01AService.findCap500Entity(miembro);
		inP544.setOnAgregarListener(new GridFormComponentInput.OnAgregarListener() {			
			@Override
			public void onAgregar(String key, RadioGroupOtherFieldInput in) throws Exception {
				IntegerField txtMonto = new IntegerField(getActivity()).size(altoComponente, 130);
				if (key.equals("1")) inP5441 = txtMonto;
				if (key.equals("2")) inP5442 = txtMonto;
				if (key.equals("3")) inP5443 = txtMonto;
				if (key.equals("4")) inP5444 = txtMonto;
				if (key.equals("5")) inP5445 = txtMonto;
				if (key.equals("6")) inP5446 = txtMonto;
				if (key.equals("7")) inP5447 = txtMonto;
				if (key.equals("8")) inP54411 = txtMonto;
				txtMonto.setHint("Monto S/.");
				grid544.addComponent(txtMonto);
				
				final Input1 inMonto = new IntegerFieldInput(txtMonto)
				.setOmitible(true, Input.MISSING_6)
				.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						if(!valor.isEmpty()) {
							int m = Integer.parseInt(valor);
							if(m==0)
								return  "El monto en S/. no puede ser 0";
						}
						return null;
					}
				})
				;
				in.agregar("P544"+key+"B", inMonto);
				
				in.setOnCambioValorListener(new OnCambioValor1Listener() {
					@Override
					public void onCambioValor(String valor) throws Exception {
						boolean r = valor.equals("1");
						inMonto.setRelevancia(r);						
					}
				});
				final String opcion = key; 
				in.addAdvertencia(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						
						//YAMILE: P510 (TRABAJA PARA) y P511A (TIPO DE CONTRATO)  validados con TIPO DE SEGURO (P419) Y  P419B (QUIEN APORTA)
						if (valor.equals("2") && cap500.p511a!=null) {//Si no recibió dinero
							
							if(cap500.p511a.equals("1")) {//1 (Contrato indefinido, nombrado, permanente)
								if((opcion.equals("1") || opcion.equals("2")|| opcion.equals("3") || opcion.equals("4")))
									return "Verifique respuesta, pregunta 511A tipo de contrato es 'indefinido, nombrado, permanente', debe haber información en monto";
							}
							else if(cap500.p511a.equals("6")) {//6 (Régimen Especial de Contratación Administrativa (CAS))
								int meses = cap500.mesesTrabajadosOcupacionPrincipal();
								
								if(meses>12 && (opcion.equals("1") || opcion.equals("2") || opcion.equals("3")))
									return "Verifique respuesta, pregunta 511A tipo de contrato es 'CAS', debe haber información en monto";
								if( (meses>=3 && meses<12) && (opcion.equals("1") || opcion.equals("2")) )
									return "Verifique respuesta, pregunta 511A tipo de contrato es 'CAS', puede haber información en monto dependiendo del mes que haya empezado a laborar";
							}
							
						}
						
						return null;
					}
				});
				
			}
		});
		
		rgP5441 = inP544.agregar("1", R.string.campoena01a_cap_500p544_1,"P5441A").getView().size(WRAP_CONTENT, 250);
//		rgP5441.setOrientation(LinearLayout.VERTICAL);		
		rgP5442 = inP544.agregar("2", R.string.campoena01a_cap_500p544_2,"P5442A").getView().size(WRAP_CONTENT, 250);
//		rgP5442.setOrientation(LinearLayout.VERTICAL);
		rgP5443 = inP544.agregar("3", R.string.campoena01a_cap_500p544_3,"P5443A").getView().size(WRAP_CONTENT, 250);
//		rgP5443.setOrientation(LinearLayout.VERTICAL);
//		rgP5443.setGravity(Gravity.CENTER_VERTICAL);
		rgP5444 = inP544.agregar("4", R.string.campoena01a_cap_500p544_4,100,"P5444A").getView().size(WRAP_CONTENT, 250);
//		rgP5444.setOrientation(LinearLayout.VERTICAL);
		rgP5445 = inP544.agregar("5", R.string.campoena01a_cap_500p544_5,"P5445A").getView().size(altoComponente+70, 250);
//		rgP5445.setOrientation(LinearLayout.VERTICAL);
//		rgP5445.setGravity(Gravity.CENTER_VERTICAL);
		rgP5446 = inP544.agregar("6", R.string.campoena01a_cap_500p544_6,"P5446A").getView().size(altoComponente+70, 250);
//		rgP5446.setOrientation(LinearLayout.VERTICAL);
//		rgP5446.setGravity(Gravity.CENTER_VERTICAL);
		rgP5447 = inP544.agregar("7", R.string.campoena01a_cap_500p544_7,"P5447A").getView().size(WRAP_CONTENT, 250);
//		rgP5447.setOrientation(LinearLayout.VERTICAL);
//		rgP5447.setGravity(Gravity.CENTER_VERTICAL);
		rgP54411 = inP544.agregarOtro("8", R.string.campoena01a_cap_500p544_8,"P5448A",
				new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P544", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P544", "1", valor);
			}
		}).radioGroup.size(WRAP_CONTENT, 250);
//		rgP54411.setOrientation(LinearLayout.VERTICAL);
		
		f.agregar(inP544);		
		
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p544_tit));
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p544_hint));
		
		contenedor.addView(ly544 = createQuestionSection(R.string.campoena01a_cap_500p544, Gravity.START, grid544.component() ));
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();	
		Date fecha = enaho01AService.findCap500Entity(miembro).getFechaEntrevistaCapitulo();
		Periodo interv = DateUtil.getUltimosMeses(12,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly544, Util.getListHashMap("$", a+" a "+b));
//		cap = enaho01AService.findCap500AEntity(miembro);		
		entityToFormulario(cap, f);
		
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		CAMPOENA01A_CAP_500A cap500A = enaho01AService.findCap500AEntity(miembro);
		
		if(cap500A.tieneP541_P543()) {
			return FragmentoEnaho.CAP500_9.ordinal();
		}
		else if(cap500A.tieneP538_P540()) {
			return FragmentoEnaho.CAP500_8.ordinal();
		}
		else if(cap500A.tieneP537()) {
			return FragmentoEnaho.CAP500_7.ordinal();
		}
		
		else if(cap500A.tieneP530()) {
			return FragmentoEnaho.CAP500_6.ordinal();
		}
		
		return FragmentoEnaho.CAP500_5.ordinal();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();		
		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
		cap = enaho01AService.findCap500AEntity(miembro);
		/*
		//observado anterior 
		//if ((!(cap500.p507==null) && !cap500.p507.matches("[1,2,5]")) || (!(cap500.p517==null) && !cap500.p507.matches("[1,2,5]"))) {	
		if ((!(cap500.p507==null) && !cap500.p507.matches("[1,2,5]")) || (!(cap500.p517==null) && !cap500.p517.matches("[1,2,5]"))) {			
		} else {
			if(adelantar) {
				getActivityParent().continuar();
				enaho01AService.limpiar544(miembro);//Correo de Sonia: RV: Remito  XML Conglomerado8616 selección. 065 ENAHO Pasco				
			}
			else
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_9.ordinal());
		}*/
		if(!cap.correspondeP544(getActivity(),cap500)) {
			if(adelantar) {
				getActivityParent().continuar();
				enaho01AService.limpiar544(miembro);//Correo de Sonia: RV: Remito  XML Conglomerado8616 selección. 065 ENAHO Pasco				
			}
			else
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_9.ordinal());
			return false;
		}
		
		return true;//para que continue con cargarDatosOrThrow()
	}
	
}
