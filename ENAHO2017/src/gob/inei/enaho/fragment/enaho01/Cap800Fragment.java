package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.dialog.P800Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap800AEntity;
import gob.inei.enaho.model.entity.Cap800BEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap800Fragment 
extends AbstractCap700800Fragment<Cap800BEntity> {
	
	private static final String FRAGMENTO = "800";
	private RegistroImpl rlt;

	public SpinnerField spn806;
	public SpinnerFieldInput in806;
	public LinearLayout ly802;
	public LinearLayout ly803;
	public LinearLayout ly803t;
	public LinearLayout ly806;
	String tempChk810;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public String fechaTemp;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 800";
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap800(reg);
				
				if (inFecha!=null && inHora!=null) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha800(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else enaho01Service.guardarFecha800(getActivity(),hogar, null);  //Modo DIGITADOR.docx
				
				//enaho01Service.guardarFecha800(hogar);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		inInformante.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho01Service.findInformanteCap800(hogar) == null ? "" : enaho01Service.findInformanteCap700(hogar);
				
				if ((valor.equals("00")) && !codP201.equals("") && !codP201.isEmpty()) { //|| !valor.equals(codP201)
					
					Cap200Entity cap200 = enaho01Service.findPosibleInformante(hogar, codP201);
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
								
							enaho01Service.eliminar800A(hogar);
							enaho01Service.eliminar800B(hogar);
							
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
				return null;
			}
		})
		;
		f.agregar("P800I", inInformante);
		
		inCgGrupo.getView().setAltoCheckBox(inCgGrupo.getView().getAltoCheckBox()-5);
		
		inCgGrupo
		.agregar("1", "Clubes y asociaciones deportivas?", "P801_1")
		.agregar("2", "Agrupación o partido político ?", "P801_2")
		.agregar("3", "Clubes culturales (danza, música, etc)?", "P801_3")
		.agregar("4", "Asociación vecinal/Junta vecinal?", "P801_4")
		.agregar("5", "Ronda campesina?", "P801_5")
		.agregar("6", "Asociación de regantes?", "P801_6")
		.agregar("7", "Asociación profesional?", "P801_7")
		.agregar("8", "Asociación de trabajadores o sindicato?", "P801_8")
		.agregar("9", "Club de madres?", "P801_9")
		.agregar("10", "Asociación de padres de familia (APAFA)?", "P801_10")
		.agregar("11", "Vaso de leche?", "P801_11")
		.agregar("12", "Comedor popular?", "P801_12")
		.agregar("13", "Comité Local Administrativo de Salud (CLAS)?", "P801_13")
		.agregar("14", "Proceso de presupuesto participativo?", "P801_14")
		.agregar("15", "Concejo de Coordinación Local Distrital (CCLD)?", "P801_15")
		.agregar("16", "Comunidad Campesina?", "P801_16")
		.agregar("17", "Asociación Agropecuaria?", "P801_17")
		.agregar("20", "Participación en la preparación de desayuno y/o almuerzo escolar?", "P801_20")
		.agregarOtro("18", "Otro/a?", "P801_18", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				//El número de ocurrencia está conforme el PDA (Modulo_800_3.vb)
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P801", "18");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P801", "18", valor);				
			}
		})		
		.agregarExclusivo("19", "NO PERTENECE, NO PARTICIPA", "P801_19")		
		.setEtiquetaCorta("801")
		;
		f.agregar(inCgGrupo);
		
		
		
//		cg701 = cgGrupo;		
//		spn702 = spnPersona;
//		spn703 = spnGrupo;	
		
		spn806 = EnahoUtil.getSpinnerField(getActivity(), altoComponente+10);
		in806 = new SpinnerFieldInput(spn806, true)
		.agregar("1", "No sabía que había algún proceso de elección")
		.agregar("2", "No tiene conocidos")
		.agregar("3", "No conoce personas influyentes")
		.agregar("4", "No es miembro del partido")
		.agregar("5", "No le interesa")
		.agregar("6", "No cree")
		.agregar("7", "Falta de tiempo")
		.agregarOtro("8", "Otra razón", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P806", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P806", "1", valor);
			}
		})
		;
		f.agregar("P806", in806);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap800Fragment.this,false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap800Fragment.this,false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}

		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void onCambioCgGrupo(String valor) throws Exception {
		super.onCambioCgGrupo(valor);
		//se agrego validacion del checkbox 14 porque el valor de 1 y 4 de concatena
		// doc SistemaEntrevistas - desaparecen 711 y 712.docx
		CheckBoxField chb19=  cgGrupo.getCheckBoxField("19");
		Boolean r = valor.equals("19") && chb19.isChecked();
		if (r) {
			if (tabla.getData().isEmpty()) {
				in806.setRelevancia(r);
				inPersona.setRelevancia(false);
				in806.requestFocus();
			} else {
				AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
				d.setTitle("Advertencia");
				d.setMensaje("Ha ingresado previamente información sobre participación ciudada, la cual será eliminada, ¿Desea continuar?");
				d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
					@Override
					public void onCerrar() throws Exception {
						cargarTabla();
					}
					@Override
					public void onCancelar() throws Exception {
						inCgGrupo.getCheckBoxInput("P801_19").setValor("0");
						for (int i=0; i < tempChk810.length();i++){
							char opcion = tempChk810.charAt(i);
							for (int j=1; j <= 18; j++){
								if (Character.getNumericValue(opcion) == j) inCgGrupo.getCheckBoxInput("P801_"+j).setValor(""+j);
							}
						}
					}
					@Override
					public boolean onAceptar() throws Exception {
						List<Cap800BEntity> personas =findCapPersonaEntity(hogar);
						for (Cap800BEntity item: personas){
							eliminarCapPersona(hogar,item.getCodigoPersona(), item.getCodigo(), item.getCodigoGrupo());
						}
						inPersona.setRelevancia(false);
						return true;
					}					
				});
				d.show();
				
			}
			
			
		} else {
			if(valor==""){
				in806.setRelevancia(false);
				inPersona.setRelevancia(false);				
			}
			else {
			in806.setRelevancia(false);
			inPersona.setRelevancia(true);
			}
		}
		
	}

	@Override
	protected Entity findCapPersonaEntity(Hogar hogar, String cPersona,	String cGrupo) {
		return enaho01Service.findCap800PersonaEntity(hogar, cPersona, cGrupo);//c702, c703
	}

	@Override
	protected String findSiguienteNumeroPersonaCap(Hogar hogar) throws SQLException {
		return enaho01Service.findSiguienteNumeroPersonaCap800(hogar);//c702n
	}

	@Override
	protected List<Cap800BEntity> findCapPersonaEntity(Hogar hogar) throws SQLException {
		return enaho01Service.findCap800PersonaEntity(hogar);
	}
	
	@Override
	protected Cap800AEntity findCapEntity(Hogar hogar) {
		return enaho01Service.findCap800Entity(hogar);
	}
	
	@Override
	protected void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo, String grupo) throws Exception {
		enaho01Service.eliminarCap800Persona(hogar,codigoPersona, codigo, grupo);
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearDialog(String codigoRenglon, String cPersona, String cGrupo) {
		P800Dialog dialogo = new P800Dialog(); 		
		dialogo.setP802n(codigoRenglon);
		dialogo.setP802(cPersona);
		dialogo.setP803(cGrupo);
		dialogo.setFecha(fechaTemp);
		return dialogo;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c800));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.c800_hint1));	
		contenedor.addView(createQuestionSection(R.string.informante, spnInformante));
		contenedor.addView(createQuestionSection(R.string.p801,
				createQuestionLabel(R.string.acepte_alternativas),								
				cgGrupo));
		contenedor.addView(ly802 = createQuestionSection(R.string.p802, 
				EnahoUtil.getAviso(this.getActivity(), R.string.p702_hint),
				spnPersona) );		
		
		contenedor.addView(ly803=createQuestionSection(R.string.p803,spnGrupo));
		//inSpnGrupo.setContenedor(new ContenedorGoneView(ly803));
		contenedor.addView(ly803t = createQuestionSection(tabla.getTableView()));
		
		contenedor.addView(ly806 = createQuestionSection(R.string.p806,in806.getComponente()));
		inPersona.setContenedor(new ContenedorGoneView(ly802,ly803,ly803t));
		in806.setContenedor(new ContenedorGoneView(ly806));
		
		LinearLayout ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
		
	}
	
	@Override
	protected void abrirDialog(String codigo, String cPersona, String cGrupo) {
		
		Cap200Entity p = enaho01Service.findCap200EntityByID(hogar, cPersona);
		int edad = Integer.parseInt(p.p208a);
		int nGrupo = StringUtil.StringtoInt(cGrupo);
		
		//PREGUNTA: P801. ¿USTED O ALGUN MIEMBRO DE SU HOGAR PERTENECE O PARTICIPA EN  ALGUN GRUPO, ORGANIZACIÓN Y/O ASOCIACIÓN:
		if(nGrupo==2 || (nGrupo>=4 && nGrupo<=17)) {
			if(!(edad>=16)) {
				getCuestionarioContext().mostrarMensaje("Verificar edad vs. Grupo / Asociación a la que pertenece");
				return ;
			}
		}
		
		super.abrirDialog(codigo, cPersona, cGrupo);
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "800", "1", this);
	}

	@Override
	protected int getStringIdGrupo() {
		return R.string.GRUPO_ORGANIZACION;
	}
	
	@Override
	protected String getMensajeGrupoNoSeleccionado(String cRenglon) {
		return "El renglon Nº "+cRenglon+" tiene un grupo no seleccionado en P801";
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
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
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		super.cargarDatosOrThrow();		
		tempChk810 = inCgGrupo.getValor();
		
		Date fecha = null;
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
			if(fv==null || StringUtil.esVacioONulo(fv.fecha800)) {
				fecha = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha);
				txtHora.setValue(hora);
			} else {
				fecha = enaho01Service.findFecha800(getActivity(),hogar);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}
			
			Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
			fechaTemp = DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO);
			
		} else {
			inFecha = null; inHora=null;
			fecha = enaho01Service.findFecha800(getActivity(),hogar);
			fechaTemp = null;
		} // Modo DIGITADOR.docx
		
	}
	
	public void setearRangosFechas() throws ParseException {
		Calendar fecIni = Calendar.getInstance();
		fecIni.setTime(hogarService.findFechaEntrevistaPrimera(hogar));
		Calendar fecFin = Calendar.getInstance();
		fecFin.setTime(hogarService.findFechaEntrevistaUltima(hogar));
		txtFecha.setRangoMonth(fecFin.get(Calendar.MONTH)+1, fecIni.get(Calendar.MONTH)+1);
		txtFecha.setRangoDay(fecFin.get(Calendar.DAY_OF_MONTH), fecIni.get(Calendar.DAY_OF_MONTH));
	}
	
}
