package gob.inei.enaho.fragment.enaho01b;

import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONException;

import android.util.Log;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.CAMPOENA01B_C;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class CorrupcionFragment 
	extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_CORR";
	private RegistroImpl rlt;
	
	Formulario f;
	public Hogar hogar;
	
	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;
	
	public SpinnerField spnPersona;
	SpinnerFieldInput inPersona;	
	
	TextView tvEntrevista;
	FechaCapituloInput inFechaCap;
	//DateTimeField dtEntrevista;
	//DateTimeInput inEntrevista;
	protected Cap200Entity miembro;	
	
	public RadioGroupOtherField rgP0023;
	Input1 inP0023;
	
	GrupoInputImpl g020;
	
	GridFormComponent gf024;
	GridFormComponentInput in024;
	
	public Boolean omitirCap1;
	public Boolean iniciarCap;
	public CAMPOENA01B_B b;
	public CAMPOENA01B_C c;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;	
	
	public RadioGroupOtherField rgMotivoOmision;
	public Input1 inMotivoOmision;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getCuestionarioContext());		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO", "1");
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA01B_C", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
											
				enaho01BService.guardarCap1BC(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inInformante.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		g020 = new GrupoInputImpl(null);
		
		spnPersona = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		inPersona = new SpinnerFieldInput(spnPersona);
		f.agregar("CODPERSO", inPersona);
		
		spnInformante = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		inInformante = new SpinnerFieldInput(spnInformante);
		inInformante.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(valor!=null && (!valor.equals(inPersona.getValor()) || valor.equals("00"))) {
					return "Los datos en este módulo no deben ser referenciales";
				}
				return null;
			}
		})
		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (iniciarCap)
				if (valor.equals("00")) {
					b = enaho01BService.findCap01BBEntity(hogar);
					c = enaho01BService.findCap01BCEntity(hogar);
					if (!(b==null)) {
						String mensaje = "Tiene datos en el Módulo de Corrupción y Percepción del Hogar. ¿Desea omitir estos datos de todas maneras?";
			    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setMensaje(mensaje);
						d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							@Override
							public void onCerrar() throws Exception {
							}
							
							@Override
							public void onCancelar() throws Exception {
								inInformante.setValor("");
							}
							@Override
							public boolean onAceptar() throws Exception {									
								enaho01BService.eliminarCap01BB(b);
								enaho01BService.eliminarCap01BC(c);								
								setOmitirCapitulo(true);
								inP0023.setRelevancia(false);
								return true;
							}
							
						});
						d.show();
					} else {
						String mensaje = "¿Desea omitir los datos del Módulo de Corrupción y Percepción del Hogar?";
			    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setMensaje(mensaje);
						d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							@Override
							public void onCerrar() throws Exception {
							}
							
							@Override
							public void onCancelar() throws Exception {
								inInformante.setValor("");
								inP0023.setRelevancia(false);
								in024.setRelevancia(false);
							}
							
							@Override
							public boolean onAceptar() throws Exception {
								inP0023.setRelevancia(false);
								in024.setRelevancia(false);
								setOmitirCapitulo(true);
								return true;
							}
							
						});
						d.show();

					}
				} else {
					setOmitirCapitulo(false);
					inP0023.setRelevancia(true);
					in024.setRelevancia(true);
				}
			}
			
		})
		;

		
		inInformante.setOmitible(true, "00");
		f.agregar("CODINFOR", inInformante);
			
		/*
		dtEntrevista = new DateTimeField(getActivity(), TIPO_DIALOGO.FECHA).size(altoComponente, 300).readOnly();
		inEntrevista = new DateTimeFieldInput(dtEntrevista)
		.setNombreDia("DIA").setNombreMes("MES").setNombreAnho("AÑO")
		;
		f.agregar(inEntrevista);
		*/
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,CorrupcionFragment.this);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,CorrupcionFragment.this);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new FechaCapituloInput(getActivity(), altoComponente);
			f.agregar("FECHA01B_C",inFechaCap);
		}
		
		rgP0023 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_20p23_1,R.string.campoena01b_cap_20p23_2,R.string.campoena01b_cap_20p23_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0023 = new RadioGroupOtherFieldInput(rgP0023);
		g020.agregar(inP0023);
		f.agregar("P23_1", inP0023);
		
		gf024 = new GridFormComponent(this, altoComponente,550,null);
		gf024.setAnchoRadioGroup(270);
		in024 = new GridFormComponentInput(gf024);
		in024.agregar("1", R.string.campoena01b_cap_10p24_1,"P24_1");
		in024.agregar("2", R.string.campoena01b_cap_10p24_2,"P24_2");
		in024.agregar("3", R.string.campoena01b_cap_10p24_3,"P24_3");
		in024.agregar("4", R.string.campoena01b_cap_10p24_4,"P24_4");
		in024.agregar("5", R.string.campoena01b_cap_10p24_5,"P24_5");
		in024.agregar("6", R.string.campoena01b_cap_10p24_6,"P24_6");
		in024.agregar("7", R.string.campoena01b_cap_10p24_7,"P24_7");
		in024.agregar("8", R.string.campoena01b_cap_10p24_8,"P24_8");		
		in024.agregar("9", R.string.campoena01b_cap_10p24_9,"P24_9");		
		in024.agregarOtro("10", R.string.campoena01b_cap_10p24_10,"P24_10",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P24", "10");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P24", "10", valor);
			}
		});
		
		in024.agregarOtro("11", R.string.campoena01b_cap_10p24_11,"P24_11",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P24", "11");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P24", "11", valor);
			}
		});
		gf024.setRequerido(true);
		f.agregar(in024);
		
		rgMotivoOmision = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inMotivoOmision = new RadioGroupOtherFieldInput(rgMotivoOmision)
		
		.agregar("1", getResources().getString(R.string.campoena01b_motivoOmision_1))
		.agregarOtro("2",getResources().getString(R.string.campoena01b_motivoOmision_2) ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "MO_BC", "1"); 
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "MO_BC", "1", valor); 
			}
		})
		.setEtiquetaCorta("Motivo de la omisión")
		;		
		f.agregar("MO_BC", inMotivoOmision);
		
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		hogar = this.getActivityParent().getHogar();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), hogar)) {
			contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_30));
		}
		else {
			contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_20));
		}
		
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_20_hint));
		contenedor.addView(createQuestionSection(R.string.persona,spnPersona));
		contenedor.addView(createQuestionSection(R.string.informante,spnInformante));
		
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(R.string.campoena01b_motivoOmision,rgMotivoOmision));		
		inMotivoOmision.setContenedor(new ContenedorGoneView(ly));
		
		LinearLayout ly23;
		LinearLayout ly24;
		LinearLayout lyAcceso;
		contenedor.addView(ly23 = createQuestionSection(R.string.campoena01b_cap_20p23,Gravity.START|Gravity.CENTER_VERTICAL, rgP0023));		
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_acceso);		
		contenedor.addView((lyAcceso = createQuestionSection(lblSubTitulo)));
		contenedor.addView(ly24 = createQuestionSection(R.string.campoena01b_cap_20p24,Gravity.START|Gravity.CENTER_VERTICAL, gf024.component()));
		inP0023.setContenedor(new ContenedorGoneView(lyAcceso,ly23,ly24));
		
		ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
		
	}
	
//	@Override
//	public boolean preCargarDatos(boolean adelantar) throws Exception {
//		hogar = this.getActivityParent().getHogar();
//		if(EnahoUtil.aplicarCuestionarioReducido(this.parent,hogar)) {
//			if(adelantar)
//				getActivityParent().avanzar();
//			else
//				getActivityParent().retroceder();
//			return false;
//		}
//		return super.preCargarDatos(adelantar);
//	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		iniciarCap = false;
		inInformante.limpiarItems();
		inPersona.limpiarItems();
		hogar = this.getActivityParent().getHogar();
		
		List<Cap200Entity> lista = enaho01Service.findCap200EntityParaEnaho01BJefeConyuge(hogar);
		
		inInformante.agregar("00", "Omisión de datos");
		inInformante.setMostrarSoloEtiqueta();
		inPersona.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inPersona.agregar(c.p201,c.getOrdenNombresApellidos());
			inInformante.agregar(c.p201,c.getOrdenNombresApellidos());
		}
		setOmitirCapitulo(false);
		CAMPOENA01B_C e = enaho01BService.findCap01BCEntity(hogar);
		if (e==null) e = new CAMPOENA01B_C();
		else 
			if (e.codinfor!=null && e.codinfor.equals("00")) {
				setOmitirCapitulo(true);
				inP0023.setRelevancia(false);
		}
		
		/*
		if (e==null || e.NoTieneFechaCap1B()) {
			Calendar fecha = Calendar.getInstance();
			e.año=String.valueOf(fecha.get(Calendar.YEAR));
			e.mes=String.valueOf(fecha.get(Calendar.MONTH)+1);
			e.dia=String.valueOf(fecha.get(Calendar.DAY_OF_MONTH));			
		}
		*/		
		entityToFormulario(e, f);
		
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			if(e==null || e.fecha01b_c ==null || e.fecha01b_c.isEmpty()) {
				Date fecha2 = hogarService.findFechaEntrevista(hogar);
				String hora = hogarService.findHoraEntrevista(hogar);
				txtFecha.setValue(fecha2);
				inHora.setValor(hora);
			} else {
				Date fecha2 =DateUtil.StringToDate(e.fecha01b_c, Configuracion.PATRON_FECHA_CAPITULO);
				//Date fecha2 = hogarService.findFechaEntrevista(hogar);
				Calendar fechaTemp = Calendar.getInstance();
				fechaTemp.setTime(fecha2);
				txtFecha.setValue(fecha2);				
				inHora.setValor(fechaTemp.get(Calendar.HOUR_OF_DAY) + ":" + fechaTemp.get(Calendar.MINUTE));
			}			
		} else {
			inFecha = null; inHora=null;
			inFechaCap.actualizarValor(new FechaReferenciaListener() {				
				@Override
				public Date getFechaReferencia() throws Exception {					
					return hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
				}
			});
		} // Modo DIGITADOR.docx
				
		iniciarCap = true;
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			inP0023.setRelevanciaFija(false);
			gf024.setRelevanciaFija(false);
			in024.setRelevanciaFija(false);
		}
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {
		
		Log.d("Valor","Input: "+inInformante.getValor());
		
		//if (inMotivoOmision.isVacio())  {   							 // se coloca 10/07/2024 Observacion Adam.
		//	enaho01BService.guardarOtrosHogar(hogar, "MO_BC", "1", "");  // se coloca 10/07/2024 Observacion Adam.
		//}																 // se coloca 10/07/2024 Observacion Adam.
		
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CORRUPCION";
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "02", this);
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		if(omitirCap1) 
			return FragmentoEnaho.C01B_CARATULA.ordinal();
		return super.getPaginaSiguiente();
	}


	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setOmitirCapitulo(boolean omitir) {
		this.omitirCap1 = omitir;
		inMotivoOmision.setRelevancia(omitir);
	}
}
