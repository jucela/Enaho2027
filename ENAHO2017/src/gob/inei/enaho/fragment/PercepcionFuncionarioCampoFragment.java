package gob.inei.enaho.fragment;

import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.dialog.PFC_3Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class PercepcionFuncionarioCampoFragment 
extends Enaho01Fragment {
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnP200I; 
	SpinnerFieldInput inP200I;
	
	@FieldAnnotation(orderIndex = 2)
	public RadioGroupOtherField rgPFC_1;
	public Input1 inPFC_1;
	
	@FieldAnnotation(orderIndex = 3)
	public CheckGroupOtherField cgPFC_1A;
	public Input1 inPFC_1A;
	
	@FieldAnnotation(orderIndex = 4)
	public CheckGroupOtherField cgPFC_2;
	public Input1 inPFC_2;
	
	
	GridFormComponent gfPFC_3;
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rgPFC31;
	@FieldAnnotation(orderIndex = 6)
	public RadioGroupOtherField rgPFC32;
	@FieldAnnotation(orderIndex = 7)
	public RadioGroupOtherField rgPFC33;
	@FieldAnnotation(orderIndex = 8)
	public RadioGroupOtherField rgPFC34;
	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rgPFC35;
	@FieldAnnotation(orderIndex = 10)
	public RadioGroupOtherField rgPFC36;
	@FieldAnnotation(orderIndex = 11)
	public RadioGroupOtherField rgPFC37;
	@FieldAnnotation(orderIndex = 12)
	public RadioGroupOtherField rgPFC38;
	@FieldAnnotation(orderIndex = 13)
	public RadioGroupOtherField rgPFC39;
	
	@FieldAnnotation(orderIndex = 14)
	public RadioGroupOtherField rgPFC_4;
	public Input1 inPFC_4;
	@FieldAnnotation(orderIndex=15)
	public CheckGroupOtherField cgPFC_4A;
	Input1 inPFC_4A;
	
	@FieldAnnotation(orderIndex = 16)
	public RadioGroupOtherField rgPFC_5;
	public Input1 inPFC_5;	
	@FieldAnnotation(orderIndex = 17)
	public CheckGroupOtherField cgPFC_5A;
	public Input1 inPFC_5A;

	
	@FieldAnnotation(orderIndex = 18)
	public RadioGroupOtherField rgPFC_6;
	public Input1 inPFC_6;
	
	@FieldAnnotation(orderIndex = 19)
	public RadioGroupOtherField rgPFC_7;
	public Input1 inPFC_7;	
	
	@FieldAnnotation(orderIndex = 20)
	public CheckGroupOtherField cgPFC_8;
	public Input1 inPFC_8;
	
	
	@FieldAnnotation(orderIndex = 21)
	public RadioGroupOtherField rgPFC_9;
	public Input1 inPFC_9;
	@FieldAnnotation(orderIndex=22)
	public CheckGroupOtherField cgPFC_9A;
	Input1 inPFC_9A;
	
	@FieldAnnotation(orderIndex=23)
	public TextField txtPFC_10A1;
	Input1 inPFC_10A1;
	
	@FieldAnnotation(orderIndex=24)
	public TextField txtPFC_10A2;
	Input1 inPFC_10A2;
	
	@FieldAnnotation(orderIndex=25)
	public TextField txtPFC_10A3;
	Input1 inPFC_10A3;
	
	@FieldAnnotation(orderIndex=26)
	public TextField txtPFC_10A4;
	Input1 inPFC_10A4;
	
	@FieldAnnotation(orderIndex=27)
	public CheckBoxField cb10AN;
	CheckBoxFieldInput in10AN;
	
	@FieldAnnotation(orderIndex=28)
	public TextField txtPFC_10B1;
	Input1 inPFC_10B1;
	
	@FieldAnnotation(orderIndex=29)
	public TextField txtPFC_10B2;
	Input1 inPFC_10B2;
	
	@FieldAnnotation(orderIndex=30)
	public TextField txtPFC_10B3;
	Input1 inPFC_10B3;
	
	@FieldAnnotation(orderIndex=31)
	public TextField txtPFC_10B4;
	Input1 inPFC_10B4;
	
	@FieldAnnotation(orderIndex=32)
	public CheckBoxField cb10BN;
	CheckBoxFieldInput in10BN;

	private Formulario fPersona;
	private Formulario fVivienda;
	private Cap200Entity miembro;
	private Cap200Entity miembroVivienda;
//	private Cap200AdicionalEntity cap;

//	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	private Hogar hogar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - PERCEPCION DEL PERSONAL DE CAMPO";
	}
	
	@Override
	public String getSubtitulo() {
		return getSubtituloVivienda();
	}
	
	@Override
	protected void buildFields() throws Exception {
		fPersona = new Formulario(this.getCuestionarioContext());		
		fPersona.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				//CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getActivity());
//				String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
//				String vivienda = hogar.getVivienda().getCodigo();
//				String h = hogar.getCodigoString();				
				reg.iterar(new Command1<ValorObject>() {					
					@Override
					public void execute(ValorObject obj) throws Exception {
						enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
					}
				});
			}
		});
		
		fVivienda = new Formulario(this.getCuestionarioContext());		
		fVivienda.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				reg.iterar(new Command1<ValorObject>() {					
					@Override
					public void execute(ValorObject obj) throws Exception {
						enaho01AService.guardarOtrosPersona(miembroVivienda, obj.getColumna(), "0", obj.toString());
					}
				});
			}
		});
		
		spnP200I = EnahoUtil.getSpinnerField(getActivity(), altoComponente,700);
		inP200I = new SpinnerFieldInput(spnP200I);
		inP200I		
		//.setOmitible(true, "00")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!StringUtil.esVacioONulo(valor)) {
					miembro = enaho01Service.findCap200EntityByID(hogar, valor);
//					cap = enaho01Service.findCap200AdicionalEntity(miembro);
					
					fPersona.setRelevancia(true);
					gfPFC_3.setRelevancia(true);
					inPFC_1A.setRelevancia(false);
					inPFC_4A.setRelevancia(false);
					inPFC_5A.setRelevancia(false);
					inPFC_9A.setRelevancia(false);

					//entityToFormulario(cap,fPersona);
					fPersona.iterarInputs1(new Command1<Input1>() {			
						@Override
						public void execute(Input1 in) throws Exception {
							try {
								String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
								in.setValor(val);
							}
							catch(Exception e) {
								
							}
						}
					});
					
					gfPFC_3.setValue(new OnSetValue() {			
						@Override
						public String getValue(Pregunta it) throws Exception {
							return enaho01AService.findDescripcionOtrosPersonaById(miembro, "PFC_3"+it.getCodigo(), "0");
						}
						
						@Override
						public String getEspecifique(Pregunta it) throws Exception {
							return null;
						}
					});
				}
			}
		})		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {

				return null;
			}
		})
		.setEtiquetaCorta("Informante")
		;
		fVivienda.agregar("PFC_P201",inP200I);
		
		rgPFC_1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgPFC_1.setOrientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inPFC_1 = new RadioGroupOtherFieldInput(rgPFC_1)
		.agregar("1", "Nada")
		.agregar("2", "Poca")
		.agregar("3", "Suficiente")
		.agregar("4", "Bastante")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("3") || valor.equals("4");
				inPFC_1A.setRelevancia(r);
			}
		})
		;
		fVivienda.agregar("PFC_1", inPFC_1);
		
		cgPFC_1A = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inPFC_1A = new CheckGroupOtherFieldInput(cgPFC_1A)		
		.agregar("1", "Cómo consiguieron su número celular","PFC_1A_1")
		.agregar("2", "Indicó que desconfía de la identidad del personal ","PFC_1A_2")
		.agregar("3", "Pidió explicaciones del por qué fue seleccionado","PFC_1A_3")
		.agregar("4", "Indicó que prefiere las entrevistas cara a cara","PFC_1A_4")
		.agregar("5", "Indicó que no dispone de tiempo para dar una entrevista por teléfono","PFC_1A_5")
		.agregar("6", "Por temor del informante a que la encuesta sea una estafa","PFC_1A_6")
		.agregar("7", "Se sintió presionado por otro familiar para no atender, finalmente accedió a la encuesta","PFC_1A_7")
		.agregarOtro("8", "Otro","PFC_1A_8",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembroVivienda, "PFC_1A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembroVivienda, "PFC_1A", "1", valor);				
			}
		})
		;
		fVivienda.agregar(inPFC_1A);
		
		
		cgPFC_2 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inPFC_2 = new CheckGroupOtherFieldInput(cgPFC_2)		
		.agregar("1", "Cap. 100: Características de la Vivienda y del Hogar","PFC_2_1")
		.agregar("2", "Cap. 200: Características de los Miembros del Hogar","PFC_2_2")
		.agregar("3", "Cap. 600: Gastos del Hogar","PFC_2_3")
		.agregar("4", "Cap. 311A: Gastos en Educación","PFC_2_4")
		.agregar("5", "Cap. 414A: Gastos en Salud","PFC_2_5")
		.agregar("6", "Cap. 700: Programas Sociales Alimentarios","PFC_2_6")
		.agregar("7", "Cap. 700A: Programas Sociales No Alimentarios","PFC_2_7")
		.agregar("8", "Cap. 300: Educación","PFC_2_8")
		.agregar("9", "Cap. 400: Salud","PFC_2_9")
		.agregar("10", "Cap. 500: Empleo e Ingreso","PFC_2_10")
		.agregar("11", "ENAHO 01B","PFC_2_11")
		;
		fPersona.agregar(inPFC_2);	
		
		gfPFC_3 = new GridFormComponent(this, altoComponente, 600, PFC_3Dialog.class);
		gfPFC_3.setMostrarValorSiNo(true);
		gfPFC_3.agregarTitulo("CAPÍTULO");
		rgPFC31=gfPFC_3.agregar("1","01", "Cap.100: Características de la Vivienda y del Hogar");
		rgPFC32=gfPFC_3.agregar("2","01", "Cap.200: Características de los Miembros del Hogar");
		rgPFC33=gfPFC_3.agregar("3","01", "Cap.600: Gastos del Hogar");
		rgPFC34=gfPFC_3.agregar("4","01", "Cap. 311A: Gastos en Educación");		
		rgPFC35=gfPFC_3.agregar("5","01", "Cap. 414A: Gastos en Salud");
		rgPFC36=gfPFC_3.agregar("6","01", "Cap.300: Educación");
		rgPFC37=gfPFC_3.agregar("7","01", "Cap.400: Salud");
		rgPFC38=gfPFC_3.agregar("8","01", "Cap.500: Empleo e Ingreso");
		rgPFC39=gfPFC_3.agregar("9","01", "ENAHO 01B: Gobernabilidad y percepción del hogar");
		
		gfPFC_3.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				String codigo = item.getCodigo();
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo, "0", item.getRespuesta().getValor());
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				String codigo = item.getCodigo();
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_A", "0", null);
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_1B", "0", null);
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_2B", "0", null);
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_3B", "0", null);
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_4B", "0", null);
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_5B", "0", null);
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_B", "1", null);
			}
		});
		
		//gfPFC_3.setRequerido(true);
		
		
		rgPFC_4 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgPFC_4.setOrientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inPFC_4 = new RadioGroupOtherFieldInput(rgPFC_4)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				inPFC_4A.setRelevancia(r);
			}
		})
		;
		fPersona.agregar("PFC_4", inPFC_4);
		
		cgPFC_4A = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inPFC_4A = new CheckGroupOtherFieldInput(cgPFC_4A)		
		.agregar("1", "Expresó malestar por no haber sido beneficiario del bono/canasta de víveres del Estado","PFC_4A_1")
		.agregar("2", "Indicó que los bonos no llegan a los pobres","PFC_4A_2")
		.agregar("3", "Expresó malestar porque estos programas no son para estrato alto","PFC_4A_3")
		.agregar("4", "Pidió explicación del porqué no fue seleccionado para recibir el bono","PFC_4A_4")
		.agregar("5", "Indicó como responsable al INEI por no ser beneficiario","PFC_4A_5")
		.agregarOtro("6", "Otro","PFC_4A_6",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "PFC_4A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "PFC_4A", "1", valor);				
			}
		})
		;
		fPersona.agregar(inPFC_4A);
		
		/////////////////////////
		rgPFC_5 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgPFC_5.setOrientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inPFC_5 = new RadioGroupOtherFieldInput(rgPFC_5)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				inPFC_5A.setRelevancia(r);
			}
		})
		;
		;
		fPersona.agregar("PFC_5", inPFC_5);
		
		cgPFC_5A = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inPFC_5A = new CheckGroupOtherFieldInput(cgPFC_5A)		
		.agregar("1", "Solicitaba que se le repita nuevamente las preguntas","PFC_5A_1")
		.agregar("2", "Estaba realizando otras actividades / haciendo sus quehaceres","PFC_5A_2")
		.agregar("3", "Sentía presión de parte de un familiar","PFC_5A_3")
		.agregar("4", "No respondía con seriedad las preguntas","PFC_5A_4")
		.agregar("5", "No estaba cómodo/a por la presencia de otras personas","PFC_5A_5")
		.agregar("6", "La señal de telefonía se interrumpía con frecuencia","PFC_5A_6")
		.agregar("7", "Por ser de edad avanzada","PFC_5A_7")
		.agregarOtro("8", "Otro","PFC_5A_8",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "PFC_5A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "PFC_5A", "1", valor);				
			}
		})
		;
		fPersona.agregar(inPFC_5A);
		
		
		///////////////////////////
		
		rgPFC_6 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgPFC_6.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inPFC_6 = new RadioGroupOtherFieldInput(rgPFC_6)		
		.agregar("1", "Cap. 100: Características de la Vivienda y del Hogar")
		.agregar("2", "Cap. 200: Características de los Miembros del Hogar")
		.agregar("3", "Cap. 600: Gastos del Hogar")
		.agregar("4", "Cap. 612: Equipamiento del Hogar")
		.agregar("5", "Cap. 311A: Gastos en Educación")
		.agregar("6", "Cap. 414A: Gastos en Salud")
		.agregar("7", "Cap. 700: Programas Sociales Alimentarios")
		.agregar("8", "Cap. 700A: Programas Sociales No Alimentarios")
		.agregar("9", "Cap. 300: Educación")
		.agregar("10", "Cap. 400: Salud")
		.agregar("11", "Cap. 500: Empleo e Ingreso")
		.agregar("12", "ENAHO 01B: Gobernabilidad y percepción del hogar")
		.agregar("13", "NINGUNO")
		;
		fPersona.agregar("PFC_6",inPFC_6);
		
		//////////////////////////////////////
		
		rgPFC_7 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgPFC_7.setOrientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inPFC_7 = new RadioGroupOtherFieldInput(rgPFC_7)
		.agregar("1", "Muy satisfecho con las respuestas")
		.agregar("2", "Satisfecho con las respuestas")
		.agregar("3", "Poco satisfecho con las respuestas")
		.agregar("4", "Nada satisfecho con las respuestas")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = valor.equals("3") || valor.equals("4");
				//inPFC_7A.setRelevancia(r);
			}
		})
		;
		fPersona.agregar("PFC_7", inPFC_7);
		
		
		///////////////////////////
				
		cgPFC_8 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inPFC_8 = new CheckGroupOtherFieldInput(cgPFC_8)		
		.agregar("1", "Los padres no permiten que se entrevisten a sus hijos menores","PFC_8_1")
		.agregar("2", "El jefe/a del hogar no permitió que se entreviste directamente a los demás miembros del hogar","PFC_8_2")
		.agregar("3", "Dificultad para conseguir número telefónico/contactar a los demás miembros del hogar","PFC_8_3")
		.agregar("4", "Rechazo a la entrevista de uno o más informantes","PFC_8_4")
		.agregar("5", "Dificultad para aplicar entrevista a persona con problemas de audición","PFC_8_5")
		.agregar("6", "Por desconfianza a brindar información personal a un desconocido","PFC_8_6")
		.agregar("7", "Ya no contestaron una nueva llamada a pesar de haber dado cita","PFC_8_7")
		.agregar("8", "Bloquearon mi número telefónico","PFC_8_8")
		.agregarOtro("9", "Otro","PFC_8_9",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "PFC_8", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "PFC_8", "1", valor);				
			}
		})
		;
		fPersona.agregar(inPFC_8);
		
		rgPFC_9 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgPFC_9.setOrientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inPFC_9 = new RadioGroupOtherFieldInput(rgPFC_9)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				inPFC_9A.setRelevancia(r);
			}
		})
		;
		fPersona.agregar("PFC_9", inPFC_9);
		
		cgPFC_9A = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inPFC_9A = new CheckGroupOtherFieldInput(cgPFC_9A)
		.agregar("1", "Es más fácil que le corten la llamada/bloqueo de número","PFC_9A_1")
		.agregar("2", "Interferencias en la línea telefónica durante las entrevistas","PFC_9A_2")
		.agregar("3", "Solo disponen de un número telefónico para el hogar","PFC_9A_3")	
		.agregar("4", "Incomodidad del informante por el uso ininterrumpido del teléfono","PFC_9A_4")	
		.agregar("5", "Viviendas unipersonales con personas adulto mayor y no escuchan","PFC_9A_5")	
		.agregar("6", "Dificultad que tienen los adultos mayores para la comprensión de algunas preguntas","PFC_9A_6")	
		.agregarOtro("7", "Otro","PFC_9A_7",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "PFC_9A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "PFC_9A", "1", valor);				
			}
		})
		;
		fPersona.agregar(inPFC_9A);
		
		////////////////////////////////////////////////////////////
		int ancho = 600;
		txtPFC_10A1 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10A1 = new TextFieldInput(txtPFC_10A1)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10A1",inPFC_10A1);
		
		txtPFC_10A2 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10A2 = new TextFieldInput(txtPFC_10A2)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10A2",inPFC_10A2);
		
		txtPFC_10A3 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10A3 = new TextFieldInput(txtPFC_10A3)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10A3",inPFC_10A3);
		
		txtPFC_10A4 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10A4 = new TextFieldInput(txtPFC_10A4)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10A4",inPFC_10A4);
		
		cb10AN = new CheckBoxField(this.getActivity(), R.string.pfc_P10N, "1:0").size(altoComponente, -1);
		in10AN = new CheckBoxFieldInput(cb10AN);		
		in10AN		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !in10AN.isChecked();
				inPFC_10A1.setRelevancia(r);
				inPFC_10A2.setRelevancia(r);
				inPFC_10A3.setRelevancia(r);
				inPFC_10A4.setRelevancia(r);
			}
		})
		;
		fPersona.agregar("PFC_10AN",in10AN);
		
		txtPFC_10B1 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10B1 = new TextFieldInput(txtPFC_10B1)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10B1",inPFC_10B1);
		
		txtPFC_10B2 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10B2 = new TextFieldInput(txtPFC_10B2)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10B2",inPFC_10B2);
		
		txtPFC_10B3 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10B3 = new TextFieldInput(txtPFC_10B3)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10B3",inPFC_10B3);
		
		txtPFC_10B4 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		inPFC_10B4 = new TextFieldInput(txtPFC_10B4)
		.setLongitudMaxima(350);
		fPersona.agregar("PFC_10B4",inPFC_10B4);
		
		cb10BN = new CheckBoxField(this.getActivity(), R.string.pfc_P10N, "1:0").size(altoComponente, -1);
		in10BN = new CheckBoxFieldInput(cb10BN);		
		in10BN		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !in10BN.isChecked();
				inPFC_10B1.setRelevancia(r);
				inPFC_10B2.setRelevancia(r);
				inPFC_10B3.setRelevancia(r);
				inPFC_10B4.setRelevancia(r);
			}
		})
		;
		fPersona.agregar("PFC_10BN",in10BN);
		
		
		fPersona.setRequeridoInicial(true);
		fVivienda.setRequeridoInicial(true);
		
		inPFC_10A2.setRequerido(false);
		inPFC_10A3.setRequerido(false);
		inPFC_10A4.setRequerido(false);
		
		inPFC_10B2.setRequerido(false);
		inPFC_10B3.setRequerido(false);
		inPFC_10B4.setRequerido(false);
		
		
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {	
		contenedor.addView(EnahoUtil.getTituloCapitulo(getActivity(), R.string.pfc_titulo));
		LinearLayout ly;
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.pfc_seccion1));
		contenedor.addView(createQuestionSection(R.string.pfc_P1,rgPFC_1));
		contenedor.addView(ly=createQuestionSection(R.string.pfc_P1A,cgPFC_1A));
		inPFC_1A.setContenedor(new ContenedorGoneView(ly));
				
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.pfc_mensaje1));
		contenedor.addView(createQuestionSection(R.string.pfc_inf,spnP200I));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.pfc_seccion2));
		contenedor.addView(createQuestionSection(R.string.pfc_P2,cgPFC_2));
				
		contenedor.addView(createQuestionSection(R.string.pfc_P3,gfPFC_3.component()));
		
		contenedor.addView(createQuestionSection(R.string.pfc_P4,rgPFC_4));
		contenedor.addView(ly=createQuestionSection(R.string.pfc_P4A,cgPFC_4A));
		inPFC_4A.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(createQuestionSection(R.string.pfc_P5,rgPFC_5));
		contenedor.addView(ly=createQuestionSection(R.string.pfc_P5A,cgPFC_5A));
		inPFC_5A.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(createQuestionSection(R.string.pfc_P6,rgPFC_6));

		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.pfc_seccion3));
		contenedor.addView(createQuestionSection(R.string.pfc_P7,rgPFC_7));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.pfc_seccion4));
		contenedor.addView(createQuestionSection(R.string.pfc_P8,cgPFC_8));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.pfc_seccion5));		
		contenedor.addView(createQuestionSection(R.string.pfc_P9,rgPFC_9));
		contenedor.addView(ly=createQuestionSection(R.string.pfc_P9A,cgPFC_9A));
		inPFC_9A.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.pfc_P10
				,createQuestionSection(R.string.pfc_P10A,txtPFC_10A1,txtPFC_10A2,txtPFC_10A3,txtPFC_10A4,cb10AN)
				,createQuestionSection(R.string.pfc_P10B,txtPFC_10B1,txtPFC_10B2,txtPFC_10B3,txtPFC_10B4,cb10BN)
				));
		
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		
		miembroVivienda = new Cap200Entity();
		miembroVivienda.conglome = c;
		miembroVivienda.vivienda = v;
		miembroVivienda.hogar = h;
		miembroVivienda.p201 = "01";
		
		List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
		inP200I.limpiarItems();
		inP200I.setMostrarSoloEtiqueta();
		for(Cap200Entity cap : lista) {
			inP200I.agregar(cap.p201, cap.getOrdenNombresApellidos());
		}	

		fVivienda.iterarInputs1(new Command1<Input1>() {			
			@Override
			public void execute(Input1 in) throws Exception {
				try {				
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembroVivienda, in.getPregunta().getNombre(), "0");
					in.setValor(val);
				}
				catch(Exception e) {
					
				}
			}
		});
		
		if(inP200I.isVacio()) {
			fPersona.setRelevancia(false);
			gfPFC_3.setRelevancia(false);
		}
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return fVivienda.guardar() && fPersona.guardar() && gfPFC_3.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return fVivienda.guardarSinValidar() && fPersona.guardarSinValidar() && gfPFC_3.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		
	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.MARCO.ordinal();
	}

	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}
