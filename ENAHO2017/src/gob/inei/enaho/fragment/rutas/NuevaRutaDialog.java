package gob.inei.enaho.fragment.rutas;

import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextBoxField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.http.ConsultaHoraListener;
import gob.inei.enaho.http.HttpParams;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.PlanDeRutaEntity;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import util.date.DateUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.Gravity;
import android.widget.LinearLayout;

import com.loopj.android.http.RequestParams;

public class NuevaRutaDialog 
	extends DialogFragmentComponentWithoutXML
	{
		
		GrupoInputImpl grid01;
		GridComponentEnaho gridRuta;
		
		public SpinnerField spnActividad;
		Input1 inActividad;
				
		public IntegerField txtConglome;
		Input1 inConglome;

		public IntegerField txtVivienda;
		Input1 inVivienda;
		
		public DateTimeField txtHora;
		public Input1 inFecha;
		
		public DateTimeField txtFecha;
		public Input1 inHora;
		
		public DateTimeField txtHoraFin;
		public Input1 inFechaFin;
		
		public DateTimeField txtFechaFin;
		public Input1 inHoraFin;
		
		public IntegerField txtResultado;
		Input1 inResultado;
		
		public TextAreaField txtObservacion;
		Input1 inObservacion;
				
		Formulario f;		
		public Boolean nuevo;
		public PlanDeRutaEntity rutaEdicion;
		public PlanDeRutaEntity ultimaRuta = new PlanDeRutaEntity();
		
		private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
		private PersonalService personalService = AppContext.getServices().getPersonalService();

		public final PlanRutaFragment fragmento;
		public ProgressDialog prgDialog;
		private LabelComponent lbHora;
		public String hora;
		
		public NuevaRutaDialog(PlanRutaFragment fragmento) {
			this.fragmento = fragmento;
			this.setParent(fragmento);
		}
		
		
		
		@Override
		protected void buildFields() throws Exception {
			CuestionarioContext cc = (CuestionarioContext) getActivity();
			
			f = new Formulario(cc);
			f.setOnGuardarListener(new OnGuardarRegistroListener() {
				@Override
				public void onGuardar(RegistroImpl reg) throws Exception {
					//RequestParams params = new RequestParams();
					HttpParams params = new HttpParams();
					String usuario = AppContext.getNombreUsuarioLogueado();
					PersonalEntity persona = personalService.findByUsuario(usuario); 
					Log.d("USER", ""+persona);
					params.put("usuario", usuario!=null ? usuario.toUpperCase(): "");
					params.put("odei",persona != null ? String.valueOf(persona.odei == null ? "" : persona.odei) : "");
					params.put("dni",persona != null ? String.valueOf(persona.dni == null ? "" : persona.dni) : "");
					params.put("fecha", inFecha.getValor().replace("/", "-"));
					params.put("fechafin", inFechaFin.getValor().replace("/", "-"));
					params.put("horade", inHora.getValor());					
					params.put("horahasta", inHoraFin.getValor());
					params.put("actividad", inActividad.getValor());
					params.put("obv", inObservacion.getValor());					
					params.put("conglome", inConglome.getValor());
					params.put("vivienda", inVivienda.getValor());
					params.put("result", "");
					Log.e("INSERT_PARAMETROS:", params.toMap().toString());
					if (nuevo) enahoWebService.invokeGrabarNuevaRuta(getActivity(),params);
					else {
						params.put("id", rutaEdicion.idRuta);
						params.put("fechacreacion", rutaEdicion.fechacreacion);
						Log.e("UPDATE|_PARAMETROS:", params.toMap().toString());
						enahoWebService.invokeActualizarNuevaRuta(getActivity(),params);
					}
					//Log.d("", "");
				}
			});
			
			lbHora = new LabelComponent(this.getActivity()).negrita().textSize(25);
			lbHora.setColorTexto(R.color.azul_hog);						
			
			spnActividad = EnahoUtil.getSpinnerField(getActivity(), altoComponente+10);		
			inActividad = new SpinnerFieldInput(spnActividad).setMostrarSoloValor()
			.agregar("", "")
			.agregar("Encuestar", "Encuestar")
			.agregar("Cita", "Cita")
			.agregar("Recuperar", "Recuperar")
			.agregar("Supervisar", "Supervisar")			
			.agregar("Verificar", "Verificar")			
			.agregar("Oficina", "Oficina")
			.agregar("Iniciar Viaje (Terminal)", "Iniciar Viaje (Terminal)")
			.agregar("Vacaciones", "Vacaciones")
			.agregar("Permiso Particular", "Permiso Particular")
			.agregar("Descanso Medico", "Descanso Medico")
			.agregar("Otro (especificar)", "Otro (especificar)")
			.setEtiquetaCorta("Actividad")
			.setRequerido(true)
			.setOnCambioValorListener(new OnCambioValor1Listener() {
				@Override
				public void onCambioValor(String valor) throws Exception {
					if (nuevo) {
						if (valor.equals("Encuestar") || valor.equals("Cita") || valor.equals("Recuperar") ) {					
							inConglome.setSoloLectura(false); inConglome.setRequerido(true); 
							inVivienda.setSoloLectura(false); inVivienda.setRequerido(true);
							inFecha.setSoloLectura(false); inFecha.setRequerido(true); 
							inHora.setSoloLectura(false); inHora.setRequerido(true);
							inFechaFin.setSoloLectura(true); inFechaFin.setRequerido(false); inFechaFin.setValor("");
							inHoraFin.setSoloLectura(true); inHoraFin.setRequerido(false); inHoraFin.setValor("");
							inObservacion.setSoloLectura(false); inObservacion.setRequerido(false);
							if (ultimaRuta!=null) {
								iniciarRuta();				
							}
						}
						
						if (valor.equals("Supervisar") || valor.equals("Verificar")) {
							inConglome.setSoloLectura(false); inConglome.setRequerido(true);
							inVivienda.setSoloLectura(true); inVivienda.setRequerido(false); inVivienda.setValor("");
							inFecha.setSoloLectura(false); inFecha.setRequerido(true);
							inHora.setSoloLectura(false); inHora.setRequerido(true);
							inFechaFin.setSoloLectura(true); inFechaFin.setRequerido(false); inFechaFin.setValor("");
							inHoraFin.setSoloLectura(false); inHoraFin.setRequerido(true);
							inObservacion.setSoloLectura(false); inObservacion.setRequerido(false);
						}
						
						if (valor.equals("Oficina") || valor.equals("Permiso Particular")) {
							inConglome.setSoloLectura(true); inConglome.setRequerido(false); inConglome.setValor("");
							inVivienda.setSoloLectura(true); inVivienda.setRequerido(false); inVivienda.setValor("");
							inFecha.setSoloLectura(false); inFecha.setRequerido(true);
							inHora.setSoloLectura(false); inHora.setRequerido(true);
							inFechaFin.setSoloLectura(true); inFechaFin.setRequerido(false); inFechaFin.setValor("");
							inHoraFin.setSoloLectura(false); inHoraFin.setRequerido(true);
							inObservacion.setSoloLectura(false); inObservacion.setRequerido(true); inObservacion.setValor("");
						}
						
						if (valor.equals("Iniciar Viaje (Terminal)")) {
							inConglome.setSoloLectura(true); inConglome.setRequerido(true);							
							inVivienda.setSoloLectura(true); inVivienda.setRequerido(false); inVivienda.setValor("");
							inFecha.setSoloLectura(false); inFecha.setRequerido(true);
							inHora.setSoloLectura(false); inHora.setRequerido(true);
							inFechaFin.setSoloLectura(true); inFechaFin.setRequerido(false); inFechaFin.setValor("");
							inHoraFin.setSoloLectura(true); inHoraFin.setRequerido(false); inHoraFin.setValor("");
							inObservacion.setSoloLectura(false); inObservacion.setRequerido(false);
						}
						
						if (valor.equals("Vacaciones") || valor.equals("Descanso Medico") ) {
							inConglome.setSoloLectura(true); inConglome.setRequerido(false); inConglome.setValor("");
							inVivienda.setSoloLectura(true); inVivienda.setRequerido(false); inVivienda.setValor("");
							inFecha.setSoloLectura(false); inFecha.setRequerido(true);
							inHora.setSoloLectura(true); inHora.setRequerido(false); inHora.setValor("");
							inFechaFin.setSoloLectura(false); inFechaFin.setRequerido(true);  inFechaFin.setValor("");
							inHoraFin.setSoloLectura(true); inHoraFin.setRequerido(false);
							inObservacion.setSoloLectura(false); inObservacion.setRequerido(false);
						}
						
						if (valor.equals("Otro (especificar)")) {
							inConglome.setSoloLectura(false); inConglome.setRequerido(false); inConglome.setValor("");
							inVivienda.setSoloLectura(false); inVivienda.setRequerido(false); inVivienda.setValor("");
							inFecha.setSoloLectura(false); inFecha.setRequerido(true); inFecha.setValor("");
							inHora.setSoloLectura(false); inHora.setRequerido(true); inHora.setValor("");
							inFechaFin.setSoloLectura(false); inFechaFin.setRequerido(false); inFechaFin.setValor("");
							inHoraFin.setSoloLectura(false); inHoraFin.setRequerido(false); inHoraFin.setValor("");
							inObservacion.setSoloLectura(false); inObservacion.setRequerido(true); inObservacion.setValor("");
						}
					}
				}
			})
			
			;
			f.agregar("actividad", inActividad);
			
			//txtConglome = EnahoUtil.getTextField(getActivity(), altoComponente).inputType(INPUT_TYPE.ENTEROS).alfanumerico();	
			//inConglome = new TextFieldInput(txtConglome).setLongitud(6);
			//f.agregar("conglome", inConglome);
			
			txtConglome = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(6, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inConglome = new IntegerFieldInput(txtConglome)		
			.setMinimo(1)
			.setLongitudMaxima(6)
			.setEtiquetaCorta("Conglomerado")
			;
			f.agregar("conglome", inConglome);
			
			txtVivienda = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(3, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inVivienda = new IntegerFieldInput(txtVivienda)
			.setMinimo(1)
			.setLongitudMaxima(3)
			.setEtiquetaCorta("Selección")
			;
			f.agregar("vivienda", inVivienda);

			gridRuta = new GridComponentEnaho(this.getActivity(),2);
			gridRuta.agregarLabelComponent(R.string.pt_actividad, altoComponente, 250);
			gridRuta.addComponent(spnActividad);
			gridRuta.agregarLabelComponent(R.string.pt_conglome, altoComponente, 250);
			gridRuta.addComponent(txtConglome);
			gridRuta.agregarLabelComponent(R.string.pt_vivienda, altoComponente, 250);
			gridRuta.addComponent(txtVivienda);
			
			gridRuta.agregarLabelComponent(R.string.pt_fecha, altoComponente, 250);
			txtFecha = gridRuta.agregarDateField(altoComponente,getFragmento(),false);
			txtFecha.setSize(altoComponente, 250);
			inFecha = new DateTimeFieldInput(txtFecha)
			.addRestriccion(new Restriccion1() {				
				@Override
				public String validar(String valor) throws Exception {
					if (nuevo) {
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					    Date fecha1 = dateFormat.parse(valor);
					    java.sql.Timestamp timestamp = new java.sql.Timestamp(fecha1.getTime());					    
					    Date fecha2 = dateFormat.parse(ultimaRuta.fecha);
					    java.sql.Timestamp timestamp2 = new java.sql.Timestamp(fecha2.getTime());
					    if (timestamp.before(timestamp2)) return "No puedes indicar una fecha anterior a la fecha actual";					
					}
					return null;
				}
			})
			.setEtiquetaCorta("Fecha Inicial");
			
			f.agregar("fecha",inFecha);
			
			gridRuta.agregarLabelComponent(R.string.pt_hora, altoComponente, 250);
			txtHora = gridRuta.agregarTimeField(altoComponente,getFragmento(),false);
			txtHora.setSize(altoComponente, 250);
			inHora = new DateTimeFieldInput(txtHora)
			
			.addRestriccion(new Restriccion1() {				
				@Override
				public String validar(String valor) throws Exception {
					if (!valor.isEmpty()) {
						Date fecha1;
						Date fecha2;
						if (nuevo) {
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						    fecha1 = dateFormat.parse(inFecha.getValor()+" "+valor);
						    java.sql.Timestamp timestamp = new java.sql.Timestamp(fecha1.getTime());
						    
						    //if (ultimaRuta.horade.isEmpty()) {
						    	//SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
						    	fecha2 = dateFormat.parse(ultimaRuta.fecha);
						    //} else fecha2 = dateFormat.parse(ultimaRuta.fecha + " " + ultimaRuta.horade);
						    java.sql.Timestamp timestamp2 = new java.sql.Timestamp(fecha2.getTime());
						    if (timestamp.before(timestamp2)) return "No puedes indicar una hora anterior a la hora actual";			    
						}
					}
					return null;
				}
			})
			
			.setEtiquetaCorta("Hora Inicial");
			f.agregar("horade",inHora);			
			
			gridRuta.agregarLabelComponent(R.string.pt_fechafin, altoComponente, 250);
			txtFechaFin = gridRuta.agregarDateField(altoComponente,getFragmento(),false);
			txtFechaFin.setSize(altoComponente, 250);
			inFechaFin = new DateTimeFieldInput(txtFechaFin)
			.addRestriccion(new Restriccion1() {				
				@Override
				public String validar(String valor) throws Exception {
					if (nuevo && !valor.isEmpty()) {
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					    Date fecha1 = dateFormat.parse(valor);
					    java.sql.Timestamp timestamp = new java.sql.Timestamp(fecha1.getTime());					    
					    Date fecha2 = dateFormat.parse(inFecha.getValor());
					    java.sql.Timestamp timestamp2 = new java.sql.Timestamp(fecha2.getTime());
					    if (timestamp.before(timestamp2)) return "No puedes indicar una fecha anterior a la fecha de inicio";		
					}
					return null;
				}
			})
			.setEtiquetaCorta("Fecha Final");			
			f.agregar("fechafin",inFechaFin);
			
			gridRuta.agregarLabelComponent(R.string.pt_horafin, altoComponente, 250);
			txtHoraFin = gridRuta.agregarTimeField(altoComponente,getFragmento(),false);
			txtHoraFin.setSize(altoComponente, 250);
			inHoraFin = new DateTimeFieldInput(txtHoraFin)
			.addRestriccion(new Restriccion1() {				
				@Override
				public String validar(String valor) throws Exception {
					if (nuevo) {
						Date fecha1;
						Date fecha2;
						if (!valor.isEmpty()) {
							if (inFechaFin.getValor().isEmpty()){
								SimpleDateFormat dateFormat2 = new SimpleDateFormat("HH:mm");					    	
						    	fecha1 = dateFormat2.parse(valor);
						    	fecha2 = dateFormat2.parse(inHora.getValor());
						    	java.sql.Timestamp timestamp1 = new java.sql.Timestamp(fecha1.getTime());
						    	java.sql.Timestamp timestamp2 = new java.sql.Timestamp(fecha2.getTime());
						    	Log.d("fecha", "fecha:"+timestamp1.toString());
						    	Log.d("fecha2", "fecha2:"+timestamp2.toString());
						    	if (timestamp1.before(timestamp2) || timestamp2.equals(timestamp1) ) return "Debe indicar una hora posterior a la hora de inicio";					    	
							} else {
								SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
							    fecha1 = dateFormat.parse(inFecha.getValor()+" "+inHora.getValor());						    						     
								fecha2 = dateFormat.parse(inFechaFin.getValor() + " " + valor);
								java.sql.Timestamp timestamp1 = new java.sql.Timestamp(fecha1.getTime());
								java.sql.Timestamp timestamp2 = new java.sql.Timestamp(fecha2.getTime());							
								if (timestamp2.before(timestamp1) || timestamp2.equals(timestamp1) ) return "Debe indicar una hora posterior a la hora de inicio";
							}
						}
					}
					return null;
				}
			})
			.setEtiquetaCorta("Hora Final");
			f.agregar("horahasta",inHoraFin);
			
			
			/*
			gridRuta.agregarLabelComponent(R.string.pt_result, altoComponente, 250);
			txtResultado = new IntegerField(getActivity()).size(altoComponente, 250);
			inResultado = new IntegerFieldInput(txtResultado).setMaximo(7);
			gridRuta.addComponent(txtResultado);
			f.agregar("result",inResultado);
			*/
			
			gridRuta.agregarLabelComponent(R.string.pt_obs, altoComponente, 250);
			txtObservacion = new TextAreaField(getActivity()).size(altoComponente*3, 250).maxLength(200);
			inObservacion = new TextAreaFieldInput(txtObservacion);
			gridRuta.addComponent(txtObservacion);
			f.agregar("obv",inObservacion);
			
		}
		
		@Override
		protected void addComponents(LinearLayout contenedor) {
			LinearLayout lyLeyenda = new LinearLayout(getActivity());
			lyLeyenda.setGravity(Gravity.CENTER);
			lyLeyenda.addView(lbHora);
			
			contenedor.addView(createQuestionSection(lyLeyenda,gridRuta.component()));			
		}
		
		@Override
		protected void cargarDatosOrThrow() throws Exception {
			final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
			//final String hora = "";
			try {
				//hora = enahoWebService.consultaHoraServidor(getActivity());
				enahoWebService.consultaHoraServidor(new ConsultaHoraListener() {					
					@Override
					public void onSuccess(String horaServidor) {
						// TODO Auto-generated method stub
						hora = horaServidor;
						if (hora == null || hora.length() < 16) {
						    lbHora.text("FECHA SERVIDOR: NO DISPONIBLE");
						}else {
						Date parsedDate;
							try {
								parsedDate = dateFormat.parse(hora.substring(0, 16));
								java.sql.Timestamp timestamp = new java.sql.Timestamp(parsedDate.getTime());
								lbHora.text("FECHA SERVIDOR: "+ timestamp.toString().substring(0, 16));
							} catch (ParseException e) {
								e.printStackTrace();
								lbHora.text("FECHA SERVIDOR: NO DISPONIBLE");
							}
						}
					}
					
					@Override
					public void onFailure(Exception e) {
						// TODO Auto-generated method stub
						lbHora.text("FECHA SERVIDOR: NO DISPONIBLE");
						
					}
				});
				
			} catch (Exception e) {			
			}
			

			if (!nuevo) {
				UtilDNCE.entityToFormulario(rutaEdicion, f);
				inActividad.setSoloLectura(true);
				inConglome.setSoloLectura(true); inConglome.setRequerido(false);
				inVivienda.setSoloLectura(true); inVivienda.setRequerido(false);
				inFecha.setSoloLectura(true); inFecha.setRequerido(false);
				inHora.setSoloLectura(true); inHora.setRequerido(false);
				inFechaFin.setSoloLectura(true); inFechaFin.setRequerido(false); 
				inHoraFin.setSoloLectura(true); inHoraFin.setRequerido(false);
			}
			else {
				if (ultimaRuta!=null) {
					iniciarRuta();				
				}
			}
		}
		
		@Override
		protected boolean onAceptar() throws Exception {		
			return f.guardar();
		}
		
		@Override
		protected void onCerrar() throws Exception {
			fragmento.llenarListado();
			super.onCerrar();
		}
		
		public PlanRutaFragment getFragmento() {
			return fragmento;
		}
		
		
		
		public void iniciarRuta() throws Exception {
			SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
			String cong = sp.getString(Preferencias.CONGLOMERADO, null);					
			if (cong!=null) inConglome.setValor(cong);
			Date dateCap = new Date();			
			String fechaCap = DateUtil.DateToString(dateCap, "dd/MM/yyyy");			
			String fechaNuevo = DateUtil.DateToString(dateCap, "dd/MM/yyyy HH:mm");
			ultimaRuta.setFecha(fechaNuevo);
			//Log.d("hoy", "hoy:"+fechaHoy); 
			inFecha.setValor(fechaCap);
		}

		public Boolean getNuevo() {
			return nuevo;
		}

		public void setNuevo(Boolean nuevo) {
			this.nuevo = nuevo;
		}

		public PlanDeRutaEntity getRutaEdicion() {
			return rutaEdicion;
		}

		public void setRutaEdicion(PlanDeRutaEntity rutaEdicion) {
			this.rutaEdicion = rutaEdicion;
		}

		public PlanDeRutaEntity getUltimaRuta() {
			return ultimaRuta;
		}

		public void setUltimaRuta(PlanDeRutaEntity ultimaRuta) {
			this.ultimaRuta = ultimaRuta;
		}
		
		
}
