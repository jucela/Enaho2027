package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.dialog.P700Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap602AEntity;
import gob.inei.enaho.model.entity.Cap602Entity;
import gob.inei.enaho.model.entity.Cap613Entity;
import gob.inei.enaho.model.entity.Cap700AEntity;
import gob.inei.enaho.model.entity.Cap700BEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap700Fragment 
extends AbstractCap700800Fragment<Cap700BEntity> {
	
	private static final String FRAGMENTO = "700";
	private RegistroImpl rlt;

	//CheckGroupOtherField cg701;	
	//public SpinnerField spn702;	
	//public SpinnerField spn703;
	
	LinearLayout ly701;
	LinearLayout ly702;
	LinearLayout ly703;
	LinearLayout ly704;
	String tempChk701;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public String fechaTemp;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 700";
	}

	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		
		super.buildFields();
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			private void guardarValor(RegistroImpl reg, String variable) throws SQLException {
				String val = reg.eliminar(variable);
				enaho01Service.guardarOtrosHogar(hogar, variable, "0", val);
			}
			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO", "1");
				if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), hogar)) {
					guardarValor(reg,"P70110");
				}
				enaho01Service.guardarCap700(reg);	
				
				if (inFecha!=null && inHora!=null) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha700(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else enaho01Service.guardarFecha700(getActivity(),hogar, null);  //Modo DIGITADOR.docx
				
				//enaho01Service.guardarFecha700(hogar);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		inInformante.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho01Service.findInformanteCap700(hogar) == null ? "" : enaho01Service.findInformanteCap700A(hogar);
				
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
								
							enaho01Service.eliminar700A(hogar);
							enaho01Service.eliminar700B(hogar);
							
							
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
		
		f.agregar("P700I", inInformante);
		
		Map<String,String> map = EnahoUtil.getMap701();
		
		inCgGrupo
		.agregar("1", map.get("1"), "P7011")
		.agregar("2", map.get("2"), "P7012")
		.agregar("3", map.get("3"), "P7013")
		.agregar("4", map.get("4"), "P7014")		
		.agregar("5", map.get("5"), "P7015");
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), hogar)) {
			inCgGrupo
			.agregar("10", map.get("10"), "P70110");
		}
		inCgGrupo.agregarOtro("6", "Otro/a?", "P7016", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				//El número de ocurrencia está conforme el PDA (Modulo_700_701B.vb)
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P701", "6");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P701", "6", valor);				
			}
		})
		.agregarOtro("7", "Otro/a?", "P7017", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P701", "7");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P701", "7", valor);				
			}
		})
		.agregarOtro("8", "Otro/a?", "P7018", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P701", "8");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P701", "8", valor);
			}
		})
		//PREGUNTA: P701 EN LOS ULTIMOS 3 MESES, DE… A… ALGUN MIEMBRO DE SU HOGAR HA RECIBIDO AYUDA ALIMENTARIA O NUTRICIONAL DE ALGUN PROG. SOCIAL COMO:
		//VERIFICACION: Si   P701 (1:8) = 00 --> P7019 = 9  
		//VERIFICACION: Si   P7019 = 9 --> (P702 y P703 y P704 y P705 y P706 y P706A) = Blanco
		.agregarExclusivo("9", "NO RECIBIÓ", "P7019")
		.setEtiquetaCorta("701")
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				if(valor.contains("9")) {
					Cap613Entity cap = enaho01Service.findCap613Entity(hogar);
					if(cap!=null && "1".equals(cap.p613b)) {
						return "En P613-B registró que su hogar obtuvo olla comun";
					}
				}
				
				String mensaje1 = "Verificar lo registrado en P602 y/o P602A1, si declaro en P701 haber recibido Ayuda Alimentaria de Programas Sociales.";
				String mensaje2 = "Verificar lo registrado en P701, si declaro en P602 y/o P602A1 haber recibido Ayuda Alimentaria de Programas Sociales.";
				
				boolean vasoLeche = inCgGrupo.getCheckBoxInput("P7011").isChecked();
				Cap602Entity e1 = enaho01Service.findCap602Entity(hogar, "1");
				
				if(e1!=null) {
					if(vasoLeche) {					
						if(StringUtil.StringtoInteger(e1.p602)==2)
							return mensaje1;
					}
					else {
						if(StringUtil.StringtoInteger(e1.p602)==1)
							return mensaje2;
					}
				}
				
				boolean comedorPopular = inCgGrupo.getCheckBoxInput("P7012").isChecked();
				Cap602Entity e2 = enaho01Service.findCap602Entity(hogar, "2");
				Cap602Entity e3 = enaho01Service.findCap602Entity(hogar, "3");
				Cap602Entity e4 = enaho01Service.findCap602Entity(hogar, "4");
				Cap602Entity e5 = enaho01Service.findCap602Entity(hogar, "5");
				Cap602Entity e6 = enaho01Service.findCap602Entity(hogar, "6");
				Cap602Entity e7 = enaho01Service.findCap602Entity(hogar, "7");
				
				if(comedorPopular) {					
					if(	e2!=null && StringUtil.StringtoInteger(e2.p602)==2
					 && e3!=null && StringUtil.StringtoInteger(e3.p602)==2
					 && e4!=null && StringUtil.StringtoInteger(e4.p602)==2
					 && e5!=null && StringUtil.StringtoInteger(e5.p602)==2
					 && e6!=null && StringUtil.StringtoInteger(e6.p602)==2
					 && e7!=null && StringUtil.StringtoInteger(e7.p602)==2
							)
						return mensaje1;
				}
				else {
					if(	(e2!=null && StringUtil.StringtoInteger(e2.p602)==1)
					 || (e3!=null && StringUtil.StringtoInteger(e3.p602)==1)
					 || (e4!=null && StringUtil.StringtoInteger(e4.p602)==1)
					 || (e5!=null && StringUtil.StringtoInteger(e5.p602)==1)
					 || (e6!=null && StringUtil.StringtoInteger(e6.p602)==1)
					 || (e7!=null && StringUtil.StringtoInteger(e7.p602)==1)
							)
						return mensaje2;
				}
				
				boolean desayunoEscolar = inCgGrupo.getCheckBoxInput("P7013").isChecked();
				Cap602AEntity ea1 = enaho01Service.findCap602AEntity(hogar, "1");
				if(desayunoEscolar) {					
					if(ea1!=null && StringUtil.StringtoInteger(ea1.p602a1)==2)
						return mensaje1;
				}
				else {
					if(ea1!=null && StringUtil.StringtoInteger(ea1.p602a1)==1)
						return mensaje2;
				}
				
				boolean almuerzoEscolar = inCgGrupo.getCheckBoxInput("P7014").isChecked();
				Cap602AEntity ea2 = enaho01Service.findCap602AEntity(hogar, "2");
				
				if(almuerzoEscolar) {					
					if(ea2!=null && StringUtil.StringtoInteger(ea2.p602a1)==2)
						return mensaje1;
				}
				else {
					if(ea2!=null && StringUtil.StringtoInteger(ea2.p602a1)==1)
						return mensaje2;
				}
				
				boolean atencionAlimentaria = inCgGrupo.getCheckBoxInput("P7015").isChecked();
				Cap602AEntity ea3 = enaho01Service.findCap602AEntity(hogar, "3");
				Cap602AEntity ea4 = enaho01Service.findCap602AEntity(hogar, "4");
				Cap602AEntity ea5 = enaho01Service.findCap602AEntity(hogar, "5");

				if(atencionAlimentaria) {
					if(	   ea3!=null && StringUtil.StringtoInteger(ea3.p602a1)==2
						&& ea4!=null && StringUtil.StringtoInteger(ea4.p602a1)==2	
						&& ea5!=null && StringUtil.StringtoInteger(ea5.p602a1)==2		
							)
						return mensaje1;
				}
				
				else {
					if(	   (ea3!=null && StringUtil.StringtoInteger(ea3.p602a1)==1)
						|| (ea4!=null && StringUtil.StringtoInteger(ea4.p602a1)==1)	
						|| (ea5!=null && StringUtil.StringtoInteger(ea5.p602a1)==1)		
								)
						return mensaje2;
				}

				return null;
			}
		})
		;
		f.agregar(inCgGrupo);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap700Fragment.this,false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap700Fragment.this,false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}
		
		f.setRequeridoInicial(true);
		
//		cg701 = cgGrupo;		
//		spn702 = spnPersona;
//		spn703 = spnGrupo;
	}
	
	@Override
	protected void onCambioCgGrupo(String valor) throws Exception {
		super.onCambioCgGrupo(valor);
		
		Boolean r = valor.equals("9");
		if (r) {
			if (tabla.getData().isEmpty()) {
				inPersona.setRelevancia(false);
			} else {
				AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
				d.setTitle("Advertencia");
				d.setMensaje("Ha ingresado previamente información sobre programas sociales, la cual será eliminada, ¿Desea continuar?");
				d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
					@Override
					public void onCerrar() throws Exception {
						cargarTabla();
					}
					@Override
					public void onCancelar() throws Exception {
						inCgGrupo.getCheckBoxInput("P7019").setValor("0");
						for (int i=0; i < tempChk701.length();i++){
							char opcion = tempChk701.charAt(i);
							for (int j=1; j <= 8; j++){
								if (Character.getNumericValue(opcion) == j) inCgGrupo.getCheckBoxInput("P701"+j).setValor(""+j);
							}
						}
					}
					@Override
					public boolean onAceptar() throws Exception {
						List<Cap700BEntity> personas =findCapPersonaEntity(hogar);
						for (Cap700BEntity item:personas ){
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
				inPersona.setRelevancia(false);
			}
			else {
				inPersona.setRelevancia(true);
			}
		}
		
	}


	@Override
	protected Entity findCapPersonaEntity(Hogar hogar, String cPersona,	String cGrupo) {
		return enaho01Service.findCap700PersonaEntity(hogar, cPersona, cGrupo);//c702, c703
	}

	@Override
	protected String findSiguienteNumeroPersonaCap(Hogar hogar) throws SQLException {
		return enaho01Service.findSiguienteNumeroPersonaCap700(hogar);//c702n
	}

	@Override
	protected List<Cap700BEntity> findCapPersonaEntity(Hogar hogar) {
		return enaho01Service.findCap700PersonaEntity(hogar);
	}
	
	@Override
	protected Cap700AEntity findCapEntity(Hogar hogar) throws SQLException {
		Cap700AEntity c = enaho01Service.findCap700AEntity(hogar);
		return c;
	}
	
	@Override
	protected void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo, String grupo) throws Exception {
		enaho01Service.eliminarCap700PersonaHogar(hogar, codigoPersona, codigo,grupo);
	}
	
	protected void eliminarCapPersonaHogar(Hogar hogar, String codigoPersona, String codigo,String grupo) throws Exception {
		enaho01Service.eliminarCap700PersonaHogar(hogar,codigoPersona, codigo, grupo);
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearDialog(String codigoRenglon, String cPersona, String cGrupo) {
		P700Dialog dialogo = new P700Dialog(); 		
		dialogo.setP702n(codigoRenglon);
		dialogo.setP702(cPersona);
		dialogo.setP703(cGrupo);
		dialogo.setFecha(fechaTemp);
		return dialogo;
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		super.cargarDatosOrThrow();
		//Date fecha = hogarService.getFechaEntrevista(hogar);
		Date fecha = null;
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
			if(fv==null || StringUtil.esVacioONulo(fv.fecha700)) {
				fecha = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha);
				txtHora.setValue(hora);
			} else {
				fecha = enaho01Service.findFecha700(getActivity(),hogar);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}
			
			Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
			fechaTemp = DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO);
			
		} else {
			inFecha = null; inHora=null;
			fecha = enaho01Service.findFecha700(getActivity(),hogar);
			fechaTemp = null;
		} // Modo DIGITADOR.docx
		
		
		Periodo interv = DateUtil.getUltimosMeses(3,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		
		
		TextView view = (TextView)ly701.getChildAt(0);
		String temp = view.getText().toString();				
		String tempPreg = getResources().getString(R.string.p701);
		replaceText(ly701, Util.getListHashMap(temp, tempPreg));				
		replaceText(ly701, Util.getListHashMap("$", a+" a "+b));
		
		tempChk701 = inCgGrupo.getValor();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			inPersona.setRelevanciaFija(false);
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
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c700));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.c700_hint1));	
		contenedor.addView(createQuestionSection(R.string.informante, spnInformante));		
		contenedor.addView(ly701 = createQuestionSection(R.string.p701, 
				createQuestionLabel(R.string.acepte_alternativas), 
				cgGrupo));
		contenedor.addView(ly702 = createQuestionSection(R.string.p702, 
				EnahoUtil.getAviso(this.getActivity(), R.string.p702_hint),
				spnPersona) );		
		contenedor.addView(ly703 = createQuestionSection(R.string.p703,spnGrupo));
		contenedor.addView(ly704 = createQuestionSection(tabla.getTableView()));
		inPersona.setContenedor(new ContenedorGoneView(ly702,ly703,ly704));
		
		LinearLayout ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
		
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "700", "1", this);
	}

	@Override
	protected int getStringIdGrupo() {
		return R.string.PROGRAMA_SOCIAL;
	}
	
	@Override
	protected void abrirDialog(String codigo, String cPersona, String cGrupo) {
		//int c = Integer.parseInt(codigo);
		//if(c>14) {
		//	getCuestionarioContext().mostrarMensaje("Solo se permite el ingreso de hasta 14 personas");
		//	return ;
		//}
		
		Cap200Entity p = enaho01Service.findCap200EntityByID(hogar, cPersona);
		int edad = StringUtil.StringtoInt(p.p208a);
		//PREGUNTA: P704 PROGRAMAS DE AYUDA ALIMENTARIA – SEGÚN LUGAR ¿DÓNDE LO RECIBIÓ?
		if(cGrupo.equals("05")) {//Ver Modulo 700_703
			if(edad>=5) {
				getCuestionarioContext().mostrarMensaje("Por la edad no le corresponde");
				return ;
			}
		}
		//PREGUNTA: P704 PROGRAMAS DE AYUDA ALIMENTARIA – SEGÚN LUGAR ¿DÓNDE LO RECIBIÓ?
		else if(cGrupo.equals("03") || cGrupo.equals("04")) {
			if(edad < 3 || edad > 20) {
				getCuestionarioContext().mostrarMensaje("Por la edad no le corresponde, solo para miembros de 3 a 20 años");
				return ;
			}
		}
		
		super.abrirDialog(codigo, cPersona, cGrupo);
	}

	@Override
	protected String getMensajeGrupoNoSeleccionado(String cRenglon) {
		return "El renglon Nº "+cRenglon+" tiene un programa social no seleccionado en P701";
	}

}
