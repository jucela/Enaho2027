
package gob.inei.enaho.controller;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.FragmentFormWithoutXML;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.diagnostico.DiagnosticoEstado;
import gob.inei.enaho.diagnostico.DiagnosticoLogger;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.LatitudLongitudEnaho;
import gob.inei.enaho.dnce.components.widgets.QuestionSection;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.FragmentFormEnaho;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.AbstractVisitaEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.AdvertenciaListener;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;


public abstract class AbstractVisitaController<V extends AbstractVisitaEntity>  
implements OnGuardarRegistroListener 
{
		
	private final TableComponentEnaho1 tabla;	
	private final FragmentFormEnaho fragmento;	
	
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	private final PersonalService personalService = AppContext.getServices().getPersonalService();
//	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	//private Hogar hogar;
	
	private DateTimeField txtFecha;
	private DateTimeField txtHoraIni;
	private DateTimeField txtHoraFin;
	
	private Input1 inFecha;
	private Input1 inHoraIni;
	private Input1 inHoraFin;
	
	private RadioGroupOtherFieldInput inResultado;
	private SpinnerFieldInput inLugar;
			
	private LatitudLongitudEnaho gps;
	private TextFieldInput inLatitud;
	private TextFieldInput inLongitud;
	ButtonComponent btnIniciarVisita;
	ButtonComponent btnTerminarVisita;
	public boolean esSupervisor = false;
	
	public String resultado;
	
	public static enum TIPO {INICIAR, MODIFICAR, TERMINAR};
	//private static final String SERVICE_URL_GPS_UPLOAD = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/ubicacionGpsUsuario";
	//private static final String SERVICE_URL_GPS_UPLOAD = "http://172.16.152.15:8083/EnahoWeb/webresources/files/ubicacionGpsUsuario";
	
	public TextView tvSubresultado;
	public SpinnerFieldInput inSubresultado;
	public Input1 inOtroSubresultado;
	
	public AbstractVisitaController(FragmentFormEnaho fragmento) {
		this.fragmento = fragmento;
		this.tabla = (TableComponentEnaho1) 
				(new TableComponentEnaho1(fragmento.getActivity(), fragmento,false).size(400, 1500)
				);
	}
	
	public void buscar() throws Exception {		
		tabla.setData(findVisitasByHogar(getHogar()));
		fragmento.registerForContextMenu(tabla.getListView());
	}
	
	protected abstract List<V> findVisitasByHogar(Hogar h) throws SQLException;
	
	public LinearLayout crearVista() {
		
		tabla.addHeaderProperty(R.string.ve_N, 0.5f, "visita_orden");
		tabla.addHeaderProperty(R.string.ve_fecha, 1f, "fecha_entre");
		tabla.addHeaderProperty(R.string.ve_hini, 1f, "horaini_entre");
		tabla.addHeaderProperty(R.string.ve_hfin, 1f, "horafin_entre");
		tabla.addHeaderProperty(R.string.ve_res, 1.2f, "resultado");
		crearColumnasAdicionales(tabla);
		tabla.addHeaderProperty(R.string.ve_latitud, 1f, "latitud_gps");
		tabla.addHeaderProperty(R.string.ve_longitud, 1f, "longitud_gps");
		
		btnIniciarVisita = new ButtonComponent(fragmento.getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.iniciar).size(200, 60);				
		
		btnTerminarVisita = new ButtonComponent(fragmento.getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.cerrar).size(200, 60);
		
		btnIniciarVisita.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				if (validaConexion()) iniciar();
			}
			
		});
		
		btnTerminarVisita.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					EnahoUtil.verificarGpsActivado(fragmento.getActivity());					
					
					if (validaConexion()) {
						CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)fragmento.getActivity());
						Hogar hogar = a.getHogar();
						
						V vis = findUltimaVisitaActivaByHogar(hogar);
						
						if (AppContext.geModoLogueo(fragmento.getActivity())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) { // Modo DIGITADOR.docx
							if(vis==null || vis.horafin_entre!=null) {
								fragmento.getCuestionarioContext().mostrarMensaje("Antes debe iniciar una "+getSustantivo());
							}
							else {
								verEditar(vis,TIPO.TERMINAR);
							}
//							else if(vis.isHoyFechaEntrevista() || vis.isHoyMañanaDeFechaEntrevista()) {
//								//verEditar(vis,false,false);
//								verEditar(vis,TIPO.TERMINAR);							
//							}
//							else {
//								fragmento.getCuestionarioContext().mostrarMensaje("No puede cerrar una entrevista el dia siguiente o posterior");
//							}
						}
						else {
							verEditar(vis,TIPO.TERMINAR);
						}
					}
				}
				catch(Exception e) {
					fragmento.getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		LinearLayout lyVisitas = new QuestionSection(fragmento.getActivity(),0, Gravity.CENTER, LinearLayout.HORIZONTAL,
				btnIniciarVisita, btnTerminarVisita);
		
		return new QuestionSection(fragmento.getActivity(),getEtiqueta(),tabla.getTableView(),lyVisitas);
	}
	
	public Hogar getHogar() {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)fragmento.getActivity());
		return a.getHogar();
	}
	
	public void iniciar() {
		try {
			Hogar hogar = getHogar();			
			V uv = findUltimaVisitaActivasInactivasByHogar(hogar);
			V uv2 = findUltimaVisitaActivaByHogar(hogar);
			
			String x = "UV1 -> " + (uv == null ? "NULL" : "VISITA="+uv.visita+", ORDEN="+uv.visita_orden);
			String y = "UV2 -> " + (uv2 == null ? "NULL" : "VISITA="+uv2.visita+", ORDEN="+uv2.visita_orden);
			DiagnosticoEstado.setPantalla("AbstractVisitaController");
			DiagnosticoLogger.info("VISITA","Iniciar(Entrada)->:"+x+"|"+y);	
			Log.e("VISITA","Iniciar(Entrada)->:"+x+"|"+y);
			
			String msj = null;
			try {
				EnahoUtil.verificarGpsActivado(fragmento.getActivity());
			}
			catch(Exception e) {
				msj = e.getMessage();
			}
			
			if(msj!=null) {
				fragmento.getCuestionarioContext().mostrarMensaje(msj);
			}
			else if(uv2!=null && uv2.horafin_entre==null) {
				fragmento.getCuestionarioContext().mostrarMensaje("Antes presione el botón cerrar, para terminar la última visita de la "+getSustantivo());
			}
			//SistemaEntrevistas -INCONVENIENTES EN LA VERIFICACIÓN EN TABLET v2: Se agregó !esSupervisor
			else if(hogar.getResultadoFinal()!=null && !esSupervisor && hogar.getResultadoFinal()==5) {
				fragmento.getCuestionarioContext().mostrarMensaje("Si la vivienda está desocupada no puede iniciar otra visita");
			}
			else {
				V vis = newBean();
				vis.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				vis.vivienda = hogar.getVivienda().getCodigo();
				vis.hogar = hogar.getCodigoString();			
				vis.activo = 1;
				
				if(uv==null ) {	// NO HAY VISITAS										
					vis.visita = new BigDecimal(1);
					vis.visita_orden = new BigDecimal(1);
				}				
				else {//HAY VISITAS
				    if (uv.visita == null || uv.visita.intValueExact() <= 0) {				    	
				    	DiagnosticoLogger.info("VISITA_ERROR","Iniciar(Salida +1)->Hay Visitas,pero visita=null o vivista<=0");
				        Log.e("VISITA_ERROR","Iniciar(Salida +1)->Hay Visitas,pero visita=null o vivista<=0");
				        fragmento.getCuestionarioContext().mostrarMensaje("No se puede iniciar visita, vuelva a iniciar sesi n.");
				        return;
				    }
				    
					vis.visita = new BigDecimal(uv.visita.intValueExact()+1);					
					
					if(uv2==null) {
				    	DiagnosticoLogger.info("VISITA_ERROR","Iniciar(Salida +1)->Hay Visitas,pero UV2=NULL");
			        	Log.e("VISITA_ERROR","Iniciar(Salida +1)->Hay Visitas,pero UV2=NULL");
						vis.visita_orden = new BigDecimal(1);
					}else {
				        if (uv2.visita_orden == null || uv2.visita_orden.intValueExact() <= 0) {
				        	DiagnosticoLogger.info("VISITA","Iniciar()->Hay Visitas,pero visita_orden=null o visita_orden<=0");
				            Log.e("VISITA_ERROR","Iniciar()->Hay Visitas,pero visita_orden=null o visita_orden<=0");
				            fragmento.getCuestionarioContext().mostrarMensaje("No se pudo iniciar visita, vuelva a iniciar sesi n.");
				            return;
				        }
						vis.visita_orden = new BigDecimal(uv2.visita_orden.intValueExact()+1);					    
					}
					DiagnosticoLogger.info("VISITA","Iniciar(Salida +1)->:"+"VISITA="+vis.visita+", ORDEN="+vis.visita_orden);
					Log.e("VISITA","Iniciar(Salida +1)->:"+"VISITA="+vis.visita+", ORDEN="+vis.visita_orden);
				}
				
				if (AppContext.geModoLogueo(fragmento.getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
					Date fecha = hogarService.findFechaEntrevistaAnterior(hogar);
					String hora = hogarService.findHoraEntrevistaPrimera(hogar); 
					if (hora==null) vis.horaini_entre = DateUtil.getHoyString(DateUtil.dateFormatHora);
					else vis.horaini_entre = hora;
					vis.fecha_entre = DateUtil.DateToString(fecha, "dd/MM/yyyy");
				} else {
					vis.fecha_entre = DateUtil.getHoyString(DateUtil.dateFormatFecha); 
					vis.horaini_entre = DateUtil.getHoyString(DateUtil.dateFormatHora);
				}		
				
				verEditar(vis,TIPO.INICIAR); //modificar
			}
		}
		catch(Exception e) { 
			fragmento.getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	protected abstract String getSustantivo();
	
	protected abstract int getEtiqueta();

	protected abstract V findUltimaVisitaActivaByHogar(Hogar hogar) throws SQLException;
	
	protected abstract V findUltimaVisitaActivasInactivasByHogar(Hogar hogar) throws SQLException;

	protected abstract void crearColumnasAdicionales(TableComponentEnaho1 tabla);
	
	protected abstract void inicializarBotones();
	
	public TableComponentEnaho1 getTabla() {
		return tabla;
	}
	
	//GUARDAR
	@Override
	public void onGuardar(RegistroImpl reg) throws Exception {
		guardar(reg);
		buscar();		
	}
	
	protected abstract void guardar(RegistroImpl reg) throws Exception;
	
	public final void verModificar(V v) throws Exception {	
		verEditar(v,TIPO.MODIFICAR);
	}
	
	protected void postVerEditar(TIPO tipo) throws Exception {
		
	}
	
	private void verEditar(final V vis,final TIPO tipo) throws Exception {
		CuestionarioContext cuestionarioContext = fragmento.getCuestionarioContext();
		

		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(fragmento.getActivity(),cuestionarioContext);		
		
		final Formulario form = new Formulario(fragmento.getCuestionarioContext());
		form.setOnGuardarListener(this);
		
		int nVisita = vis.visita.intValueExact();
		int nVisita_orden = vis.visita_orden.intValueExact();
		form.agregar("CONGLOME", vis.conglome);
		form.agregar("VIVIENDA", vis.vivienda);
		form.agregar("HOGAR", vis.hogar);
		form.agregar("VISITA", ""+nVisita);
		form.agregar("ACTIVO", ""+(vis.activo == null ? "1" : vis.activo));
		form.agregar("VISITA_ORDEN", ""+nVisita_orden);
		form.agregar("MODO", ""+AppContext.geModoLogueo(fragmento.getActivity()).getCodigo());
		
		int altoComponente = fragmento.getAltoComponente();
		
		String usuario = AppContext.getNombreUsuarioLogueado();
		PersonalEntity persona = personalService.findByUsuario(usuario);
		//Log.d("resultado", "resultado:"+vis.resultado);
		
		
		if(Preferencias.getSubsistema(fragmento.getActivity())!=SubsistemaSistemaEntrevistas.SUPERVISION) {			
			if (StringUtil.esVacioONulo(vis.dni_enc)) 
				form.agregar("DNI_ENC", persona.dni.trim());
		}		
		
		//if (AppContext.geModoLogueo()==ModoLogueoSistemaEntrevistas.DIGITADOR) form.agregar("MODO", "2");
		//	else form.agregar("MODO", "1");
		
		d.setTitle(getTitulo(nVisita_orden));
		
				
		GridComponentEnaho gridFecha_HoraIni = new GridComponentEnaho(fragmento.getActivity(),2);
		
		
		if (AppContext.geModoLogueo(fragmento.getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);		
			txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,getFragmento(),false);
			txtFecha.setSize(altoComponente, 200);
			gridFecha_HoraIni.agregarLabelComponent(R.string.horaInicio, altoComponente, 200);
			txtHoraIni = gridFecha_HoraIni.agregarTimeField(altoComponente,getFragmento(),false);
			txtHoraIni.setSize(altoComponente, 200);
			
			gridFecha_HoraIni.agregarLabelComponent(R.string.horaTermino, altoComponente, 200);
			txtHoraFin = gridFecha_HoraIni.agregarTimeField(altoComponente,getFragmento(),false);
			txtHoraFin.setSize(altoComponente, 200);
			inFecha = new DateTimeFieldInput(txtFecha);
			inHoraIni =  new DateTimeFieldInput(txtHoraIni);
			inHoraFin = new DateTimeFieldInput(txtHoraFin);
			form.agregar("HORAFIN_ENTRE", inHoraFin);
			
			inHoraFin.addRestriccion(new Restriccion1() {				
				@SuppressLint("SimpleDateFormat")
				@Override
				public String validar(String valor) throws Exception {					
					SimpleDateFormat f = new SimpleDateFormat("HH:mm");
					Date dIni = f.parse(inHoraIni.getValor());
					long inicio = dIni.getTime();
					Date dFin = f.parse(valor);
					long fin = dFin.getTime();
					String horaIni_actual = inHoraIni.getValor();
					String msj = "La Hora Termino debe ser por lo menos un minuto después de Hora Inicio ("+horaIni_actual+"). Cancele y vuelva a entrar, luego de pasado un minuto.";					
					if (inicio==fin)
						return msj;				
					return null;
				}
			});
			
		} else {
			gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);		
			TextField txtFecha = gridFecha_HoraIni.agregarTextField(altoComponente, 200).readOnly();
			gridFecha_HoraIni.agregarLabelComponent(R.string.horaInicio, altoComponente, 200);
			TextField txtHoraIni = gridFecha_HoraIni.agregarTextField(altoComponente, 200).readOnly();
			inFecha = new TextFieldInput(txtFecha);
			inHoraIni =  new TextFieldInput(txtHoraIni); //Modo DIGITADOR.docx
		}
		
		form.agregar("FECHA_ENTRE", inFecha);		
		form.agregar("HORAINI_ENTRE", inHoraIni);
		
		
		gps = null;
		if(tipo==TIPO.INICIAR || tipo==TIPO.MODIFICAR) {		
			gps = new LatitudLongitudEnaho(fragmento.getActivity());
						
			form.agregar("LATITUD_GPS", inLatitud = new TextFieldInput(gps.getTxtLatitud()));
			form.agregar("LONGITUD_GPS", inLongitud = new TextFieldInput(gps.getTxtLongitud()));					
		}
		
		
		gridFecha_HoraIni.component();
		if(gps!=null)
			d.getLayout().addView(new QuestionSection(fragmento.getActivity(), gridFecha_HoraIni,gps));
		else
			d.getLayout().addView(new QuestionSection(fragmento.getActivity(), gridFecha_HoraIni));
		
		if(tipo==TIPO.INICIAR) {
			inHoraIni.addRestriccion(new Restriccion1() {
				@SuppressLint("SimpleDateFormat")
				@Override
				public String validar(String valor) throws Exception {
					String fecha_actual = inFecha.getValor();					
					String horaIni_actual = valor;
					String fecha_horaIni_actual = fecha_actual+" "+horaIni_actual;
					
					String formato = "dd/MM/yyyy HH:mm";
					Date date_ini_actual = DateUtil.StringToDate(fecha_horaIni_actual, formato);
					V vis = findUltimaVisitaActivaByHogar(getHogar());
					if(vis!=null && vis.horafin_entre!=null) {
						String fecha_anterior = vis.fecha_entre;
						String horaFin_anterior = vis.horafin_entre;
						String fecha_horaFin_anterior = fecha_anterior+" "+horaFin_anterior;
						Date dateFin_anterior = DateUtil.StringToDate(fecha_horaFin_anterior, formato);
						if(date_ini_actual.compareTo(dateFin_anterior)<=0)
							return "La hora inicial ("+horaIni_actual+") de la visita actual no puede ser menor o igual a la hora final ("+horaFin_anterior+") de la visita anterior";
					}
					return null;
				}
			});		
		}
						
		agregarComponentesAlInicio(tipo,d,form,vis);
				
		if(tipo==TIPO.INICIAR || tipo==TIPO.MODIFICAR || tipo==TIPO.TERMINAR) {
			//final SpinnerFieldInput inLugar;
			
			if(Configuracion.FUNCIONALIDAD_LUGAR_ENTREVISTA) {
				//Deshabilitado el 29/09/2016 por indicación de Yamilé Patiño
				
				SpinnerField spnLugar = new SpinnerField(fragmento.getActivity()).size(altoComponente+20, 450);	 
				
				inLugar =  new SpinnerFieldInput(spnLugar);
				inLugar
				.agregar("", "--Seleccione Lugar--")
				.agregar("1", "La Vivienda")
				.agregar("2", "Centro de Trabajo")
				.agregar("3", "Entrevista por teléfono")
				.agregar("4", "Vivienda de familiar/amigo")
				.agregar("5", "En la calle/feria/mercado/parque")
				.agregar("6", "Vivienda secundaria")
				.agregarOtro("98", "Otro",new Input1Listener() {
					
					@Override
					public String onSetValor() throws Exception {
						return hogarService.findLugarOtroByVisita(vis);
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						
						if(vis instanceof VisitaEncuestadorEntity)
							hogarService.actualizarVisitaLugarOtro((VisitaEncuestadorEntity)vis, valor);
						if(vis instanceof VisitaSupervisorEntity)
							hogarService.actualizarVisitaLugarOtro((VisitaSupervisorEntity)vis, valor);						
					}
				})
				.setOnCambioValorListener(new OnCambioValor1Listener() {
					
					@Override
					public void onCambioValor(String valor) throws Exception {
//						if(tipo==TIPO.MODIFICAR) {
							onActualizarSubresultado(vis);
//						}
					}
				})
				//Comentado porque Adam Carhuas dijo la Sra Nancy pidió que se capturen las coordenadas en entrevista telefónica 
				/*
				.addAdvertencia(new Restriccion1() {
					
					@Override
					public String validar(String valor) throws Exception {						
						if("3".equals(valor) 
								&& vis!=null && !(
										LatitudLongitudEnaho.MISSING.equals(vis.latitud_gps) 
										&& LatitudLongitudEnaho.MISSING.equals(vis.longitud_gps)
								)
							)
							return "Desea omitir las coordenadas GPS?";
						return null;
					}
				},new AdvertenciaListener() {
					
					@Override
					public void onAceptarAdvertencia() throws Exception {

						form.agregar("LATITUD_GPS", LatitudLongitudEnaho.MISSING);
						form.agregar("LONGITUD_GPS", LatitudLongitudEnaho.MISSING);
					}
				})
				*/
				;
				form.agregar("LUGAR",inLugar);
				
				TextField texto = inLugar.getTxtOTRO();
				texto.size(altoComponente, 450);
				d.getLayout().addView(new QuestionSection(fragmento.getActivity(), R.string.lugarEntrevista, spnLugar,texto));
							
			}
		}
		
		//final RadioGroupOtherFieldInput inResultado;
		if(tipo==TIPO.TERMINAR || tipo==TIPO.MODIFICAR) {
			
			if(Preferencias.getSubsistema(getFragmento().getActivity())!=SubsistemaSistemaEntrevistas.SUPERVISION) {
				CheckBoxField cbRecuperacion = new CheckBoxField(fragmento.getActivity())
				.size(altoComponente, 450);
				cbRecuperacion.setTag("1:0");
				cbRecuperacion.setText("Es recuperación?");
				d.getLayout().addView(cbRecuperacion);
				form.agregar("RECUPERACION",new CheckBoxFieldInput(cbRecuperacion));
			}
			
			RadioGroupOtherField rg = EnahoUtil.getRadioGroupOtherField(fragmento.getActivity(), altoComponente);
			d.getLayout().addView(new QuestionSection(fragmento.getActivity(), R.string.resultado, rg));
			
			inResultado = new RadioGroupOtherFieldInput(rg);
			inResultado.agregar("1", "Completa");
			inResultado.agregar("2", "Incompleta");
			inResultado.agregar("3", "Rechazo");
			inResultado.agregar("4", "Ausente");
			inResultado.agregar("5", "Vivienda desocupada");
			inResultado.agregar("6", "No se inició la entrevista");
			if(EnahoUtil.aplicarCuestionarioCovid(fragmento.getActivity(), vis.conglome,vis.vivienda)) {	
				inResultado.agregar("7", "Otro");
			}
			else {
				inResultado.agregarOtro("7", "Otro","OTRO_ESPECIFIQUE");
			}
			inResultado.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					HogarEntity he = hogarService.findHogarEntityByHogar(getHogar());
					int r0 = StringUtil.StringtoInt(he.resfin);
					int r1 = StringUtil.StringtoInt(valor);
					
					CuestionarioFragmentActivity c = fragmento.getActivityParent();
					c.setResultado(valor);					
					switch(r0) {
					case 2:
						if(r1==6)
							return "Si ya declaró una visita como incompleta, ya no puede ingresar el resultado con código 6 (No se inició la entrevista)";
						break;
					}					
					return null;
				}
			});
						
			procesarResultado(inResultado);
			
			form.agregar("RESULTADO",inResultado);
			
			if(EnahoUtil.aplicarCuestionarioCovid(fragmento.getActivity(), vis.conglome,vis.vivienda)) {	
				
				SpinnerField spnSubresultado = new SpinnerField(fragmento.getActivity()).size(2*altoComponente+20, 550);
				inSubresultado =  new SpinnerFieldInput(spnSubresultado);						
				//inSubresultado = (SpinnerFieldInput) new SpinnerFieldInput(spnSubresultado, true);				
				TextField txtOtroSubresultado = new TextField(fragmento.getActivity()).size(altoComponente+20, 550);
				inOtroSubresultado = new TextFieldInput(txtOtroSubresultado);
				
				
				
				inResultado.setOnCambioValorAlternoListener(new OnCambioValor1Listener() {
					
					boolean primeraVez = true;
					
					@Override
					public void onCambioValor(String valor) throws Exception {												
						onActualizarSubresultado(vis);						
						if(!primeraVez) {
							inSubresultado.getView().setFocusableInTouchMode(true);
							inSubresultado.getView().setFocusable(true);
							inSubresultado.getView().requestFocus();
						}
						primeraVez = false;
					}					
				});
																
				form.agregar("SUBRESULTADO",inSubresultado);
				
				form.agregar("OTRO_ESPECIFIQUE",inOtroSubresultado);
				
				LinearLayout ly;
				d.getLayout().addView(ly=new QuestionSection(fragmento.getActivity(), R.string.subresultado, spnSubresultado,txtOtroSubresultado));
				inSubresultado.setContenedor(new ContenedorGoneView(ly));
				inOtroSubresultado.setContenedor(new ContenedorGoneView(txtOtroSubresultado));
				tvSubresultado = (TextView) ly.getChildAt(0);
				
				inSubresultado.setRelevancia(false);
				inOtroSubresultado.setRelevancia(false);
			}
		}
		
		if (AppContext.geModoLogueo(fragmento.getActivity())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) { //Modo DIGITADOR.docx
			if(tipo==TIPO.TERMINAR) {			
				gridFecha_HoraIni.agregarLabelComponent(R.string.horaTermino, altoComponente, 200);
				TextField txtHoraFin = gridFecha_HoraIni.agregarTextField(altoComponente, 200).readOnly();
											
				inHoraFin = new TextFieldInput(txtHoraFin);
								
				Date hoy = DateUtil.getHoy();
				Date fechaLimite = vis.getFechaLimite();//Dia siguiente a la 1am
				Date fechaCierreValido = null;				
//				form.agregar("CIERRE_AUTOMATICO",(String)null);
				
				if(hoy.compareTo(fechaLimite)<=0) {
					fechaCierreValido = hoy;
				}
				else {					
					//if(vis instanceof VisitaEncuestadorEntity) {
						//VisitaEncuestadorEntity ve = ((VisitaEncuestadorEntity)vis);						
						if(StringUtil.esVacioONulo(vis.horafin_entre)) {							
							Date fechaCierreAutomatico = hogarService.getFechaCierreAutomatico(vis.conglome, vis.vivienda, vis.hogar, vis.visita.toString());
							//Date fechaCierreAutomatico = ve.getFechaHoraCierreAutomatico();
							fechaCierreValido = fechaCierreAutomatico;
							form.agregar("CIERRE_AUTOMATICO","1");
						}
					//}
				}
				
				if(fechaCierreValido!=null) {													
					//String horaFin = DateUtil.getHoyString(DateUtil.dateFormatHora);
					String horaFin = DateUtil.dateFormatHora.format(fechaCierreValido);
					txtHoraFin.setValue(horaFin);
		//			if(vis.horafin_entre==null || vis.horafin_entre.isEmpty())
		//				vis.horafin_entre = horaFin;
				}				
				
				inHoraFin.addRestriccion(new Restriccion1() {				
					@Override
					public String validar(String valor) throws Exception {
						String horaIni_actual = inHoraIni.getValor();
						String horaFin_actual = valor;
						if(horaIni_actual.equals(horaFin_actual))
							return "La Hora Termino debe ser por lo menos un minuto después de Hora Inicio ("+horaIni_actual+"). Cancele y vuelva a entrar, luego de pasado un minuto.";
						return null;
					}
				});
				
				form.agregar("HORAFIN_ENTRE", inHoraFin);
			}
		}
		agregarComponentesAlFinal(tipo,d,form);		
				
		form.setRequeridoInicial(true);
		
		//@Comentado por Ramon, a pedido de Adam Carhuas, 23/01/2017
		//if(vis.lugar==null)
		//	vis.lugar = 1;
		
		fragmento.entityToFormulario(vis, form);
		
		if(Configuracion.FUNCIONALIDAD_LUGAR_ENTREVISTA) {
			inLugar.setSoloLectura(tipo==TIPO.TERMINAR && !inLugar.isVacio());
		}
		
		if (AppContext.geModoLogueo(fragmento.getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			txtFecha.setValue(DateUtil.StringToDate(vis.fecha_entre, "dd/MM/yyyy")); 
			txtHoraIni.setValue(DateUtil.StringToDate(vis.horaini_entre, "HH:mm"));
			if (vis.horafin_entre!=null) txtHoraFin.setValue(DateUtil.StringToDate(vis.horafin_entre, "HH:mm"));
		} //Modo DIGITADOR.docx
		
		d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
			
			@Override
			public void onCerrar() throws Exception {
				
			}
			
			@Override
			public void onCancelar() throws Exception {
				
			}
			
			@Override
			public boolean onAceptar() throws Exception {
				
				if(tipo == TIPO.TERMINAR) {
					String horaFin = inHoraFin.getValor(); 
					if(StringUtil.esVacioONulo(horaFin)) {
						CuestionarioFragmentActivity c = fragmento.getActivityParent();
						c.mostrarMensaje("No puede cerrar una entrevista el dia siguiente o posterior");
						return false;
					}
					
					//CAMPO CALCULADO justo antes de guardar			
					form.agregar("DIAFIN_ENTRE",""+VisitaEncuestadorEntity.calcularDiaFinEntre(inHoraIni.getValor(),horaFin));
					
				}
				
				long inicioGuardar = System.currentTimeMillis();
				boolean guardado = form.guardar();
				long tiempoGuardar = System.currentTimeMillis() - inicioGuardar;
				String operacion = "";
			
				if (tipo == TIPO.INICIAR) {
				    operacion = "INICIAR";
				} else if (tipo == TIPO.TERMINAR) {
					    operacion = "TERMINAR";
				} else {
					    operacion = "MODIFICAR";
				}
				DiagnosticoEstado.setPantalla("AbstractVisitaController");
				DiagnosticoLogger.info("VISITA",operacion + " - form.guardar() demoró "+ tiempoGuardar + " ms");
				
				if(guardado) {
					//String anho = AppContext.getServices().getSegmentacionService().getAnhoConglomerado(vis.conglome);
					String anho = ""+Configuracion.nANHO;
					if(tipo == TIPO.INICIAR) {
						CuestionarioFragmentActivity c = fragmento.getActivityParent();
						c.setConglomeGps(vis.conglome);
						c.setViviendaGps(vis.vivienda);
						c.setHogarGps(vis.hogar);
						c.setVisitaGps(vis.visita == null ? "0" : vis.visita.toString());
						String tipoVisita = esSupervisor ? "S" : "E";
						c.setTipo_visitaGps(tipoVisita);
						enahoWebService.invokeGpsUpload_incompleto(fragmento.getActivity(),"inicio",anho,vis.conglome, vis.vivienda, vis.hogar, "", ""+AppContext.geModoLogueo(fragmento.getActivity()).getCodigo());
						//c.iniciarGpsService();
					}
					else if(tipo == TIPO.TERMINAR) {
						CuestionarioFragmentActivity c = fragmento.getActivityParent();
						enahoWebService.invokeGpsUpload_incompleto(fragmento.getActivity(),"fin",anho,vis.conglome, vis.vivienda, vis.hogar, c.getResultado(), ""+AppContext.geModoLogueo(fragmento.getActivity()).getCodigo());
						//c.detenerGpsService(); 
					}
				}
				return guardado;
			}
		});
		
		postVerEditar(tipo);
		
		d.show();
	}
	
	private void onActualizarSubresultado(V vis) throws Exception {
		if(inSubresultado!=null) {
			inSubresultado.setRelevancia(false);
			inOtroSubresultado.setRelevancia(false);
			
			//String lugar = vis.lugar+"";
			String lugar = inLugar.getValor();
			if(lugar==null) lugar="";
			String resultado = inResultado.getValor();
			if(resultado==null) resultado="";
			
			boolean esReducido = EnahoUtil.aplicarCuestionarioCovidReducido(fragmento.getActivity(), vis.conglome,vis.vivienda);
					
			if("3".equals(resultado)) {
				tvSubresultado.setText("MOTIVO DE RECHAZO");
				inSubresultado.setRelevancia(true);
				inSubresultado.limpiarItems();
				
				final TipoCuestionario tc = EnahoUtil.aplicarCuestionario(fragmento.getActivity(), vis.conglome,vis.vivienda);
				if(esReducido || 
						(tc==TipoCuestionario.COVID19_COMPLETO && "3".equals(lugar))) {
					inSubresultado.agregar("1", "Desconfianza de la encuesta por teléfono.");
				}			
				
				if(esReducido || 
						(tc==TipoCuestionario.COVID19_COMPLETO)) {
					inSubresultado.agregar("2", "Mi familia no recibió bono por parte del gobierno.");
					inSubresultado.agregar("3", "No le interesa participar de la encuesta");
					inSubresultado.agregar("4", "Ocupado (no tiene tiempo)");
					inSubresultado.agregar("5", "Por falta de difusión (no conocen la encuesta)");
					inSubresultado.agregar("6", "No es el momento de atender encuestas");
					inSubresultado.agregar("7", "Porque no recibirán nada a cambio");
					inSubresultado.agregar("8", "Por la emergencia sanitaria nacional");
					inSubresultado.agregar("9", "Otro motivo");
					inSubresultado.setOnCambioValorListener(new OnCambioValor1Listener() {								
						@Override
						public void onCambioValor(String valor) throws Exception {
							inOtroSubresultado.setRelevancia("9".equals(valor));
						}
					});
				}
				
			}
			else if("4".equals(resultado)) {
				tvSubresultado.setText("SUBRESULTADO - AUSENTE");
				TipoCuestionario tc = EnahoUtil.aplicarCuestionario(fragmento.getActivity(), vis.conglome,vis.vivienda);
								
				inSubresultado.setRelevancia(true);
				inSubresultado.limpiarItems();
				
				if(esReducido || tc==TipoCuestionario.COVID19_COMPLETO) {
					if(!"3".equals(lugar))
						inSubresultado.agregar("0", "Ausente en entrevista presencial.");
					else {
						inSubresultado.agregar("1", "Timbra pero no contesta.");
						inSubresultado.agregar("2", "Teléfono apagado.");
						inSubresultado.agregar("3", "No tiene número de teléfono.");
						inSubresultado.agregar("4", "No hay cobertura de red de teléfono.");
					}
				}			
			}
			else if("7".equals(resultado)) {
				tvSubresultado.setText("SUBRESULTADO - OTRO");
				TipoCuestionario tc = EnahoUtil.aplicarCuestionario(fragmento.getActivity(), vis.conglome,vis.vivienda);
				
				inSubresultado.setRelevancia(true);
				inSubresultado.limpiarItems();
				
				if(esReducido || 
						(tc==TipoCuestionario.COVID19_COMPLETO && "3".equals(lugar))) {
					inSubresultado.agregar("1", "Teléfono fuera de servicio.");
					inSubresultado.agregar("2", "Teléfono no existe.");
					inSubresultado.agregar("3", "Teléfono no disponible.");
					inSubresultado.agregar("4", "Teléfono equivocado.");
					inSubresultado.agregar("5", "Informante se mudó de vivienda.");
				}
				
				if(esReducido || 
						(tc==TipoCuestionario.COVID19_COMPLETO )) {//correccion
					inSubresultado.agregar("6", "Vivienda fuera del conglomerado.");
					inSubresultado.agregar("7", "Vivienda transitoria.");
					inSubresultado.agregar("8", "Establecimiento.");
					inSubresultado.agregar("9", "Vivienda secundaria.");
					inSubresultado.agregar("10", "Otro");
				}
				
				inSubresultado.setOnCambioValorListener(new OnCambioValor1Listener() {								
					@Override
					public void onCambioValor(String valor) throws Exception {
						inOtroSubresultado.setRelevancia("10".equals(valor));
					}
				});
				
				/*
				List<V> visitas = findVisitasByHogar(getHogar());
				for(V v : visitas) {
					if("4".equals(v.resultado) && v.subresultado!=null) {
						if(v.subresultado==1)
							inSubresultado.agregar("11", "REEMPLAZO DE AUSENTE - TIMBRA PERO NO CONTESTA");
						if(v.subresultado==2)
							inSubresultado.agregar("12", "REEMPLAZO DE AUSENTE - TELÉFONO APAGADO");
						break;
					}
				}
				*/
				
			}
			
			inSubresultado.setValor(vis.subresultado+"");
			inOtroSubresultado.setValor(vis.otro_especifique);
			
			if(!inSubresultado.tieneItems())
				inSubresultado.setRelevancia(false);
		}
	}
		
	protected void setRelevanciaGPS(boolean relevancia) {
		if(inLatitud!=null && inLongitud!=null) {
			inLatitud.setRelevancia(relevancia);
			inLongitud.setRelevancia(relevancia);		
		}
		
		if(gps!=null) {
			gps.setVisibility(relevancia ? View.VISIBLE : View.GONE);
		}			
	}
	
	protected final Date getFechaFinalEntrevista() throws Exception {
		String fecha_actual = inFecha.getValor();				
		String horaFin_actual;
		if(inHoraFin!=null)
			horaFin_actual = inHoraFin.getValor();
		else
			horaFin_actual = "00:00";
		
		String fecha_horaFin_actual = fecha_actual+" "+horaFin_actual;
		
		return DateUtil.StringToDate(fecha_horaFin_actual, "dd/MM/yyyy HH:mm");
	}

	protected void procesarResultado(RadioGroupOtherFieldInput inResultado) {
		
	}

	protected abstract String getTitulo(int nVisita);

	protected void agregarComponentesAlInicio (
			TIPO tipo,
			AceptarCancelarDialogEnaho d,
			Formulario form,
			V vis
			) throws Exception {
	}
	
	protected void agregarComponentesAlFinal(
			TIPO tipo,
			AceptarCancelarDialogEnaho d,
			Formulario form) throws Exception {
		
	}

	protected abstract V newBean();
	
	public void verEliminar(final V v) {
		AceptarCancelarDialogEnaho diag = new AceptarCancelarDialogEnaho(fragmento.getActivity(),fragmento.getCuestionarioContext());
		diag.setTitle("¿Esta seguro que desea eliminar la visita "+v.visita_orden+" de la "+getSustantivo()+"?");
		diag.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
			
			@Override
			public void onCerrar() throws Exception {
				buscar();								
			}
			
			@Override
			public void onCancelar() throws Exception {
				
			}
			
			@Override
			public boolean onAceptar() throws Exception {
				if((v.lugar==null || v.lugar<1) &&  StringUtil.esVacioONulo(v.lugar_otro)) {
					fragmento.getCuestionarioContext().mostrarMensaje("Para eliminar la visita "+v.visita_orden+", antes debe indicar el lugar de la entrevista de la visita");
					return false;
				}
				eliminar(v);
				return true;
			}
		});
		diag.show();
	}
	
	protected abstract void eliminar(V v) throws Exception;

	public FragmentFormWithoutXML getFragmento() {
		return fragmento;
	}
	
	public Boolean activoGps() {
		final LocationManager manager = (LocationManager)fragmento.getActivity().getSystemService( Context.LOCATION_SERVICE );		
		return manager.isProviderEnabled( LocationManager.GPS_PROVIDER);		
	}
	
	public Boolean activoDatos() {
		ConnectivityManager cm = (ConnectivityManager)fragmento.getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);

		NetworkInfo activeNetwork = cm.getActiveNetworkInfo();		 
		return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
	}
	
	public Boolean tieneSim() {
		Boolean estado = true;
		TelephonyManager telMgr = (TelephonyManager) fragmento.getActivity().getSystemService(Context.TELEPHONY_SERVICE);
	    int simState = telMgr.getSimState();
	            switch (simState) {
	                case TelephonyManager.SIM_STATE_ABSENT:
	                    estado = false;
	                    break;
	            }		 
		return estado;
	}
	
	public boolean isRedesEnabled() {
		ConnectivityManager cm = (ConnectivityManager)fragmento.getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo ni = cm.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);	
		if (ni == null) {
		    // Device does not have mobile data capability
			return false;
		}
		return true;
	}
	
	public boolean validaConexion() {
		if (Configuracion.FUNCIONALIDAD_GPSDATOS) {
			Boolean isGps = activoGps();
			if (!isGps && AppContext.geModoLogueo(fragmento.getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(fragmento.getActivity(), "Debe tener activo el GPS",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
				return false;
			}
			
			Boolean isSim = tieneSim();
			if (!isSim && AppContext.geModoLogueo(fragmento.getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(fragmento.getActivity(), "Debe tener Chip en el tablet",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
				return false;
			}
			
			Boolean isRed = isRedesEnabled();
			
			Boolean isConnected = activoDatos();
			if (isRed && !isConnected && AppContext.geModoLogueo(fragmento.getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(fragmento.getActivity(), "Debe tener activo el Plan de Datos",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
				return false;
			}
		}
		return true;
	}

	
}
