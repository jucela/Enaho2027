package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;

import org.json.JSONException;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_004_P519 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_4";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	public LinearLayout ly520;
	public LinearLayout ly520a;
	public LinearLayout ly521a;
//	public LinearLayout ly521b;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg519;
	Input1 in519;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt520;
	Input1 in520;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rg520A;
	Input1 in520A;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rg521;
	Input1 in521;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rg521A;
	Input1 in521A;
	
//	@FieldAnnotation(orderIndex=6)
//	public IntegerField txt521B1;
//	Input1 in521B1;
//	
//	@FieldAnnotation(orderIndex=7)
//	public CheckBoxField cb521B2;
//	Input1 in521B2;
			
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap;
	
	private LinearLayout ly519;
	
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
				
			
				enaho01AService.guardarCap500(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		rg519 = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);		
		in519 = new RadioGroupOtherFieldInput(rg519)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				if(!valor.isEmpty()) {
				String c519 = valor;
				in520.setRelevancia(c519.equals("2"));
				in520A.setRelevancia(c519.equals("2"));
				
				if(c519.equals("2")) {
					in520.requestFocus();					
				}
				else {
					in521.requestFocus();
				}
				
				}
				
			}
		})
		.addRestriccionSinPrefijo(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c502 = cap.p502; 
				String c503 = cap.p503; 
				int n513t = Integer.parseInt(cap.p513t); 
				String c519 = valor;
				
				if(c502==null) c502 = "";
				if(c503==null) c503 = "";
						
				if( c502.equals("1") )
					if( !(n513t== 0 && c519.equals("2")) )
		                return "Error 519: Si P502=1 entonces p519=2";

		        if( c503.equals("1") )
		            if( !(n513t== 0 && c519.equals("2")) )
		                return "Error 519: Si P503=1 entonces p519=2";
				        
				return null;
			}
		})
		;
		f.agregar("P519",in519);

		txt520 = new IntegerField(getActivity()).size(altoComponente, 100).maxLength(3);
		in520 = new IntegerFieldInput(txt520)
		.setOmitible(true, Input.MISSING_3)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int n520 = Integer.parseInt(valor);
				if(n520 >= 130)
					return "El total de horas de todas las ocupaciones no puede exceder las 130 horas";				
				return null;
			}
		})
		;
		f.agregar("P520",in520);
		
		rg520A = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p520a_1,R.string.campoena01a_cap_500p520a_2,R.string.campoena01a_cap_500p520a_3,R.string.campoena01a_cap_500p520a_4,R.string.campoena01a_cap_500p520a_5,R.string.campoena01a_cap_500p520a_6,R.string.campoena01a_cap_500p520a_7,R.string.campoena01a_cap_500p520a_8,R.string.campoena01a_cap_500p520a_9).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		in520A = new RadioGroupOtherFieldInput(rg520A)
		.agregarOtro("9", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P520A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P520A", "1", valor);
			}
		})
		;
		f.agregar("P520A",in520A);
		
		rg521 = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);		
		in521 = new RadioGroupOtherFieldInput(rg521)
		.agregar("9", "Omisión")
		.setOmitible(true,"9")	
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String c521 = valor;
				
				if(!valor.isEmpty()) {
				boolean r = c521.equals("1");
				
				in521A.setRelevancia(r);
//				in521B2.setRelevancia(r);
				}
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c521 = valor;
				if(cap.informacionEsDirecta())
					if(!c521.matches("[12]"))
	                	return "Si la información es directa entonces en la pregunta 521 la respuesta es 1 ó 2";	                
				return null;
			}
		})
		;
		f.agregar("P521",in521);
		
		rg521A = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);		
		in521A = new RadioGroupOtherFieldInput(rg521A)
		.agregar("9", "Omisión")
		.setOmitible(true,"9")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty()) {
//				String c521a = valor;
//				in521B2.setRelevancia(c521a.equals("1"));
				}
			}
		})
		;
		f.agregar("P521A",in521A);
		
		/*
		txt521B1 = new IntegerField(getActivity()).size(altoComponente, 100).maxLength(2);
		in521B1 = new IntegerFieldInput(txt521B1)
		.setOmitible(true,"99")	
		;
		f.agregar("P521B1",in521B1);
				
		cb521B2 = new CheckBoxField(parent);
		cb521B2.setTag("1:0");
		cb521B2.setText("1. NO SABE");
		in521B2 = new CheckBoxFieldInput(cb521B2)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
					boolean b521b2 = valor.equals("1");
					if(!b521b2)
						{txt521B1.setVisibility(View.VISIBLE);
						in521B1.setRequerido(true);
						in521B1.setOmitible(true,"99");}
					else{
						in521B1.setValor("");
						in521B1.setOmitible(false);
						in521B1.setRequerido(false);
						txt521B1.setVisibility(View.GONE);}
					//in521B2.setRelevancia(!b521b2); 
				
			}
		})
		;
		in521B2.agregar(in521B1);
		f.agregar("P521B2",in521B2);
		*/	
		
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		miembro = getActivityParent().getMiembro();
		
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p519_tit));
		contenedor.addView(ly519 = createQuestionSection(R.string.campoena01a_cap_500p519,Gravity.START, rg519));
		contenedor.addView(ly520 = createQuestionSection(R.string.campoena01a_cap_500p520,Gravity.START, createQuestionLabel(R.string.campoena01a_cap_500p520n), txt520));
		in520.setContenedor(new ContenedorGoneView(ly520));
		contenedor.addView(ly520a = createQuestionSection(R.string.campoena01a_cap_500p520a,Gravity.START, rg520A));
		in520A.setContenedor(new ContenedorGoneView(ly520a));
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p521,Gravity.START, rg521));
		
		contenedor.addView(ly521a = createQuestionSection(R.string.campoena01a_cap_500p521a,Gravity.START, rg521A));
		in521A.setContenedor(new ContenedorGoneView(ly521a));
		
//		contenedor.addView(ly521b = createQuestionSection(R.string.campoena01a_cap_500p521b,Gravity.START,createQuestionLabel(R.string.campoena01a_cap_500p521bn), txt521B1, cb521B2 ));		
//		in521B1.setContenedor(new ContenedorGoneView(ly521b));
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
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
				
		cap = enaho01AService.findCap500Entity(miembro);
		entityToFormulario(cap, f);
		
		//Calculo del RECUADRO D
		replaceText(ly519, Util.getListHashMap("$", ""+cap.getTotalHorasTrabajadas() ));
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
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	

}
