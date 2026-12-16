package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P301ADialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P301BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.CarreraSuperior;
import gob.inei.enaho.model.entity.NivelSuperior;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.SpinnerInput;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.StringInput;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap300Fragment_001_P300A 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "300_1";
	private RegistroImpl rlt;

	private int anioNac;
	private int edad;
	
	private LabelComponent lblTitulo;
	
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	
	StringInput inFechaCap;
	
	@FieldAnnotation(orderIndex=1) 
	public TextField txtP300N; 
	public TextField txtP300N1;
	@FieldAnnotation(orderIndex=2) 
	public SpinnerField spnP300I; 
	SpinnerFieldInput inP300I;
//	@FieldAnnotation(orderIndex=3)
//	public RadioGroupOtherField rgP300A;
//	Input1 inP300A;
	
	@FieldAnnotation(orderIndex=3)
	public CheckBoxField cbP300A1;
	public CheckGroupOtherField cgP300A1;
	CheckGroupOtherFieldInput inP300A1;
	
	//public RadioGroupOtherField rgP300A1;
	//Input1 inP300A1;
		
//	@FieldAnnotation(orderIndex=4) 
//	public TextField txtP300A_3_O; 
//	@FieldAnnotation(orderIndex=5) 
//	public TextField txtP300A_7_O; 
	@FieldAnnotation(orderIndex=4) 
	public SpinnerField spnP301A;
	Input1 inP301A;                   //Nivel de estudios
	@FieldAnnotation(orderIndex=5)
	public SpinnerField spnP301B;
	SpinnerFieldInput inP301B;         //Spinner Año
	@FieldAnnotation(orderIndex=6)
	public SpinnerField spnP301C;      //Spinner Grado
	SpinnerFieldInput inP301C;
	@FieldAnnotation(orderIndex=7) 
	public SpinnerField spnP301D;
	SpinnerFieldInput inP301D;
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rgP301A0;
	Input1 inP301A0;
	@FieldAnnotation(orderIndex=9) 
	public TextAreaField txtP301A1;
	public Input1 inP301A1;           //Area carrera
	public TextField txtP301A2;
	public TextFieldInput inP301A2;
	ButtonComponent btnP301A;        //Buscar Carrera
	
	@FieldAnnotation(orderIndex=10)
	public CheckBoxField cbP301B0;
	Input1 inP301B0;
	@FieldAnnotation(orderIndex=11)
	public TextAreaField txtP301B1;
	public Input1 inP301B1;	         //Area centro
	public TextField txtP301B2;
	public Input1 inP301B2;
	public SpinnerField spnP301B3;
	public SpinnerInput inP301B3;
	ButtonComponent btnP301B;        //Buscar centro
	
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rgP302; 
	Input1 inP302;
	
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP302X;
	Input1 inP302X;
	
	@FieldAnnotation(orderIndex=14)
	public RadioGroupOtherField rgP302A;
	Input1 inP302A;
	
	@FieldAnnotation(orderIndex=15)
	public SpinnerField spnP302B;
	SpinnerFieldInput inP302B;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final UbigeoService ubigeoService = AppContext.getServices().getUbigeoService();
	
	private Formulario f;
	protected Cap200Entity miembro;
	private CAMPOENA01A_CAP_300 cap;
	private LinearLayout ly302a;
	private LinearLayout ly302;
	private LinearLayout q11;
	private LinearLayout q12;
	private LinearLayout ly301a;
	private LinearLayout ly301b;
	private LinearLayout q10;
//	private Boolean primeravez;
	
	P301A r301;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public Hogar hogar;
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private PersonaPanelEntity personaPanel;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 300";
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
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
				
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA300", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				enaho01AService.guardarCap300(reg,true);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inP300I.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
				
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap300Fragment_001_P300A.this);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap300Fragment_001_P300A.this);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new StringInput();
			f.agregar("FECHA300",inFechaCap);
		}
				
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena01a_cap_300);
		txtP300N=new TextField(this.getActivity()).size(altoComponente+10, 800).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP300N);
		txtP300N1=new TextField(this.getActivity()).size(altoComponente+10, 400).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP300N1);
		
		spnP300I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,800);
		inP300I = new SpinnerFieldInput(spnP300I);
		inP300I.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho01AService.findInformanteCap300(miembro);
				if(codP201==null) {
					codP201 = "";
				}
				
				if ((valor.equals("00")) && !codP201.equals("") && !codP201.isEmpty()) { //|| !valor.equals(codP201)
				
					Cap200Entity cap200 = enaho01Service.findPosibleInformante(miembro, codP201);
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Eliminar datos?");
					d.setMensaje("Está seguro que desea eliminar los datos ingresados por el informante "+cap200.getNombresApellidos()+" ?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							enaho01AService.EliminarCap300(miembro);
							enaho01AService.EliminarCap300A(miembro);
							enaho01AService.EliminarCap300_A(miembro);
							enaho01AService.EliminarObservacionesPersona(miembro, "300");
							enaho01AService.eliminarOtrosPersonaModuloCompleto(miembro, "300");
							f.limpiar();
							cargarDatosOrThrow();
							
							return true;
						}
						});
					d.show();
				}
			}
		})	
		
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String msg = null;
				if (!valor.equals(miembro.p201) && (StringUtil.StringtoInt(miembro.p208a)>=12)) {
					msg = "El informante no es la misma persona ¿Desea realizar una entrevista referencial?";
				}
				return msg;
			}
		})
		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {								
				if(valor.equals("00"))
					return "El informante no puede ser Omisión de datos";
//					else if (!valor.equals(miembro.p201) && (StringUtil.StringtoInt(miembro.p204)==2)) {
//						return "El informante no puede ser referencial si la persona no es miembro del hogar";
//					}
				return null;
				
			}
		})
		;
		
		f.agregar("CODINFOR",inP300I);
				

//		txtP300A_3_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500); 
//		txtP300A_7_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500); 

//		rgP300A=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		inP300A = new RadioGroupOtherFieldInput(rgP300A,"5")
//		.agregar("1", R.string.campoena01a_cap_300p300a_1)
//		.agregar("2", R.string.campoena01a_cap_300p300a_2)
//		.agregar("10", R.string.campoena01a_cap_300p300a_10)
//		.agregar("11", R.string.campoena01a_cap_300p300a_11)
//		.agregar("12", R.string.campoena01a_cap_300p300a_12)
//		//.agregar("13", R.string.campoena01a_cap_300p300a_13)
//		//.agregar("14", R.string.campoena01a_cap_300p300a_14)
//		//.agregar("15", R.string.campoena01a_cap_300p300a_15)
//		.agregarOtro("3",getResources().getString(R.string.campoena01a_cap_300p300a_3), new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P300A", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P300A", "1", valor);
//			}
//		})
//		.agregar("4", R.string.campoena01a_cap_300p300a_4)
//		//.agregar("6", R.string.campoena01a_cap_300p300a_6)
//		.agregarOtro("7",getResources().getString(R.string.campoena01a_cap_300p300a_7), new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P300A", "2");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P300A", "2", valor);
//			}			
//		})
//		.agregar("8", R.string.campoena01a_cap_300p300a_8)
//		.agregar("9", R.string.campoena01a_cap_300p300a_9)	
//		;		
//		f.agregar("P300A",inP300A);
		
		//INICIO P300A1
//		rgP300A1=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		inP300A1 = new RadioGroupOtherFieldInput(rgP300A1)
//		.agregar("1", R.string.campoena01a_cap_300p300a1_1)
//		.agregar("2", R.string.campoena01a_cap_300p300a1_2)
//		.agregar("3", R.string.campoena01a_cap_300p300a1_3)
//		.agregar("4", R.string.campoena01a_cap_300p300a1_4)
//		.agregar("5", R.string.campoena01a_cap_300p300a1_5)
//		.agregarOtro("6",getResources().getString(R.string.campoena01a_cap_300p300a1_6), new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P300A1", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P300A1", "1", valor);
//			}
//		})
//		.agregar("7", R.string.campoena01a_cap_300p300a1_7)
//		.agregarOtro("8",getResources().getString(R.string.campoena01a_cap_300p300a1_8), new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P300A1", "2");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P300A1", "2", valor);
//			}			
//		})
//		.agregar("9", R.string.campoena01a_cap_300p300a1_9)
//		.agregar("10", R.string.campoena01a_cap_300p300a1_10)	
//		;		
//		f.agregar("P300A1",inP300A1);
		
		cgP300A1 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);		 
		inP300A1 = new CheckGroupOtherFieldInput(cgP300A1);
		inP300A1
		.setLongitudOpcion(2, "0")
		.agregar("1", R.string.campoena01a_cap_300p300a1_1,"P300A11")
		.agregar("2", R.string.campoena01a_cap_300p300a1_2,"P300A12")
		.agregar("3", R.string.campoena01a_cap_300p300a1_3,"P300A13")
		.agregar("4", R.string.campoena01a_cap_300p300a1_4,"P300A14")
		.agregar("5", R.string.campoena01a_cap_300p300a1_5,"P300A15")
		.agregarOtro("6", R.string.campoena01a_cap_300p300a1_6,"P300A16", new Input1Listener() {	
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P300A16", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P300A16", "1", valor);				
			}
		})
		.agregar("7", R.string.campoena01a_cap_300p300a1_7,"P300A17")
		.agregarOtro("8", R.string.campoena01a_cap_300p300a1_8,"P300A18", new Input1Listener() {	
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P300A18", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P300A18", "1", valor);				
			}
		})
		.agregar("9", R.string.campoena01a_cap_300p300a1_9,"P300A19")
		.agregarExclusivo("10", R.string.campoena01a_cap_300p300a1_10,"P300A110")
		.setEtiquetaCorta("P300A1")
		;
		f.agregar(inP300A1);
		
		cbP300A1 = inP300A1.getUltimoCheckBoxInput().getView();
		
		
		//FIN P300A1
		
		
		r301 = new P301A(this);
		int anchoSpinnerTabla = 350;		
		spnP301A=EnahoUtil.getSpinnerField(getActivity(), altoComponente, anchoSpinnerTabla);		
		inP301A = new SpinnerFieldInput(spnP301A)
		.agregar("01", "Sin Nivel")
		.agregar("02", "Educación Inicial")
		.agregar("03", "Primaria Incompleta")
		.agregar("04", "Primaria Completa")
		.agregar("05", "Secundaria Incompleta")
		.agregar("06", "Secundaria Completa")
		.agregar("12", "Básica especial")
		.agregar("07", "Superior No Universitaria Incompleta")
		.agregar("08", "Superior No Universitaria Completa")
		.agregar("09", "Superior Universitaria Incompleta")
		.agregar("10", "Superior Universitaria Completa")
		//.agregar("11", "Maestría/Doctorado")
		.agregar("13", "Maestría")
		.agregar("14", "Doctorado")
		.setOmitible(true, "99")
		.setEtiquetaCorta("Nivel de estudios")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			private void setRelevancias301B_301C_Primaria() throws SQLException {
				if (anioNac==Configuracion.anhoPrimariaAnhosGrados) {
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(true);
					
					String grado = enaho01AService.findGradoCap300Entity(miembro); grado=grado.equals("")?"0":grado;
					String ano = enaho01AService.findAnoCap300Entity(miembro); ano=ano.equals("")?"0":ano;
					
					if (Integer.parseInt(ano)>0) {
						inP301B.setRelevancia(true);
						inP301C.setRelevancia(false);
					}
					if (Integer.parseInt(grado)>0) {
						inP301B.setRelevancia(false);
						inP301C.setRelevancia(true);
					}
				}
				else if (anioNac<Configuracion.anhoPrimariaAnhosGrados) {
					inP301B.setRelevancia(true);//AÑOS
					inP301C.setRelevancia(false);
				}
				else {
					inP301B.setRelevancia(false);
					inP301C.setRelevancia(true);//GRADOS
				}				
			}
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				
				if(valor.equals("01"))  {
					inP301B.limpiarItems();
					inP301C.limpiarItems();
					inP301B.setRelevancia(false);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(false);
					ly302.setVisibility(View.VISIBLE);
					if (edad<15) {
						inP302X.setRelevancia(false);
						//q11.setVisibility(View.GONE);
						//q12.setVisibility(View.GONE);
					}else {
						inP302X.setRelevancia(true);
						//q11.setVisibility(View.VISIBLE);
						//q12.setVisibility(View.VISIBLE);
					}
				}
				else if(valor.equals("02"))  {
					inP301B.limpiarItems();
					inP301B.agregar("0", "0 años");
					inP301B.agregar("1", "1er Año");
					inP301B.agregar("2", "2do Año");
					inP301B.agregar("3", "3er Año");
					
					inP301B.setRelevancia(true);					
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					ly302.setVisibility(View.VISIBLE);
					if (edad<15) {
						inP302X.setRelevancia(false);
						//q11.setVisibility(View.GONE);
						//q12.setVisibility(View.GONE);
					}else {
						inP302X.setRelevancia(true);
						//q12.setVisibility(View.VISIBLE);
						//q11.setVisibility(View.VISIBLE);
					}
				}
				else if(valor.equals("03"))  {
					inP301B.limpiarItems();
					inP301B.agregar("0", "0 Años ( Transición )");
					inP301B.agregar("1", "1er. Año");
					inP301B.agregar("2", "2do. Año");
					inP301B.agregar("3", "3er. Año");
					inP301B.agregar("4", "4to. Año");
					
					inP301C.limpiarItems();
					inP301C.agregar("1", "1er. Grado");
					inP301C.agregar("2", "2do. Grado");
					inP301C.agregar("3", "3er. Grado");
					inP301C.agregar("4", "4to. Grado");
					inP301C.agregar("5", "5to. Grado");
					
					
					setRelevancias301B_301C_Primaria();
					
//					if (ano.equals("") && grado.equals("0") && StringUtil.StringtoInt(miembro.p208a)==50) {
//						//inP301C.setRelevancia(!inP301B.isRelevante());
//						if (!primeravez) inP301C.setRelevancia(true); // @Observacion Observaciones para Formato complementario y P301.docx
//					}
					
					inP301D.setRelevancia(true);
					ly302.setVisibility(View.VISIBLE);
					if (edad<15) {
						inP302X.setRelevancia(false);
						//q11.setVisibility(View.GONE);
						//q12.setVisibility(View.GONE);
					}else {
						inP302X.setRelevancia(true);//
						//q11.setVisibility(View.VISIBLE);
						//q12.setVisibility(View.VISIBLE);
					}
				}
				else if(valor.equals("04"))  {
					inP301B.limpiarItems();
					inP301B.agregar("5", "5to. Año");
					inP301B.agregar("6", "6to. Año");
					
					inP301C.limpiarItems();
					inP301C.agregar("6", "6to. Grado");
					setRelevancias301B_301C_Primaria();			
					
//					if (ano.equals("0") && grado.equals("0")) {
//						inP301C.setRelevancia(!inP301B.isRelevante());
//					}
					//inP301C.setRelevancia(!inP301B.isRelevante());
					inP301D.setRelevancia(true);					
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				else if(valor.equals("05"))  {
					inP301B.limpiarItems();
					inP301B.agregar("1", "1er. Año");
					inP301B.agregar("2", "2do. Año");
					inP301B.agregar("3", "3er. Año");
					inP301B.agregar("4", "4to. Año");
					inP301B.agregar("5", "5to. Año");
					
					inP302.setRelevancia(false);
					inP301B.setRelevancia(true);					
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				else if(valor.equals("12"))  { // Enaho2017
					inP301B.limpiarItems();
					inP301B.agregar("1", "1er. Año");
					inP301B.agregar("2", "2do. Año");
					inP301B.agregar("3", "3er. Año");
					inP301B.agregar("4", "4to. Año");
					//inP301B.agregar("5", "5to. Año");
					//inP301B.agregar("6", "6to. Año"); Revision - Enaho 2017 - vers. - 1.8
					inP301C.limpiarItems();
					inP301C.agregar("1", "1er. Grado");
					inP301C.agregar("2", "2do. Grado");
					inP301C.agregar("3", "3er. Grado");
					inP301C.agregar("4", "4to. Grado");
					inP301C.agregar("5", "5to. Grado");
					inP301C.agregar("6", "6to. Grado");
					
					inP301D.setRelevancia(true);
					
					inP301B.setRelevancia(true);					
					inP301C.setRelevancia(true);					
					String grado = enaho01AService.findGradoCap300Entity(miembro); grado=grado.equals("")?"0":grado;
					String ano = enaho01AService.findAnoCap300Entity(miembro); ano=ano.equals("")?"0":ano;
					if (Integer.parseInt(ano)>0) {
						inP301B.setRelevancia(true);
						inP301C.setRelevancia(false);
					}
					if (Integer.parseInt(grado)>0) {
						inP301B.setRelevancia(false);
						inP301C.setRelevancia(true);
					}
					
					
					ly302.setVisibility(View.VISIBLE);
					if (edad<15) {
						inP302X.setRelevancia(false);
						//q11.setVisibility(View.GONE);
						//q12.setVisibility(View.GONE);
					}else {
						inP302X.setRelevancia(true);
						//q11.setVisibility(View.VISIBLE);
						//q12.setVisibility(View.VISIBLE);
					}
//				} else if(valor.equals("13")) {
//					 inP301B.limpiarItems();
//					 inP301C.limpiarItems();
//					 inP301D.limpiarItems();
//					 inP301B.setRelevancia(false);					
//					 inP301C.setRelevancia(true);
//					 inP301D.setRelevancia(true);
															
				} else if(valor.equals("06"))  {
					inP302.setRelevancia(false);
					inP301B.limpiarItems();
					inP301B.agregar("5", "5to. Año");
					inP301B.agregar("6", "6to. Año");
					
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
					
				} else if(valor.equals("07"))  {
					inP301B.limpiarItems();
					inP301B.agregar("1", "1er. Año");
					inP301B.agregar("2", "2do. Año");
					inP301B.agregar("3", "3er. Año");
					inP301B.agregar("4", "4to. Año");
					
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				else if(valor.equals("08"))  {
					inP301B.limpiarItems();
					inP301B.agregar("3", "3er. Año");
					inP301B.agregar("4", "4to. Año");
					inP301B.agregar("5", "5to. Año");
					
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				else if(valor.equals("09"))  {
					inP301B.limpiarItems();
					inP301B.agregar("1", "1er. Año");
					inP301B.agregar("2", "2do. Año");
					inP301B.agregar("3", "3er. Año");
					inP301B.agregar("4", "4to. Año");
					inP301B.agregar("5", "5to. Año");
					inP301B.agregar("6", "6to. Año");
					
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				else if(valor.equals("10"))  {
					inP301B.limpiarItems();
					inP301B.agregar("4", "4to. Año");
					inP301B.agregar("5", "5to. Año");
					inP301B.agregar("6", "6to. Año");
					inP301B.agregar("7", "7mo. Año");
					
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				//else if(valor.equals("11"))  {
				else if(valor.equals("13") || valor.equals("14")){
					inP301B.limpiarItems();
					inP301B.agregar("1", "1er. Año");
					inP301B.agregar("2", "2do. Año");
					inP301B.agregar("3", "3er. Año");
					
					inP301B.setRelevancia(true);
					inP301C.setRelevancia(false);
					inP301D.setRelevancia(true);
					
					inP302X.setRelevancia(false);
					ly302.setVisibility(View.GONE);
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				
				inP301B.agregar("", "--AÑO--");
				inP301C.agregar("", "--GRADO--");
				
				//////////SALTOS////////////////////
				boolean r301A = true;
				boolean r301B = true;
				boolean r302 = true;				
				boolean r302A = true;				
				if(valor.equals("01")||valor.equals("02")||valor.equals("03")||valor.equals("12"))  {
					r301A = false;
					r301B = false;
					if (edad<15) {
						r302A = false;
					}
				}
				else if(valor.equals("04")||valor.equals("05"))  {
					r301A = false;
					r301B = false;
					r302 = false;
					r302A = false;
				}
				
				if(r301B) {
					r302 = false;
					r302A = false;
				}
				
				inP301A0.setRelevancia(r301A);				
				inP301B0.setRelevancia(r301B);				
				inP302.setRelevancia(r302);
				//inP302A.setRelevancia(r302A);
				
				if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				
				if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
					//q11.setVisibility(View.GONE);
					//q12.setVisibility(View.GONE);
				}
				
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int edad = StringUtil.StringtoInt(miembro.p208a);
				String msj = "Error 301a. La edad y la pregunta 301a no se relacionan";
				if(valor.equals("03") && edad <4) {
					return msj;
				}
				if(valor.equals("04") && edad <9) {
					return msj;
				}
				if(valor.equals("05") && edad <10) {
					return msj;
				}
				if(valor.equals("06") && edad <12) {
					return msj;
				}
				if(valor.equals("07") && edad <13) {
					return msj;
				}
				if(valor.equals("08") && edad <16) {
					return msj;
				}
				if(valor.equals("09") && edad <15) {
					return msj;
				}
				if(valor.equals("10") && edad <17) {
					return msj;
				}
				//if(valor.equals("11") && edad <17) {
				if((valor.equals("13") || valor.equals("14") )&& edad <17) {
					return msj;
				}
//				if(valor.equals("12") && edad >20) {
//					return msj;
//				} Revision - Enaho 2017 - vers 1.8 Ica	
				return null;
			}
		})
		.addRestriccion(r301)
		.addAdvertencia(new Restriccion1() {	//PANEL 5.	GRADO DE INSTRUCCION (P301A) 		
			@Override
			public String validar(String valor) throws Exception {
				if((!valor.isEmpty()) && personaPanel!=null) {
					int p301a_panel = StringUtil.StringtoInt(personaPanel.p301a);
					int p301b_panel = StringUtil.StringtoInt(personaPanel.p301b);
					int p301a = StringUtil.StringtoInt(valor);
					int p301b = StringUtil.StringtoInt(inP301B.getValor());
					if( 
						((p301a_panel==9 || p301a_panel==10) && p301b_panel==4) &&
						((p301a==9 || p301a==10) && p301b<p301b_panel)	
					  ) {
						return "Siendo vivienda panel la información registrada es inconsistente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones";
						
					}						
					
					//if((!valor.isEmpty()) && personaPanel!=null) {
						if(personaPanel.p301a!=null) {
							int x = StringUtil.StringtoInt(personaPanel.p301a);
							int z = StringUtil.StringtoInt(valor);
							if(z<x) {
								return "Verificar el nivel educativo de la persona panel * ";
							}							
						}

					//}
					
				}
				return null;
			}
		})
		;
		f.agregar("P301A",inP301A);
		
		spnP301B=EnahoUtil.getSpinnerField(getActivity(), altoComponente, anchoSpinnerTabla);
		inP301B = new SpinnerFieldInput(spnP301B);		
		inP301B
		.setMostrarSoloEtiqueta()
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String nivel = inP301A.getValor();
				if(nivel!=null && (nivel.equals("03") || nivel.equals("04")) && anioNac==Configuracion.anhoPrimariaAnhosGrados) {//&& StringUtil.StringtoInt(miembro.p208a)==50) {
					inP301C.setRelevancia(valor.isEmpty()); // @Observacion Observaciones para Formato complementario y P301.docx		
				}
				
				if(nivel.equals("12")) {
					if(valor.isEmpty()) {
						inP301C.setRelevancia(true);
					}
					else {
						inP301C.setRelevancia(false);
					}
				}
				
				
				/*
				String nivel = inP301A.getValor();
				if(nivel.equals("03") || nivel.equals("04")) {
					if(valor.isEmpty()) {
						inP301B.soloLimpiar();
						inP301C.setRelevancia(true);
					}
					else {
						inP301C.setRelevancia(false);
					}
				}
				*/
			}
		})
		.setEtiquetaCorta("Año")
		.setRelevancia(false)
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if((!valor.isEmpty()) && personaPanel!=null) {
										
//					if((!valor.isEmpty()) && personaPanel!=null) {
//						if(personaPanel.p301a!=null && personaPanel.p301b!=null) {
//							int x = Integer.valueOf(personaPanel.p301a);
//							int z = Integer.valueOf(inP301A.getValor());
//							int y = Integer.valueOf(personaPanel.p301b);						
//							int w = StringUtil.StringtoInt(valor);											
//							if(((x==3 && z==3)||(x==5 && z==5)||(x==7 && z==7)||(x==9 && z==9)) && w<y) {
//								return "Verificar el nivel educativo de la persona panel **";
//							}							
//						}
//					}
					
				}
				return null;
			}
		})
		;
		f.agregar("P301B",inP301B);
		
		spnP301C=EnahoUtil.getSpinnerField(getActivity(), altoComponente, anchoSpinnerTabla);
		inP301C = new SpinnerFieldInput(spnP301C);
		inP301C.setMostrarSoloEtiqueta()
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String nivel = inP301A.getValor();
				if(nivel!=null && (nivel.equals("03") || nivel.equals("04")) && anioNac==Configuracion.anhoPrimariaAnhosGrados) {//&& StringUtil.StringtoInt(miembro.p208a)==50) {
					inP301B.setRelevancia(valor.isEmpty()); // @Observacion Observaciones para Formato complementario y P301.docx		
				}
				/*
				String nivel = inP301A.getValor();				
				if(nivel.equals("03") || nivel.equals("04")) {
					if(valor.isEmpty()) {
						inP301B.setRelevancia(true);
						inP301C.soloLimpiar();
					}
					else
						inP301B.setRelevancia(false);
				}
				*/
				
				if(nivel.equals("12")) {
					if(valor.isEmpty()) {
						inP301B.setRelevancia(true);
					}
					else {
						inP301B.setRelevancia(false);
					}
				}
				
			}
		})
		.setEtiquetaCorta("Grado")
		.setRelevancia(false)
		;
		f.agregar("P301C",inP301C);
		
		spnP301D=EnahoUtil.getSpinnerField(getActivity(), altoComponente, anchoSpinnerTabla);
		inP301D = new SpinnerFieldInput(spnP301D);
		inP301D		
		.agregar("1", "ESTATAL")
		.agregar("2", "NO ESTATAL")
		.setOmitible(true,"9")
		.setEtiquetaCorta("Centro de Estudios")
		;
		f.agregar("P301D",inP301D);
		//P301 FIN
		
		//P301A INICIO
		rgP301A0=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT);
		inP301A0 = new RadioGroupOtherFieldInput(rgP301A0)
		
		.agregar("1", "Ninguna")
		.agregar("2", "No sabe")
		.setRequeridoInicial(false)
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String msg = null;
				String P300i = inP300I.getValor();
				if (valor.equals("2") && miembro.p201.equals(P300i)) {
					msg = "Información directa con la persona, se marcará \"No sabe\"en Carrera superior";
				}
				return msg;
			}
		})
		
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				String c301a = inP301A.getValor(); if (c301a==null) c301a="";
				if (valor==null) valor="";
				String msj = "Error. Esta opción es para el Nivel: Secundaria Completa "+valor;
				
				if(valor.equals("1") && !c301a.equals("06")) {
					return msj;
				}
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				boolean r = ((!valor.equals("1") && !valor.equals("2"))||valor.isEmpty());
				inP301A1.setRelevancia(r);
				inP301A2.setRelevancia(r);

				//////////SALTOS////////////////////
				boolean r301B = true;				
				boolean r302 = true;				
//				boolean r302A = true;				
				if(valor.equals("1"))  {

					inP301A2.setRelevancia(false);
					r301B = false;
					r302 = false;					
//					r302A = false;					
				}
				
				if(r301B) {
					r302 = false;					
//					r302A = false;
				}
				
				inP301B0.setRelevancia(r301B);				
				inP302.setRelevancia(r302);
			}
		})
		;
		f.agregar("P301A0",inP301A0);
		
		txtP301A1=new TextAreaField(this.getActivity()).maxLength(200).size(2*altoComponente, 500);		
		inP301A1 = new TextAreaFieldInput(txtP301A1);
		inP301A0.agregar(inP301A1);
		f.agregar("P301A1",inP301A1);
		
		
		txtP301A2=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		inP301A2 = new TextFieldInput(txtP301A2);
		inP301A2.setRequerido(false);
		inP301A2.addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				String nivel = inP301A.getValor(); if (nivel==null) nivel="";
				
				if(!valor.isEmpty()) {
					String v = valor.substring(5, 5+1);
					
					if(nivel.equals("07") || nivel.equals("08")) {//NO universitario					
						//if(v.equals("6")) {
						if(v.equals( CarreraSuperior.NivelEducativo.SUPERIOR_UNIVERSITARIO.getCodigoAlternativo() )) {
							return "La carrera seleccionada no tiene Nivel Superior No Universitario";
						}
					}
					
					//if(nivel.equals("09") || nivel.equals("10") || nivel.equals("11")) {//universitario
					if(nivel.equals("09") || nivel.equals("10") || nivel.equals("13") || nivel.equals("14")) {//universitario
						//if(v.equals("5")) {
						if(v.equals( CarreraSuperior.NivelEducativo.SUPERIOR_NO_UNIVERSITARIO.getCodigoAlternativo() )) {
							return "La carrera seleccionada no tiene Nivel Superior Universitario";
						}
					}
					
				}
				return null;
			}
		})
		;
		inP301A0.agregar(inP301A2);
		f.agregar("P301A2",inP301A2);
		
		
		btnP301A = new ButtonComponent(getActivity());
		btnP301A.setSize(300, altoComponente);
		btnP301A.setText("Buscar Carrera");
		btnP301A.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				
				try {
					if(inP301A1.isRelevante() && !inP301A.getValor().isEmpty() ) {
						P301ADialog d = new P301ADialog(Cap300Fragment_001_P300A.this);
						d.setTitulo("Ingrese el Nombre de la carrera");
						FragmentManager fm = getFragmentManager();
						d.show(fm, "dialog");
					}
					else {
						getCuestionarioContext().mostrarMensaje("Debe completar la pregunta 301, Nivel y Centro de Estudios");
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});

		////////////////////////////////////////
		
		cbP301B0 = new CheckBoxField(this.getActivity());
		cbP301B0.setTag("1:0");
		cbP301B0.setText("NO SABE / NO RECUERDA");
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.weight = 1.0f;
		cbP301B0.setLayoutParams(params);				
		inP301B0 = new CheckBoxFieldInput(cbP301B0)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.equals("1");
				inP301B1.setRelevancia(r);
				inP301B2.setRelevancia(r);
			}
			
		})
		;
		f.agregar("P301B0", inP301B0);
		
		txtP301B1 = new TextAreaField(this.getActivity()).maxLength(200).size(2*altoComponente, 500);
		inP301B1 = new TextAreaFieldInput(txtP301B1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty())
					relevancia302_302A(false);
			}
		})
		;
		inP301B0.agregar(inP301B1);
		f.agregar("P301B1",inP301B1);
		
		txtP301B2 = new TextField(this.getActivity()).maxLength(9).size(altoComponente, 150).readOnly().alfanumerico();
		inP301B2 = new TextFieldInput(txtP301B2)
		.setRequerido(false)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
			
				if(!valor.isEmpty()) {
					String nivel = inP301A.getValor(); if (nivel==null) nivel="";
					String v0 = valor.substring(0, 0+1);//NivelSuperior.Tipo2Institucion					
									
					// Correo1: Observacion de Dalia Gomez escuelas militares con carreras universitarias
					// Correo2: RV: Captura para corrección
					NivelSuperior ns = enaho01AService.findNivelSuperior(valor);
					String v1 = ns.tipo.substring(1, 2);
					//String v1 = valor.substring(1, 1+1);//NivelSuperior.Tipo1Institucion
					
					String c301d = inP301D.getValor(); if (c301d==null) c301d="";
					//De acuerdo a P301BDialog.buildFields()
					if(nivel.equals("07") || nivel.equals("08")) {
														
						if( !(v1.equals("4") || v1.equals("5") || v1.equals("7")) ) {							
							return "El centro de estudios no tiene nivel superior no universitario";
						}
						
						if(c301d.equals("1")) {
							if(!v0.equals("1")) {
								return "El centro de estudios debe ser estatal";
							}
						}
						
						if(c301d.equals("2")) {
							if(!v0.equals("2")) {
								return "El centro de estudios debe ser no estatal";
							}
						}
					}
					
					//if(nivel.equals("09") || nivel.equals("10") || nivel.equals("11")) { Revision - V.1.15  -Cap. 300 700A 800 400 (Rev.13-05-2016 ) 
					if(nivel.equals("09") || nivel.equals("10")) {
						if(! (v1.equals("6") || v1.equals("7")) ) {
								//|| (v0.equals("1") && v1.equals("8"))) ) {//Observacion de Dalia Gomez escuelas militares con carreras universitarias
							return "El centro de estudios no tiene nivel superior universitario";
						}
						
						if(c301d.equals("1")) {
							if(!v0.equals("1")) {
								return "El centro de estudios debe ser estatal";
							}							
						}
						
						if(c301d.equals("2")) {
							if(!v0.equals("2")) {
								return "El centro de estudios debe ser no estatal";
							}							
						}
					}
				}
				
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				inP301B3.setRelevancia(valor.isEmpty());				
			}
		})
		;
		inP301B0.agregar(inP301B2);
		f.agregar("P301B2",inP301B2);
		
		spnP301B3 = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inP301B3 = new SpinnerFieldInput(spnP301B3);
		inP301B1.agregar(inP301B3);
		f.agregar("P301B3", inP301B3);
		
		btnP301B = new ButtonComponent(getActivity());
		btnP301B.setSize(300, altoComponente);
		btnP301B.setText("Buscar Centro");
		btnP301B.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if(inP301B1.isRelevante()) {
					String c301a;
					String c301d;
					try {
						c301a = inP301A.getValor(); if (c301a==null) c301a="";
						c301d = inP301D.getValor(); if (c301d==null) c301d="";
						if (c301d.matches("[12]") && (c301a.equals("01") || c301a.equals("02") || c301a.equals("03") || c301a.equals("04") ||
								c301a.equals("05") || c301a.equals("06") || c301a.equals("07") || c301a.equals("08") || c301a.equals("09") ||
								//c301a.equals("10") || c301a.equals("11"))) {
								c301a.equals("10") || c301a.equals("13") || c301a.equals("14"))) {
							P301BDialog d = new P301BDialog(Cap300Fragment_001_P300A.this);
							d.setTitulo("Ingrese el Nombre del Centro de Estudios");
							FragmentManager fm = getFragmentManager();
							d.show(fm, "dialog");
						}
						
						else {
							getCuestionarioContext().mostrarMensaje("Debe completar la pregunta 301, Nivel y Centro de Estudios");
						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		});
			
		///////////////////////////
		
		rgP302=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p302_a_1,R.string.campoena01a_cap_300p302_a_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP302 = new RadioGroupOtherFieldInput(rgP302)
		/*.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String c301a = inP301A.getValor();
				int edad = StringUtil.StringtoInt(miembro.p208a);
				if (edad > 14 && valor.equals("1") && (c301a.equals("01")||c301a.equals("02")||c301a.equals("03"))) {
					inP302A.setRelevancia(true);
					q12.setVisibility(View.VISIBLE);
				}else {
					inP302A.setRelevancia(false);
					q12.setVisibility(View.GONE);
				}
			}
		})*/
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer c301a = Integer.valueOf(inP301A.getValor());  //Nivel
				String c301b = inP301B.getValor();  if (c301b==null) c301b="";//año
				String c301c = inP301C.getValor();  if (c301c==null) c301c="";//Grado
				String c302 = inP302.getValor();    if (c302==null) c302="";//rpta
				
				
				if(c302.equals("2") && (c301a>2 && 
						(c301b.equals("4") || c301b.equals("5") || c301b.equals("6") || c301c.equals("5") || c301c.equals("6")))) {
					
					return "Error 303. Por el nivel educativo ["+c301a+"], debe saber leer y escribir";
				}
				
//				int edad = StringUtil.StringtoInt(miembro.p208a);
				//if(edad==3 || edad==4)
					//return "Error 302. La edad y la pregunta 302 no se relacionan";
				return null;
			}
		})
		;

		//inP302.getSubInputs().agregar(inP302X);
		f.agregar("P302",inP302);
		
		
		rgP302X=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p302x_1,R.string.campoena01a_cap_300p302x_2,R.string.campoena01a_cap_300p302x_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP302X = new RadioGroupOtherFieldInput(rgP302X)
		/*.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				inP302A.setRelevancia(valor.equals("1")||valor.equals("3"));
				
				String c301a = inP301A.getValor();
				
				int edad = StringUtil.StringtoInt(miembro.p208a);
				if (edad > 14 && (c301a.equals("01")||c301a.equals("02")||c301a.equals("03"))
					&& (valor.equals("1")||valor.equals("3"))) {
					q12.setVisibility(View.VISIBLE);
					inP302A.setRelevancia(true);
				}else {
					q12.setVisibility(View.GONE);
					inP302A.setRelevancia(false);
				}
			}
		})*/
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				Integer c301a = Integer.valueOf(inP301A.getValor());  //Nivel
				String c301b = inP301B.getValor();  if (c301b==null) c301b="";//Año Primaria
				String c301c = inP301C.getValor();  if (c301c==null) c301c="";//Grado
				String c302x = inP302X.getValor();  if (c302x==null) c302x="";
								
				if(c302x.equals("2") && (c301a>2 && 
						(c301b.equals("4") || c301b.equals("5") || c301b.equals("6") || c301c.equals("5") || c301c.equals("6")))) {
					//return "Error 303. Por el nivel educativo [3] Primaria Incompleta, debe saber leer y escribir";
					
					return "Error 303. Por el nivel educativo ["+c301a+"], debe saber leer y escribir";
				}
				
				int edad = StringUtil.StringtoInt(miembro.p208a);
				if(edad==3 || edad==4)
					return "Error 302. La edad y la pregunta 302 no se relacionan";
				return null;
			}
		})
		;
		//inP302.agregar(inP302X);
		f.agregar("P302X",inP302X);
		
//		rgP302A = new RadioGroupOtherField(getActivity(),
//				R.string.campoena01a_cap_300p302a_1,
//				R.string.campoena01a_cap_300p302a_2);		
//		inP302A = new RadioGroupOtherFieldInput(rgP302A)
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				inP302B.setRelevancia(valor.equals("1"));
//				if (valor.equals("1")) {
//					q10.setVisibility(View.VISIBLE);
//				}else {
//					q10.setVisibility(View.GONE);
//				}
//			}
//		})
//		;
//		f.agregar("P302A",inP302A);
		
//		spnP302B = EnahoUtil.getSpinnerField(getActivity(), altoComponente);		
//		inP302B = new SpinnerFieldInput(spnP302B, true)
//		.setEtiquetaCorta("Programa de alfabetización")
//		.agregar("1", "PRONAMA/DIALFA")
//		.agregar("2", "Iglesia")
//		.agregar("3", "ONG")
//		.agregarOtro("4", "Otro", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P302B", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P302B", "1", valor);
//			}
//		})		
//		;
//		
//		inP302A.agregar(inP302B);
//		f.agregar("P302B",inP302B);
		
		
		f.setRequeridoInicial(true);
		
		f.addAdvertencia(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(!inP300I.isVacio()) {
					Cap200Entity informante = new Cap200Entity();
					informante.conglome = miembro.conglome;
					informante.vivienda = miembro.vivienda;
					informante.hogar = miembro.hogar;
					informante.p201 = inP300I.getValor();					
					String codPersoInformanteDelInformante = enaho01AService.findInformanteCap300(informante);
					if(codPersoInformanteDelInformante!=null && !informante.p201.equals(codPersoInformanteDelInformante)) {
						informante = enaho01Service.findCap200EntityByID(informante);
						return "Al informante '"+informante.getOrdenNombresApellidos()+"' se le tomó información indirecta en este capítulo. Se le recuerda que debe actualizar la información indirecta de este informante.";
					}
				}
				return null;
			}
		});
	}	
	
	private void relevancia302_302A(boolean r) {
		inP302.setRelevancia(r);
		//inP302A.setRelevancia(r);
	}

	@SuppressLint("RtlHardcoded")
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout ly;
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		
		contenedor.addView(createQuestionSection(lblTitulo)); 
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p300n,txtP300N,txtP300N1)); 
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p300i,spnP300I)); 
				
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p300a,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP300A));
//		inP300A.setContenedor(new ContenedorGoneView(ly));
		
		//contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p300a1,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP300A1));
		//inP300A1.setContenedor(new ContenedorGoneView(ly));
		
		//LinearLayout ly403;
		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_300p300a1, cgP300A1));		
		inP300A1.setContenedor(new ContenedorGoneView(ly));
		
		int ancho = 100;
		int color = R.color.celesteclarito;
		GridComponentEnaho  grid301 = new GridComponentEnaho(getActivity(),2);
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_nivel_estudios, altoComponente, ancho,2,color,true);
		grid301.addComponent(spnP301A,2);
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_anho, altoComponente, ancho,1,color,true);		
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_grado, altoComponente, ancho,1,color,true);
		grid301.addComponent(spnP301B);
		grid301.addComponent(spnP301C);
		grid301.agregarLabelComponent(R.string.campoena01a_cap_300_centro_estudios, altoComponente, ancho,2,color,true);
		grid301.addComponent(spnP301D,2);		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p301, grid301.component()));
		
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		//params.weight = 1.0f;
		params.gravity = Gravity.CENTER;
		LinearLayout q5 = new LinearLayout(getActivity()) ;
		q5.addView(createQuestionLabel(R.string.campoena01a_cap_300p301a_codigo));
		q5.addView(txtP301A2);
		q5.setLayoutParams(params);
		contenedor.addView(ly301a=createQuestionSection(R.string.campoena01a_cap_300p301a0,txtP301A1,q5,rgP301A0,btnP301A));
		inP301A0.setContenedor(new ContenedorGoneView(ly301a));
		
		LinearLayout q6 = new LinearLayout(getActivity()) ;
		q6.addView(createQuestionLabel(R.string.campoena01a_cap_300p301b_codigo));
		q6.addView(txtP301B2);
		q6.setLayoutParams(params);
		
		contenedor.addView(ly301b = createQuestionSection(R.string.campoena01a_cap_300p301b0,txtP301B1,q6,spnP301B3,cbP301B0,btnP301B));
		inP301B0.setContenedor(new ContenedorGoneView(ly301b));
		
		
		LinearLayout q7 = createQuestionSection(R.string.campoena01a_cap_300p302_a,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP302);
		LinearLayout q8 = createQuestionSection(R.string.campoena01a_cap_300p302x,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP302X);
		
		ly302 = new LinearLayout(getActivity()) ;
		ly302.addView(createQuestionLabel(R.string.campoena01a_cap_300p302));
		
		
		//ly302 = 
		contenedor.addView(ly=createQuestionSection(ly302,q7,q8));
		inP302.setContenedor(new ContenedorGoneView(ly));
		inP302X.setContenedor(new ContenedorGoneView(q8));
		
//		q11 = new LinearLayout(getActivity()) ;
//		q11.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_300p302_msj));
//		contenedor.addView(q11);
//		
//		q12 = new LinearLayout(getActivity()) ;
//		q12.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_300p_302a_titulo));
//		contenedor.addView(q12);
        	
//		LinearLayout q9 = createQuestionSection(R.string.campoena01a_cap_300p302a,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP302A);
//		q10 = createQuestionSection(R.string.campoena01a_cap_300p302b,Gravity.LEFT|Gravity.CENTER_VERTICAL,inP302B.getComponente());
//		contenedor.addView(ly302a=createQuestionSection(q9,q10));
//		inP302A.setContenedor(new ContenedorGoneView(ly302a));
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
				
//		primeravez=true;
		miembro = getActivityParent().getMiembro();	
		personaPanel = hogarService.findPersonaPanel(miembro);
				
//		replaceText(ly300t, Util.getListHashMap("$", miembro.p202a));
		
		r301.correctoP301 = false;
		
		int anio = Calendar.getInstance().get(Calendar.YEAR);
		this.edad = StringUtil.StringtoInt(miembro.p208a);
		this.anioNac = anio-edad;
		
		txtP300N.setValue(miembro.getOrdenNombresApellidos());
		txtP300N1.setValue(miembro.getSexoEdad());
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap300(miembro);
		inP300I.setMostrarSoloEtiqueta();
		inP300I.limpiarItems();
		inP300I.agregar("00", "Omisión de datos");
		inP300I.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inP300I.agregar(c.p201, c.getOrdenNombresApellidos());
		}
		
		List<UbigeoEntity> departamentos = ubigeoService.getDepartamentos();
		inP301B3.agregar("", "--DEPARTAMENTO--");
		for(UbigeoEntity u : departamentos) {
			inP301B3.agregar(u.ccdd, u.departamento);
		}
		inP301B3.agregar("98", "En el extranjero");
		
		boolean r = StringUtil.StringtoInt(miembro.p208a)>=15;
		inP302.setRelevancia(r);
		//inP302A.setRelevancia(r);
		cap = enaho01AService.findCap300Entity(miembro);
		entityToFormulario(cap, f);
		if (cap==null) {
			inP301B.setRelevancia(false);
			inP301C.setRelevancia(false);		
			if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				String mensaje = hogarService.validarSiHayVisitaIniciada(miembro.conglome,miembro.vivienda,miembro.hogar);
				if(mensaje!=null) {
					getActivityParent().mostrarMensaje(mensaje);
					getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
				}
			}
		}
//		primeravez=false;
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			if(cap==null || cap.fecha300==null || cap.fecha300.isEmpty()) {
				Date fecha2 = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha2);
				txtHora.setValue(hora);
			} else {
				Date fecha2 =DateUtil.StringToDate(cap.fecha300, Configuracion.PATRON_FECHA_CAPITULO);
				txtFecha.setValue(fecha2);	
				txtHora.setValue(fecha2);
			}			
		} else {
			inFecha = null; inHora=null;
			if(inFechaCap.isVacio()) {
				//Date dateCap = new Date();
				Date dateCap = hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
				String fechaCap = DateUtil.DateToString(dateCap, Configuracion.PATRON_FECHA_CAPITULO);
				inFechaCap.setValor(fechaCap);								
			}
		} // Modo DIGITADOR.docx
		
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {			
			inP301A0.setRelevanciaFija(false);
			inP301A1.setRelevanciaFija(false);
			inP301A2.setRelevanciaFija(false);
			
			inP301B0.setRelevanciaFija(false);
			inP301B1.setRelevanciaFija(false);
			inP301B2.setRelevanciaFija(false);
			inP301B3.setRelevanciaFija(false);
			
			inP302.setRelevanciaFija(false);
//			q11.setVisibility(View.GONE);
//			q12.setVisibility(View.GONE);
			inP302X.setRelevanciaFija(false);
			//inP302A.setRelevanciaFija(false);
			//inP302B.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			//inP300A.setRelevanciaFija(false);
			//inP300A1.setRelevanciaFija(false);
			inP300A1.setRelevanciaFija(false);
						
			inP301A0.setRelevanciaFija(false);
			inP301A1.setRelevanciaFija(false);
			inP301A2.setRelevanciaFija(false);
			
			inP301B0.setRelevanciaFija(false);
			inP301B1.setRelevanciaFija(false);
			inP301B2.setRelevanciaFija(false);
			inP301B3.setRelevanciaFija(false);
			
			inP302.setRelevanciaFija(false);
//			q11.setVisibility(View.GONE);
//			q12.setVisibility(View.GONE);
			inP302X.setRelevanciaFija(false);
			//inP302A.setRelevanciaFija(false);
			//inP302B.setRelevanciaFija(false);
		}
		
	}
	
	public void setearRangosFechas() throws ParseException {
		Calendar fecIni = Calendar.getInstance();
		fecIni.setTime(hogarService.findFechaEntrevistaPrimera(hogar));
		Calendar fecFin = Calendar.getInstance();
		fecFin.setTime(hogarService.findFechaEntrevistaUltima(hogar));
		txtFecha.setRangoMonth(fecFin.get(Calendar.MONTH)+1, fecIni.get(Calendar.MONTH)+1);
		txtFecha.setRangoDay(fecFin.get(Calendar.DAY_OF_MONTH), fecIni.get(Calendar.DAY_OF_MONTH));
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
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}