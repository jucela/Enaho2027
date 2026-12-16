package gob.inei.enaho.fragment.enaho01b;

import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.CAMPOENA01B_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;

public class GobernabilidadFragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB";
	private RegistroImpl rlt;
	
	Formulario f;
	public Hogar hogar;
	
	FechaCapituloInput inFechaCap;
	
	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;
	
	public SpinnerField spnPersona;
	SpinnerFieldInput inPersona;	
	
	TextView tvEntrevista;
	//DateTimeField dtEntrevista;
	//DateTimeInput inEntrevista;
	protected Cap200Entity miembro;
	public Boolean omitirCap1;
	public Boolean iniciarCap;
	public CAMPOENA01B_A a;
	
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
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA01B_A", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				
				String mo_ba = reg.getValorString("MO_BA");
				if(!StringUtil.esVacioONulo(mo_ba)) {
					reg.agregar("COMPLETO", "1");
				}
				else {
					reg.agregar("COMPLETO", null);
					//enaho01BService.guardarOtrosHogar(hogar, "MO_BA", "1", "");  // se coloca 10/07/2024.
				}
				enaho01BService.guardarCap1BA(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inInformante.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,GobernabilidadFragment.this);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,GobernabilidadFragment.this);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new FechaCapituloInput(getActivity(), altoComponente);
			f.agregar("FECHA01B_A", inFechaCap);
		}
		
		
		spnPersona = new SpinnerField(getActivity()).size(altoComponente+20, 600).readOnly();
		inPersona = new SpinnerFieldInput(spnPersona);
		f.agregar("CODPERSO", inPersona);
		
		spnInformante = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		inInformante = new SpinnerFieldInput(spnInformante);
		inInformante.setOmitible(true, "00")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (iniciarCap)
					if (valor.equals("00")) {
						a = enaho01BService.findCap01BAEntity(hogar);
						if (!(a==null)) {
							String mensaje = "Tiene datos en el Módulo de Gobernabilidad. ¿Desea omitir estos datos de todas maneras?";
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
									enaho01BService.eliminarCap01BA(a);
									setOmitirCapitulo(true);
									return true;
								}
								
							});
							d.show();
						} else {
							String mensaje = "¿Desea omitir los datos del Módulo de Gobernabilidad?";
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
									setOmitirCapitulo(true);
									return true;
								}
								
							});
							d.show();
	
						}
					} else 
						setOmitirCapitulo(false);
			}
			
		})
		;
		f.agregar("CODINFOR", inInformante);
		
		rgMotivoOmision = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inMotivoOmision = new RadioGroupOtherFieldInput(rgMotivoOmision)				
		.agregar("1", getResources().getString(R.string.campoena01b_motivoOmision_1))
		.agregarOtro("2",getResources().getString(R.string.campoena01b_motivoOmision_2) ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "MO_BA", "1"); 
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "MO_BA", "1", valor); 
			}
		})
		.setEtiquetaCorta("Motivo de la omisión")
		;		
		f.agregar("MO_BA", inMotivoOmision);
			
				
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_titulo));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10_hint01));
		contenedor.addView(createQuestionSection(R.string.persona,spnPersona));
		contenedor.addView(createQuestionSection(R.string.informante,spnInformante));
		
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(R.string.campoena01b_motivoOmision,rgMotivoOmision));		
		inMotivoOmision.setContenedor(new ContenedorGoneView(ly));
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			contenedor.addView(createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
		} else contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10_fecha, inFechaCap.getDtFecha() ));
		
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p1_hint02));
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
		
		inInformante.limpiarItems();
		inPersona.limpiarItems();
		iniciarCap = false;
		hogar = this.getActivityParent().getHogar();
		CAMPOENA01B_PERSONA sel = enaho01BService.getSeleccionado01B(hogar);
		miembro = enaho01Service.findCap200EntityByID(hogar, sel.codperso);
		getActivityParent().setMiembro(miembro);
		inPersona.setMostrarSoloEtiqueta();
		inPersona.agregar(miembro.p201, miembro.getOrdenNombresApellidos());
		//calcularFechaCap1B();
		//List<Cap200Entity> lista = enaho01Service.findCap200EntityParaEnaho01B(hogar);
		
		inInformante.agregar("00", "Omisión de datos");
		inInformante.setMostrarSoloEtiqueta();
		inInformante.agregar(miembro.p201, miembro.getOrdenNombresApellidos());
		
//		for(Cap200Entity c : lista) {			
//			inInformante.agregar(c.p201,c.getNombresApellidos());
//		}
		setOmitirCapitulo(false);
		CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		if (e==null) { 
			e = new CAMPOENA01B_A(); 
		} else {
			if (e.codinfor!=null && e.codinfor.equals("00")) 
				setOmitirCapitulo(true);			
		}
		e.codperso=miembro.p201;
		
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
			if(e==null || e.fecha01b_a ==null || e.fecha01b_a.isEmpty()) {
				Date fecha2 = hogarService.findFechaEntrevista(hogar);
				String hora = hogarService.findHoraEntrevista(hogar);
				txtFecha.setValue(fecha2);
				inHora.setValor(hora);
			} else {
				Date fecha2 =DateUtil.StringToDate(e.fecha01b_a, Configuracion.PATRON_FECHA_CAPITULO);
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
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {
		Log.d("Valor","Input: "+inInformante.getValor());
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - GOBERNABILIDAD";
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "01", this);
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		if(omitirCap1) 
			return FragmentoEnaho.CORRUPCION.ordinal();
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
