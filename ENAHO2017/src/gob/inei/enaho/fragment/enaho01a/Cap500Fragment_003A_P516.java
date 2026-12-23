package gob.inei.enaho.fragment.enaho01a;


import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P516Dialog2;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_003A_P516 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_3A";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	public LinearLayout ly517a;
	public LinearLayout ly517b1;
	public LinearLayout ly517c;
	public LinearLayout ly517d;
	
	@FieldAnnotation(orderIndex=1)
	public TextAreaField txtP516;
	public Input1 in516;
	
	public TextField txt516r3;
	public TextField txt516r4;
	public TextFieldInput in516r3;
	public TextFieldInput in516r4;
	
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rg516a; 
	Input1 in516a; 
	
	
	ButtonComponent btnP516_;        //Buscar Actividad Economica
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP517;
	Input1 in517;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP517A;
	Input1 in517A;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP517B1;
	Input1 in517B1;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP517C;
	Input1 in517C;
	
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rgP517D;
	Input1 in517D;
	
	@FieldAnnotation(orderIndex=7) 
	public IntegerField txtP517DN;
	Input1 in517DN;
	
	@FieldAnnotation(orderIndex=8) 
	public IntegerField txtP518;
	Input1 in518;
	
	/*public TextField txt516cod;
	public TextFieldInput in516cod;*/
//	ButtonComponent btnP516;        //Buscar Actividad
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500 - Ocupacion secundaria";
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
	
		////////////////
		/*********************************/
//		btnP516 = new ButtonComponent(getActivity());
//		btnP516.setSize(300, altoComponente+20);
//		btnP516.setText("Buscar Actividad Económica");
//		btnP516.setOnClickListener(new View.OnClickListener() {
//			@Override
//			public void onClick(View v) {
//				
//				try {
//					P516Dialog d = new P516Dialog(Cap500Fragment_003A_P516.this);
//						d.setTitulo("Ingrese el Nombre de la Actividad");
//						FragmentManager fm = getFragmentManager();
//						d.show(fm, "dialog");
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//		});
		
		/*txt516cod=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in516cod = new TextFieldInput(txt516cod);
		f.agregar("P516COD",in516cod);*/
		
		/*INICIO P516*/
		txtP516 = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTexto();
		in516 = new TextAreaFieldInput(txtP516);
		f.agregar("P516",in516);
		
		btnP516_ = new ButtonComponent(getActivity());
		btnP516_.setSize(300, altoComponente);
		btnP516_.setText("Buscar Actividad");
		btnP516_.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (txtP516.getText().length()<3) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("P516");
					d.setMensaje("Tiene que ingresar la palabra clave");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
							in516.requestFocus();
						}
						@Override
						public boolean onAceptar() throws Exception {
							in516.requestFocus();
							return true;
						}
						});
					d.show();
				}else {
					try {
						P516Dialog2 d = new P516Dialog2(Cap500Fragment_003A_P516.this);
						d.setTitulo("Ingrese palabra clave");
						FragmentManager fm = getFragmentManager();
						d.show(fm, "dialog");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
			}
		});
		
		txt516r3=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in516r3 = new TextFieldInput(txt516r3);
		in516r3.setRequerido(false);
		f.agregar("P516R3",in516r3);
		
		txt516r4=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in516r4 = new TextFieldInput(txt516r4);
		in516r4.setRequerido(false);
		f.agregar("P516R4",in516r4);
		
		/*FIN P516*/
		
		/*INICIO P516A*/
		rg516a = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in516a = new RadioGroupOtherFieldInput(rg516a)
			.agregar("1", "La agricultura o crianza de animales o ambas")
			.agregar("2", "La pesca")
			.agregar("3", "Otro tipo de actividad")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					System.out.println("JUCE_506A:"+valor);
					String Pg517 = in517.getValor();
					if(!valor.isEmpty()) {//falta actaulizar como 506A
						
						if(valor.equals("1") || valor.equals("2")) { //->P517H
							if(Pg517.equals("1") || Pg517.equals("2")) {
								in517h.setRelevancia(true);
								in517a.setRelevancia(false);
							}else if(Pg517.equals("3") || Pg517.equals("4") || Pg517.equals("10") || Pg517.equals("11")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(true);
							}else if(Pg517.equals("6") || Pg517.equals("8") || Pg517.equals("9") || Pg517.equals("12") || Pg517.equals("13")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(false);
							}
						}else {//->P517B1
							if(Pg517.equals("1") || Pg517.equals("2")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(false);
							}else if(Pg517.equals("3") || Pg517.equals("4") || Pg517.equals("10") || Pg517.equals("11")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(true);
							}else if(Pg517.equals("6") || Pg517.equals("8") || Pg517.equals("9") || Pg517.equals("12") || Pg517.equals("13")) {
								in509a.setRelevancia(false);
								in510.setRelevancia(false);
							}
						}																
					}
				}
			})	
		;	
		f.agregar("P516A",in516a);	
		/*FIN P516A*/
		
		/*INICIO P517*/
//		rgP517 = new RadioGroupOtherField(getActivity(),
//				R.string.campoena01a_cap_500p517_1,
//				R.string.campoena01a_cap_500p517_2,
//				R.string.campoena01a_cap_500p517_3,
//				R.string.campoena01a_cap_500p517_4,
//				//R.string.campoena01a_cap_500p517_5,
//				R.string.campoena01a_cap_500p517_6,
//				R.string.campoena01a_cap_500p517_7,
//				R.string.campoena01a_cap_500p517_8,
//				R.string.campoena01a_cap_500p517_9,
//				R.string.campoena01a_cap_500p517_10,
//				R.string.campoena01a_cap_500p517_11,
//				R.string.campoena01a_cap_500p517_12,
//				R.string.campoena01a_cap_500p517_13
//				).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
//		in517 = new RadioGroupOtherFieldInput(rgP517)
//		.agregarOtro("7", new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P517", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P517", "1", valor);
//			}
//		})
		rgP517 = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		in517 = new RadioGroupOtherFieldInput(rgP517)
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
		.addRestriccionSinPrefijo(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String c507 = cap.p507 == null ? "" : cap.p507 ;
				String c514 = cap.p514  == null ? "" : cap.p514;
				String c5151 = cap.p5151  == null ? "" : cap.p5151;
				String c5152 = cap.p5152  == null ? "" : cap.p5152;
				String c5153 = cap.p5153  == null ? "" : cap.p5153;
				String c5154 = cap.p5154  == null ? "" : cap.p5154;
				String c5155 = cap.p5155  == null ? "" : cap.p5155;
				String c5156 = cap.p5156  == null ? "" : cap.p5156;
				String c5157 = cap.p5157  == null ? "" : cap.p5157;
				String c5158 = cap.p5158  == null ? "" : cap.p5158;
				String c5159 = cap.p5159  == null ? "" : cap.p5159;
				String c51510 = cap.p51510  == null ? "" : cap.p51510;
				String c51511 = cap.p51511  == null ? "" : cap.p51511;
				String c51512 = cap.p51512  == null ? "" : cap.p51512;
				String c517 = valor;
				
//				if( (c507.equals("5") && c514.equals("1") && (!c517.equals("5") && !c517.equals("7"))) 
//					||  ((c51510.equals("1") && !(c5151.equals("1") || c5152.equals("1") || c5153.equals("1") || c5154.equals("1") || c5155.equals("1") || c5156.equals("1") || c5157.equals("1") || c5158.equals("1") || c5159.equals("1"))) 
//							&& !c517.equals("5")) 
//					||  (c51511.equals("1") && (!c517.equals("7") && !c517.equals("3") && !c517.equals("4") )) 
//					||  ((c51510.equals("2") && c51511.equals("2")) && (c517.equals("5") || c517.equals("7") )) 
//				  ) 
//					return "Error 517-1: P507, P515 y P517 no se relacionan";
				
//				if( c507.equals("5") && c514.equals("2") 
//						&& (c5151.equals("1") || c5152.equals("1") || c5153.equals("1") || c5154.equals("1") || c5155.equals("1") || c5156.equals("1") || c5157.equals("1") || c5158.equals("1") || c5159.equals("1") || c51510.equals("1") || c51511.equals("1"))
//						&& (!c517.equals("5") && !c517.equals("7") ) )
//					 return "Error 517-2: Preguntas 507,515 y 517 no se relacionan";
				 
				//if( c5156.equals("1") && (!c517.equals("3") && !c517.equals("4")) )
					 //return "Error 517-3: P507, P515 y P517 no se relacionan";
					
				
				//if ((c507.equals("7") && !(c517.equals("5") || c517.equals("7")) ))
				//	 return "P507, P515 y P517 no se relacionan - Corregir las prioridades de las actividades que tienen ingresos";
				
				if(     (c507.equals("8")||c507.equals("9")||c507.equals("12")||c507.equals("13"))
					 &&  c514.equals("1")
					 && (c517.equals("1") || c517.equals("2") || c517.equals("3") || c517.equals("4") || c517.equals("6")|| c517.equals("10") || c517.equals("11"))) 
					return "Error en P517: P507, P514 y P517 no se relacionan";
				
				if(     (c507.equals("8")||c507.equals("9")||c507.equals("12")||c507.equals("13"))
						 &&  c514.equals("2")
    					 && (c5151.equals("1") || c5152.equals("1") || c5153.equals("1") || c5154.equals("1") || c5155.equals("1") || c5156.equals("1") || c5157.equals("1") || c5158.equals("1") || c5159.equals("1") || c51510.equals("1") || c51511.equals("1") || c51512.equals("1"))
						 && (c517.equals("1") || c517.equals("2") || c517.equals("3") || c517.equals("4") || c517.equals("6")|| c517.equals("10") || c517.equals("11"))) 
						return "Error en P517: P507,P514,P515 y P517 no se relacionan ";
				
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//String c517 = valor;
				//if(c517.matches("[125]"))
				
//				if(!c517.matches("[347]")) {				
//					if(!c517.matches("[6]")) {
//						boolean cb517 = c517.matches("[125]");	
//						in517A.setRelevancia(!cb517);
//						in517B1.setRelevancia(true);
//						in517C.setRelevancia(true);
//					}
//									
//					boolean cb517b = c517.matches("[6]");
//					
//					if(!c517.matches("[125]")) {
//						in517A.setRelevancia(!cb517b);
//						in517B1.setRelevancia(!cb517b);
//						in517C.setRelevancia(!cb517b);
//					}				
//				}
//				else {
//					in517A.setRelevancia(true);
//					in517B1.setRelevancia(true);
//					in517C.setRelevancia(true);
//				}	
				if(!valor.isEmpty()) {
					
					if(valor.equals("1") || valor.equals("2") || valor.equals("8") || valor.equals("9") || valor.equals("12") || valor.equals("13")) { //->517B1	
						System.out.println("JUCE_517:A");
						in517A.setRelevancia(false);
						in517B1.setRelevancia(true);
						in517C.setRelevancia(true);	
						in517D.setRelevancia(true);	
						in518.setRelevancia(true);	
					}
					
					if(valor.equals("3") || valor.equals("4") || valor.equals("10") || valor.equals("11")){//->517A,517B1,517C,517D,518
						System.out.println("JUCE_517:B");
						in517A.setRelevancia(true);
						in517B1.setRelevancia(true);
						in517C.setRelevancia(true);	
						in517D.setRelevancia(true);	
						in518.setRelevancia(true);	
					}					
					
					if(valor.equals("6")){//->517D
						System.out.println("JUCE_517:C");
						in517A.setRelevancia(false);
						in517B1.setRelevancia(false);
						in517C.setRelevancia(false);	
						in517D.setRelevancia(true);	
						in518.setRelevancia(true);						
					}
									
				}
				
			}
		})
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				Integer registrosEnaho02 = enaho04Service.countCap10(miembro,"2");				
				if(cap!=null && cap.p517!=null && cap.p517.equals("2") && !valor.contains("2") && registrosEnaho02>0) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Actualizar Enaho04");
					d.setMensaje("Se desmarcó la opción Actividad Independiente de la pregunta 517, desea elminar la información ingresada en la ENAHO04?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							enaho04Service.EliminarCap10(miembro, "2");
														
							enaho04Service.EliminarCap20(miembro, "2");
							enaho04Service.deleteCalculosModulo(miembro, "2", "14");
							enaho04Service.deleteCalculosModulo(miembro, "2", "15");
							enaho04Service.deleteCalculosModulo(miembro, "2", "16");
							
							enaho04Service.EliminarCap30(miembro, "2");
							enaho04Service.deleteCalculosModulo(miembro, "2", "17");
							enaho04Service.deleteCalculosModulo(miembro, "2", "18");
							enaho04Service.deleteCalculosModulo(miembro, "2", "19");
							enaho04Service.EliminarCap40(miembro, "2");
							
							enaho04Service.deleteCalculosModulo(miembro, "2", "20");
							enaho04Service.deleteCalculosModulo(miembro, "2", "21");
							enaho04Service.deleteCalculosModulo(miembro, "2", "22");
							
							enaho04Service.limpiarOtros(miembro, "2");							
							enaho04Service.limpiarObservacion(miembro, "2");
							
							enaho04Service.eliminarFechaVisita(miembro, "2");
							
							return true;
						}
						});
					d.show();
					return "";
				}
				return null;
			}
		})
		;
		f.agregar("P517",in517);
		/*FIN P517*/
		
		/*INICIO P517A*/
		rgP517A = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p517a_1,R.string.campoena01a_cap_500p517a_2,R.string.campoena01a_cap_500p517a_3,R.string.campoena01a_cap_500p517a_5,R.string.campoena01a_cap_500p517a_6,R.string.campoena01a_cap_500p517a_7).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in517A = new RadioGroupOtherFieldInput(rgP517A,"4")
		.agregarOtro("7", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P517A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P517A", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String c517a = valor;
				
				if(c517a.matches("[123]")) {
				if(!c517a.matches("[23]")) {
					boolean vb517a = c517a.equals("1");
					in517B1.setRelevancia(!vb517a);
					in517C.setRelevancia(!vb517a);
					in517D.setRelevancia(!vb517a);
					in517DN.setRelevancia(!vb517a);
					}
				
				if(!c517a.equals("1")) {
					boolean vb517b = c517a.matches("[23]");	
					in517B1.setRelevancia(!vb517b);
					in517C.setRelevancia(!vb517b);
					in517D.setRelevancia(true);
					in517DN.setRelevancia(true);
				}				
				}
				else {
					in517B1.setRelevancia(true);
					in517C.setRelevancia(true);
					in517D.setRelevancia(true);
					in517DN.setRelevancia(true);
					}
			}
		})
		;
		f.agregar("P517A",in517A);
		/*FIN P517A*/		
		
		/*INICIO P517B1*/
		rgP517B1 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p517b1_1,R.string.campoena01a_cap_500p517b1_2,R.string.campoena01a_cap_500p517b1_3).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in517B1 = new RadioGroupOtherFieldInput(rgP517B1)
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c517 = in517.getValor() == null ? "" : in517.getValor() ;
				String c517b1 = valor;
				if(c517b1.equals("1"))
					if(c517.equals("1") || c517.equals("2"))
						return "Marcó el código [1] PERSONA JURIDICA ¿Es la respuesta correcta?";
				return null;
			}
		})
		;
		f.agregar("P517B",in517B1);
		/*FIN P517B1*/
		
		/*INICIO P517C*/		
		rgP517C = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in517C = new RadioGroupOtherFieldInput(rgP517C)
		//De: Marisol Vargas Mulatillo 
		//Enviado el: viernes, 22 de septiembre de 2017 09:36 a.m.
		//Asunto: RE: PREGUNTA 517C
		//.agregar("9", "Omisión") 
		//.setOmitible(true,"9")
		.addAdvertencia(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				String c517 = in517.getValor() == null ? "" : in517.getValor() ;
				String c517b = in517B1.getValor() == null ? "" : in517B1.getValor() ;
				String c517c = in517C.getValor() == null ? "" : in517C.getValor() ;
				if(c517b.equals("1") && c517c.equals("1") )
					if(c517.equals("1") || c517.equals("2"))
						return "Ha marcado que LLEVA CUENTAS POR MEDIO DE LIBROS ¿Es la respuesta correcta?";				                
				return null;
			}
		})
		;		
		f.agregar("P517C",in517C);
		/*FIN P517C*/
		
		/*INICIO P517D*/
		rgP517D = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p517d_1,R.string.campoena01a_cap_500p517d_2,R.string.campoena01a_cap_500p517d_3,R.string.campoena01a_cap_500p517d_4,R.string.campoena01a_cap_500p517d_5).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		in517D = new RadioGroupOtherFieldInput(rgP517D);		
		f.agregar("P517D1",in517D);
		
		
		txtP517DN = new IntegerField(getActivity()).size(altoComponente, 100).maxLength(4);
		in517DN = new IntegerFieldInput(txtP517DN)
		.setOmitible(true, Input.MISSING_4)
		.setEtiquetaCorta("P517D")
		.addRestriccionSinPrefijo(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c517 = in517.getValor() == null ? "" : in517.getValor() ;
				String c517d1 = in517D.getValor() == null ? "" : in517D.getValor() ;
				int n517d2 = Integer.valueOf(valor);
				
				if(c517.equals("6") && c517d1.equals("1") && (n517d2== 0 || n517d2 > 6) )
					//return "Preguntas 517 y 517-A no se relacionan";
					return "Preguntas 517 y 517D no se relacionan";

				if( (c517.equals("1") || c517.equals("3") || c517.equals("4") || c517.equals("5") || c517.equals("7")) 
					&& c517d1.equals("1") && n517d2==1 )
			            //return "Preguntas 517 y 517-A no se relacionan";
						return "Preguntas 517 y 517D no se relacionan";
				
				if(c517d1.equals("1"))
					if(!(n517d2 >= 1 && n517d2 <= 20))
						return "Nº de personas debe ser del 1 al 20";
				
				if(c517d1.equals("2"))
					if(!(n517d2 >= 21 && n517d2 <= 50))
						return "Nº de personas debe ser del 21 al 50";
				
				if(c517d1.equals("3"))
					if(!(n517d2 >= 51 && n517d2 <= 100))
						return "Nº de personas debe ser del 51 al 100";
				
				if(c517d1.equals("4"))
					if(!(n517d2 >= 101 && n517d2 <= 500))
						return "Nº de personas debe ser del 101 al 500";
				
				if(c517d1.equals("5"))
					if(!(n517d2 >= 501 && n517d2 <= 9998))
						return "Nº de personas debe ser del 501 al 9998";
				
				return null;
			}
		})
		;
		in517D.agregar(in517DN);
		f.agregar("P517D2",in517DN);
		/*FIN P517D*/
		
		/*INICIO P518*/
		txtP518 = new IntegerField(getActivity()).size(altoComponente, 100).maxLength(2);
		in518 = new IntegerFieldInput(txtP518)
		.setOmitible(true, Input.MISSING_2)
		;
		f.agregar("P518",in518);
		/*FIN P518*/
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
//		LinearLayout q1 = new LinearLayout(getActivity()) ;
//		q1.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
//		q1.addView(txt516cod);
//		q1.setLayoutParams(params);
		
		LinearLayout q2 = new LinearLayout(getActivity()) ;
		q2.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
		q2.addView(txt516r3);
		q2.setLayoutParams(params);
		
		LinearLayout q3 = new LinearLayout(getActivity()) ;
		q3.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
		q3.addView(txt516r4);
		q3.setLayoutParams(params);

		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p516_hint));
		
		if (Configuracion.FUNCIONALIDAD_CIIU_CAP500)
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p516, txtP516, q2,q3,btnP516_));
		else {
			//in516cod.setRequerido(false);
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p516, txtP516));
		}
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p517, Gravity.START, rgP517 ));
		in517.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly517a = createQuestionSection(R.string.campoena01a_cap_500p517a, Gravity.START, rgP517A ));
		in517A.setContenedor(new ContenedorGoneView(ly517a));		
		contenedor.addView(ly517b1 = createQuestionSection(R.string.campoena01a_cap_500p517b1, Gravity.START, rgP517B1 ));
		in517B1.setContenedor(new ContenedorGoneView(ly517b1));
		contenedor.addView(ly517c = createQuestionSection(R.string.campoena01a_cap_500p517c, Gravity.START, rgP517C ));
		in517C.setContenedor(new ContenedorGoneView(ly517c));
		contenedor.addView(ly517d = createQuestionSection(R.string.campoena01a_cap_500p517d, Gravity.START, rgP517D, createQuestionLabel(R.string.campoena01a_cap_500p517dn), txtP517DN ));
		in517D.setContenedor(new ContenedorGoneView(ly517d));
		
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p518, Gravity.START, txtP518 ));
		in518.setContenedor(new ContenedorGoneView(ly));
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
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in517A.setRelevanciaFija(false);
			in517B1.setRelevanciaFija(false);
			in517C.setRelevanciaFija(false);
			in517D.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			in517.setRelevanciaFija(false);
			in517A.setRelevanciaFija(false);
			in517B1.setRelevanciaFija(false);
			in517C.setRelevanciaFija(false);
			in517D.setRelevanciaFija(false);
			in517DN.setRelevanciaFija(false);
			in518.setRelevanciaFija(false);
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
}
