package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;
import java.util.Calendar;

import org.json.JSONException;

import android.annotation.SuppressLint;
import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.SubItems;
import gob.inei.enaho.dnce.components.input.UbigeoComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.CheckBoxInput;
import util.android.form.respuesta.TextViewInput;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;


public class Cap300Fragment_002_P303 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "300_2";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP303;   //radio 303
	Input1 in303;
	@FieldAnnotation(orderIndex=2) 
	public SpinnerField spnP304A;
	Input1 in304A;
	@FieldAnnotation(orderIndex=3) 
	public SpinnerField spnP304B;
	SpinnerFieldInput in304B;
	@FieldAnnotation(orderIndex=4) 
	public SpinnerField spnP304C;
	SpinnerFieldInput in304C;
	@FieldAnnotation(orderIndex=5) 
	public SpinnerField spnP304D;
	Input1 in304D;
	@FieldAnnotation(orderIndex=6) 
	public RadioGroupOtherField rgP305;
	Input1 in305;
	@FieldAnnotation(orderIndex=7) 
	public TextField txtP305_O;
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgP306;
	Input1 in306;
	@FieldAnnotation(orderIndex=9) 
	public SpinnerField spnP308A;
	Input1 in308A;
	@FieldAnnotation(orderIndex=10) 
	public SpinnerField spnP308B;
	SpinnerFieldInput in308B;
	@FieldAnnotation(orderIndex=11) 
	public SpinnerField spnP308C;
	SpinnerFieldInput in308C;
	@FieldAnnotation(orderIndex=12) 
	public SpinnerField spnP308D;
	Input1 in308D;
	
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP307D;
	Input1 in307D;
	
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP307;
	Input1 in307;	
	
	@FieldAnnotation(orderIndex=14) 
	public RadioGroupOtherField rgP307C;
	Input1 in307C;
	
	public CheckGroupOtherField cgP307A;
	Input1 in307A;
	public CheckGroupOtherField cgP307B;
	Input1 in307B;
	
	GrupoInputImpl g308B;
	@FieldAnnotation(orderIndex=15) 
	public RadioGroupOtherField rgP308B1;
	Input1 in308B1;
	@FieldAnnotation(orderIndex=16) 
	public RadioGroupOtherField rgP308B2;
	Input1 in308B2;
	@FieldAnnotation(orderIndex=17) 
	public RadioGroupOtherField rgP308B3;
	Input1 in308B3;
	@FieldAnnotation(orderIndex=18) 
	public RadioGroupOtherField rgP308B4;
	Input1 in308B4;
	@FieldAnnotation(orderIndex=19) 
	public RadioGroupOtherField rgP308B5;
	Input1 in308B5;
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Formulario f1;
	private Cap200Entity miembro;
	private String p301a;
	private String p301b;
	private String p301c;
	private String p301d;
	//private String vp305;
	private Integer anioNac =0;
	
	protected CAMPOENA01A_CAP_300 cap300;
	
	private String anhoPasado;
	
	private LinearLayout ly303;
	private LinearLayout ly304;
	private LinearLayout ly305;
	private LinearLayout ly308;
	private LinearLayout ly307;
	private LinearLayout ly307D;
//	private LinearLayout ly308b;
	
	
	private GrupoInputImpl g308c;
	@FieldAnnotation(orderIndex = 20)
	public CheckBoxField cb308c1;	
	private Input1 in308c1;
	private UbigeoComponent ub308c;
	@FieldAnnotation(orderIndex = 21)
	public TextField txt308c;
	private TextViewInput in308c2;
	
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 300";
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
				
				enaho01AService.guardarCap300(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		f1 = new Formulario(this.getCuestionarioContext());
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				if(EnahoUtil.aplicarCuestionarioCovid(getParent(),miembro)) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});			
				}
			}
		});
	
		
		// TODO Inicializar componentes aquí
		rgP303=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in303 = new RadioGroupOtherFieldInput(rgP303)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in304A.setRelevancia(r);
				in305.setRelevancia(r);
				
//				if(r){
					CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
					String c301a = cap.p301a;
					System.out.println("Valor 301A-304A-308A**:"+c301a+"-"+0+"-"+0);

//				}
				
			}
		})
		;
		f.agregar("P303",in303);
		

		
		spnP304A=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		
		in304A = new SpinnerFieldInput(spnP304A)		
		.setEtiquetaCorta("P304 Nivel")
		.agregar("1", "Educación Inicial")
		.agregar("2", "Primaria")
		.agregar("3", "Secundaria")
		.agregar("7", "Básica especial")
		.agregar("4", "Superior No Universitaria")
		.agregar("5", "Superior Universitaria")
		//.agregar("6", "Maestría/Doctorado")
		.agregar("8", "Maestría")
		.agregar("9", "Doctorado")
		//.agregar("9", "No sabe/no responde")
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {	
				
				CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
				String c301a = cap.p301a;
				String c308a = in308A.getValor(); if (c308a==null) c308a="";
				System.out.println("Valor 301A-304A-308A:"+c301a+"-"+valor+"-"+c308a);
				validateP307D(valor,c308a);
				

				String msj = "Error. No hay relación con el Nivel de la pregunta P301...";
				if(p301a.equals("01") && valor.matches("[3456789]")) {//2
					return msj;
				}
				if(p301a.equals("02") && valor.matches("[3456789]")) {
					return msj;
				}
				if(p301a.equals("03") && valor.matches("[3456789]")) {
					return msj;
				}
				if(p301a.equals("04") && valor.matches("[1456789]")) {
					return msj;
				}
				if(p301a.equals("05") && valor.matches("[12456789]")) {
					return msj;
				}
				if(p301a.equals("06") && valor.matches("[12]")) {
					return msj;
				}
				if(p301a.equals("07") && valor.matches("[123]")) {
					return msj;
				}
				if(p301a.equals("08") && valor.matches("[123]")) {
					return msj;
				}
				if(p301a.equals("09") && valor.matches("[123]")) {
					return msj;
				}
				if(p301a.equals("10") && valor.matches("[123]")) {
					return msj;
				}
				//if(p301a.equals("11") && valor.matches("[123]")) {
				if((p301a.equals("13") || p301a.equals("14")) && valor.matches("[123]")) {
					return msj;
				}
				if(p301a.equals("12") && valor.matches("[12345689]")) {
					return msj;
				}
				return null;
			}
		})
		//.setOmitible(true, "9")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				int anio = Calendar.getInstance().get(Calendar.YEAR);
				anioNac = anio-StringUtil.StringtoInt(miembro.p208a);
				String c304a = valor;
				in304B.limpiarItems();
				in304C.limpiarItems();
				
				in304B.setRelevancia(true);
				in304C.setRelevanciaFija(false);
				
				if(c304a.equals("1")) {					
					in304B.agregar("0", "0 Años");
					in304B.agregar("1", "1er. Año");
					in304B.agregar("2", "2do. Año");
					in304B.agregar("3", "3er. Año");
					//vp305="";
				}
				else if(c304a.matches("[2]")) {
					in304B.agregar("0", "Pase");
					in304B.agregar("1", "1er. Año");
					in304B.agregar("2", "2do. Año");
					in304B.agregar("3", "3er. Año");
					in304B.agregar("4", "4to. Año");
					
					in304C.agregar("1", "1er. Grado");
					in304C.agregar("2", "2do. Grado");
					in304C.agregar("3", "3er. Grado");
					in304C.agregar("4", "4to. Grado");
					in304C.agregar("5", "5to. Grado");
					in304C.agregar("6", "6to. Grado");
					in304C.setRelevanciaFija(null);
					//vp305="";
					//if (anioNac<=1966) {
					in304B.setRelevancia(false);
					//}else {
						//in304B.setRelevancia(true);
					//}
					in304C.setRelevancia(!in304B.isRelevante());
				}
				else if(c304a.matches("[3,4]")) {
					in304B.agregar("1", "1er. Año");
					in304B.agregar("2", "2do. Año");
					in304B.agregar("3", "3er. Año");
					in304B.agregar("4", "4to. Año");
					in304B.agregar("5", "5to. Año");
					//vp305="";
				}
				else if(c304a.matches("[5]")) {
					in304B.agregar("1", "1er. Año");
					in304B.agregar("2", "2do. Año");
					in304B.agregar("3", "3er. Año");
					in304B.agregar("4", "4to. Año");
					in304B.agregar("5", "5to. Año");
					in304B.agregar("6", "6to. Año");
					in304B.agregar("7", "7mo. Año");
					//vp305="";
				}
				//else if(c304a.matches("[6]")) {
				else if(c304a.matches("[8,9]")) {
					in304B.agregar("1", "1er. Año");
					in304B.agregar("2", "2do. Año");
					in304B.agregar("3", "3er. Año");
					//vp305="";
				}
				else if(c304a.matches("[7]")) {
//					String grado = enaho01AService.findGradoCap300Entity(miembro); grado=grado.equals("")?"0":grado;
//					String ano = enaho01AService.findAnoCap300Entity(miembro); ano=ano.equals("")?"0":ano;
//					in304B.agregar("1", "1er. Año");
//					in304B.agregar("2", "2do. Año");
//					in304B.agregar("3", "3er. Año");
//					in304B.agregar("4", "4to. Año");
					//in304B.agregar("5", "5to. Año");						
					//in304B.agregar("6", "6to. Año"); Revision - Enaho 2017 - vers. - 1.8
					in304C.agregar("1", "1er. Grado");
					in304C.agregar("2", "2do. Grado");
					in304C.agregar("3", "3er. Grado");
					in304C.agregar("4", "4to. Grado");
					in304C.agregar("5", "5to. Grado");
					in304C.agregar("6", "6to. Grado");
//					if (Integer.parseInt(ano)>0) {
//						in304C.setRelevancia(false);
//						
//					}
//					if (Integer.parseInt(grado)>0) {
						in304C.setRelevanciaFija(null);
						in304C.setRelevancia(true);
						in304B.setRelevancia(false);						
					//}
										
				}
			}
		})
		.addRestriccion(new P304A(this, anioNac))
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
				String c301a = cap.p301a;
				int n301a = StringUtil.StringtoInt(c301a);
				int n304a = StringUtil.StringtoInt(in304A.getValor());
				
				if(n301a>7 && n304a<4)	
					return "Incorrección entre Niveles p301a=" + c301a + " y p304a=" + n304a;
				
				return null;
			}
		})
		;
		
		f.agregar("P304A",in304A);
		
		spnP304B=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);		
		in304B = new SpinnerFieldInput(spnP304B);
		in304B.setEtiquetaCorta("P304 Año");
		in304B.setMostrarSoloEtiqueta();
		/////Restriccioninmediata
		in304B.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {	

				String msj = "Revise las relaciones entre las preguntas 301 y 304.";
				if (valor==null) valor="";
				String c304a = in304A.getValor(); if (c304a==null) c304a="";
				int i304b = StringUtil.StringtoInt(valor);
				int i301b = StringUtil.StringtoInt(p301b);
				int anio = Calendar.getInstance().get(Calendar.YEAR);
				int anioNac = anio-StringUtil.StringtoInt(miembro.p208a);
				/*if(valor.matches("[234]") && p301a.equals("01") && c304a.equals("1")) {
					return msj;
				}*/
				if( (i304b<i301b || i304b-1>i301b) && p301a.equals("02") && c304a.equals("1")) {
					return msj;
				}
				//////////
				
				if (anioNac<=(Configuracion.anhoPrimariaAnhosGrados+1)) {
					if( (i304b<i301b || i304b-1>i301b) && p301a.equals("03") && c304a.equals("2")) {
						return msj;
					}
					if( (i304b<i301b || i304b-1>i301b) && p301a.equals("04") && c304a.equals("2")) {
						return msj;
					}
				}
				////
				if (valor.matches("[234567]") && p301a.equals("08") && c304a.equals("5")) {
					return msj;
				}
				if( valor.matches("[2345]") && p301a.equals("04") && c304a.equals("3")) {
					return msj;
				}
				if((i304b<i301b || i304b-1>i301b) && p301a.equals("05") && c304a.equals("3")) {
					return msj;
				}
				if((i304b<i301b || i304b-1>i301b) && p301a.equals("06") && c304a.equals("3")) {
					return msj;
				}
				if( valor.matches("[2345]") && p301a.equals("06") && c304a.equals("4")) {
					return msj;
				}
				if( valor.matches("[234567]") && p301a.equals("06") && c304a.equals("5")) {
					return msj;
				}
				if( (i304b<i301b || i304b-1>i301b)  && p301a.equals("07") && c304a.equals("4")) {
					return msj;
				}
				if( (i304b<i301b || i304b>i301b)  && p301a.equals("08") && c304a.equals("4")) {
					return msj;
				}
				if( (i304b<i301b || i304b-1>i301b)  && p301a.equals("09") && c304a.equals("5") && i304b!=0) {//@OBSERVACION Observaciones V 1.6 2
					return msj;
				}
				/*if( (i304b<i301b || i304b>i301b)  && p301a.equals("10") && c304a.equals("5")) {
					return msj;
				}*/
				
				if((i304b!=0 ) && (i304b<i301b || i304b-1>i301b) && p301a.equals("12") && c304a.equals("7")) {
					return msj;
				}
				
				return null;
			}
		});
		in304B.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//p301a
				
				//vp305="";
				//String c304a = in304A.getValor();
				/*if(p301a.equals("01") && c304a.equals("1")) {//valor.matches("[234]") &&
					vp305="2";
				}*/
//				if(in304A.getValor()!=null && in304A.getValor().equals("7")) {
//					if(valor.isEmpty()) {
//						in304C.setRelevanciaFija(null);
//						in304C.setRelevancia(true);
//					}
//					else {
//						in304C.setRelevanciaFija(null);
//						in304C.setRelevancia(false);
//					}
//				} else {
					in304C.setRelevancia(valor.isEmpty());
				//}
			}
		})
		.setOmitible(true, "9")
		;
		in304A.agregar(in304B);
		f.agregar("P304B",in304B);
		
		spnP304C=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		in304C = new SpinnerFieldInput(spnP304C);
		in304C.setEtiquetaCorta("P304 Grado");
		in304C.setMostrarSoloEtiqueta();
		in304C.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//in304B.setRelevancia(valor.isEmpty());
//				if(in304A.getValor()!=null && in304A.getValor().equals("7")) {
//					if(valor.isEmpty()) {
//						in304B.setRelevancia(true);
//					}
//					else {
//						in304B.setRelevancia(false);
//					}
//				}
			}
		})
		.setOmitible(true, "9")
		;
		in304A.agregar(in304C);
		f.agregar("P304C",in304C);
		
		spnP304D=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		in304D = new SpinnerFieldInput(spnP304D)
		.setEtiquetaCorta("P304 Centro de estudios")
		.agregar("1", "Estatal")
		.agregar("2", "No Estatal")
		.agregar("9", "No sabe/no responde")
		.setOmitible(true, "9")
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String msg = null;
				if (!p301d.equals(valor)) {
					msg = "Centro de estudios diferentes en las preguntas P301 y P304";
				}
				return msg;
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
				String c301a = cap.p301a;
				if(!c301a.equals("1") && in304D.isVacio())
					return "Seleccione el centro de estudios";
				return null;
			}
		})
		;
		in304A.agregar(in304D);
		f.agregar("P304D",in304D);
		/////////////////////////////////////////////////////////////
		
		rgP305=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p305_1,R.string.campoena01a_cap_300p305_2,R.string.campoena01a_cap_300p305_3,R.string.campoena01a_cap_300p305_4,R.string.campoena01a_cap_300p305_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);

		txtP305_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		//rgP305.agregarEspecifique(4,txtP305_O); 
		
		in305 = new RadioGroupOtherFieldInput(rgP305)
		.agregarOtro("4", txtP305_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P305", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P305", "1", valor);
			}
		})
		.addRestriccion(new P305(this, anioNac))
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
			    if (valor == null) valor="";
			    //if (vp305 == null) vp305="";
				int anio = Calendar.getInstance().get(Calendar.YEAR);
				int anioNac = anio-StringUtil.StringtoInt(miembro.p208a);
				String c304a = in304A.getValor(); if (c304a==null) c304a="";
				String c304b = in304B.getValor(); if (c304b==null) c304b="";
				
				String msj1 = "Incorrección entre el Nivel p304a=" + c304a + " y p305=" + valor;
				String msj2 = "Error. Aprobado no se relaciona con la pregunta P301";
				String msj3 = "Incorrección con el Nivel p301, resultado tiene que ser 1.Aprobado";
				String msj4 = "Revise las relaciones entre las preguntas 301 y 304.";
				String msj5 = "Nivel Inicial No se aprueba ni desaprueba";
				
				
				if(c304a.matches("[2345678]") && valor.equals("5")) {
					return msj1;
				}
				/*if (vp305.equals("2") && c304a.equals("1") && valor.equals("1")) {
					return msj2;
				}*/
				if (p301a.equals("04") && c304a.equals("3") && valor.equals("1")) {
					return msj2;
				}
				if (p301a.equals("02") && c304a.equals("1") && (valor.equals("1")||valor.equals("2"))) {
					return msj5;
				}
				if (anioNac<=(Configuracion.anhoPrimariaAnhosGrados+1)) {
					//String c304b = in304B.getValor();
					int n304b = StringUtil.StringtoInt(c304b);
					int n301b = StringUtil.StringtoInt(p301b);
					if (//p301a.equals("02") && c304a.equals("1") && n301b==(n304b+1) && !valor.equals("1")
							p301a.equals("03") && c304a.equals("2") && n301b==(n304b-1) && valor.equals("1")
							||p301a.equals("04") && c304a.equals("2") && n301b==(n304b-1) && valor.equals("1")
							||p301a.equals("05") && c304a.equals("3") && n301b==(n304b-1) && valor.equals("1")
							||p301a.equals("06") && c304a.equals("3") && n301b==(n304b-1) && valor.equals("1")) {
							return msj2;
					}
					
					if (	  p301a.equals("03") && c304a.equals("2") && ((!p301b.equals("") && p301b.equals(c304b))||(!p301c.equals("") && p301c.equals(c304b)))&& !valor.equals("1") //@Observacion obs2 Yamile 26-01-2016(D) 1
							||p301a.equals("04") && c304a.equals("2") && ((!p301b.equals("") && p301b.equals(c304b))||(!p301c.equals("") && p301c.equals(c304b)))&& !valor.equals("1") //@Observacion obs2 Yamile 26-01-2016(D) 1
							||p301a.equals("05") && c304a.equals("3") && !p301b.equals("") && p301b.equals(c304b) && !valor.equals("1")
							||p301a.equals("06") && c304a.equals("3") && !p301b.equals("") && p301b.equals(c304b) && !valor.equals("1")     ) {
							return msj3;
					}
				}else {
					
					int n304b = StringUtil.StringtoInt(c304b);
					int n301b = StringUtil.StringtoInt(p301b);
					if (//p301a.equals("02") && c304a.equals("1") && n301b==(n304b+1) && !valor.equals("1")
							//||p301a.equals("03") && c304a.equals("2") && n301b==(n304b-1) && valor.equals("1")
							//||p301a.equals("04") && c304a.equals("2") && n301b==(n304b-1) && valor.equals("1")
							p301a.equals("05") && c304a.equals("3") && n301b==(n304b-1) && valor.equals("1")
							||p301a.equals("06") && c304a.equals("3") && n301b==(n304b-1) && valor.equals("1")) {
							return msj2;
					}					
					if (//p301a.equals("02") && c304a.equals("1") && p301b.equals(c304b) && !valor.equals("1")
							p301a.equals("05") && c304a.equals("3") && p301b.equals(c304b) && !valor.equals("1")
							||p301a.equals("06") && c304a.equals("3") && p301b.equals(c304b) && !valor.equals("1")) {
							return msj3;
					}
				}
				if (p301a.equals("08") && c304a.equals("5") && c304b.equals("1") && valor.equals("1")) {
						return msj4;
				}
				return null;
			}
		})
		;
		f.agregar("P305",in305);
				
		rgP306=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in306 = new RadioGroupOtherFieldInput(rgP306)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");//1=SI
				in308A.setRelevancia(r);
				in307.setRelevancia(r);
				if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
//					in307C.setRelevancia(r);
//					in307A.setRelevancia(r);
//					in307B.setRelevancia(r);
				}
				in308c1.setRelevancia(r);
				in308c2.setRelevancia(r);
				g308B.setRelevancia(r);
				

//				if(r){
					CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
					String c301a = cap.p301a;
					System.out.println("Valor 301A-304A-308A*:"+c301a+"-"+0+"-"+0);

//				}
				
				
			}
		})
		;
		f.agregar("P306",in306);
		
		//////////////////////////////////////////
		
		spnP308A=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		in308A = new SpinnerFieldInput(spnP308A)	
		.setEtiquetaCorta("P308 nivel")
		.agregar("1", "Educación Inicial")
		.agregar("2", "Primaria")
		.agregar("3", "Secundaria")
		.agregar("7", "Básica especial") // Enaho2017
		.agregar("4", "Superior No Universitaria")
		.agregar("5", "Superior Universitaria")
		//.agregar("6", "Maestría/Doctorado")
		.agregar("8", "Maestría")
		.agregar("9", "Doctorado")
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
				String c301a = cap.p301a;
				String c304a = in304A.getValor(); if (c304a==null) c304a="";
				System.out.println("Valor 301A-304A-308A:"+c301a+"-"+c304a+"-"+valor);
				validateP307D(c304a,valor);
				
				String msj1 = "Error. No hay relación con el Nivel de la pregunta P301";
				String msj2 = "Error. No hay relación con el Nivel de la pregunta P304";
				//String msj3 = "No aprobó el Nivel p304a=" + c304a + " para llevar el nivel p308a=" + valor;
				//String c305 = in305.getValor();
				
				if(p301a.equals("01") && valor.matches("[3456789]")) {//2
					return msj1;
				}
				if(p301a.equals("02") && valor.matches("[3456789]")) {
					return msj1;
				}
				if(p301a.equals("03") && valor.matches("[13456789]")) {
					return msj1;
				}
				if(p301a.equals("04") && valor.matches("[1456789]")) {
					return msj1;
				}
				if(p301a.equals("05") && valor.matches("[12456789]")) {
					return msj1;
				}
				if(p301a.equals("06") && valor.matches("[123]")) {
					return msj1;
				}
				if(p301a.equals("07") && valor.matches("[123]")) {
					return msj1;
				}
				if(p301a.equals("08") && valor.matches("[123]")) {
					return msj1;
				}
				if(p301a.equals("09") && valor.matches("[123]")) {
					return msj1;
				}
				if(p301a.equals("10") && valor.matches("[123]")) {
					return msj1;
				}
				//if(p301a.equals("11") && valor.matches("[123]")) {
				if((p301a.equals("13")||p301a.equals("14")) && valor.matches("[123]")) {
					return msj1;
				}
				if(valor.equals("4") && c304a.matches("[12]")) {
					return msj2;
				}
				if(p301a.equals("12") && valor.matches("[145689]")) {
					return msj1;
				}
				/*if(valor.equals("4") && c304a.matches("[3]") && c305.equals("1")) {
					return msj3;
				}*/
				
				return null;
			}
		})
		//.agregar("9", "No sabe/no responde")
		//.setOmitible(true, "9")
		.addAdvertencia(new P308A(this))
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String c308a = valor;
				if(c308a.matches("[13456789]")) {
					in308B.limpiarItems();
					
					if(c308a.equals("1")) {
						in308C.setRelevancia(false);
						in308B.setRelevancia(true);
						in308B.agregar("1", "1er. Año");
						in308B.agregar("2", "2do. Año");
						in308B.agregar("3", "3ro. Año");
						
						g308B.setRelevancia(true);
						//in307D.setRelevancia(false);
						String c304a = in304A.getValor();
						System.out.println("Valor 304A:"+c304a);
						
					}
					if(c308a.equals("3")) {
						in308C.setRelevancia(false);
						in308B.setRelevancia(true);
						in308B.agregar("1", "1er. Año");
						in308B.agregar("2", "2do. Año");
						in308B.agregar("3", "3ro. Año");
						in308B.agregar("4", "4to. Año");
						in308B.agregar("5", "5to. Año");
						
						g308B.setRelevancia(true);
						//in307D.setRelevancia(true);
					}
					if(c308a.equals("4")) {
						in308C.setRelevancia(false);
						in308B.setRelevancia(true);
						in308B.agregar("1", "1er. Año");
						in308B.agregar("2", "2do. Año");
						in308B.agregar("3", "3ro. Año");
						in308B.agregar("4", "4to. Año");
						in308B.agregar("5", "5to. Año");
						
						g308B.setRelevancia(false);
						//in307D.setRelevancia(false);
					}
					if(c308a.equals("5")) {
						in308C.setRelevancia(false);
						in308B.setRelevancia(true);
						in308B.agregar("1", "1er. Año");
						in308B.agregar("2", "2do. Año");
						in308B.agregar("3", "3ro. Año");
						in308B.agregar("4", "4to. Año");
						in308B.agregar("5", "5to. Año");
						in308B.agregar("6", "6to. Año");
						in308B.agregar("7", "7mo. Año");
						
						g308B.setRelevancia(false);
						//in307D.setRelevancia(false);
					}
					//if(c308a.equals("6")) {
					if(c308a.equals("8") || c308a.equals("9") ) {
						in308C.setRelevancia(false);
						in308B.setRelevancia(true);
						in308B.agregar("1", "1er. Año");
						in308B.agregar("2", "2do. Año");
						in308B.agregar("3", "3er. Año");
						g308B.setRelevancia(false);
						//in307D.setRelevancia(false);
					}
					if(c308a.matches("7")) {
						/*
						String grado = enaho01AService.findGradoCap300Entity(miembro); grado=grado.equals("")?"0":grado;
						String ano = enaho01AService.findAnoCap300Entity(miembro); ano=ano.equals("")?"0":ano;
						if (Integer.parseInt(ano)>0) {							
							in308B.agregar("1", "1er. Año");
							in308B.agregar("2", "2do. Año");
							in308B.agregar("3", "3er. Año");
							in308B.agregar("4", "4to. Año");
							in308B.agregar("5", "5to. Año");						
							in308B.agregar("5", "6to. Año");
						}
						if (Integer.parseInt(grado)>0) { Revision - Enaho 2017 - vers. - 1.8
						*/
							//in308C.setRelevanciaFija(null);
							in308C.setRelevancia(true);
							in308B.setRelevancia(false);
							in308C.limpiarItems();
							in308C.agregar("1", "1er. Grado");
							in308C.agregar("2", "2do. Grado");
							in308C.agregar("3", "3er. Grado");
							in308C.agregar("4", "4to. Grado");
							in308C.agregar("5", "5to. Grado");
							in308C.agregar("6", "6to. Grado");
							
							//in307D.setRelevancia(false);
						//}
											
					}					
					
				}
				
				if(c308a.equals("2")) {
					in308B.limpiarItems();
					in308B.agregar("0", "0. Pase");
					in308B.agregar("1", "1er. Año");
					in308B.agregar("2", "2do. Año");
					in308B.agregar("3", "3ro. Año");
					in308B.agregar("4", "4to. Año");
					
					in308C.limpiarItems();
					in308C.agregar("1", "1er. Grado");
					in308C.agregar("2", "2do. Grado");
					in308C.agregar("3", "3ro. Grado");
					in308C.agregar("4", "4to. Grado");
					in308C.agregar("5", "5to. Grado");
					in308C.agregar("6", "6to. Grado");
					
//					int anio = Calendar.getInstance().get(Calendar.YEAR);
//					int anioNac = anio-StringUtil.StringtoInt(miembro.p208a);
					//if (anioNac<=1966) {
					in308B.setRelevancia(false);
					//}else {
						//in308B.setRelevancia(true);
					//}
					in308C.setRelevancia(!in308B.isRelevante());
					
					//in308B.setRelevancia(true);
					//in308C.setRelevanciaFija(null);
					//in308C.setRelevancia(false);
					g308B.setRelevancia(true);
					
					//in307D.setRelevancia(true);
				}
				
			}
		})
		;
		f.agregar("P308A",in308A);
		
		spnP308B=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		in308B = new SpinnerFieldInput(spnP308B);
		in308B.setEtiquetaCorta("P308 Año")
		.setMostrarSoloEtiqueta()
		.agregar("0", "Pase")
		.agregar("1", "1 Año")
		.agregar("2", "2 Año")
		.agregar("3", "3 Año")
		.agregar("4", "4 Año")
		.agregar("5", "5 Año")
		.agregar("6", "6 Año")
		.agregar("7", "7 Año")
		.agregar("8", "8 Año")
		.agregar("9", "No sabe/no responde")
		;
		in308B.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//in308C.setRelevancia(valor.isEmpty());
			}
		})
		.setOmitible(true, "9")
		;
		in308A.agregar(in308B);
		f.agregar("P308B",in308B);
		
		spnP308C=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		in308C = new SpinnerFieldInput(spnP308C);
		in308C
		.setEtiquetaCorta("P308 Grado")
		.setMostrarSoloEtiqueta()
		.agregar("1", "1er grado")
		.agregar("2", "2do grado")
		.agregar("3", "3er grado")
		.agregar("4", "4to grado")
		.agregar("5", "5to grado")
		.agregar("6", "6to grado")
		.agregar("9", "No sabe/no responde")
		.setOmitible(true, "9")
		;
		in308C.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//in308B.setRelevancia(valor.isEmpty());
			}
		})		
		;
		in308A.agregar(in308C);
		f.agregar("P308C",in308C);
		
		spnP308D=new SpinnerField(this.getActivity()).size(altoComponente+20, 350);
		in308D = new SpinnerFieldInput(spnP308D)
		.setEtiquetaCorta("P308 Centro de estudios")
		.agregar("1", "Estatal")
		.agregar("2", "No Estatal")
		.agregar("9", "No sabe/no responde")
		.setOmitible(true, "9")
		;
		in308A.agregar(in308D);
		f.agregar("P308D",in308D);
		
		////////////////////////////////////////
		//P307D
		rgP307D=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in307D = new RadioGroupOtherFieldInput(rgP307D);
		f.agregar("P307D", in307D);
		
		////////////////////////////////////////
		
		rgP307=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in307 = new RadioGroupOtherFieldInput(rgP307)
		
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				
				int c304a = StringUtil.StringtoInt(in304A.getValor());
				int c308a = StringUtil.StringtoInt(in308A.getValor());
				String msj = "Error. P308 no puede ser menor que P304";
				
				if(c304a>c308a && c308a < 4 && c308a > 0 && c304a!=7) {
					return msj;
				}
				return null;
			}
		})		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				
				/*
				//Si en la pregunta 308 tiene circulado alguno de los códigos 1 “Educación Inicial”, 2 “Primaria” ó 3 “Secundaria” y si en pregunta 307 circuló el código 1 “SI”, continúe con la pregunta 308B. De lo contrario pase a la pregunta 310A. 
				String c308a = in308A.getValor(); if (c308a==null) c308a="";
				if (c308a.matches("[1237]")) {
					g308B.setRelevancia(r);
				}
				
				if (c308a.matches("[456]")) {
					g308B.setRelevancia(false);
				}
				*/
				
				//Sólo si en pregunta 307 esta circuló el código 1 “Si”, continúe con la pregunta 308B. De lo contrario pase a la pregunta 310A.
				g308B.setRelevancia(r);
				g308c.setRelevancia(r);
				in308c2.setRelevancia(r);
				if (r) {
					//if 	(in308A.getValor().matches("[4-6]")) {		
					if 	(in308A.getValor().equals("4")|| in308A.getValor().equals("5") || in308A.getValor().equals("6") || in308A.getValor().equals("8") || in308A.getValor().equals("9")) {	
						in308B4.setRelevancia(false);
						in308B5.setRelevancia(false);
					} else {
						in308B4.setRelevancia(true);
						in308B5.setRelevancia(true);
					}
				}
				
				if(EnahoUtil.aplicarCuestionarioCovid(getParent(), miembro)) {
//					in307C.setRelevancia(r);
//					in307A.setRelevancia(r);
//					in307B.setRelevancia(r);
				}
			}
		})
		.addAdvertencia(new P307(this))		
		;
		f.agregar("P307", in307);
		
//		rgP307C=new RadioGroupOtherField(this.getActivity()).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);		
//		in307C = new RadioGroupOtherFieldInput(rgP307C)
//		.agregar("1", "¿Presencial?")
//		.agregar("2", "¿Semipresencial?")
//		.agregar("3", "¿A distancia?")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				boolean r = !valor.equals("1");
//				in307A.setRelevancia(r);
//				in307B.setRelevancia(r);				
//			}
//		})
//		;
//		f.agregar("P307C", in307C);
		
		////////////////
		
		cgP307A = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
//		in307A = new CheckGroupOtherFieldInput(cgP307A)
//		.agregar("1", "¿Televisión?", "P307A_1")
//		.agregar("2", "¿Radio / equipo de sonido?", "P307A_2")
//		.agregar("3", "¿Plataforma virtual / Página web(*)? (*)Computadora, Tablet o celular", "P307A_3")		
//		.agregar("4", "¿Otro?", "P307A_4", new SubItems(this) {			
//			@Override
//			protected void definirCheckGroup(CheckGroupOtherFieldInput in) throws Exception {
//				in.agregar("5", "¿WhatsApp?", "P307A_5")
//				.agregar("6", "¿Correo electrónico?", "P307A_6")
//				.agregar("7", "¿Llamada telefónica?", "P307A_7")
//				.agregarOtro("8", "Otro", "P307A_8", new Input1Listener() {			
//					@Override
//					public String onSetValor() throws Exception {
//						return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P307A", "1");
//					}
//					
//					@Override
//					public void onGuardar(String valor) throws Exception {
//						enaho01AService.guardarOtrosPersona(miembro, "P307A", "1", valor);
//					}
//				});
//			}
//
//			@Override
//			protected void cargarDatos(Formulario f) throws Exception {
//				f.iterar(new Command1<GrupoInput>() {				
//					@Override
//					public void execute(GrupoInput obj) throws Exception {
//						if(obj instanceof CheckGroupOtherFieldInput) {
//							CheckGroupOtherFieldInput in = (CheckGroupOtherFieldInput) obj;
//							in.iterarButtons(new Command1<CheckBoxInput>() {							
//								@Override
//								public void execute(CheckBoxInput obj) throws Exception {
//									String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, obj.getPregunta().getNombre(), "0");
//									obj.setValor(val);
//								}
//							});
//						
//						}
//					}
//				});
//			}
//
//			@Override
//			protected void onGuardar(RegistroImpl reg) throws Exception {
//				reg.iterar(new Command1<ValorObject>() {					
//					@Override
//					public void execute(ValorObject obj) throws Exception {
//						enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
//					}
//				});
//			}
//
//			@Override
//			protected String getEtiquetaCheckGroupOtherField() {
//				// TODO Auto-generated method stub
//				return null;
//			}
//
//		})
		/*
		.agregarOtro("4", "Otro", "P307A_4", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P307A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P307A", "1", valor);
			}
		},
			new ItemsOtro(this, new Input1Listener() {
				@Override
				public String onSetValor() throws Exception {				
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P307A", "2");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01AService.guardarOtrosPersona(miembro, "P307A", "2", valor);
				}
			})
			.agregar("5", "¿WhatsApp?")
			.agregar("6", "¿Correo electrónico?")
			.agregar("7", "¿Llamada telefónica?")
			.agregar("8", "")
		)
		*/
		;
//		((CheckGroupOtherFieldInput)in307A).getCheckBoxInput("P307A_3").set
//		f1.agregar(in307A);
		
		cgP307B = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
		//cgP307B.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		in307B = new CheckGroupOtherFieldInput(cgP307B)
//		.agregar("1", "¿Interacción con el profesor?", "P307B_1")
//		.agregar("2", "¿Videos?", "P307B_2")
//		.agregar("3", "¿Documentos (textos, cuadros, etc.)?", "P307B_3")		
//		.agregar("4", "¿Otro?", "P307B_4", new SubItems(this) {			
//			@Override
//			protected void definirCheckGroup(CheckGroupOtherFieldInput in) throws Exception {
//				in.agregar("5", "¿Mensajes de audio?", "P307B_5")
//				.agregar("6", "¿Mensajes de texto?", "P307B_6")
//				.agregar("7", "¿Sin acompañamiento al estudiante?", "P307B_7")
//				.agregarOtro("8", "Otro", "P307B_8", new Input1Listener() {			
//					@Override
//					public String onSetValor() throws Exception {
//						return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P307B", "1");
//					}
//					
//					@Override
//					public void onGuardar(String valor) throws Exception {
//						enaho01AService.guardarOtrosPersona(miembro, "P307B", "1", valor);
//					}
//				});			
//			}
//
//			@Override
//			protected void cargarDatos(Formulario f) throws Exception {
//				f.iterar(new Command1<GrupoInput>() {				
//					@Override
//					public void execute(GrupoInput obj) throws Exception {
//						if(obj instanceof CheckGroupOtherFieldInput) {
//							CheckGroupOtherFieldInput in = (CheckGroupOtherFieldInput) obj;
//							in.iterarButtons(new Command1<CheckBoxInput>() {							
//								@Override
//								public void execute(CheckBoxInput obj) throws Exception {
//									String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, obj.getPregunta().getNombre(), "0");
//									obj.setValor(val);
//								}
//							});
//						
//						}
//					}
//				});
//			}
//
//			@Override
//			protected void onGuardar(RegistroImpl reg) throws Exception {
//				reg.iterar(new Command1<ValorObject>() {					
//					@Override
//					public void execute(ValorObject obj) throws Exception {
//						enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
//					}
//				});
//			}
//
//			@Override
//			protected String getEtiquetaCheckGroupOtherField() {
//				// TODO Auto-generated method stub
//				return null;
//			}
//
//		})
//		;
//		f1.agregar(in307B);
		
		////////////
		
		
		g308B = new GrupoInputImpl(null);
		rgP308B1=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p308b1_1,R.string.campoena01a_cap_300p308b1_2,R.string.campoena01a_cap_300p308b1_3,R.string.campoena01a_cap_300p308b1_4,R.string.campoena01a_cap_300p308b1_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in308B1 = new RadioGroupOtherFieldInput(rgP308B1);
		g308B.agregar(in308B1);
		f.agregar("P308B1", in308B1);
		
		rgP308B2=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p308b2_1,R.string.campoena01a_cap_300p308b2_2,R.string.campoena01a_cap_300p308b2_3,R.string.campoena01a_cap_300p308b2_4,R.string.campoena01a_cap_300p308b2_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in308B2 = new RadioGroupOtherFieldInput(rgP308B2);
		g308B.agregar(in308B2);
		f.agregar("P308B2", in308B2);
		
		rgP308B3=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p308b3_1,R.string.campoena01a_cap_300p308b3_2,R.string.campoena01a_cap_300p308b3_3,R.string.campoena01a_cap_300p308b3_4,R.string.campoena01a_cap_300p308b3_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in308B3 = new RadioGroupOtherFieldInput(rgP308B3);
		g308B.agregar(in308B3);
		f.agregar("P308B3", in308B3);
		
		rgP308B4=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p308b4_1,R.string.campoena01a_cap_300p308b4_2,R.string.campoena01a_cap_300p308b4_3,R.string.campoena01a_cap_300p308b4_4,R.string.campoena01a_cap_300p308b4_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in308B4 = new RadioGroupOtherFieldInput(rgP308B4);
		g308B.agregar(in308B4);
		f.agregar("P308B4", in308B4);
		
		rgP308B5=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p308b5_1,R.string.campoena01a_cap_300p308b5_2,R.string.campoena01a_cap_300p308b5_3,R.string.campoena01a_cap_300p308b5_4,R.string.campoena01a_cap_300p308b5_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in308B5 = new RadioGroupOtherFieldInput(rgP308B5);
		g308B.agregar(in308B5);
		f.agregar("P308B5", in308B5);
		
		
		
		g308c = new GrupoInputImpl(null);
		
		cb308c1 = new CheckBoxField(this.getActivity())
		.size(altoComponente, 450)
		.callback("onChangeNacioDistrito");
		cb308c1.setTag("1:0");		
		cb308c1.setText(R.string.p308c);		
		in308c1 = new CheckBoxFieldInput(cb308c1);
		f.agregar("P308C1",in308c1);
		g308c.agregar(in308c1);
		
		ub308c = new UbigeoComponent(this,altoComponente, true);						
		txt308c = ub308c.getTxtUBIGEO();
		in308c2 = new UbigeoComponentInput(ub308c)		
		.setOmitible(true);
		f.agregar("P308C2",in308c2);
		g308c.agregar(in308c2);
		
		f.setRequeridoInicial(true);
		f1.setRequeridoInicial(true);
		
	}
	
	
	@SuppressLint("RtlHardcoded")
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		contenedor.addView(ly303=createQuestionSection(R.string.campoena01a_cap_300p303,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP303));
		in303.setContenedor(new ContenedorGoneView(ly303));
		
		int ancho = 100;
		int color = R.color.celesteclarito;
		GridComponentEnaho  grid301 = new GridComponentEnaho(getActivity(),2);
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_nivel_estudios, altoComponente, ancho,2,color,true);
		grid301.addComponent(spnP304A,2);
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_anho, altoComponente, ancho,1,color,true);		
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_grado, altoComponente, ancho,1,color,true);
		grid301.addComponent(spnP304B);
		grid301.addComponent(spnP304C);
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_centro_estudios, altoComponente, ancho,2,color,true);
		grid301.addComponent(spnP304D,2);		
		contenedor.addView(ly304=createQuestionSection(R.string.campoena01a_cap_300p304, grid301.component()));
		in304A.setContenedor(new ContenedorGoneView(ly304));
				
		contenedor.addView(ly305=createQuestionSection(R.string.campoena01a_cap_300p305,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP305));
		in305.setContenedor(new ContenedorGoneView(ly305));
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p306,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP306));
		in306.setContenedor(new ContenedorGoneView(ly));
		
		GridComponentEnaho  grid308 = new GridComponentEnaho(getActivity(),2);
		grid308.agregarLabelComponent(R.string.campoena01a_cap_300_nivel_estudios, altoComponente, ancho,2,color,true);
		grid308.addComponent(spnP308A,2);
		grid308.agregarLabelComponent(R.string.campoena01a_cap_300_anho, altoComponente, ancho,1,color,true);		
		grid308.agregarLabelComponent(R.string.campoena01a_cap_300_grado, altoComponente, ancho,1,color,true);
		grid308.addComponent(spnP308B);
		grid308.addComponent(spnP308C);
		grid308.agregarLabelComponent(R.string.campoena01a_cap_300_centro_estudios, altoComponente, ancho,2,color,true);
		grid308.addComponent(spnP308D,2);
		
		contenedor.addView(ly308=createQuestionSection(R.string.campoena01a_cap_300p308, grid308.component()));
		in308A.setContenedor(new ContenedorGoneView(ly308));
		
		miembro = getActivityParent().getMiembro();	
		boolean covid = EnahoUtil.aplicarCuestionarioCovid(this.parent,miembro);
		
		contenedor.addView(ly307=createQuestionSection(R.string.campoena01a_cap_300p307,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP307));		
		in307.setContenedor(new ContenedorGoneView(ly307));
		
		
		if(miembro.getEdadAños()>=14) {
			System.out.println("GAELITO_EDAD:"+miembro.getEdadAños());
			contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_300TitleMayor14));
		}
		
		
		contenedor.addView(ly307D=createQuestionSection(R.string.campoena01a_cap_300p307D,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP307D));		
		in307D.setContenedor(new ContenedorGoneView(ly307D));
		
		

		
		if(covid) {
//			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p307C,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP307C));
//			in307C.setContenedor(new ContenedorGoneView(ly));
//			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p307A_reducido,Gravity.LEFT|Gravity.CENTER_VERTICAL,cgP307A));
//			in307A.setContenedor(new ContenedorGoneView(ly));
//			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p307B_reducido,Gravity.LEFT|Gravity.CENTER_VERTICAL,cgP307B));
//			in307B.setContenedor(new ContenedorGoneView(ly));
		}
		
		LinearLayout q1 = createQuestionSection(R.string.campoena01a_cap_300p308b1,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP308B1); 
		LinearLayout q2 = createQuestionSection(R.string.campoena01a_cap_300p308b2,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP308B2);
		LinearLayout q3 = createQuestionSection(R.string.campoena01a_cap_300p308b3,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP308B3); 
		LinearLayout q4 = createQuestionSection(R.string.campoena01a_cap_300p308b4,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP308B4);
		LinearLayout q5 = createQuestionSection(R.string.campoena01a_cap_300p308b5,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP308B5);
		
		//contenedor.addView(ly308b= createQuestionSection(R.string.campoena01a_cap_300p308b,Gravity.LEFT|Gravity.CENTER_VERTICAL,q1,q2,q3,q4,q5));
		contenedor.addView(q1);
		contenedor.addView(q2);
		contenedor.addView(q3);
		contenedor.addView(q4);
		contenedor.addView(q5);
		in308B1.setContenedor(new ContenedorGoneView(q1,q2,q3));
		in308B4.setContenedor(new ContenedorGoneView(q4));
		in308B5.setContenedor(new ContenedorGoneView(q5));
	
		LinearLayout q = createQuestionSection(cb308c1,ub308c.getBtnBuscarDistrito(),ub308c.getComponent() );
		LinearLayout ubigeo;
		contenedor.addView(ubigeo = createQuestionSection(R.string.campoena01a_cap_300p308c,q));
		in308c2.setContenedor(new ContenedorGoneView(ubigeo));
		
	}
	
	public void onChangeNacioDistrito(FieldComponent field) {
		CheckBoxField cb = (CheckBoxField)field;
		if(cb.isChecked()) {
			try {
				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(miembro.conglome);
				in308c2.setValor(c.dpto+c.prov+c.dist);
				ub308c.lockView(true);
			} catch (Exception e) {
				getCuestionarioContext().manejarExcepcion(e);
			}
		}
		else {
				ub308c.lockView(false);
		}
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();	
		anhoPasado = (Configuracion.nANHO - 1)+"";
		
		replaceText(ly303, Util.getListHashMap("$",anhoPasado));
		replaceText(ly304, Util.getListHashMap("$",anhoPasado));
		replaceText(ly305, Util.getListHashMap("$",anhoPasado));
		
		cap300 = enaho01AService.findCap300Entity(miembro);
		p301a  = cap300.p301a;  if (p301a==null) p301a="";
		p301b  = cap300.p301b;  if (p301b==null) p301b="";
		p301c  = cap300.p301c;  if (p301c==null) p301c="";
		p301d  = cap300.p301d;  if (p301d==null) p301d="";
		entityToFormulario(cap300, f);
		
		if (cap300!=null && cap300.p308c1!=null && cap300.p308c1.equals("1") && cap300.p307!=null && cap300.p307.equals("1")) 
			in308c2.setRelevancia(true);
			//ub308c.lockView(true);
		else 
		{	
			//in308c2.setRelevancia(false);
		}	
		//ub308c.lockView(false);
		
		
			
		validateP307D("0","0");
//		int edad = StringUtil.StringtoInt(miembro.p208a);	
//		if(!(edad>=14 )){
//			relevancia307D(false, true);
//		}
		
		if(EnahoUtil.aplicarCuestionarioCovid(this.parent,miembro)) {
			if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
				in303.setRelevanciaFija(false);
				in304A.setRelevanciaFija(false);
				in304B.setRelevanciaFija(false);
				in304C.setRelevanciaFija(false);
				in304D.setRelevanciaFija(false);
				in305.setRelevanciaFija(false);
				
				in308B1.setRelevanciaFija(false);
				in308B2.setRelevanciaFija(false);
				in308B3.setRelevanciaFija(false);
				in308B4.setRelevanciaFija(false);
				in308B5.setRelevanciaFija(false);
				
				//g308c.setRelevanciaFija(false);
				in308c1.setRelevanciaFija(false);
				in308c2.setRelevanciaFija(false);
			}
			
			f1.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					if(obj instanceof CheckGroupOtherFieldInput) {
						CheckGroupOtherFieldInput in = (CheckGroupOtherFieldInput) obj;
						in.iterarButtons(new Command1<CheckBoxInput>() {							
							@Override
							public void execute(CheckBoxInput obj) throws Exception {
								String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, obj.getPregunta().getNombre(), "0");
								obj.setValor(val);
							}
						});
					
					}
				}
			});
		}
		else {
			f1.setRelevanciaFija(false);
//			in307C.setRelevancia(false);
//			in307A.setRelevancia(false);
//			in307B.setRelevancia(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {			
			in304A.setRelevanciaFija(false);
			in304B.setRelevanciaFija(false);
			in304C.setRelevanciaFija(false);
			in304D.setRelevanciaFija(false);
			in305.setRelevanciaFija(false);
			in306.setRelevanciaFija(false);
			in308A.setRelevanciaFija(false);
			in308B.setRelevanciaFija(false);
			in308C.setRelevanciaFija(false);
			in308D.setRelevanciaFija(false);
			
			g308B.setRelevanciaFija(false);
			in308B1.setRelevanciaFija(false);
			in308B2.setRelevanciaFija(false);
			in308B3.setRelevanciaFija(false);
			in308B4.setRelevanciaFija(false);
			in308B5.setRelevanciaFija(false);
			
			//g308c.setRelevanciaFija(false);
			in308c1.setRelevanciaFija(false);
			in308c2.setRelevanciaFija(false);
			
			in307.setRelevanciaFija(false);
			in307D.setRelevanciaFija(false);
//			in307A.setRelevanciaFija(false);
//			in307B.setRelevanciaFija(false);			
		}
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar() && f1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && f1.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	public void validateP307D(String P304,String P308){
		CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
		String P301 = cap.p301a;
		int edad = StringUtil.StringtoInt(miembro.p208a);
		System.out.println("Valor edad-301A-304A-308A:"+edad+"/"+P301+"-"+P304+"-"+P308);
		if(edad>=14 && (validateP301(P301) || P304.matches("[2-3]") || P308.matches("[2-3]"))){
			in307D.setRelevancia(true);
		}else{
			in307D.setRelevancia(false);
		}
	}
	
	public boolean validateP301(String P301){
		if(P301.equals("03") || P301.equals("04") || P301.equals("05") || P301.equals("06")){
			return true;
		}
		return false;
	}
	
	private void relevancia307D(boolean r, boolean fija) {
		if(fija)
			in307D.setRelevancia(r);
		else
			in307D.setRelevanciaFija(r);		
		    //relevancia310C1_310E(r, fija);
	}
	
	
}
