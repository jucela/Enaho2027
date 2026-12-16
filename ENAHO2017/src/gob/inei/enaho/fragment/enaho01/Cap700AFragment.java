package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.dialog.P700ADialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap700CEntity;
import gob.inei.enaho.model.entity.Cap700DEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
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

public class Cap700AFragment 
extends AbstractCap700800Fragment<Cap700DEntity> {

	private static final String FRAGMENTO = "700A";
	private RegistroImpl rlt;
	
	//CheckGroupOtherField cg701;	
	//public SpinnerField spn702;	
	//public SpinnerField spn703;
	
	LinearLayout ly710;
	LinearLayout ly711;
	LinearLayout ly712;
	LinearLayout ly713;
	//LinearLayout ly715;
	String tempChk710;	

//	GridComponentEnaho grid715;
//	public RadioGroupOtherField rg714;
//	public Input1 in714;
//	
//	public IntegerField txt715a;
//	public Input1 in715a;
//	
//	public IntegerField txt715b;
//	public Input1 in715b;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public String fechaTemp;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public ConglomeradoEntity conglomerado;

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 700A";
	}

	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		super.buildFields();
		
		conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		int mes = StringUtil.StringtoInt(conglomerado.mes);
		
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
					guardarValor(reg,"P71016");
					guardarValor(reg,"P71017");
					guardarValor(reg,"P71018");
					guardarValor(reg,"P71019");
					guardarValor(reg,"P71020");
					guardarValor(reg,"P71021");
					guardarValor(reg,"P71022");
				}
				
				enaho01Service.guardarCap700A(reg);
				
				if (inFecha!=null && inHora!=null) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha700A(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else
					enaho01Service.guardarFecha700A(getActivity(),hogar, null);  //Modo DIGITADOR.docx
				
				//enaho01Service.guardarFecha700A(hogar);
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inInformante.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		inInformante.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho01Service.findInformanteCap700A(hogar) == null ? "" : enaho01Service.findInformanteCap700(hogar);
				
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
								
							enaho01Service.eliminar700C(hogar);
							enaho01Service.eliminar700D(hogar);
							
							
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
		
		f.agregar("CODINFOR", inInformante);
		
		Map<String,String> map = EnahoUtil.getMap710();
		
		LabelComponent lb0 = new LabelComponent(getActivity()).size(WRAP_CONTENT, MATCH_PARENT);	
		lb0.setText("PROGRAMAS SOCIALES NO ALIMENTARIOS PERMANENTES");
		inCgGrupo.getView().addView(lb0);
		
		inCgGrupo
		.agregar("1", map.get("1"), "P7101")
		.agregar("2", map.get("2"), "P7102")
		.agregar("3", map.get("3"), "P7103")

		.agregar("6", map.get("6"), "P7106")
		.agregar("7", map.get("7"), "P7107")
		.agregar("8", map.get("8"), "P7108")
		//.agregar("9", map.get("9"), "P7109")
		
		.agregar("28",map.get("28"),"P71028")
		.agregar("15",map.get("15"),"P71015")
		.agregar("4", map.get("4"), "P7104")
		.agregar("5", map.get("5"), "P7105")
		.agregar("10",map.get("10"),"P71010")
		.agregar("33",map.get("33"), "P71033")
		.agregar("34",map.get("34"), "P71034")
		.agregarOtro("11", "Otro/a?", "P71011", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				//El número de ocurrencia está conforme el PDA (Modulo_700_710B.vb)
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "11");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "11", valor);				
			}
		})
		.agregarOtro("12", "Otro/a?", "P71012", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "12");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "12", valor);				
			}
		});
		
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), hogar)) {
			
			if(Configuracion.nANHO>2022 || (Configuracion.nANHO==2022 && mes>=5)){
				//inCgGrupo.agregar("28", map.get("28"), "P71028");
				//inCgGrupo.agregar("34", map.get("34"), "P71034");
			}
			
//			inCgGrupo
//			.agregar("16", map.get("16"), "P71016")
//			.agregar("17", map.get("17"), "P71017")
//			.agregar("18", map.get("18"), "P71018")
//			.agregar("19", map.get("19"), "P71019")
//			;
			
			LabelComponent lbl = new LabelComponent(getActivity()).size(WRAP_CONTENT, MATCH_PARENT);	
			lbl.setText("OTROS INGRESOS ECONÓMICOS TEMPORALES");
			inCgGrupo.getView().addView(lbl);
			
			inCgGrupo
			.agregar("20", map.get("20"), "P71020")
			.agregar("21", map.get("21"), "P71021");
			//.agregar("22", map.get("22"), "P71022");
			//.agregar("29", map.get("29"), "P71029");
			
			if(Configuracion.nANHO>2022 || (Configuracion.nANHO==2022 && mes>=5)) {
				//inCgGrupo				
				//.agregar("29", map.get("29"), "P71029")
				//.agregar("30", map.get("30"), "P71030")
				//.agregar("31", map.get("31"), "P71031")
				//.agregar("32", map.get("32"), "P71032")			
				//;
			}
			
//			inCgGrupo.agregar("33", map.get("33"), "P71033");			
		}
		
		inCgGrupo
//		.agregarOtro("11", "Otro/a?", "P71011", new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				//El número de ocurrencia está conforme el PDA (Modulo_700_710B.vb)
//				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "11");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01Service.guardarOtrosHogar(hogar, "P710", "11", valor);				
//			}
//		})
//		.agregarOtro("12", "Otro/a?", "P71012", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "12");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01Service.guardarOtrosHogar(hogar, "P710", "12", valor);				
//			}
//		})
		.agregarOtro("13", "Otro/a?", "P71013", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "13");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "13", valor);
			}
		})
/*		.agregarOtro("23", "Otro/a?", "P71023", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "23");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "23", valor);
			}
		})
		.agregarOtro("24", "Otro/a?", "P71024", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "24");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "24", valor);
			}
		})
		.agregarOtro("25", "Otro/a?", "P71025", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "25");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "25", valor);
			}
		})
		.agregarOtro("26", "Otro/a?", "P71026", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "26");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "26", valor);
			}
		})
		.agregarOtro("27", "Otro/a?", "P71027", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "27");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P710", "27", valor);
			}
		})*/
		.agregarExclusivo("14", "NO RECIBIÓ", "P71014")
		.setEtiquetaCorta("710")	
		//.setLongitudOpcion(2, "0")
		;
		f.agregar(inCgGrupo);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap700AFragment.this,false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap700AFragment.this,false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}
		
//		rg714 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		in714 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg714)
//		.agregar("1", "Sí")
//		.agregar("2", "No")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				if(valor.equals("1")) {
//					in715a.setRelevancia(true);
//					in715b.setRelevancia(true);
//				}
//				else {
//					in715a.setRelevancia(false);
//					in715b.setRelevancia(false);
//				}
//			}
//		});
//		f.agregar("P714",in714);
//		
//		txt715a = EnahoUtil.getIntegerField(getActivity(), altoComponente)
//				.maxLength(2);		
//		in715a = new IntegerFieldInput(txt715a);
//		f.agregar("P715A", in715a);
//		
//		txt715b = EnahoUtil.getIntegerField(getActivity(), altoComponente)
//				.maxLength(2);		
//		in715b = new IntegerFieldInput(txt715b);
//		f.agregar("P715B", in715b);
//		
//		grid715 = new GridComponentEnaho(this.getActivity(),2);		
//		grid715.agregarLabelComponent(R.string.nveces, altoComponente, 200);
//		grid715.addComponent(txt715a);
//		grid715.agregarLabelComponent(R.string.nsemanas, altoComponente, 200);
//		grid715.addComponent(txt715b);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void onCambioCgGrupo(String valor) throws Exception {
		super.onCambioCgGrupo(valor);
		//se agrego validacion del checkbox 14 porque el valor de 1 y 4 de concatena
		// doc SistemaEntrevistas - desaparecen 711 y 712.docx
		CheckBoxField chb14=  cgGrupo.getCheckBoxField("14");
		Boolean r = valor.equals("14") && chb14.isChecked();
		if (r) {
			//inPersona.setRelevancia(false);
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
						inCgGrupo.getCheckBoxInput("P71014").setValor("0");
						for (int i=0; i < tempChk710.length();i++){
							char opcion = tempChk710.charAt(i);
							for (int j=1; j <= 18; j++){
								if (Character.getNumericValue(opcion) == j) inCgGrupo.getCheckBoxInput("P710"+j).setValor(""+j);
							}
						}
					}
					@Override
					public boolean onAceptar() throws Exception {
						List<Cap700DEntity> personas =findCapPersonaEntity(hogar);
						for (Cap700DEntity item: personas){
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
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		super.cargarDatosOrThrow();		
		//Date fecha = enaho01Service.findFecha600(hogar);		
		Date fecha = null;
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
			if(fv==null || StringUtil.esVacioONulo(fv.fecha700a)) {
				fecha = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha);
				txtHora.setValue(hora);
			} else {
				fecha = enaho01Service.findFecha700A(getActivity(),hogar);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}
			
			Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
			fechaTemp = DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO);
			
		} else {
			inFecha = null; inHora=null;
			fecha = enaho01Service.findFecha700A(getActivity(),hogar);
			fechaTemp = null;
		} // Modo DIGITADOR.docx
		
		Periodo interv = DateUtil.getUltimosMeses(12*3,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		
		TextView view = (TextView)ly710.getChildAt(0);
		String temp = view.getText().toString();				
		String tempPreg = getResources().getString(R.string.p710);
		replaceText(ly710, Util.getListHashMap(temp, tempPreg));				
		replaceText(ly710, Util.getListHashMap("$", a+" a "+b));
		
		tempChk710 = inCgGrupo.getValor();
		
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
	protected Entity findCapPersonaEntity(Hogar hogar, String cPersona,	String cGrupo) {
		return enaho01Service.findCap700APersonaEntity(hogar, cPersona, cGrupo);
	}

	@Override
	protected String findSiguienteNumeroPersonaCap(Hogar hogar) throws SQLException {
		return enaho01Service.findSiguienteNumeroPersonaCap700A(hogar);
	}

	@Override
	protected List<Cap700DEntity> findCapPersonaEntity(Hogar hogar) {
		return enaho01Service.findCap700APersonaEntity(hogar);
	}
	
	@Override
	protected Cap700CEntity findCapEntity(Hogar hogar) throws SQLException {
		Cap700CEntity c = enaho01Service.findCap700CEntity(hogar);		
		return c;
	}
	
	@Override
	protected void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo, String grupo) throws Exception {
		enaho01Service.eliminarCap700APersona(hogar, codigoPersona, codigo, grupo);
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearDialog(String codigoRenglon, String cPersona, String cGrupo) {
		P700ADialog dialogo = new P700ADialog(); 		
		dialogo.setP711n(codigoRenglon);
		dialogo.setP711(cPersona);
		dialogo.setP712(cGrupo);
		dialogo.setFecha(fechaTemp);
		return dialogo;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c700a));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.c700a_hint1));	
		contenedor.addView(createQuestionSection(R.string.informante, spnInformante));		
		contenedor.addView(ly710 = createQuestionSection(R.string.p710, R.string.acepte_alternativas, cgGrupo));		
		
		contenedor.addView(ly711 = createQuestionSection(R.string.p711, 
				EnahoUtil.getAviso(this.getActivity(), R.string.p702_hint),
				spnPersona) );		
		contenedor.addView(ly712 = createQuestionSection(R.string.p712,spnGrupo));		
		contenedor.addView(ly713 = createQuestionSection(tabla.getTableView()));
		inPersona.setContenedor(new ContenedorGoneView(ly711,ly712,ly713));
//		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.c714));
//		contenedor.addView(createQuestionSection(R.string.p714, rg714));
//		contenedor.addView(ly715 = createQuestionSection(R.string.p715, grid715.component()));
//		in715a.setContenedor(new ContenedorGoneView(ly715));
		
		LinearLayout ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "700A", "1", this);
	}

	@Override
	protected int getStringIdGrupo() {
		return R.string.PROGRAMA_SOCIAL;
	}
	
	@Override
	protected void abrirDialog(String codigo, String cPersona, String cGrupo) {
				
		Cap200Entity p = enaho01Service.findCap200EntityByID(hogar, cPersona);
		int edad_meses = StringUtil.StringtoInt(p.p208b);
		int edad_anhos = StringUtil.StringtoInt(p.p208a);
		if(cGrupo.equals("01")) {
			if(edad_meses>0 && edad_meses<6) {
				getCuestionarioContext().mostrarMensaje("Por la edad no le corresponde");
				return ;
			}
			if(!(edad_anhos<=5)) {//El programa Wawa wasi es para niñas y niños menores de 47 meses de edad /5 años @observacion Capítulo 700A Programa Social No Alimentario - Marisol 09-02-2016 - copia
				getCuestionarioContext().mostrarMensaje("Por la edad no le corresponde");
				return ;
			}
		}
		else if(cGrupo.equals("05")) {
			if(edad_anhos < 50) {
				getCuestionarioContext().mostrarMensaje("Por la edad no le corresponde");
				return ;
			}
		}
		
		else if(cGrupo.equals("10")) {
			if(!(edad_anhos>=15 && edad_anhos <= 27)) {//Pedido de Yamile
				getCuestionarioContext().mostrarMensaje("Por la edad no le corresponde");
				return ;
			}
		}
		
		super.abrirDialog(codigo, cPersona, cGrupo);
	}
	
	@Override
	protected String getMensajeGrupoNoSeleccionado(String cRenglon) {
		return "El renglon Nº "+cRenglon+" tiene un programa social no seleccionado en P710";
	}
}