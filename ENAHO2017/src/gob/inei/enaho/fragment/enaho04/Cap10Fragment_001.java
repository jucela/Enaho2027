package gob.inei.enaho.fragment.enaho04;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public class Cap10Fragment_001 
extends Enaho04Fragment {
	
	private static final String FRAGMENTO = "04_10_1";
	private RegistroImpl rlt;
	
	private LabelComponent lblTitulo; 
	public LinearLayout ly1a1;
	public TextView tv1b;
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	
	//@FieldAnnotation(orderIndex=1) 
	public TextField txtE10N; 
	public TextField txtE10N1;
	//@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgE10A; 
	RadioGroupOtherFieldInput inE10A;
	//@FieldAnnotation(orderIndex=1) 
	public SpinnerField spnE10I; 
	SpinnerFieldInput inE10I;
	
	FechaCapituloInput inFechaCap;
	//DateTimeField dtEntrevista;
	//DateTimeInput inEntrevista;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgE1A; 
	RadioGroupOtherFieldInput inE1A;
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgE1A1; 
	RadioGroupOtherFieldInput inE1A1;
	@FieldAnnotation(orderIndex=3) 
	public TextField txtE1A1_9_O;
		
	public CAMPOENA04_CAP_1 cap1 ;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
		
	private Formulario f;
	private Formulario f2;
	protected Cap200Entity miembro;
	public String completo = "";
	public String actividad;
	//P301A r301;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public Hogar hogar;
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public LabelComponent fechaReferencia;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 10";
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
				reg.agregar("COMPLETO", completo);
				
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) f2.guardar();
				else {
						RegistroImpl reg2 = new RegistroImpl();
						reg2.agregar("CONGLOME", miembro.conglome);
						reg2.agregar("VIVIENDA", miembro.vivienda);
						reg2.agregar("HOGAR", miembro.hogar);
						reg2.agregar("CODPERSO", miembro.p201);				
						reg2.agregar("ACTIVID", inE10A.getValor());
						Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
						reg2.agregar("FECHA_VISITA", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));			
						enaho04Service.guardarFechaVisita(reg2);
			
				}
				//enaho04Service.guardaFechaVisita(reg2);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("ACTIVID", inE10A.getValor());
				map.put("CODINFOR", inE10I.getValor());
				hogarService.guardarLogTiempo(rlt,map);			
			}
		});
		
		f2 = new Formulario(this.getCuestionarioContext());
		f2.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);				
				reg.agregar("ACTIVID", inE10A.getValor());
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA_VISITA", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
							
				enaho04Service.guardarFechaVisita(reg);
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_10);
		txtE10N=new TextField(this.getActivity()).size(altoComponente+10, 800).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtE10N);
		txtE10N1=new TextField(this.getActivity()).size(altoComponente+10, 400).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtE10N1);
		
		spnE10I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,700);
		inE10I = new SpinnerFieldInput(spnE10I);
		inE10I.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
					inE1A.requestFocus();
				}
				//Eliminar
				actividad = inE10A.getValor()==null ? "" : inE10A.getValor();
				if (!actividad.equals("")) {
					
					String codP201 = enaho04Service.findInformanteCap10(miembro, inE10A.getValor()) == null ? "" : enaho04Service.findInformanteCap10(miembro, inE10A.getValor());
					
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
								
								enaho04Service.EliminarCap10(miembro, actividad);								
								
								enaho04Service.EliminarCap20(miembro, actividad);
								enaho04Service.deleteCalculosModulo(miembro, actividad, "14");
								enaho04Service.deleteCalculosModulo(miembro, actividad, "15");
								enaho04Service.deleteCalculosModulo(miembro, actividad, "16");
								
								enaho04Service.EliminarCap30(miembro, actividad);
								enaho04Service.deleteCalculosModulo(miembro, actividad, "17");
								enaho04Service.deleteCalculosModulo(miembro, actividad, "18");
								enaho04Service.deleteCalculosModulo(miembro, actividad, "19");
								enaho04Service.EliminarCap40(miembro, actividad);
								
								enaho04Service.deleteCalculosModulo(miembro, actividad, "20");
								enaho04Service.deleteCalculosModulo(miembro, actividad, "21");
								enaho04Service.deleteCalculosModulo(miembro, actividad, "22");
								
								enaho04Service.limpiarOtros(miembro, actividad);							
								enaho04Service.limpiarObservacion(miembro, actividad);
								
								enaho04Service.eliminarFechaVisita(miembro, actividad);
								
								f.limpiar();
								cargarDatosOrThrow();
								
								return true;
							}
							});
						d.show();
					}
				}
			}
		})
		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
								
				if(valor.equals("00"))
					return "El informante no puede ser Omisión de datos";
				return null;
			}
		})
		;		
		f.agregar("CODINFOR",inE10I);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap10Fragment_001.this).readOnly(true);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap10Fragment_001.this).readOnly(true);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new FechaCapituloInput(getActivity(),altoComponente);
			f2.agregar("FECHA_VISITA", inFechaCap);
		}
		
		
		
		
		/*
		dtEntrevista = new DateTimeField(getActivity(), TIPO_DIALOGO.FECHA)
		.size(altoComponente, 300)
		.readOnly().negrita();
		dtEntrevista.setColorTexto(R.color.blanco);
		dtEntrevista.setTextSize(24);
		inEntrevista = new DateTimeFieldInput(dtEntrevista)
		.setNombreDia("DDIA").setNombreMes("DMES").setNombreAnho("DANIO")
		;
		f2.agregar(inEntrevista);
		*/
		
		rgE10A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e10ac_1,R.string.campoena04_cap_10e10ac_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE10A = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rgE10A)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
					
				//////////SALTOS////////////////////
				if(valor.equals("1") ) {
					if(enaho01AService.noCorrespondeCap10ActividadPrincipal1A(miembro)) {
						inE10A.setValor("");
						rgE10A.requestFocus();
						getCuestionarioContext().mostrarMensaje("A esta persona no le corresponde Actividad Principal");	
					}					
				}
				else if(valor.equals("2") ) {
					if(enaho01AService.noCorrespondeCap10ActividadSecundaria1A(miembro)) {
						inE10A.setValor("");
						rgE10A.requestFocus();
						getCuestionarioContext().mostrarMensaje("A esta persona no le corresponde Actividad Secundaria");
						
					}					
				}
			
			}
		})
		;
		f.agregar("ACTIVID",inE10A);
		
		tv1b = new TextView(getActivity());
		tv1b.setTextSize(18);
		tv1b.setPadding(5, 8, 5, 8);
		tv1b.setGravity(Gravity.CENTER);
		tv1b.setTypeface(null, Typeface.BOLD);
		
		rgE1A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e1a_1,R.string.campoena04_cap_10e1a_2,R.string.campoena04_cap_10e1a_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inE1A = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rgE1A)
		//.setRequeridoInicial(false)
		.addRestriccionInmediata(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
				if(valor.equals("3")) {
					inE1A1.setRelevancia(true);
					//inE1A1.requestFocus();
					return null;
				}
				else if(valor.equals("2")) {
					
					inE1A1.setRelevancia(false);
										
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setMensaje("Por ser persona Juridica, se concluye con la entrevista.\n (*)Capte los ingresos en el capítulo 500.");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							rgE1A.requestFocus();
						}
						
						@Override
						public void onCancelar() throws Exception {
							// TODO Auto-generated method stub	
							rgE1A.requestFocus();
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							completo = "1";
							f.guardarSinValidar();
							getActivityParent().nextFragment(FragmentoEnaho.C04_CARATULA.ordinal());
							return true;
						}

						
					});
					d.show();		
					
					return "";
				}
				else {
					if(valor.equals("")){
						inE1A1.setRelevancia(false);	
					}
					else {
						inE1A1.setRelevancia(false);												
					}
					return null;
					
				}								
				
				//////////SALTOS////////////////////
				}			
				
				return null;
				/*if(valor.equals("3"))  {
					r1A1 = true;					
				}
								
				inE1A1.setRelevancia(r1A1); */
			
			}
		})
		/*.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("3")) {
					inE1A1.setRelevancia(true);
					inE1A1.requestFocus();
				}
				else if(valor.equals("2")) {
					
					inE1A1.setRelevancia(false);
										
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setMensaje("Por ser persona Juridica, se concluye con la entrevista.\n (*)Capte los ingresos en el capítulo 500.");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							rgE1A.requestFocus();
						}
						
						@Override
						public void onCancelar() throws Exception {
							// TODO Auto-generated method stub	
							rgE1A.requestFocus();
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							grabarOrThrow();
							getActivityParent().nextFragment(FragmentoEnaho.FIN.ordinal());
							return true;
						}

						
					});
					d.show();					
				}
				else {
					if(valor==""){
						inE1A1.setRelevancia(false);	
					}
					else {
						inE1A1.setRelevancia(false);												
					}
					
				}								
				
				//////////SALTOS////////////////////
				boolean r1A1 = true;				
				
				
				
			}
		})*/
		;
		f.agregar("E1A",inE1A);
		
		
		
		txtE1A1_9_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500); 
		rgE1A1=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e1a1_1,R.string.campoena04_cap_10e1a1_2,R.string.campoena04_cap_10e1a1_3,R.string.campoena04_cap_10e1a1_4,R.string.campoena04_cap_10e1a1_5,R.string.campoena04_cap_10e1a1_6,R.string.campoena04_cap_10e1a1_7,R.string.campoena04_cap_10e1a1_8,R.string.campoena04_cap_10e1a1_9).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inE1A1 = new RadioGroupOtherFieldInput(rgE1A1)
		.agregarOtro("9",txtE1A1_9_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho04Service.findDescripcionOtrosIngresosById(cap1, "E1A1", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				if(cap1 == null) {		
					
					cap1 = new CAMPOENA04_CAP_1();
					cap1.conglome = miembro.conglome;
					cap1.vivienda = miembro.vivienda;
					cap1.hogar = miembro.hogar;
					cap1.codperso = miembro.p201;
					cap1.activid = inE10A.getValor();
				}
				
				enaho04Service.guardarOtrosIngresos(cap1, "E1A1", "1", valor); 
			}
		})
		;		
		f.agregar("E1A1",inE1A1);
		
		fechaReferencia = new LabelComponent(getActivity()).text("").colorFondo(R.color.light_plono).size(altoComponente, 900)
			.centrar().textSize(18).negrita();
						
		//////////////////////////////////////
					
		f.setRequeridoInicial(true);
	}
	

	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		
		contenedor.addView(createQuestionSection(lblTitulo));

		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10n,txtE10N,txtE10N1));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10ac,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE10A));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10i,spnE10I));
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			contenedor.addView(createQuestionSection(R.string.campoena04_cap_10fecha, gridFecha_HoraIni.component(),fechaReferencia));
		} else contenedor.addView(createQuestionSection(R.string.campoena04_cap_10fecha, inFechaCap.getDtFecha(),fechaReferencia));		
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		LinearLayout ly = new LinearLayout(getActivity());
		ly.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly.addView(tv1b);
		ly.setLayoutParams(params);
		tv1b.setLayoutParams(params);
		contenedor.addView(ly);
		
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e1a,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE1A)); 
		//contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e1a1,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgE1A1));
		
		contenedor.addView(ly1a1 = createQuestionSection(R.string.campoena04_cap_10e1a1,rgE1A1));
		inE1A1.setContenedor(new ContenedorGoneView(ly1a1));	
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();
	//	r301.correctoP301 = false;
		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
		
		txtE10N.setValue(miembro.getOrdenNombresApellidos());
		txtE10N1.setValue(miembro.getSexoEdad());
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap10(miembro);
		
		inE10I.limpiarItems();
		inE10I.agregar("00", "Omisión de datos");
		inE10I.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inE10I.agregar(c.p201, c.getOrdenNombresApellidos());
		}
				
		//CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
		cap1 = enaho04Service.findCap1Entity(miembro,miembro.activ);
		
		if(cap1!=null)	{	
			entityToFormulario(cap1, f);
			completo=cap1.completo;
		}
		
		if(cap500.fecha500==null) {
			throw new Exception("Falta la fecha de referencia del capitulo 500. Vaya al inicio del capitulo 500.");
		}
		
		Date fecha500 =DateUtil.StringToDate(cap500.fecha500, Configuracion.PATRON_FECHA_CAPITULO);
		Periodo ult_meses = DateUtil.getUltimosMeses(12,fecha500);
		fechaReferencia.setText("Periodo de Referencia de "+DateUtil.DateToNombreMes_Anho(ult_meses.getInicio())+" a "+DateUtil.DateToNombreMes_Anho(ult_meses.getFin()));
				
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			//setearRangosFechas();
			CAMPOENA04_FECHAVISITA e =  enaho04Service.findFechaVisita(miembro,miembro.activ);
			if(e==null || StringUtil.esVacioONulo(e.fecha_visita)) {
				Date fecha2 =DateUtil.StringToDate(cap500.fecha500, Configuracion.PATRON_FECHA_CAPITULO);
				//Date fecha2 = hogarService.findFechaEntrevista(hogar);
				//SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				//Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha2);
				txtHora.setValue(fecha2);
			} else {
				entityToFormulario(e, f2);
				Date fecha2 =DateUtil.StringToDate(e.fecha_visita, Configuracion.PATRON_FECHA_CAPITULO);
				txtFecha.setValue(fecha2);	
				txtHora.setValue(fecha2);
			}			
		} else {
			inFecha = null; inHora=null;
			CAMPOENA04_FECHAVISITA cap04visita =  enaho04Service.findFechaVisita(miembro,miembro.activ);
			//rgE10A.requestFocus();
			if(cap04visita == null || cap04visita.fecha_visita==null) {
				//inEntrevista.setValor(new Date());
				inFechaCap.actualizarValor(new FechaReferenciaListener() {				
					@Override
					public Date getFechaReferencia() throws Exception {					
						return hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
					}
				});
			}
			else 
				entityToFormulario(cap04visita, f2);
		} // Modo DIGITADOR.docx
		
				
				
		inE10A.setValor(miembro.activ);
		inE10A.setSoloLectura(true);
		
	   
	   CAMPOENA01A_CAP_500A cap500a = enaho01AService.findCap500AEntity(miembro);	
	   
	   String s5377 = (cap500a==null || cap500a.p5377 == null) ? "":cap500a.p5377;
	   String s5378 = (cap500a==null || cap500a.p5378 == null) ? "":cap500a.p5378;
	 
	   tv1b.setVisibility(View.VISIBLE);
		if(inE10A.getValor().equals("1")) {
			tv1b.setText("506. "+cap500.p506 + "\n510. "+obtenerEtiqueta(cap500.p510a,miembro.activ)+ "\n510b " + getSiNo(cap500.p510b));	
		}
		else if(inE10A.getValor().equals("2")) {				
			if(!(s5377.equals("7") && s5378.equals("8"))) {
				tv1b.setText("516. "+cap500.p516  + "\n517b. "+obtenerEtiqueta(cap500.p517b,miembro.activ)+ "\n517c " + getSiNo(cap500.p517c));	
			}
			else {
				tv1b.setVisibility(View.GONE);
			}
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
		return f.guardar() ;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
//	@Override
//	public void abrirObservaciones() {
//		getActivityParent().abrirObservacionesEnaho04(miembro, "1", "1", this);
//	}
	
	public String obtenerEtiqueta(String opc,String act) {
		int etiqueta=0;
		
		if(act.equals("1")) {
			if(opc.equals("1")) {
				etiqueta = R.string.campoena01a_cap_500p510a1_1;	
			}
			else if(opc.equals("2")) {
				etiqueta = R.string.campoena01a_cap_500p510a1_2;	
			}
			else if(opc.equals("3")) {
				etiqueta = R.string.campoena01a_cap_500p510a1_3;	
			}
		}
		else if(act.equals("2")) {
			if(opc.equals("1")) {
				etiqueta = R.string.campoena01a_cap_500p517b1_1;	
			}
			else if(opc.equals("2")) {
				etiqueta = R.string.campoena01a_cap_500p517b1_2;	
			}
			else if(opc.equals("3")) {
				etiqueta = R.string.campoena01a_cap_500p517b1_3;	
			}
		}
		return getResources().getString(etiqueta);	
	}
	
	public String getSiNo(String opc) {
		return opc.equals("1") ? "Si" : "No";
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
