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

import org.json.JSONException;

import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.StringInput;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.AdvertenciaListener;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Cap500Fragment_001_P501 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_1";
	private RegistroImpl rlt;
	
	StringInput inFechaCap;
	
	//Periodo de referencia
	StringInput inDiaInicio;
	StringInput inMesInicio;
	StringInput inAnhoInicio;
	
	StringInput inDiaFin;
	StringInput inMesFin;
	StringInput inAnhoFin;
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1) 
	public TextField txtP500N; 
	@FieldAnnotation(orderIndex=2) 
	public SpinnerField spnP500I;
	SpinnerFieldInput inP500I;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP501; 
	Input1 inP501; 
	
	@FieldAnnotation(orderIndex=20) 
	public RadioGroupOtherField rgP501a; 
	Input1 inP501a; 
	
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rgP502; 
	Input1 inP502; 
	
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rgP503; 
	Input1 inP503; 

	GridFormComponent grid504;
	GridFormComponentInput inP504;
	
	@FieldAnnotation(orderIndex=6) 
	public RadioGroupOtherField rgP5041;	
	
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rgP5042;
	
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rgP5043;
	
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rgP5044;
	
	@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rgP5045;	
	
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rgP5046;	
	
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rgP5047;	
	
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP5048;
	
	@FieldAnnotation(orderIndex=14) 
	public RadioGroupOtherField rgP5049;	
	
	@FieldAnnotation(orderIndex=15) 
	public RadioGroupOtherField rgP50410;	
	
	@FieldAnnotation(orderIndex=16) 
	public RadioGroupOtherField rgP50411;	
	
	@FieldAnnotation(orderIndex=17) 
	public RadioGroupOtherField rgP50412;
	
	@FieldAnnotation(orderIndex=20) 
	public TextField txtP50411;
	
	@FieldAnnotation(orderIndex=18) 
	public RadioGroupOtherField rgP504A; 
	Input1 inP504A;
	
	@FieldAnnotation(orderIndex=19) 
	public RadioGroupOtherField rgP504B; 
	Input1 inP504B;
	
	@FieldAnnotation(orderIndex=21) 
	public RadioGroupOtherField rgP504A1; 
	Input1 inP504A1;
	
	@FieldAnnotation(orderIndex=22) 
	public RadioGroupOtherField rgP504B1; 
	Input1 inP504B1;
	
	@FieldAnnotation(orderIndex=23) 
	public RadioGroupOtherField rgP504C; 
	Input1 inP504C;
	
			
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	private Formulario f;
	private Formulario f1;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap;
	
	private LabelComponent lblPeriodo;
	private LinearLayout ly501;
	private LinearLayout ly501a;
	private LinearLayout ly502;
	private LinearLayout ly503;
	private LinearLayout ly504;
	private LinearLayout ly504a1;
	private LinearLayout ly504b1;
	private LinearLayout ly504c;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public Hogar hogar;
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	ConglomeradoEntity conglomerado;
	int mes;
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@SuppressWarnings("unused")
	private boolean aplicar504A_504B() throws SQLException, JSONException {
		return !EnahoUtil.aplicarSubsistemaReentrevista(this.parent) && EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro) && 
				(Configuracion.nANHO<2022 ||(Configuracion.nANHO==2022 && mes<7));
	}
	
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		conglomerado = segmentacionService.findConglomeradoEntity(miembro.conglome);
		mes = Integer.parseInt(conglomerado.mes);
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA500", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				
				enaho01AService.guardarCap500(reg,true);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inP500I.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		f.setAdvertenciaListener(new AdvertenciaListener() {			
			@Override
			public void onAceptarAdvertencia() throws Exception {
				getActivityParent().continuar();				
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
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap500Fragment_001_P501.this).readOnly(true);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		inFecha.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if ((cap==null || cap.fecha500==null || cap.fecha500.isEmpty()) && (valor!=null)) 
					return "Ha seleccionado la fecha de referencia: "+valor+" es la correcta? no podra cambiarla una vez seleccionada";
				return null;
			}
		});
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap500Fragment_001_P501.this).readOnly(true);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new StringInput();
			f.agregar("FECHA500",inFechaCap);
		}
			
		// TODO Inicializar componentes aquí
		txtP500N = new TextField(this.getActivity()).size(altoComponente+10, 800).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP500N);
		
		spnP500I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,600);
		inP500I = new SpinnerFieldInput(spnP500I);
		inP500I		
		//.setOmitible(true, "00")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho01AService.findInformanteCap500(miembro) == null ? "" : enaho01AService.findInformanteCap500(miembro);
				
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
							
							enaho01AService.EliminarCap500(miembro);
							enaho01AService.EliminarCap500A(miembro);
							enaho01AService.EliminarCap500B(miembro);
//							enaho01AService.EliminarCap556(miembro);
//							enaho01AService.EliminarCap557(miembro);
//							enaho01AService.EliminarCap558(miembro);
							enaho01AService.EliminarCap500C(miembro);
							enaho01AService.EliminarCap500D(miembro);
							enaho01AService.EliminarCap500E(miembro);
							
							enaho01AService.EliminarObservacionesPersona(miembro, "500");
							enaho01AService.eliminarOtrosPersonaModuloCompleto(miembro, "500");
							f.limpiar();
							cargarDatosOrThrow();
							
							return true;
						}
						});
					d.show();
				}
			}
		})
		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
								
				if(valor.equals("00"))
					return "El informante no puede ser Omisión de datos";
//					else if (!valor.equals(miembro.p201) && (StringUtil.StringtoInt(miembro.p204)==2)) {
//						return "El informante no puede ser referencial si la persona no es miembro del hogar";
//				}
				return null;
			}
		})
		
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.equals(miembro.p201))
					//if(cap==null) {
						return "El informante no es la misma persona ¿Desea realizar una ENTREVISTA REFERENCIAL?";
					//}
				return null;
			}
		})
		.setEtiquetaCorta("Informante")
		;
		f.agregar("CODINFOR",inP500I);
		
		inDiaInicio = new StringInput();
		f.agregar("P500A",inDiaInicio);
		
		inMesInicio = new StringInput();
		f.agregar("P500B",inMesInicio);
		
		inAnhoInicio = new StringInput();
		f.agregar("P500B1",inAnhoInicio);
		
		inDiaFin = new StringInput();
		f.agregar("P500C",inDiaFin);
		
		inMesFin = new StringInput();
		f.agregar("P500D",inMesFin);
		
		inAnhoFin = new StringInput();
		f.agregar("P500D1",inAnhoFin);
									
		////////////////////////////////
		
		lblPeriodo = new LabelComponent(getActivity()).size(altoComponente, WRAP_CONTENT);
		lblPeriodo.setText(R.string.campoena01a_cap_500p500_periodo_referencia_fechas);
		lblPeriodo.textSize(22).negrita();
		
	
		/*INICIO P501*/
		rgP501 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP501 = new RadioGroupOtherFieldInput(rgP501)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP501a.setRelevancia(!r);
				inP502.setRelevancia(r);
				inP503.setRelevancia(false);
				inP504.setRelevancia(false);
				inP504A1.setRelevancia(false);
				inP504B1.setRelevancia(false);
				inP504C.setRelevancia(false);
			}
		})
		;
		f.agregar("P501",inP501);		
		/*FIN P501*/
		
		/*INICIO P501A*/
		rgP501a = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP501a = new RadioGroupOtherFieldInput(rgP501a)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = valor.equals("2");
				inP502.setRelevancia(false);
				inP503.setRelevancia(false);
				inP504.setRelevancia(false);
				inP504A1.setRelevancia(false);
				inP504B1.setRelevancia(false);
				inP504C.setRelevancia(false);
			}
		})
		;
		f.agregar("P501A",inP501a);
		/*FIN P501A*/
		
		/*INICIO P502*/
		rgP502 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP502 = new RadioGroupOtherFieldInput(rgP502)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP503.setRelevancia(r);
				inP504.setRelevancia(false);
				inP504A1.setRelevancia(!r);
			}
		})
		;
		f.agregar("P502",inP502);
		/*FIN P502*/
		
		/*INICIO P503*/
		rgP503 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP503 = new RadioGroupOtherFieldInput(rgP503)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP504.setRelevancia(r);
				inP504A1.setRelevancia(!r);
				//inP504B1.setRelevancia(true);
			}
		})
		;
		f.agregar("P503",inP503);
		/*FIN P503*/	
		
		/*INICIO P504*/	
		grid504 = new GridFormComponent(this,altoComponente+35,900,null);
		inP504  = new GridFormComponentInput(grid504); //P5041 a P50411 guardan "1" o "2"
		rgP5041 = inP504.agregar("1", R.string.campoena01a_cap_500p5041,"P5041").getView();
		rgP5042 = inP504.agregar("2", R.string.campoena01a_cap_500p5042,"P5042").getView();
		rgP5043 = inP504.agregar("3", R.string.campoena01a_cap_500p5043,"P5043").getView();
		rgP5044 = inP504.agregar("4", R.string.campoena01a_cap_500p5044,"P5044").getView();
		rgP5045 = inP504.agregar("5", R.string.campoena01a_cap_500p5045,"P5045").getView();
		rgP5046 = inP504.agregar("6", R.string.campoena01a_cap_500p5046,"P5046").getView();
		rgP5047 = inP504.agregar("7", R.string.campoena01a_cap_500p5047,"P5047").getView();
		rgP5048 = inP504.agregar("8", R.string.campoena01a_cap_500p5048,"P5048").getView();
		rgP5049 = inP504.agregar("9", R.string.campoena01a_cap_500p5049,"P5049").getView();
		rgP50410 = inP504.agregar("10", R.string.campoena01a_cap_500p50410,"P50410").getView();
		rgP50412 = inP504.agregar("12", R.string.campoena01a_cap_500p50412,"P50412").getView();
		rgP50411 = inP504.agregarOtro("11", R.string.campoena01a_cap_500p50411,"P50411",
				new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P504", "1");
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P504", "1", valor);
			}
		}).radioGroup;
		
		grid504.setListener(new GridFormComponentListener() {			
			@Override
			public void onTodosNo() throws Exception {
				// TODO Auto-generated method stub
				inP504A1.setRelevancia(false);
				inP504B1.setRelevancia(false);
				inP504C.setRelevancia(false);				
			}			
			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {				
			}
		});
		
		inP504.iterar(new Command1<GrupoInput>() {				
			@Override
			public void execute(GrupoInput obj) throws Exception {
				final RadioGroupOtherFieldInput in = (RadioGroupOtherFieldInput)obj;
				in.setOnCambioValorListener(new OnCambioValor1Listener() {						
					@Override
					public void onCambioValor(String valor) throws Exception {
						if(valor.equals("1")) {
							inP504A1.setRelevancia(false);
							inP504B1.setRelevancia(false);
							inP504C.setRelevancia(false);
						}
					}
				});
			}
		});
	
		f.agregar(inP504);
		/*FIN P504*/	
		
		/*INICIO P504A1*/	
		rgP504A1 = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		inP504A1 = new RadioGroupOtherFieldInput(rgP504A1)
		.agregar("1", "Turno de trabajo, horario flexible, naturaleza del trabajo")
		.agregar("2", "Vacaciones, días feriados")
		.agregar("3", "Enfermedad, dolencia, accidente")
		.agregar("4", "Licencia por maternidad, paternidad")
		.agregar("5", "Licencia por estudios o capacitación")
		.agregar("6", "Otra licencia personal (cuidar de la familia, obligaciones cívicas")
		.agregar("7", "Suspensión temporal, menos clientes, pausa en el trabajo")
		.agregar("8", "Mal clima, desastres naturales")
		.agregar("9", "Huelga o conflicto laboral")
		.agregar("10", "Discapacidad de larga duración")
		.agregar("11", "Trabajo de temporada")
		.agregarOtro("12", "Otro?  (Especifique)", new Input1Listener() {				
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P504A1", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P504A1", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = valor.equals("2");
				//inP504C.setRelevancia(r);
				if(valor.equals("1") || valor.equals("2") || valor.equals("3") || valor.equals("4")) {
					inP504B1.setRelevancia(false);
				}else {
					inP504B1.setRelevancia(true);
				}

			}
		})
		;
		f.agregar("P504A1",inP504A1);
		/*FIN P504A1*/	
		
		/*INICIO P504B1*/	
		rgP504B1 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP504B1 = new RadioGroupOtherFieldInput(rgP504B1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP504C.setRelevancia(r);
//				inP502.setRelevancia(r);
//				inP503.setRelevancia(r);
//				inP504.setRelevancia(r);
			}
		})
		;
		f.agregar("P504B1",inP504B1);
		/*FIN P504B1*/	
		
		/*INICIO P504C*/	
		rgP504C = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		inP504C = new RadioGroupOtherFieldInput(rgP504C)
		.agregar("1", "En 3 meses o antes? ")
		.agregar("2", "Después de 3 meses?")
		.agregar("3", "No está seguro de regresar (NO LEER)")
		;
		f.agregar("P504C",inP504C);		
		/*FIN P504C*/
		
		/*INICIO P504A Y P504B SE USO EN EL AÑO 2020 POR COVID*/			
		rgP504A = new RadioGroupOtherField(getActivity());//Para que no salga error en @FieldAnnotation
		rgP504B = new RadioGroupOtherField(getActivity());//Para que no salga error en @FieldAnnotation
		
		if(aplicar504A_504B()) {
			grid504.setListener(new GridFormComponentListener() {				
				@Override
				public void onTodosNo() throws Exception {
					inP504A.setRelevancia(true);
				}				
				@Override
				public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {//No usar no funciona
				}
			});
			
			inP504.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					RadioGroupOtherFieldInput in = (RadioGroupOtherFieldInput)obj;
					in.setOnCambioValorListener(new OnCambioValor1Listener() {						
						@Override
						public void onCambioValor(String valor) throws Exception {
							inP504A.setRelevancia(false);
							inP504B.setRelevancia(false);
						}
					});
				}
			});
			
			rgP504A = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
			inP504A = new RadioGroupOtherFieldInput(rgP504A)
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					boolean r = valor.equals("1");
					inP504B.setRelevancia(r);
				}
			})
			;
			f1.agregar("P504A",inP504A);
			
			rgP504B = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
			inP504B = new RadioGroupOtherFieldInput(rgP504B)
			.agregar("1", "Fue despedido por cierre de la empresa por el Coronavirus")
			.agregar("2", "Fue despedido por reducción de personal de la empresa, por el Coronavirus")
			//.agregar("3", "La empresa donde trabajaba se acogió a la suspensión perfecta")
			.agregar("4", "Renunció voluntariamente por temor a contagiarse del Coronavirus")
			.agregar("5", "Término de contrato/trabajo temporal")
			.agregar("6", "No renovaron su contrato por suspensión de labores de la empresa")
			.agregar("7", "Fue despedido por presentar síntomas de coronavirus")
			.agregar("8", "Cierre del negocio familiar por coronavirus")
			.agregar("9", "Por cierre de negocio propio, por aislamiento social obligatorio")
			.agregar("10", "No pudo continuar prestando sus servicios de forma independiente por el aislamiento social")
			.agregar("11", "Por desabastecimiento del negocio propio por falta de transporte")
			.agregarOtro("12", "Otra razón", new Input1Listener() {				
				@Override
				public String onSetValor() throws Exception {
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P504B", "1");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01AService.guardarOtrosPersona(miembro, "P504B", "1", valor);
				}
			})
			;
			f1.agregar("P504B",inP504B);
		}
		else {
			f1.setRelevancia(false);
		}
		/*FIN P504A Y P504B */
		
		f.addAdvertencia(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(saltoAP545())
					if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity()))
						return "Se va a pasar a la pregunta 556. ¿Desea continuar?";
					else
						return "Se va a pasar a la pregunta 545A. ¿Desea continuar?";
				return null;				
			}
		});
		
		f.setRequeridoInicial(true);
		f1.setRequeridoInicial(true);
		
		f.addAdvertencia(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(!inP500I.isVacio()) {
					Cap200Entity informante = new Cap200Entity();
					informante.conglome = miembro.conglome;
					informante.vivienda = miembro.vivienda;
					informante.hogar = miembro.hogar;
					informante.p201 = inP500I.getValor();					
					String codPersoInformanteDelInformante = enaho01AService.findInformanteCap500(informante);
					if(codPersoInformanteDelInformante!=null && !informante.p201.equals(codPersoInformanteDelInformante)) {
						informante = enaho01Service.findCap200EntityByID(informante);
						return "Al informante '"+informante.getOrdenNombresApellidos()+"' se le tomó información indirecta en este capítulo. Se le recuerda que debe actualizar la información indirecta de este informante.";
					}
				}
				return null;
			}
		});
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01a_cap_500));			
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p500n,txtP500N)); 
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p500i,spnP500I));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p500_periodo_referencia,lblPeriodo));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p501_tit));		
		contenedor.addView(ly501 = createQuestionSection(R.string.campoena01a_cap_500p501, Gravity.START|Gravity.CENTER_VERTICAL, rgP501));		
		contenedor.addView(ly501a = createQuestionSection(R.string.campoena01a_cap_500p501a, Gravity.START|Gravity.CENTER_VERTICAL, rgP501a));	
		inP501a.setContenedor(new ContenedorGoneView(ly501a));
		contenedor.addView(ly502 = createQuestionSection(R.string.campoena01a_cap_500p502, Gravity.START|Gravity.CENTER_VERTICAL, rgP502));		
		inP502.setContenedor(new ContenedorGoneView(ly502));
		contenedor.addView(ly503 = createQuestionSection(R.string.campoena01a_cap_500p503, Gravity.START|Gravity.CENTER_VERTICAL, rgP503));		
		inP503.setContenedor(new ContenedorGoneView(ly503));
		contenedor.addView(ly504 = createQuestionSection(R.string.campoena01a_cap_500p504, Gravity.CENTER_VERTICAL, grid504.component() ));
		inP504.setContenedor(new ContenedorGoneView(ly504));
		contenedor.addView(ly504a1 = createQuestionSection(R.string.campoena01a_cap_500p504a1, Gravity.START|Gravity.CENTER_VERTICAL, rgP504A1));	
		inP504A1.setContenedor(new ContenedorGoneView(ly504a1));
		contenedor.addView(ly504b1 = createQuestionSection(R.string.campoena01a_cap_500p504b1, Gravity.START|Gravity.CENTER_VERTICAL, rgP504B1));	
		inP504B1.setContenedor(new ContenedorGoneView(ly504b1));
		contenedor.addView(ly504c = createQuestionSection(R.string.campoena01a_cap_500p504c, Gravity.START|Gravity.CENTER_VERTICAL, rgP504C));	
		inP504C.setContenedor(new ContenedorGoneView(ly504c));
		
		
		LinearLayout ly;
		
		if(aplicar504A_504B()) {
			contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p504a, Gravity.START|Gravity.CENTER_VERTICAL, rgP504A));		
			inP504A.setContenedor(new ContenedorGoneView(ly));		
			contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p504b, Gravity.START|Gravity.CENTER_VERTICAL, rgP504B));		
			inP504B.setContenedor(new ContenedorGoneView(ly));
		}
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
		
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		if (validaConexion(miembro.p203)) {
		
		if(miembro.correspondeCap500()) {
			hogar = this.getActivityParent().getHogar();
			txtP500N.setValue(miembro.getOrdenNombresApellidos()+" "+miembro.getSexoEdad());
			
			List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap500(miembro);
			inP500I.limpiarItems();			
			inP500I.agregar("00", "Omisión de datos");
			inP500I.setMostrarSoloEtiqueta();
			for(Cap200Entity c : lista) {				
				inP500I.agregar(c.p201, c.getOrdenNombresApellidos());
			}
			
			cap = enaho01AService.findCap500Entity(miembro);
			if(cap==null) {
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
					String mensaje = hogarService.validarSiHayVisitaIniciada(miembro.conglome,miembro.vivienda,miembro.hogar);
					if(mensaje!=null) {
						getActivityParent().mostrarMensaje(mensaje);
						getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
					}
				}
			}
//			f.findInput1("P50411").setValor(cap.p50411);			
			entityToFormulario(cap, f);
			
			if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
				inFecha.setRelevancia(true);
				
				if(cap==null || cap.fecha500==null || cap.fecha500.isEmpty()) {
					setearRangosFechas();					
					Date fecha2 = hogarService.findFechaEntrevista(hogar);
					SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
					Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
					txtFecha.setValue(fecha2);
					txtHora.setValue(hora);
					
					Periodo p = DateUtil.getUltimasSemanas_SabadoMediodia(1, fecha2);
					
					String f[];
					f = p.getInicioString().split("/");
					inDiaInicio.setValor(f[0]);
					inMesInicio.setValor(f[1]);
					inAnhoInicio.setValor(f[2]);
					
					f = p.getFinString().split("/");
					inDiaFin.setValor(f[0]);
					inMesFin.setValor(f[1]);
					inAnhoFin.setValor(f[2]);
					
					if(cap==null)
						cap = new CAMPOENA01A_CAP_500();
					
					cap.p500a = inDiaInicio.getValor();
					cap.p500b = inMesInicio.getValor();
					cap.p500b1 = inAnhoInicio.getValor();
					
					cap.p500c = inDiaFin.getValor();
					cap.p500d = inMesFin.getValor();
					cap.p500d1 = inAnhoFin.getValor();
					
					inFecha.setSoloLectura(false);					
					inHora.setSoloLectura(false);
					
				} else {
					Date fecha2 =DateUtil.StringToDate(cap.fecha500, Configuracion.PATRON_FECHA_CAPITULO);
					txtFecha.setValue(fecha2);	
					txtHora.setValue(fecha2);
					Periodo p = DateUtil.getUltimasSemanas_SabadoMediodia(1, fecha2);
					
					String f[];
					f = p.getInicioString().split("/");
					inDiaInicio.setValor(f[0]);
					inMesInicio.setValor(f[1]);
					inAnhoInicio.setValor(f[2]);
					
					f = p.getFinString().split("/");
					inDiaFin.setValor(f[0]);
					inMesFin.setValor(f[1]);
					inAnhoFin.setValor(f[2]);
					
					if(cap==null)
						cap = new CAMPOENA01A_CAP_500();
					
					cap.p500a = inDiaInicio.getValor();
					cap.p500b = inMesInicio.getValor();
					cap.p500b1 = inAnhoInicio.getValor();
					
					cap.p500c = inDiaFin.getValor();
					cap.p500d = inMesFin.getValor();
					cap.p500d1 = inAnhoFin.getValor();
					
				}			
			} else {
				inFecha = null; inHora=null;
			
				Date d500 = null;
				if(inFechaCap.isVacio()) {
					//Date hoy = new Date();
					Date hoy = hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
					String fecha = DateUtil.DateToString(hoy, Configuracion.PATRON_FECHA_CAPITULO);
					inFechaCap.setValor(fecha);
					d500 = hoy;
				}
				
				if(inDiaInicio.isVacio() && inMesInicio.isVacio() && inAnhoInicio.isVacio()
					&& inDiaFin.isVacio() && inMesFin.isVacio() && inAnhoFin.isVacio()	) {
					d500 = DateUtil.StringToDate(inFechaCap.getValor(),Configuracion.PATRON_FECHA_CAPITULO);					
				}
				
					
				if( d500!=null)  {					
					Periodo p = DateUtil.getUltimasSemanas_SabadoMediodia(1, d500);
					
					String f[];
					f = p.getInicioString().split("/");
					inDiaInicio.setValor(f[0]);
					inMesInicio.setValor(f[1]);
					inAnhoInicio.setValor(f[2]);
					
					f = p.getFinString().split("/");
					inDiaFin.setValor(f[0]);
					inMesFin.setValor(f[1]);
					inAnhoFin.setValor(f[2]);
					
					if(cap==null)
						cap = new CAMPOENA01A_CAP_500();
					
					cap.p500a = inDiaInicio.getValor();
					cap.p500b = inMesInicio.getValor();
					cap.p500b1 = inAnhoInicio.getValor();
					
					cap.p500c = inDiaFin.getValor();
					cap.p500d = inMesFin.getValor();
					cap.p500d1 = inAnhoFin.getValor();				
				}
			}
			
			TextView view = (TextView)lblPeriodo;
			String temp = view.getText().toString();				
			String tempPreg = getResources().getString(R.string.campoena01a_cap_500p500_periodo_referencia_fechas);
			replaceText(lblPeriodo, Util.getListHashMap(temp, tempPreg));
			replaceText(lblPeriodo, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
			
			//TITLE PERIODO 501
			TextView view1 = (TextView)ly501.getChildAt(0);
			String temp1 = view1.getText().toString();				
			String tempPreg1 = getResources().getString(R.string.campoena01a_cap_500p501);
			replaceText(lblPeriodo, Util.getListHashMap(temp1, tempPreg1));			
			replaceText(ly501, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
			
		    //TITLE PERIODO 501A
			replaceText(ly501a, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
			//TITLE PERIODO 504A1
			replaceText(ly504a1, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
		
		}
		else {
			this.getActivityParent().nextFragment(FragmentoEnaho.C01A_FIN.ordinal());
		}
		} else {
			getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
		}
		
		if(aplicar504A_504B()) {
			
			final boolean r[] = new boolean[1];
			r[0] = true;
			inP504.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					RadioGroupOtherFieldInput in = (RadioGroupOtherFieldInput)obj;
					String val = in.getValor();
					if(!"2".equals(val))
						r[0] = false;
				}
			});
			
			inP504A.setRelevancia(r[0]);
			inP504B.setRelevancia(r[0]);
			
			f1.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					Input1 in = (Input1) obj;
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
					in.setValor(val);
					
				}
			});	
						
		}
		
//		if(EnahoUtil.aplicarCuestionarioReentrevista(this.parent)) {
//			inP504A.setRelevanciaFija(false);
//			inP504B.setRelevanciaFija(false);
//		}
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
		return f1.guardar() && f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f1.guardarSinValidar() && f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Integer getPaginaAnterior() throws SQLException {
		return FragmentoEnaho.C01A_CARATULA.ordinal();
	}
	
		
	private boolean saltoAP545() throws Exception {
		//return !inP504.contieneValor("1");
		
		CAMPOENA01A_CAP_500 cap = new CAMPOENA01A_CAP_500();
		formularioToEntity(f, cap);
		System.out.println("JUCEX:"+cap.saltoA545());
		return cap.saltoA545();
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	public Boolean activoGps() {
		final LocationManager manager = (LocationManager)getActivity().getSystemService( Context.LOCATION_SERVICE );		
		return manager.isProviderEnabled( LocationManager.GPS_PROVIDER); 
		
	}
	
	public Boolean activoDatos() {
		ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);

		NetworkInfo activeNetwork = cm.getActiveNetworkInfo();		 
		return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
	}
	
	public Boolean tieneSim() {
		Boolean estado = true;
		TelephonyManager telMgr = (TelephonyManager)getActivity().getSystemService(Context.TELEPHONY_SERVICE);
	    int simState = telMgr.getSimState();
	            switch (simState) {
	                case TelephonyManager.SIM_STATE_ABSENT:
	                    estado = false;
	                    break;
	            }		 
		return estado;
	}
	
	public boolean isRedesEnabled() {
		ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo ni = cm.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);	
		if (ni == null) {
		    // Device does not have mobile data capability
			return false;
		}
		return true;
	}
	
	public boolean validaConexion(String jefe) {
		if (Configuracion.FUNCIONALIDAD_GPSDATOS) {
			if (jefe.equals("1")) {		
			Boolean isGps = activoGps();
			if (!isGps && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener activo el GPS",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			
			Boolean isSim = tieneSim();
			if (!isSim && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener Chip en el tablet",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			
			Boolean isRed = isRedesEnabled();
			
			Boolean isConnected = activoDatos();
			if (isRed && !isConnected && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener activo el Plan de Datos",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			}
		}
		return true;
	}


	
}
