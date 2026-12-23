package gob.inei.enaho.fragment.enaho01a;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P506Dialog2;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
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
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TableRow;

public class Cap500Fragment_002_P505 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_2";
	private RegistroImpl rlt;
	
	public LinearLayout ly506a;
	public LinearLayout ly508;
	public LinearLayout ly509;
	public LinearLayout ly509a;
	public LinearLayout ly510;
	public LinearLayout ly510a;
	public LinearLayout ly510b;
	public LinearLayout ly511;
	public LinearLayout ly511a;
	public LinearLayout ly511b;
	public LinearLayout ly511a1;
	public LinearLayout ly512;
	public LinearLayout ly512b;
	public LinearLayout ly513;
	public String[] dianombre = {"Domingo","Lunes","Martes","Miércoles","Jueves","Viernes","Sábado"};
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1)
	public TextAreaField txt505a;
	public Input1 in505a;
	@FieldAnnotation(orderIndex=2)
	public TextAreaField txt505b;
	Input1 in505b;
	@FieldAnnotation(orderIndex=3)
	public TextAreaField txt506;
	public Input1 in506;
	ButtonComponent btnP506_;        //Buscar Actividad Economica
	
	@FieldAnnotation(orderIndex=24) 
	public RadioGroupOtherField rg506a; 
	Input1 in506a; 
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rg507;
	Input1 in507;
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rg508;
	Input1 in508;
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rg509;
	Input1 in509;
	
	@FieldAnnotation(orderIndex=25)
	public RadioGroupOtherField rg509a;
	Input1 in509a;
	
	@FieldAnnotation(orderIndex=26)
	public RadioGroupOtherField rg511a1;
	Input1 in511a1;
	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rg510;
	RadioGroupOtherFieldInput in510;
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rg510a1;
	Input1 in510a1;
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rg510b;
	Input1 in510b;
	
	@FieldAnnotation(orderIndex=10)
	public CheckGroupOtherField cg511;
	CheckGroupOtherFieldInput in511;
		
	@FieldAnnotation(orderIndex=11)
	public RadioGroupOtherField rg511a;
	Input1 in511a;
	
	@FieldAnnotation(orderIndex=27)
	public RadioGroupOtherField rg511b1;
	Input1 in511b1;
	
	@FieldAnnotation(orderIndex=28)
	public IntegerField txt511b2;
	Input1 in511b2;
	
	@FieldAnnotation(orderIndex=12)
	public RadioGroupOtherField rg512a;
	Input1 in512a;
	@FieldAnnotation(orderIndex=13)
	public IntegerField txt512b;
	Input1 in512b;
//	public TextField txt512t;
//	public TextFieldInput in512t;
	
	public GridComponent2 grid513;
	private List<IntegerFieldInput> in513Lista;
	@FieldAnnotation(orderIndex=14)
	public IntegerField txt513a;
	@FieldAnnotation(orderIndex=15)
	public IntegerField txt513b;
	@FieldAnnotation(orderIndex=16)
	public IntegerField txt513c;
	@FieldAnnotation(orderIndex=17)
	public IntegerField txt513d;
	@FieldAnnotation(orderIndex=18)
	public IntegerField txt513e;
	@FieldAnnotation(orderIndex=19)
	public IntegerField txt513f;
	@FieldAnnotation(orderIndex=20)
	public IntegerField txt513g;
	@FieldAnnotation(orderIndex=21)
	public IntegerField txt513t;
	
	public GridComponent2 grid513a;
	@FieldAnnotation(orderIndex=22)
	public IntegerField txt513a1;
	Input1 in513a1;
	
	@FieldAnnotation(orderIndex=23)
	public IntegerField txt513a2;
	Input1 in513a2;
	
	//public TextField txt506cod;
	public TextField txt506r3;
	public TextField txt506r4;
	//public TextFieldInput in506cod;
	public TextFieldInput in506r3;
	public TextFieldInput in506r4;
//	ButtonComponent btnP506;        //Buscar Actividad
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap;
	
	boolean adelantar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500 - "+getResources().getString(R.string.campoena01a_cap_500p505_tit);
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
		/*INICIO P505-A*/
		txt505a = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTexto();
		in505a = new TextAreaFieldInput(txt505a);		
		f.agregar("P505",in505a);
		/*FIN P505-A*/
		
		btnP506_ = new ButtonComponent(getActivity());
		btnP506_.setSize(300, altoComponente);
		btnP506_.setText("Buscar Actividad");
		btnP506_.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (txt506.getText().length()<3) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("P506");
					d.setMensaje("Tiene que ingresar la palabra clave");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
							in506.requestFocus();
						}
						@Override
						public boolean onAceptar() throws Exception {
							in506.requestFocus();
							return true;
						}
						});
					d.show();
				}else {
					try {
						P506Dialog2 d = new P506Dialog2(Cap500Fragment_002_P505.this);
						d.setTitulo("Ingrese palabra clave ");
						FragmentManager fm = getFragmentManager();
						d.show(fm, "dialog");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		})
		;
		
		/*INICIO P505-B*/
		txt505b = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTexto();
		in505b = new TextAreaFieldInput(txt505b);		
		f.agregar("P505B",in505b);
		/*FIN P505-B*/
		
		/*INICIO P506*/
		txt506 = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTexto();		
		in506 = new TextAreaFieldInput(txt506);
		f.agregar("P506",in506);		
		
//		btnP506 = new ButtonComponent(getActivity());
//		btnP506.setSize(300, altoComponente+20);
//		btnP506.setText("Buscar Actividad Económica");
//		btnP506.setOnClickListener(new View.OnClickListener() {
//			@Override
//			public void onClick(View v) {
//				
//				try {
//					P506Dialog d = new P506Dialog(Cap500Fragment_002_P505.this);
//						d.setTitulo("Ingrese el Nombre de la Actividad");
//						FragmentManager fm = getFragmentManager();
//						d.show(fm, "dialog");
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//		});
//		
		/*txt506cod=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in506cod = new TextFieldInput(txt506cod);
		f.agregar("P506COD",in506cod);*/		
		
		txt506r3=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in506r3 = new TextFieldInput(txt506r3);
		in506r3.setRequerido(false);
		f.agregar("P506R3",in506r3);
				
		txt506r4=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in506r4 = new TextFieldInput(txt506r4);
		in506r4.setRequerido(false);
		f.agregar("P506R4",in506r4);
		/*FIN P506*/
		
		/*INICIO P506A*/
		rg506a = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in506a = new RadioGroupOtherFieldInput(rg506a)
			.agregar("1", "La agricultura o crianza de animales o ambas")
			.agregar("2", "La pesca")
			.agregar("3", "Otro tipo de actividad")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					System.out.println("JUCE_506A:"+valor);
					String Pg507 = in507.getValor();
					if(!valor.isEmpty()) {
						
						if(valor.equals("1") || valor.equals("2")) { //->P509A
							if(Pg507.equals("1") || Pg507.equals("2")) {
								in509a.setRelevancia(true);
								in510.setRelevancia(false);
							}else if(Pg507.equals("3") || Pg507.equals("4") || Pg507.equals("10") || Pg507.equals("11")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(true);
							}else if(Pg507.equals("6") || Pg507.equals("8") || Pg507.equals("9") || Pg507.equals("12") || Pg507.equals("13")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(false);
							}
						}else {//->P510A1
							if(Pg507.equals("1") || Pg507.equals("2")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(false);
							}else if(Pg507.equals("3") || Pg507.equals("4") || Pg507.equals("10") || Pg507.equals("11")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(true);
							}else if(Pg507.equals("6") || Pg507.equals("8") || Pg507.equals("9") || Pg507.equals("12") || Pg507.equals("13")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(false);
							}
						}																
					}
				}
			})	
		;	
		f.agregar("P506A",in506a);	
		/*FIN P506A*/
		
		/*INICIO P507*/
		rg507 = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		in507 = new RadioGroupOtherFieldInput(rg507)
		.agregar("1", "¿Empleador o patrono?")
		.agregar("2", "¿Trabajador independiente?")
		.agregar("3", "¿Empleado?")
		.agregar("4", "¿Obrero?")
		//.agregar("5", "¿Trabajador familiar no remunerado?")
		.agregar("6", "¿Trabajador del hogar?")
		//.agregar("7", "¿Otro?")
		.agregar("8", "¿Ayudante en un negocio de un familiar de su hogar?")
		.agregar("9", "¿Ayudante en un negocio de un familiar de otro hogar?")
		.agregar("10", "¿Aprendiz/practicante remunerado?")
		.agregar("11", " ¿Practicante sin remuneración?")
		.agregar("12", "¿Ayudante en el empleo de un familiar de su hogar?")
		.agregar("13", "¿Ayudante en el empleo de un familiar de otro hogar?")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("JUCE_507:"+valor);
				String Pg506a = in506a.getValor();
				String Pg510= in510.getValor();
										
				if(!valor.isEmpty()) {					
					if(valor.equals("1") || valor.equals("2")) { //->508,509,509A,510,510A1,510B	
						System.out.println("JUCE_507:A");
						in508.setRelevancia(true);
						in509.setRelevancia(true);
						//in509a.setRelevancia(true);	
						//in510.setRelevancia(true);	
						in510a1.setRelevancia(true);	
						in510b.setRelevancia(true);	
						if(Pg506a.equals("1") || Pg506a.equals("2")) {//->P509A
							in509a.setRelevancia(true);
							in510.setRelevancia(false);
						}else {//->P510A1
							in509a.setRelevancia(false);
							in510.setRelevancia(false);
						}						
					}
					
					if(valor.equals("3") || valor.equals("4") || valor.equals("7") || valor.equals("10") || valor.equals("11")){//->510,510A1,510B
						System.out.println("JUCE_507:B");
						in508.setRelevancia(false);
						in509.setRelevancia(false);
						in509a.setRelevancia(false);	
						in510.setRelevancia(true);	
						//in510a1.setRelevancia(true);	
						//in510b.setRelevancia(true);
						if(Pg510.equals("5") || Pg510.equals("6") || Pg510.equals("7") || Pg510.equals("")) {
							in510a1.setRelevancia(true);
							in510b.setRelevancia(true);
						}
						
					}
					
					if(
						//valor.equals("5") || valor.equals("8") || valor.equals("9") || 
							valor.equals("12") || valor.equals("13")){//->510A1,510B
						System.out.println("JUCE_507:C");
						in508.setRelevancia(false);
						in509.setRelevancia(false);
						in509a.setRelevancia(false);
						in510.setRelevancia(false);
						in510a1.setRelevancia(true);	
						in510b.setRelevancia(true);
						
					}
					
					if(valor.equals("8") || valor.equals("9")){//->A2					
						System.out.println("JUCE_507:D");
						in508.setRelevancia(false);
						in509.setRelevancia(false);		
						if(Pg506a.equals("1") || Pg506a.equals("2")) {//->P509A
							in509a.setRelevancia(true);
							in510.setRelevancia(false);
						}else {//->P510A1
							in509a.setRelevancia(false);
							in510.setRelevancia(false);
						}
						in510a1.setRelevancia(true);	
						in510b.setRelevancia(true);
						
					}
					
					if(valor.equals("6")){//->511
						System.out.println("JUCE_507:D");
						in508.setRelevancia(false);
						in509.setRelevancia(false);
						in509a.setRelevancia(false);//SE DESCOMENTO
						in510.setRelevancia(false);
						in510a1.setRelevancia(false);
						in510b.setRelevancia(false);						
					}
									
				}
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			public String validar(String valor) throws Exception {
				String c501 = cap.p501;
				String c502 = cap.p502;
				String c503 = cap.p503;
				String c507 = valor;
				String parentesco = miembro.p203;
				//String c50410 = cap.p50410;
				String c50411 = cap.p50411;
				String c50410 = cap.p50410;
				String c50412 = cap.p50412;
				
				c501 = c501 == null ? "" : c501;
				c502 = c502 == null ? "" : c502;
				c503 = c503 == null ? "" : c503;
				//c50410 = c50410 == null ? "" : c50410;
				c50411 = c50411 == null ? "" : c50411; 
				c50410 = c50410 == null ? "" : c50410; 
				c50412 = c50412 == null ? "" : c50412; 
				c507 = c507 == null ? "" : c507;
				
				if(c501.equals("2") && c502.equals("1"))
					//if(c507.matches("[1,2]")) {
					if(c507.equals("1") || c507.equals("2") || c507.equals("8") || c507.equals("9") || c507.equals("12") || c507.equals("13")) {
						in507.requestFocus();
						return "Categoría de ocupación no corresponde con P502";
						}
					
				if(c502.equals("1") || c503.equals("1"))
					//if(c507.matches("[5,7]")) {
					//if(c507.equals("1") || c507.equals("2") || c507.equals("3") || c507.equals("4") || c507.equals("6") || c507.equals("10") || c507.equals("11")) {
					if(c507.equals("8") || c507.equals("9") || c507.equals("11") || c507.equals("12") || c507.equals("13")) {
						in507.requestFocus();
						return "P502 ó p503 no se relaciona con P507";
					}
				
				if(parentesco.equals("8") && !c507.equals("6")) {
					in507.requestFocus();
					return "P203 y p507 no se relacionan";
				}
				
				//if(c50410.equals("1") && !c507.equals("5")) {
				//if(cap.p504Solotiene(10) && !c507.equals("5")) {
				if((c50410.equals("1") && !c507.equals("8")) || (c50412.equals("1") && !c507.equals("12"))) {
					in507.requestFocus();
					return "P504 y p507 no se relacionan";
				}
				
				//if(c50411.equals("1") && !c507.matches("[3,4,7]")) {
				if(c50411.equals("1") && (c507.equals("1") || c507.equals("2") || c507.equals("6") || c507.equals("8") || c507.equals("10") || c507.equals("12") )) {
					in507.requestFocus();
					return "P504 y P507 no se relacionan"; 
				}
				
				if(c501.equals("2") && c502.equals("2") && c503.equals("1"))
					if(!c507.matches("[1,2]")) {
						in507.requestFocus();
						return "P503 y P507 no se relacionan";
					}
				
				/*
				if(c501.equals("2") && c502.equals("2") && c503.equals("2"))
					if(!c507.matches("[1,2]")) {
						in507.requestFocus();
						return "P503 y P507 no se relacionan";
					}*/
				
				/**OBSERVACION: 26/11/25 SE QUITO LA OPCION 7 Y SE AGREGARON 8,9,10,11,12,13 ,
				 *  LAS VALIDACIONES DE LA  OPCION 7 DESAPARECEN, PREGUNTAR SI REEMPLAZA 7 POR 8,9,10,11,12,13 */
				
				return null;
			}
		})
		;		
		f.agregar("P507",in507);
		/*FIN P507*/
		
		/*INICIO P508*/
		rg508 = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in508 = new RadioGroupOtherFieldInput(rg508)
		/*.agregar("9", "Omisión")
		.setOmitible(true,"9")*/
		;
		f.agregar("P508",in508);
		/*FIN P508*/
		
		/*INICIO P509*/
		rg509 = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in509 = new RadioGroupOtherFieldInput(rg509)
		/*.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				in510.setRelevancia(false);
			
			}
		})*/
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				String c507 = in507.getValor();
				String c509 = in509.getValor();
				
				if(c507==null) c507 = "";
				if(c509==null) c509 = "";
				
				if(c507.equals("1") && !c509.equals("1"))
					return "Si declaró ser empleador o patrono en la Pregunta 507, necesariamente debe declarar trabajadores remunerados a su cargo";
				if(c507.equals("2") && !c509.equals("2"))
					return "Si declaró ser trabajador independiente en la Pregunta 507, no puede declarar trabajadores remunerados a su cargo";
				
				return null;
			}
		})
		;
		f.agregar("P509",in509);
		/*FIN P509*/
		
		/*INICIO P509A*/
		rg509a = new RadioGroupOtherField(getActivity(),
		R.string.campoena01a_cap_500p509a_1,
		R.string.campoena01a_cap_500p509a_2,
		R.string.campoena01a_cap_500p509a_3,
		R.string.campoena01a_cap_500p509a_4
		//R.string.campoena01a_cap_500p509a_5
		).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
        in509a = new RadioGroupOtherFieldInput(rg509a)
        		.setOnCambioValorListener(new OnCambioValor1Listener() {			
        			@Override
        			public void onCambioValor(String valor) throws Exception {
        				System.out.println("JUCE_509a:"+valor);       				
        				if(!valor.isEmpty()) {        					
        					in510.setRelevancia(false);      									
        				}else {
        					in510.setRelevancia(true);
        				}
        			}
        		});	
        f.agregar("P509A",in509a);
        /*FIN P509A*/	
		
        /*INICIO P510*/
		rg510 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p510_1,R.string.campoena01a_cap_500p510_2,R.string.campoena01a_cap_500p510_3,R.string.campoena01a_cap_500p510_5,R.string.campoena01a_cap_500p510_6,R.string.campoena01a_cap_500p510_7).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in510 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg510,"4")
		.agregarOtro("7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P510", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P510", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean pase513 = valor.matches("[1]");
				boolean pase511 = valor.matches("[2,3]");
				if(!(!pase511 && !pase513)) {
					in511.getCheckBoxInput("P5111").requestFocus();										
					//cg511.requestFocus();
				}
				in511.setRelevancia(!pase513);
				in511a1.setRelevancia(!pase513);
				in510a1.setRelevancia(!pase511 && !pase513);
				in510b.setRelevancia(!pase511 && !pase513);				
				in511a.setRelevancia(!pase513);
				in511b1.setRelevancia(!pase513);
				in511b2.setRelevancia(!pase513);
				in512a.setRelevancia(!pase513);
				in512b.setRelevancia(!pase513);
				
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int edad = StringUtil.StringtoInt(miembro.p208a);
				
				String c507 = in507.getValor();
				String c510 = in510.getValor();
				
				if(c507==null) c507 = "";
				if(c510==null) c510 = "";
				
				//if( (c510.matches("[1,3]") && edad<17) || (c510.matches("[2]") && edad<15) )
				if( (c510.matches("[1,3]") && edad<16) || (c510.matches("[2]") && edad<15) )
					return "Edad ( " + edad + " ) y P510 ( " + c510 + " ) no se relacionan";
				
				if(c510.equals("1") && !c507.equals("3"))
					return "Categoría de ocupación ( " + c507 + " ) no se corresponde con P510 ( " + c510 + " )";
				
				if(c507.equals("5") && c510.equals("[123]"))
					return "Categoría de ocupación ( " + c507 + " ) no se corresponde con P510 ( " + c510 + " )";
				
				return null;
			}
		})
		;
		f.agregar("P510",in510);
		/*FIN P510*/
		
		/*INICIO P510A1*/
		rg510a1 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p510a1_1,R.string.campoena01a_cap_500p510a1_2,R.string.campoena01a_cap_500p510a1_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in510a1 = new RadioGroupOtherFieldInput(rg510a1)
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c510a1 = valor;
				if(c510a1.equals("1")) {
					String c507 = in507.getValor();
					if(c507.matches("[1,2]"))
						return "Marcó el código [1] PERSONA JURIDICA ¿Es la respuesta correcta?";						
				}
				return null;
			}
		})
		;
		f.agregar("P510A",in510a1);
		/*FIN P510A1*/

		/*INICIO P510B*/
		rg510b = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in510b = new RadioGroupOtherFieldInput(rg510b)
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String c510a1 = in510a1.getValor();
				String c510b = valor;
				
				if(c510a1==null) c510a1 = "";
				if(c510b==null) c510b = "";
				
				if(c510a1.equals("1") && c510b.equals("1")) {
					String c507 = in507.getValor();
					if(c507.matches("[1,2]"))
						return "Ha marcado que LLEVA CUENTAS POR MEDIO DE LIBROS ¿Es la respuesta correcta?";						
				}
				return null;
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				String sin510a1= in510a1==null?"":in510a1.getValor();
				if(valor.equals("1") && sin510a1.equals("3")) {// || sin510a1.equals("2")
				
					return "No existe consistencia con la pregunta P510A1";
				}
				
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				in511.getCheckBoxInput("P5111").requestFocus();
			}
		})
		;
		f.agregar("P510B",in510b);
		/*FIN P510B*/
		
		/*INICIO P511*/
		cg511 = new CheckGroupOtherField(getActivity(), "0", altoComponente, -1);
		in511 = new CheckGroupOtherFieldInput(cg511);
		in511.setLongitudOpcion(2,"0")
		.agregar("1", R.string.campoena01a_cap_500p511_1, "P5111")
		.agregar("2", R.string.campoena01a_cap_500p511_2, "P5112")
		.agregar("3", R.string.campoena01a_cap_500p511_3, "P5113")
		.agregar("4", R.string.campoena01a_cap_500p511_4, "P5114")
		.agregar("5", R.string.campoena01a_cap_500p511_5, "P5115")
		.agregar("6", R.string.campoena01a_cap_500p511_6, "P5116")
		.agregar("7", R.string.campoena01a_cap_500p511_7, "P5117")
		.agregar("8", R.string.campoena01a_cap_500p511_8, "P5118")
		.agregar("9", R.string.campoena01a_cap_500p511_9, "P5119")
		.agregar("10", R.string.campoena01a_cap_500p511_10, "P51110")
		.agregarOtro("11", R.string.campoena01a_cap_500p511_11, "P51111", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P511", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P511", "1", valor);
			}
		})
		.agregarExclusivo("12", R.string.campoena01a_cap_500p511_12, "P51112")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String[] valores = StringUtil.splitPorLongitud(valor,2);				
				boolean pase512 = StringUtil.contieneOR(valores,"07","08");
				in511a1.setRelevancia(!pase512);	
				in511a.setRelevancia(!pase512);	
				in511b1.setRelevancia(!pase512);
				in511b2.setRelevancia(!pase512);	
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				Integer registrosEnaho02 = enaho02Service.countCap2000(miembro);
				
				if(cap!=null && cap.p5118!=null && cap.p5118.equals("8") && !valor.contains("8") && registrosEnaho02>0) {

					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Actualizar Enaho02");
					d.setMensaje("Se desmarcó la opción Productor agropecuario de la pregunta 511, desea elminar la información ingresada en la ENAHO02?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							enaho02Service.limpiar2000(miembro);
							enaho02Service.limpiar2000A(miembro);
							enaho02Service.limpiar2100(miembro);
							enaho02Service.limpiar2200(miembro);
							enaho02Service.limpiar2300(miembro);
							enaho02Service.limpiar2400(miembro);
							enaho02Service.limpiar2500(miembro);
							enaho02Service.limpiar2600(miembro);
							enaho02Service.limpiar2700(miembro);
							enaho02Service.limpiarFechaVisita(miembro);
							enaho02Service.limpiarObservacion(miembro);
							enaho02Service.limpiarDetalleCalculo(miembro);
							enaho02Service.limpiarOtros(miembro);
							return true;
						}
						});
					d.show();
					return "";
				}
				return null;
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {	
				if(!valor.isEmpty()) {
					
					//SE AGREGO VALIDACION PARA QUE SE EJECUTE ANTES QUE SALGA EL MENSAJE INMEDIATO
					//YA QUE ONCLICK LISTENER NO SE EJECUTA DESPUES DE LA RESTRICCION INMEDIATA
					String[] valoresX = StringUtil.splitPorLongitud(valor,2);				
					boolean pase512 = StringUtil.contieneOR(valoresX,"07","08");
					in511a1.setRelevancia(!pase512);	
					in511a.setRelevancia(!pase512);	
					in511b1.setRelevancia(!pase512);
					in511b2.setRelevancia(!pase512);
					/////////////////////////////////////////////////////
				
				String c507 = in507.getValor();		
				String c510 = in510.getValor();		
				
				if(c507==null) c507 = "";
				if(c510==null) c510 = "";
				
				String c511 = valor;		
				String[] valores = StringUtil.splitPorLongitud(c511,2);
				if(!((StringUtil.contieneSoloAND_OR(valores, "01", "03","10")) 
					||	(StringUtil.contieneSoloAND_OR(valores, "02", "03","04","10"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "04", "10"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "03", "01","02"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "04", "02","02"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "05"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "06"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "07"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "08"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "09"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "10","01"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "10","02"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "10","03"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "10","04"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "10","05"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "10","06"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "11"))	
					||	(StringUtil.contieneSoloAND_OR(valores, "12"))	
				  )) {
					/*in511.iterarButtons(new Command1<CheckBoxInput>() {					
						@Override
						public void execute(CheckBoxInput obj) throws Exception {
							if(obj.isChecked()) {
								obj.limpiar(); 
							}
						}
					}); */	
					return "Tipo de pago no corresponde"; }
				

				 if(!( (c507.matches("[1-2]") && StringUtil.contieneOR(valores,"06","07","08"))
						||	((c507.equals("3") && c510.matches("[2-3]")) && StringUtil.contieneOR(valores, "01","03","05","06","10","11","12"))										
						||	((c507.equals("3") && c510.matches("[5-6]")) && StringUtil.contieneOR(valores, "01","03","06","10","11"))					
						||	((c507.equals("4") && c510.matches("[2-3]")) && StringUtil.contieneOR(valores, "02","04","05","06","10","12"))	
						||	((c507.equals("4") && c510.matches("[5-6]")) && StringUtil.contieneOR(valores, "02","04","05","06","10","12"))
						||	((c507.matches("[3-4]") && c510.matches("[2,3,6]")) && StringUtil.contieneOR(valores, "05"))
						||	((c507.matches("[3-4]") && c510.matches("[2,3,6]")) && StringUtil.contieneOR(valores, "12"))
						||	( c507.equals("6") && StringUtil.contieneOR(valores,"01","10"))
						||	((c507.equals("10") && c510.matches("[2,3,6]")) && StringUtil.contieneOR(valores, "01","03","04","05","10"))
						||	((c507.equals("11") && c510.matches("[2,3,6]")) && StringUtil.contieneOR(valores, "12"))
						//||	((c507.matches("7") && c510.equals("6")) && StringUtil.contieneOR(valores,"09","12"))
						//||	((c507.matches("5")) && StringUtil.contieneOR(valores,"09","12"))
						||	((c507.equals("8") || c507.equals("9") || c507.equals("12") || c507.equals("13")) && StringUtil.contieneOR(valores,"09","12"))
						
					 )
					) {
				/*	in511.iterarButtons(new Command1<CheckBoxInput>() {					
						@Override
						public void execute(CheckBoxInput obj) throws Exception {
							if(obj.isChecked()) {
								obj.limpiar();
							}
						}
					});	*/
					return "Preguntas 507, 510, y/o 511 no se relacionan";}
				 
				    
//				if(c507.matches("[1-2]") && (c507.equals("6") || c507.equals("7") || c507.equals("8"))) {
//					
//				}
				
				
				
				
				}
				
				return null;
			}
		})
		.setEtiquetaCorta("P511")
		;
		f.agregar(in511);
		/*FIN P511*/
		
		/*INICIO P511A1*/
		rg511a1 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p511a1_1,R.string.campoena01a_cap_500p511a1_2,R.string.campoena01a_cap_500p511a1_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in511a1 = new RadioGroupOtherFieldInput(rg511a1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
			
			}
		})
		;
		f.agregar("P511A1",in511a1);
		/*FIN P511A1*/
		
		/*INICIO P511A*/
//		rg511a = new RadioGroupOtherField(getActivity(),
//				R.string.campoena01a_cap_500p511a_1,
//				R.string.campoena01a_cap_500p511a_2,
//				R.string.campoena01a_cap_500p511a_3,
//				R.string.campoena01a_cap_500p511a_4,
//				R.string.campoena01a_cap_500p511a_5,
//				R.string.campoena01a_cap_500p511a_6,
//				R.string.campoena01a_cap_500p511a_7,
//				R.string.campoena01a_cap_500p511a_8
//				).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
//		in511a = new RadioGroupOtherFieldInput(rg511a)
		rg511a = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		in511a = new RadioGroupOtherFieldInput(rg511a)
		.agregar("1", "¿Contrato indefinido, nombrado, permanente?")
		.agregar("2", "¿Contrato a plazo fijo (sujeto a modalidad)?")
		//.agregar("3", "¿Está en periodo de prueba?")
		.agregar("4", "¿Convenios de Formación Laboral Juvenil / Prácticas Pre-Profesionales?")
		.agregar("5", "¿Contrato por locación de servicios (Honorarios Profesionales, R.U.C.), SNP?")
		.agregar("6", "¿Régimen Especial de Contratación Administrativa (CAS)?")
		.agregar("7", "¿Sin Contrato?")
		.agregarOtro("8","Otro?  (Especifique)", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P511A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P511A", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) {
					in511b1.setRelevancia(false);
					in511b2.setRelevancia(false);
				}else {
					in511b1.setRelevancia(true);
					in511b2.setRelevancia(true);
				}				
			}
		})
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				if(!valor.isEmpty()) {
				
				String c507 = in507.getValor();
				String c511a = in511a.getValor();
				
				if(c507==null) c507 = "";
				if(c511a==null) c511a = "";
				
				if(c507.equals("5") && !c511a.matches("[78]"))
					return "El trabajador familiar no remunerado no puede tener los tipos de contrato 1,2,3,4,5 y 6";
				
				String c510 = in510.getValor();
				
				if(c510==null) c510 = "";
	
//				String[] valores = StringUtil.splitPorLongitud(c511a,1);
//				if(	!(((c507.matches("[34]") && c510.equals("2")) && StringUtil.contieneOR(valores, "1","2","3","4","5","6","7","8"))										
//						||	((c507.matches("[34]") && c510.equals("3")) && StringUtil.contieneOR(valores, "1","2","3","4","5","7","8"))					
//						||	((c507.matches("[34]") && c510.matches("[5,6,7]")) && StringUtil.contieneOR(valores, "1","2","3","4","5","7","8"))	
//						||	((c507.matches("7") && c510.matches("[6,7]")) && StringUtil.contieneOR(valores, "7"))
//						||	((c507.matches("5")) && StringUtil.contieneOR(valores, "7"))
//						||	(c507.equals("6") && StringUtil.contieneOR(valores,"2","7")) )
//						) {
//						in511a.setValor("");
//						return "Preguntas 507, 510, y/o 511A no se relacionan";}
				}
				
				return null;
			}
		})
		;
		f.agregar("P511A",in511a);
		/*FIN P511A*/
		
		/*INICIO P511B*/
		rg511b1=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT);
		in511b1 = new RadioGroupOtherFieldInput(rg511b1)		
		.agregar("1", "Más de dos(2) años")
		.agregar("2", "Sin duración especificada")
		.setRequeridoInicial(false)
//		.addAdvertencia(new Restriccion1() {
//			@Override
//			public String validar(String valor) throws Exception {
//				String msg = null;
//				return msg;
//			}
//		})		
//		.addRestriccionInmediata(new Restriccion1() {
//			@Override
//			public String validar(String valor) throws Exception {				
//				return null;
//			}
//		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {				
				boolean r = ((!valor.equals("1") && !valor.equals("2"))|| valor.isEmpty());
				in511b2.setRelevancia(r);
				//in511b2.setRequerido(r);
			}
		})
		;
		f.agregar("P511B1",in511b1);
				
		txt511b2 = new IntegerField(this.getActivity()).size(altoComponente, 150).maxLength(4);
		in511b2 = new IntegerFieldInput(txt511b2)
		//.setOmitible(true, Input.MISSING_4)
		.setRequeridoInicial(false)
		.addRestriccionSinPrefijo(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int n511b = StringUtil.StringtoInt(valor);	
				//String x = in511b1.getValor().isEmpty();
				if(in511b1.getValor().isEmpty() && !in511a.getValor().equals("1")) {
				  if(!(n511b>=1 && n511b<=24))
					return "El número de Meses debe estar entre 1 y 24";
				}
				return null;
			}
		})
		;
		f.agregar("P511B2",in511b2);
		/*FIN P511B*/
		
		/*INICIO P512*/
		rg512a = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p512_1,R.string.campoena01a_cap_500p512_2,R.string.campoena01a_cap_500p512_3,R.string.campoena01a_cap_500p512_4,R.string.campoena01a_cap_500p512_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in512a = new RadioGroupOtherFieldInput(rg512a)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String c512a = valor;
				String c507 = in507.getValor();
				
				if(c507==null) c507 = "";
				
				if(c512a.matches("[2-5]")) {
					if(c507.equals("2"))
						getActivityParent().mostrarMensaje("El trabajador independiente puede emplear de 1 a 20 personas");
				}				
			}
		})
		;
		f.agregar("P512A",in512a);
		
		txt512b = new IntegerField(getActivity()).size(altoComponente, 150).maxLength(4);
		in512b = new IntegerFieldInput(txt512b)
		.setOmitible(true, Input.MISSING_4)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c503 = cap.p503;
				String c507 = in507.getValor();
				String c508 = in508.getValor();
				String c509 = in509.getValor();
				
				String c512a = in512a.getValor();
				String c512b = valor;
				
				c503 = c503 == null ? "" : c503 ;
				c507 = c507 == null ? "" : c507 ;
				c509 = c509 == null ? "" : c509 ;
				c508 = c508 == null ? "" : c508 ;
				
				int n512b = StringUtil.StringtoInt(c512b);				
				if(c512a.equals("1")) {
					if(!(n512b>=1 && n512b<=20))
						return "Nº de personas debe ser del 1 al 20";
					if(c507.equals("1") && c509.equals("1") && c508.equals("1") && n512b==1)
						return "Si es empleador o patrono, tiene trabajadores remunerados a su cargo y si además le ayudaron personas de su familia. Debe declarar por lo menos 2 personas";
					if(c503.equals("1") && c509.equals("1") && c508.equals("1") && n512b==1)
						return "Si tiene un negocio propio y tiene trabajadores remunerados a su cargo y si además le ayudaron personas de su familia. Debe declarar por lo menos 2 personas";
				}
				else if(c512a.equals("2")) {
					if(!(n512b>=21 && n512b<=50))
						return "Nº de personas debe ser del 21 al 50";
				} 
				else if(c512a.equals("3")) {
					if(!(n512b>=51 && n512b<=100))
						return "Nº de personas debe ser del 51 al 100";
				} 
				else if(c512a.equals("4")) {
					if(!(n512b>=101 && n512b<=500))
						return "Nº de personas debe ser del 101 al 500";
				} 
				else if(c512a.equals("5")) {
					if(!(n512b>=501 && n512b<=9998))
						return "Nº de personas debe ser del 101 al 500";
				}
			        
				return null;
			}
		})
		.addRestriccionSinPrefijo(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String c507 = in507.getValor();
				String c508 = in508.getValor();
				String c509 = in509.getValor();
				String c510 = in510.getValor();
				
				c507 = c507 == null ? "" : c507 ;
				c508 = c508 == null ? "" : c508 ;
				c509 = c509 == null ? "" : c509 ;
				c510 = c510 == null ? "" : c510 ;
				
				String c512a = in512a.getValor();
				String c512b = valor;
				int n512b = StringUtil.StringtoInt(c512b);
				
				if(c507.matches("[34]") && c510.matches("[23]")) {
					if(!c512a.equals("5"))
						return "P510 y P512 no se relacionan";
				}
				
				if(c507.matches("[34]") && c510.matches("[4-7]") && c512a.equals("1")) {
					if(!(n512b>=2))
						return "P510 y P512 no se relacionan";
				}
				
				if(c507.equals("1") && c508.equals("2") && c512a.equals("1")) {
					if(!(n512b>=2))
						return "P507, P508 y P512 no se relacionan";
				}
				
				if(c507.equals("2") && c508.equals("1")) {
					if(!(c512a.equals("1") && n512b>=2 && n512b<=9))
						return "P507, P508 y P512 no se relacionan";
				}

				if(c507.equals("2") && c508.equals("2")) {
					if(!(c512a.equals("1") && n512b==1))
						return "P507, P509 y P512 no se relacionan";
				}
				
				if(c507.equals("1") && c508.equals("1") && c509.equals("1") && c512a.equals("1") && n512b<3) {
					if(!(n512b>=3))
						return "P507, P508, P509 y P512 no se relacionan";
				}
				
				if(c507.equals("6")) {
					if(!(c512a.equals("1") && n512b>=1 && n512b<=6))
						//return "P507, P508, P509 y P512 no se relacionan.";
						return "P507 y P512 no se relacionan.";
				}
				
				//if(c507.matches("[57]") && c512a.equals("1")) {
				if((c507.equals("8") || c507.equals("9") || c507.equals("12")|| c507.equals("13")) && c512a.equals("1")) {
					if(!(n512b>=2))
						return "P507 y P512 no se relacionan";
				}
				return null;
			}
		})
		;
		f.agregar("P512B",in512b);
		/*FIN P512*/
		
		/*INICIO P513*/
		in513Lista =  new ArrayList<IntegerFieldInput>();				
		grid513 = new GridComponent2(getActivity(),2);
		
		txt513a = (IntegerField) f.agregar("P513A",agregar513Dia(grid513,dianombre[0])).getView(); 
		txt513b = (IntegerField) f.agregar("P513B",agregar513Dia(grid513,dianombre[1])).getView(); 
		txt513c = (IntegerField) f.agregar("P513C",agregar513Dia(grid513,dianombre[2])).getView(); 
		txt513d = (IntegerField) f.agregar("P513D",agregar513Dia(grid513,dianombre[3])).getView(); 
		txt513e = (IntegerField) f.agregar("P513E",agregar513Dia(grid513,dianombre[4])).getView(); 
		txt513f = (IntegerField) f.agregar("P513F",agregar513Dia(grid513,dianombre[5])).getView(); 
		txt513g = (IntegerField) f.agregar("P513G",agregar513Dia(grid513,dianombre[6])).getView(); 
		txt513t = (IntegerField) f.agregar("P513T",agregar513Total(grid513,"TOTAL")).getView();
		/*FIN P513*/
		
		/*INICIO P513A*/
		grid513a = new GridComponent2(getActivity(),2);				
		txt513a1 = new IntegerField(getActivity()).size(altoComponente, 100);
		in513a1 = new IntegerFieldInput(txt513a1)
		.setLongitudMaxima(2)
		.setOmitible(true, Input.MISSING_2)
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty()) {
					int edad = StringUtil.StringtoInt(miembro.p208a);
					int n513a1 = Integer.parseInt(valor);				
					if(edad<n513a1)
						return "La Edad de la persona no puede ser menor al Nº de años trabajados";
				}
				return null;
			}
		})
		;
		f.agregar("P513A1",in513a1);
		grid513a.addComponent(new LabelComponent(getActivity()).size(altoComponente, 200).text(R.string.campoena01a_cap_500p513a1));
		grid513a.addComponent(txt513a1);
		
		txt513a2 = new IntegerField(getActivity()).size(altoComponente, 100);
		in513a2 = new IntegerFieldInput(txt513a2)
		.setOmitible(true, Input.MISSING_2)
		.setLongitudMaxima(2)
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty()) {
				int n513a1 = Integer.parseInt(in513a1.getValor());				
				int n513a2 = Integer.parseInt(in513a2.getValor());				
				if(n513a1==0 && n513a2==0)
					return "El año y mes no pueden ser iguales a cero";
				
				if(!(n513a2>=0 && n513a2<=11))
					return "Mes fuera de rango";
				
				if(in513a1.isMissing() && (n513a2>=0 && n513a2<=12) )
					return "Si omite el año, también debe omitir el mes";
				}
				return null;
			}
		})
		;
		f.agregar("P513A2",in513a2);
		grid513a.addComponent(new LabelComponent(getActivity()).size(altoComponente, 200).text(R.string.campoena01a_cap_500p513a2));
		grid513a.addComponent(txt513a2);
		/*FIN P513A*/
				
		f.setRequeridoInicial(true);
		
	}
	
	private IntegerFieldInput agregar513(GridComponent2 grid, String texto) {
		LabelComponent lbl = new LabelComponent(getActivity());
		lbl.negrita();
		lbl.setText(texto);
		lbl.setSize(altoComponente, 200);
		grid.addComponent(lbl);
		
		IntegerField txt = new IntegerField(getActivity()).size(altoComponente, 100);				
		grid.addComponent(txt);		
		IntegerFieldInput in = new IntegerFieldInput(txt);		
		return in;
	}
	
	private Input1 agregar513Dia(GridComponent2 grid, String texto) {
		final IntegerFieldInput in = agregar513(grid, texto);
		in.setLongitudMaxima(2)	
		//Desactivado porque está fallando. Se crean focos en simultáneo
		.setSaltoAutomatico(false)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String c513 = valor;
				int n513 = Integer.parseInt(c513);
				if(!(n513>=0 && n513<=24))
					return "Nº de horas fuera de rango";
				return null;
			}
		})
		.setEtiquetaCorta("P513 "+texto)
		.setOmitible(false)
		//.setOmitible(true, Input.MISSING_2)
		.setOnCambioTextoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				int suma = 0;
				for(IntegerFieldInput in : in513Lista ) {
					if(!in.isMissing() && !in.isVacio())
						suma += Integer.parseInt(in.getValor());
				}				
				txt513t.setValue(String.valueOf(suma));		
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				if(!valor.isEmpty()) {
				String c513 = valor;
				int n513 = Integer.parseInt(c513);
				if(!(n513>=0 && n513<=24))
					return "Nº de horas fuera de rango";
				}
				return null;
			}
		})
		;		
		
		in513Lista.add(in);
		
		return in;
	}
	
	private IntegerFieldInput agregar513Total(GridComponent2 grid, String texto) {
		IntegerFieldInput in = agregar513(grid, texto);
		in.setSoloLectura(true);
		in.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c501 = cap.p501;
				String c502 = cap.p502;
				String c503 = cap.p503;
				
				c501 = c501 ==null ? "" : c501;
				c502 = c502 ==null ? "" : c502;
				c503 = c503 ==null ? "" : c503;
					
				String c5041 = cap.p5041 == null ? "" : cap.p5041, c5042 = cap.p5042 == null ? "" : cap.p5042,
 	                   c5043 = cap.p5043 == null ? "" : cap.p5043, c5044 = cap.p5044 == null ? "" : cap.p5044,	
 	             	   c5045 = cap.p5045 == null ? "" : cap.p5045, c5046 = cap.p5046 == null ? "" : cap.p5046,
                       c5047 = cap.p5047 == null ? "" : cap.p5047, c5048 = cap.p5048 == null ? "" : cap.p5048,
                 	   c5049 = cap.p5049 == null ? "" : cap.p5049, c50410 = cap.p50410 == null ? "" : cap.p50410,
                 	   c50411 = cap.p50411 == null ? "" : cap.p50411,c50412 = cap.p50412 == null ? "" : cap.p50412;		   
                    
				if(!StringUtil.esVacioONulo(valor)) {
					int suma = Integer.parseInt(valor);
					if(c501.equals("1") || 
							(	   c5041.equals("1") 
								|| c5042.equals("1") 
								|| c5043.equals("2") 
								|| c5044.equals("1") 
								|| c5045.equals("1") 
								|| c5046.equals("1") 
								|| c5047.equals("1") 
								|| c5048.equals("8") 
								|| c5049.equals("1")
								|| c50410.equals("1")
								|| c50411.equals("1")
								|| c50412.equals("1")
							) ) {
						if(suma==0)
							return "Número de Horas no corresponde";					
					}
					
					if(c502.equals("1"))
						if(suma!=0)
							return "Si no trabajó en su empleo fijo (P502=1) en el período de referencia, el número de horas trabajadas no corresponde";
					
					if(c503.equals("1"))
						if(suma!=0)
							return "Si no trabajó en su negocio (P503=1) en el período de referencia, el número de horas trabajadas no corresponde";
				}
				return null;
			}
		});
		return in;
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p505_tit));
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p505,txt505a));
		in505a.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(createQuestionLabel(R.string.campoena01a_cap_500p505b),txt505b));
		in505b.setContenedor(new ContenedorGoneView(ly));
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
//		LinearLayout q1 = new LinearLayout(getActivity()) ;
//		q1.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
//		q1.addView(txt506cod);
//		q1.setLayoutParams(params);
		
		LinearLayout q2 = new LinearLayout(getActivity()) ;
		q2.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
		q2.addView(txt506r3);
		q2.setLayoutParams(params);
		
		LinearLayout q3 = new LinearLayout(getActivity()) ;
		q3.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
		q3.addView(txt506r4);
		q3.setLayoutParams(params);
		
		if (Configuracion.FUNCIONALIDAD_CIIU_CAP500)
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p506,txt506,q2,q3,btnP506_));
		else {
			//in506cod.setRequerido(false);
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p506,txt506));
		}
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p506a_title));
		contenedor.addView(ly506a = createQuestionSection(R.string.campoena01a_cap_500p506a,Gravity.LEFT,rg506a));
		in506a.setContenedor(new ContenedorGoneView(ly506a));
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p507,Gravity.LEFT,rg507));
		contenedor.addView(ly508 = createQuestionSection(R.string.campoena01a_cap_500p508,Gravity.LEFT,rg508));
		in508.setContenedor(new ContenedorGoneView(ly508));
		
		contenedor.addView(ly509 = createQuestionSection(R.string.campoena01a_cap_500p509,Gravity.LEFT,rg509));
		in509.setContenedor(new ContenedorGoneView(ly509));
		
		contenedor.addView(ly509a = createQuestionSection(R.string.campoena01a_cap_500p509a,Gravity.LEFT,rg509a));
		in509a.setContenedor(new ContenedorGoneView(ly509a));
		
		contenedor.addView(ly510 = createQuestionSection(R.string.campoena01a_cap_500p510,Gravity.LEFT,rg510));
		in510.setContenedor(new ContenedorGoneView(ly510));
		
		contenedor.addView(ly510a = createQuestionSection(R.string.campoena01a_cap_500p510a1,Gravity.LEFT,rg510a1));
		in510a1.setContenedor(new ContenedorGoneView(ly510a));
		
		contenedor.addView(ly510b = createQuestionSection(R.string.campoena01a_cap_500p510b,Gravity.LEFT,rg510b));				
		in510b.setContenedor(new ContenedorGoneView(ly510b));
		
		contenedor.addView(ly511 = createQuestionSection(R.string.campoena01a_cap_500p511,Gravity.LEFT,cg511));				
		in511.setContenedor(new ContenedorGoneView(ly511));
		
		contenedor.addView(ly511a1 = createQuestionSection(R.string.campoena01a_cap_500p511a1,Gravity.LEFT,rg511a1));				
		in511a1.setContenedor(new ContenedorGoneView(ly511a1));
				
		contenedor.addView(ly511a = createQuestionSection(R.string.campoena01a_cap_500p511a,Gravity.LEFT,rg511a));				
		in511a.setContenedor(new ContenedorGoneView(ly511a));
		

//		LinearLayout q4 = new LinearLayout(getActivity()) ;
//		q4.addView(createQuestionLabel(R.string.campoena01a_cap_300p301a_codigo));
//		q4.addView(txt511b2);
//		q4.setLayoutParams(params);
		contenedor.addView(ly511b=createQuestionSection(R.string.campoena01a_cap_500p511b,Gravity.LEFT,createQuestionLabel(R.string.campoena01a_cap_500p511b_M),txt511b2,rg511b1));
		in511b1.setContenedor(new ContenedorGoneView(ly511b));
		
		contenedor.addView(ly512 = createQuestionSection(R.string.campoena01a_cap_500p512,Gravity.LEFT,rg512a
				,createQuestionLabel(R.string.campoena01a_cap_500p512_N)
				,txt512b));
		in512a.setContenedor(new ContenedorGoneView(ly512));
		
		contenedor.addView(ly513=createQuestionSection(R.string.campoena01a_cap_500p513,Gravity.LEFT,grid513.component()));				
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p513a,Gravity.LEFT,grid513a.component()));
		in513a1.setContenedor(new ContenedorGoneView(ly));
		
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		this.adelantar = adelantar; 
		return true;//para que continue con cargarDatosOrThrow()
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		
		cap = enaho01AService.findCap500Entity(miembro);
		int dia=0,mes= 0,anho = 0,dia2=0;
		Calendar c = Calendar.getInstance();
		if(cap!=null) {
			if(cap.p500a!=null && !cap.p500a.isEmpty()) {
				 dia = Integer.parseInt(cap.p500a);
				 mes = Integer.parseInt(cap.p500b);
				 anho = Integer.parseInt(cap.p500b1);
				 mes --;
				 
			}
			else {
				dia = primerdiasemana();
				mes = c.get(Calendar.MONTH);
				dia2=c.get(Calendar.DAY_OF_MONTH);
				
				if(dia>dia2) {
					mes--;
				}
				
				anho = c.get(Calendar.YEAR);
			}
		}
		else {
			dia = primerdiasemana();
			 mes = c.get(Calendar.MONTH);
			 dia2=c.get(Calendar.DAY_OF_MONTH);
			 if(dia>dia2) {
					mes--;
				}			 
			 anho = c.get(Calendar.YEAR);
		}				

		int diasmes = diasDelMes(mes, anho);
		
		LabelComponent lbl = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(0)).getChildAt(0)).getChildAt(0));
		lbl.setText(dianombre[0]+ " "+dia); dia++;
		
		if(dia>diasmes) 
			dia=1;
				
		LabelComponent lbl1 = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(1)).getChildAt(0)).getChildAt(0));
		lbl1.setText(dianombre[1]+ " "+dia); dia++; 
		
		if(dia>diasmes) 
			dia=1;
		
		LabelComponent lbl2 = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(2)).getChildAt(0)).getChildAt(0));
		lbl2.setText(dianombre[2]+ " "+dia); dia++;
		
		if(dia>diasmes) 
			dia=1;
		
		LabelComponent lbl3 = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(3)).getChildAt(0)).getChildAt(0));
		lbl3.setText(dianombre[3]+ " "+dia); dia++;
		
		if(dia>diasmes) 
			dia=1;
		
		LabelComponent lbl4 = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(4)).getChildAt(0)).getChildAt(0));
		lbl4.setText(dianombre[4]+ " "+dia); dia++;
		
		if(dia>diasmes) 
			dia=1;
		
		LabelComponent lbl5 = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(5)).getChildAt(0)).getChildAt(0));
		lbl5.setText(dianombre[5]+ " "+dia); dia++;
		
		if(dia>diasmes) 
			dia=1;
		
		LabelComponent lbl6 = ((LabelComponent)((LinearLayout)((TableRow)grid513.getFila(6)).getChildAt(0)).getChildAt(0));
		lbl6.setText(dianombre[6]+ " "+dia);
		//lbl.setText("texto");
//		f.findInput1("P50411").setValor(cap.p50411);			
		entityToFormulario(cap, f);	
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in508.setRelevanciaFija(false);
			in509.setRelevanciaFija(false);
			
			in511.setRelevanciaFija(false);
			in511a.setRelevanciaFija(false);
			
			in513a1.setRelevanciaFija(false);
			in513a2.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			in505a.setRelevanciaFija(false);
			in505b.setRelevanciaFija(false);
			in508.setRelevanciaFija(false);
			in509.setRelevanciaFija(false);
			in510.setRelevanciaFija(false);
			in510b.setRelevanciaFija(false);
			in511.setRelevanciaFija(false);
			in511a.setRelevanciaFija(false);
			in512a.setRelevanciaFija(false);
			in512b.setRelevanciaFija(false);
			
			for(IntegerFieldInput in : in513Lista)
				in.setRelevanciaFija(false);	
			ly513.setVisibility(View.GONE);
			
			in513a1.setRelevanciaFija(false);
			in513a2.setRelevanciaFija(false);
		}
		
		if(!adelantar) {
			if(f.isVacioDeValores())
				getActivityParent().retroceder();
		}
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
	
	public int primerdiasemana() {
		Date hoy = new Date();				
			
		Periodo p = DateUtil.getUltimasSemanas_SabadoMediodia(1, hoy);
		
		String f[];
		f = p.getInicioString().split("/");
		
		return Integer.parseInt(f[0]);		
	}
	
	public int diasDelMes(int mes, int año){
		switch(mes){
		case 0:  // Enero
		case 2:  // Marzo
		case 4:  // Mayo
		case 6:  // Julio
		case 7:  // Agosto
		case 9:  // Octubre
		case 11: // Diciembre
		return 31;
		case 3:  // Abril
		case 5:  // Junio
		case 8:  // Septiembre
		case 10: // Noviembre
		return 30;
		case 1:  // Febrero
		if ( ((año%100 == 0) && (año%400 == 0)) ||
		((año%100 != 0) && (año% 4 == 0))   )
		return 29;  // Año Bisiesto
		else
		return 28;
		default:
		throw new java.lang.IllegalArgumentException(
		                "El mes debe estar entre 0 y 11");
		}
		}

	
}
