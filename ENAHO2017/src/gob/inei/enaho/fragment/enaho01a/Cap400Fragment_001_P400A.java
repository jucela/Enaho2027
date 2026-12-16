package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.StringInput;
import util.form.respuesta.listener.AdvertenciaListener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap400Fragment_001_P400A
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_1";
	private RegistroImpl rlt;
	
	StringInput inFechaCap;
	/*
	StringInput inDia;
	StringInput inMes;
	StringInput inAnho;
	*/
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1)
	public TextField txtP400N; 
	@FieldAnnotation(orderIndex=2)
	public SpinnerField spnP400I; 
	SpinnerFieldInput inP400I;
	@FieldAnnotation(orderIndex=3)
	public IntegerField txtP400A1; 
	IntegerFieldInput inP400A1; 
	@FieldAnnotation(orderIndex=4)
	public IntegerField txtP400A2;
	IntegerFieldInput inP400A2;
	@FieldAnnotation(orderIndex=5)
	public IntegerField txtP400A3;
	IntegerFieldInput inP400A3;
	
	public TextField txtF400;
			
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_400 cap;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public Hogar hogar;
	public HogarService hogarService = AppContext.getServices().getHogarService();
		
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 400";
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
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA400", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				
				enaho01AService.guardarCap400(reg,true);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inP400I.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		f.setAdvertenciaListener(new AdvertenciaListener() {
			@Override
			public void onAceptarAdvertencia() throws Exception {
				getActivityParent().continuar();
			}
		});
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap400Fragment_001_P400A.this);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap400Fragment_001_P400A.this);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new StringInput();
			f.agregar("FECHA400",inFechaCap);
		}
		
		
		
		/*
		inDia = new StringInput();
		f.agregar("DIA",inDia);
		
		inMes = new StringInput();
		f.agregar("MES",inMes);
		
		inAnho = new StringInput();
		f.agregar("AÑO",inAnho);
		*/
		
		// TODO Inicializar componentes aquí
		txtP400N = new TextField(this.getActivity()).size(altoComponente+10, 800).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP400N);
		
		spnP400I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,700);
		inP400I = new SpinnerFieldInput(spnP400I);
		inP400I		
		//.setOmitible(true, "00")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho01AService.findInformanteCap400(miembro) == null ? "" : enaho01AService.findInformanteCap400(miembro);
				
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
							
							enaho01AService.EliminarCap400(miembro);
							enaho01AService.EliminarCap400A(miembro);
							enaho01AService.EliminarObservacionesPersona(miembro, "400");
							enaho01AService.eliminarOtrosPersonaModuloCompleto(miembro, "400");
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
//				else if (!valor.equals(miembro.p201) && (StringUtil.StringtoInt(miembro.p204)==2)) {
//					return "El informante no puede ser referencial si la persona no es miembro del hogar";
//				}
				return null;
			}
		})
		
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int edad;
				if(!valor.equals(miembro.p201)){
					edad = StringUtil.StringtoInt(miembro.p208a);
					if(cap==null && edad > 12) {
						return "El informante no es la misma persona ¿Desea realizar una ENTREVISTA REFERENCIAL?";
					}
				}
				return null;
			}
		})
		.setEtiquetaCorta("Informante")
		;
		f.agregar("CODINFOR",inP400I);

		txtP400A1 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		inP400A1 = (IntegerFieldInput) new IntegerFieldInput(txtP400A1)
		.setLongitudMaxima(2)
		.setOnCambioTextoListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {		
				int dia = Integer.parseInt(valor);
					if(dia>3 && dia <=31) {
					inP400A2.requestFocus();
					}				
				}
			}}
		)
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (valor.equals("")) {
					return null;	
				}else {
					int dia = Integer.parseInt(valor);
					if(((dia < 1 || dia > 31) && dia != 99)  ) {
						txtP400A1.setValue("");
						return "Dia fuera de rango";					
					}
					
					return null;
				}
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int dia = Integer.parseInt(valor);
				
				if(((dia < 1 || dia > 31) && dia != 99)  ) {
					txtP400A1.setValue("");
					return "Dia fuera de rango";					
				}
				return null;
			}
		})
		.setOmitible(true,Input.MISSING_2)
		.setEtiquetaCorta("Día de nacimiento")
		;

		f.agregar("P400A1",inP400A1);
		
		txtP400A2 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		inP400A2 = (IntegerFieldInput) new IntegerFieldInput(txtP400A2)
		.setLongitudMaxima(2)
		.setOnCambioTextoListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {		
				int mes = Integer.parseInt(valor);
					if(mes>1 && mes <=12) {
					inP400A3.requestFocus();
					}				
				}
			}}
		)
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (valor.equals("")) {
					return null;	
				}else {
					int mes = Integer.parseInt(valor);
					if(( (mes < 1 || mes > 12) && mes != 99)  ) {
						txtP400A2.setValue("");
						return "Mes fuera de rango";					
					}					
					
					return null;
				}
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				int mes = Integer.parseInt(valor);
				
				if(( (mes < 1 || mes > 12) && mes != 99)  ) {
					txtP400A2.setValue("");
					return "Mes fuera de rango";					
				}
				return null;
			}
		})
		.setOmitible(true,Input.MISSING_2)
		.setEtiquetaCorta("Mes de nacimiento")
		;
		f.agregar("P400A2",inP400A2);
		
		txtP400A3 = new IntegerField(this.getActivity()).maxLength(4).size(altoComponente, 150);
		inP400A3 = (IntegerFieldInput) new IntegerFieldInput(txtP400A3)
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (valor.equals("")) {
					return null;	
				}else {
					int anho = Integer.parseInt(valor);
					int anhoActual = Configuracion.nANHO;				
					if(!(anho>= 1890 && anho <= anhoActual)) {
						txtP400A3.setValue("");
						return "Año fuera de rango";
					}
					return null;
				}
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int anho = Integer.parseInt(valor);
				int anhoActual = Configuracion.nANHO;				
				if(!(anho>= 1890 && anho <= anhoActual)) {
					txtP400A3.setValue("");
					return "Año fuera de rango";
				}
				String dia = inP400A1.getValor();
				String mes = inP400A2.getValor();
				CAMPOENA01A_CAP_400 c = new CAMPOENA01A_CAP_400();
				c.p400a1 = dia;
				c.p400a2 = mes;
				c.p400a3 = anho+"";
				
				Date fNac = c.getFechaNacimientoDate();
				//String fechaNac = c.getFechaNacimiento();
				//if(!DateUtil.isFecha(fechaNac))
				//	return "Fecha inválida";
				
				//String fechaCap400 = inDia.getValor()+"/"+inMes.getValor()+"/"+inAnho.getValor();
				Date f400 = null;
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR)  // Modo DIGITADOR.docx
					f400 = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					else f400 = DateUtil.StringToDate(inFechaCap.getValor(), Configuracion.PATRON_FECHA_CAPITULO); 
				
				
				final int edadActual = DateUtil.getEdad(fNac, f400);
				if(edadActual==0) {
					int nMeses = StringUtil.StringtoInt(miembro.p208b);
					
					if(nMeses>=0) {	//@Observacion {obs1 Yamile 27-01-2016.docx} {1} Se agregó =				
						final int diferenciaMeses = DateUtil.getDiferenciaMesesReales(fNac,f400);
						
						if(diferenciaMeses!=nMeses) {
							String mensaje = "La edad de la persona en el Módulo 200 es " + nMeses + " meses, \nque es diferente a la edad " + diferenciaMeses + " meses declarada en el Módulo 400 ¿Desea actualizar la Edad en la pregunta 208?";
							
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(),getActivityParent());
							d.setMensaje(mensaje);
							
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									//Actualizando P208B, sin intervención del usuario
									String c208b = diferenciaMeses+"";
									
									//1. En la base de datos
									RegistroImpl reg = new RegistroImpl();
									reg.agregar("CONGLOME", miembro.conglome);
									reg.agregar("VIVIENDA", miembro.vivienda);
									reg.agregar("HOGAR", miembro.hogar);
									reg.agregar("P201", miembro.p201);
									reg.agregar("P208B", c208b);
									enaho01Service.guardarCap200(reg,true);
									
									//2. En el objeto
									miembro.p208b = c208b;
									
									return true;
								}
							});
							d.show();
							
							return "";
						}
						
					}
					else {
						return "Verifique la Edad en meses de la persona en el Módulo 200";
					}
				}
				else {
					int nAnhos = StringUtil.StringtoInt(miembro.p208a);
					
					if(nAnhos>0) {
						if(edadActual!=nAnhos) {
							
							String mensaje = "La edad de la persona en el Módulo 200 es " + nAnhos + " años, que es diferente a la edad " + edadActual + " años declarada en el Módulo 400 ¿Desea actualizar la Edad en la pregunta 208?";
							
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(),getActivityParent());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									//Actualizando P208A, con intervención del usuario
									f.guardarSinValidar();//para que se guarden los datos ingresados antes de salir de la pagina (fecha nac, informante)
									getActivityParent().setP208A(edadActual);
									getActivityParent().nextFragment(FragmentoEnaho.CAP200_B.ordinal());									
									return true;
								}
							});
							d.show();
							
							return "";
						}
					}
					else {
						return "Verifique si esta persona tiene edad en años";
					}
				}
				
				return null;				
			}
		})
		.setOmitible(true,Input.MISSING_4);
		f.agregar("P400A3",inP400A3);
		
		txtF400 = new TextField(this.getActivity()).size(altoComponente+10, 200).readOnly().alfanumerico();
								
		f.setRequeridoInicial(true);
		
		f.addAdvertencia(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(!inP400I.isVacio()) {
					Cap200Entity informante = new Cap200Entity();
					informante.conglome = miembro.conglome;
					informante.vivienda = miembro.vivienda;
					informante.hogar = miembro.hogar;
					informante.p201 = inP400I.getValor();					
					String codPersoInformanteDelInformante = enaho01AService.findInformanteCap400(informante);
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
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01a_cap_400));		
			
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p400n,txtP400N)); 
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p400i,spnP400I));
		
		GridComponentEnaho g400A = new GridComponentEnaho(this.getActivity(),3);
		g400A.agregarLabelComponent(R.string.campoena01a_cap_400p400a1, altoComponente, 100);
		g400A.agregarLabelComponent(R.string.campoena01a_cap_400p400a2, altoComponente, 100);
		g400A.agregarLabelComponent(R.string.campoena01a_cap_400p400a3, altoComponente, 100);
		g400A.addComponent(txtP400A1);
		g400A.addComponent(txtP400A2);
		g400A.addComponent(txtP400A3);
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p400a,Gravity.START|Gravity.CENTER_VERTICAL,g400A.component()));
				
		LinearLayout ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		} else {
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_fecha400,txtF400));
		}
	}

	@Override
	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		
		if(miembro.correspondeCap400()) {
			hogar = this.getActivityParent().getHogar();
			txtP400N.setValue(miembro.getOrdenNombresApellidos()+" "+miembro.getSexoEdad());			
			List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap400(miembro);			
			inP400I.limpiarItems();
			inP400I.agregar("00", "Omisión de datos");
			inP400I.setMostrarSoloEtiqueta();
			for(Cap200Entity c : lista) {
				if (StringUtil.StringtoInt(miembro.p208a) < 12)  {
					if (StringUtil.StringtoInt(c.p208a) > 17) inP400I.agregar(c.p201, c.getOrdenNombresApellidos()); }
				else inP400I.agregar(c.p201, c.getOrdenNombresApellidos());
			}
			
			cap = enaho01AService.findCap400Entity(miembro);
			if(cap==null) {
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
					String mensaje = hogarService.validarSiHayVisitaIniciada(miembro.conglome,miembro.vivienda,miembro.hogar);
					if(mensaje!=null) {
						getActivityParent().mostrarMensaje(mensaje);
						getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
					}
				}
			}
			entityToFormulario(cap, f);	
			
			if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
				inFecha.setRelevancia(true);
				setearRangosFechas();
				if(cap==null || cap.fecha400==null || cap.fecha400.isEmpty()) {
					Date fecha2 = hogarService.findFechaEntrevista(hogar);
					SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
					Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
					txtFecha.setValue(fecha2);
					txtHora.setValue(hora);
				} else {
					Date fecha2 =DateUtil.StringToDate(cap.fecha400, Configuracion.PATRON_FECHA_CAPITULO);
					txtFecha.setValue(fecha2);	
					txtHora.setValue(fecha2);				}			
			} else {
				inFecha = null; inHora=null;
				if(inFechaCap.isVacio()) {
					//String fechaSistema[] = DateUtil.getFechaHoyString().split("/");
					//inDia.setValor(fechaSistema[0]);
					//inMes.setValor(fechaSistema[1]);
					//inAnho.setValor(fechaSistema[2]);
					
					//Date hoy = new Date();
					Date hoy = hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
					String fechaCap = DateUtil.DateToString(hoy, Configuracion.PATRON_FECHA_CAPITULO);
					inFechaCap.setValor(fechaCap);								
				}
				
				Date f400 = DateUtil.StringToDate(inFechaCap.getValor(), Configuracion.PATRON_FECHA_CAPITULO); 
				txtF400.setValue(DateUtil.DateToString(f400));
				
			} // Modo DIGITADOR.docx			
		}
		else {
			if(!miembro.correspondeCap500()) {
				this.getActivityParent().nextFragment(FragmentoEnaho.C01A_FIN.ordinal());
			}
			else {
				this.getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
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
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		//return f.guardarSinValidar();
		return f.guardar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "1", this);
	}
		
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}
