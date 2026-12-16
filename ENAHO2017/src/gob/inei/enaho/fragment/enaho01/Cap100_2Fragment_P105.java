package gob.inei.enaho.fragment.enaho01;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P107BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap100_2Fragment_P105 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "100_2";
	private RegistroImpl rlt;
	
	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rg105;
	public Input1 in105;
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txt105b;
	public Input1 in105b;
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txt106;
	public Input1 in106;
	@FieldAnnotation(orderIndex = 4)
	public RadioGroupOtherField rg106a;
	public Input1 in106a;
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rg106b;
	public Input1 in106b;
	
	public GridFormComponent grid107b;
	GridFormComponentInput in107b;
	@FieldAnnotation(orderIndex = 6)	
	public RadioGroupOtherField rg107b1;
	@FieldAnnotation(orderIndex = 7)	
	public RadioGroupOtherField rg107b2;
	@FieldAnnotation(orderIndex = 8)	
	public RadioGroupOtherField rg107b3;
	@FieldAnnotation(orderIndex = 9)	
	public RadioGroupOtherField rg107b4;
	@FieldAnnotation(orderIndex = 10)	
	public RadioGroupOtherField rg107e;
	public Input1 in107e;
	public IntegerField txt107d;
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
		
	private Formulario f;
	private Hogar hogar;
	
	private LinearLayout ly107b;
	private Formulario f107b;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
	public Cap100PanelEntity cap100panel;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 100";
	}
	
	@Override
	protected void buildFields() throws Exception {		
		f107b = new Formulario(this.getCuestionarioContext());
				
		f = new Formulario(this.getCuestionarioContext());
				
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				enaho01Service.guardarCap100(reg);
				
				if (inFecha!=null && inHora!=null) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha100(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else enaho01Service.guardarFecha100(getActivity(),hogar, null);  //Modo DIGITADOR.docx
				
				//enaho01Service.guardarFecha100(hogar,null);//para hogar > 1
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		rg105 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente)
		.callback("onchange105");
		
		in105 = new RadioGroupOtherFieldInput(rg105)
		.agregar("1", "¿Alquilada?")
		.agregar("2", "¿Propia, totalmente pagada?")
		.agregar("3", "¿Propia, por invasión?")
		.agregar("4", "¿Propia, comprándola a plazos?")
		.agregar("5", "¿Cedida por centro de trabajo?")
		.agregar("6", "¿Cedida por otro hogar o institución?")
		.agregarOtro("7", "¿Otra forma?",new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P105", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P105", "1", valor);
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(getNumHogar().equals("1")) {		
//					String c101 =  enaho01Service.findCap100ValorByColumna(hogar, "P101");
					String c101 = viviendaService.findVivienda(hogar).p101;
					if(c101!=null) {
						String c105A = valor;
						boolean ok = false;
			           
					   if(c101.matches("[1234678]") && c105A.matches("[1-7]")) {
					        ok = true;
					   }
					   else if(c101.matches("[5]") && c105A.matches("[2-7]")) {
					        ok = true;
					   }
					   
					   //ANTES
					   /*
					   if(c101.matches("[1235678]") && c105A.matches("[1-7]")) {
					        ok = true;
					   }
					   else if(c101.matches("[4]") && c105A.matches("[1-7]")) {
					        ok = true;
					   }
					   */
					
					   if(!ok) {
						   return "No se relaciona con el Tipo de Vivienda " + c101;
					   }
					}
				 }
				
				 return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) {
					in106.setRelevancia(false);
					in106a.setRelevancia(false);				
					in106b.setRelevancia(false);
				} 
				else if(valor.matches("[567]")) {
					in106a.setRelevancia(false);				
					in106b.setRelevancia(false);	
				}
				else {//p105=2,3,4
					in106.setRelevancia(true);
					in106a.setRelevancia(true);				
					in106b.setRelevancia(true);
				}
				
				if(!valor.equals("1")) in106.setRelevancia(true);				
				
				in105b.setRelevancia(valor.matches("[14]"));//1 o 4	
				
				if(!valor.equals("7")) {
					if(in105b.isRelevante() && (!isCargaInicial()) ) {
						ViewUtil.aparecerTeclado(txt105b);
					}
					else if(in106.isRelevante() && (!isCargaInicial()) ) {
						ViewUtil.aparecerTeclado(txt106);
					}
				}
			}
		})
		.addAdvertencia(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				if((!valor.isEmpty()) && cap100panel!=null) {
					if ("2".equals(cap100panel.p105a) && !valor.matches("[2]"))
						return "Siendo vivienda panel la información registrada es diferente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones";
				}
				return null;
			}
		})
		;
		f.agregar("P105A",in105);
				
		/////////////////////
		txt105b = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in105b = new IntegerFieldInput(txt105b)
		//.setTipo(TipoDato.DECIMAL)
		//.setPositivo()
		.setLongitudMaxima(5)
		.setOmitible(true,Input.MISSING_5)
		//.setRelevancia(false)
		;
		f.agregar("P105B",in105b);
		
		
		/////////////////////////
		txt106 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in106 = new IntegerFieldInput(txt106)
		.setMinimo(1)
		.setLongitudMaxima(5)
		.setOmitible(true,Input.MISSING_5)
		.setPositivo()
		;
		f.agregar("P106",in106);
		/////////////////////////
		rg106a = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in106a = new RadioGroupOtherFieldInput(rg106a)
		.agregar("1", "Si")
		.agregar("2", "No")
		.agregar("3", "En trámite de titulación")		
		.setOmitible(true, "9")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//FLUJO
				if(valor.equals("1")) {
					in106b.setRelevancia(true);}
				else {
					in106b.setRelevancia(false);}
				//PANEL- 3. TITULO DE LA VIVIENDA (P106A)
				if((!valor.isEmpty()) && cap100panel!=null) {
					if(cap100panel.p106a!=null) {
						if (valor.matches("[2-3]") && cap100panel.p106a.equals("1"))
							getCuestionarioContext().mostrarMensaje(in106a.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					}										
				}					
			}
		})		
		;
		f.agregar("P106A",in106a);
		
		/////////////////////////
		rg106b = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in106b = new RadioGroupOtherFieldInput(rg106b)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOmitible(true, "9")
		;
		f.agregar("P106B",in106b);
		/////////////////////////
		
		//Ver c1cap100_02_5_1122		
		grid107b = new GridFormComponent(this,altoComponente+30, 500, P107BDialog.class,false,1);
		grid107b.setMostrarValorSiNo(true);
		grid107b.addComponent(new LabelComponent(getActivity()));
		grid107b.addComponent(new LabelComponent(getActivity()));
		grid107b.addComponent(new LabelComponent(getActivity()).text("P107D").textSize(18).negrita());
		
		grid107b.setOnGuardar(new OnGuardarLimpiarPregunta() {			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				String codigo = item.getCodigo();
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("P107C"+codigo+"1", null);
				reg.agregar("P107C"+codigo+"2", null);
				reg.agregar("P107C"+codigo+"3", null);
				reg.agregar("P107C"+codigo+"4", null);
				//reg.agregar("P107C"+codigo+"5", null);
				reg.agregar("P107C"+codigo+"6", null);
				reg.agregar("P107C"+codigo+"7", null);
				reg.agregar("P107C"+codigo+"8", null);
				reg.agregar("P107C"+codigo+"9", null);
				reg.agregar("P107D"+codigo,null);
				enaho01Service.guardarOtrosHogar(hogar, "P107C", codigo, null);				
				enaho01Service.guardarCap100(reg);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				
			}

			@Override
			public List<Item> onAntesGuardar() throws Exception {
				return null;
			}

			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
		});
		
		in107b = new GridFormComponentInput(grid107b);
		rg107b1 = procesar107b(in107b,"1",R.string.p107b_1);
		rg107b2 = procesar107b(in107b,"2",R.string.p107b_2);
		rg107b3 = procesar107b(in107b,"3",R.string.p107b_3);
		rg107b4 = procesar107b(in107b,"4",R.string.p107b_4);		
		f.agregar(in107b);
		
		grid107b.component();
		
		////////////////////////////
		rg107e = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		in107e = new RadioGroupOtherFieldInput(rg107e)
//		.agregar("1", "Si")
//		.agregar("2", "No")
//		.setEtiquetaCorta("P107E");
//		f.agregar("P107E", in107e);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap100_2Fragment_P105.this, false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap100_2Fragment_P105.this, false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}
		
		inicializarFormulario(f);
	}
	
	@Override
	protected void onFinalizarCargaInicial() {
		f.setGuardarOnCambioValor(true);
	}
	
	public void onchange105(FieldComponent comp) throws Exception {
		//String valor = comp.getValue().toString();	
	}
	
	//public void onChange107b(FieldComponent comp) throws Exception {		
	//}
	
	private RadioGroupOtherField procesar107b(final GridFormComponentInput grid107b, String key,int etiquetaID) throws Exception {
		RadioGroupOtherFieldInput in = grid107b.agregar(key,etiquetaID,"P107B"+key);
		in.getView().size(altoComponente, 230);
		
		IntegerField txt107d = new IntegerField(getActivity()).size(altoComponente, 110).readOnly();
		grid107b.getView().addComponent(txt107d);
		
		final IntegerFieldInput in107d = new IntegerFieldInput(txt107d);
		f107b.agregar("P107D"+key, new IntegerFieldInput(txt107d));
		in.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//in107e.setRelevancia(grid107b.contieneValor("1"));
				if (valor.equals("2")) {
					in107d.setValor("");
				}
			}	
		});
		return in.getView();
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LinearLayout ly;
		
		LabelComponent lblTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_hogar);

		contenedor.addView(lblTitulo);		
		ly = createQuestionSection(R.string.p105b,txt105b);
		in105b.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(createQuestionSection(R.string.p105,rg105,ly));		
		
		contenedor.addView(ly=createQuestionSection(R.string.p106,Gravity.CENTER, LinearLayout.HORIZONTAL, new LabelComponent(this.getActivity()).negrita().text("S/."),txt106));
		in106.setContenedor(new ContenedorGoneView(ly));
		
		ly = createQuestionSection(R.string.p106b,rg106b);
		in106b.setContenedor(new ContenedorGoneView(ly));
		LinearLayout ly2;
		contenedor.addView(ly2=createQuestionSection(R.string.p106a,rg106a,ly));
		in106a.setContenedor(new ContenedorGoneView(ly2));
				
		contenedor.addView(ly107b = createQuestionSection(R.string.p107b,grid107b));
		in107b.setContenedor(new ContenedorGoneView(ly107b));
		
//		LinearLayout ly107e;
//		contenedor.addView(ly107e = createQuestionSection(R.string.p107e,rg107e));
//		in107e.setContenedor(new ContenedorGoneView(ly107e));
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		hogar = getActivityParent().getHogar();
		
		Cap100Entity cap100 = enaho01Service.findCap100EntityByHogar(hogar);
		if(hogarService.ultimoResultadoEsRechazado(hogar) && !cap100.tieneP105A_107E()) {
			//getActivityParent().retroceder();//entra en un bucle infinito
			getActivityParent().nextFragment(getPaginaAnterior());
		}
		else {
			return true;
		}	
	
		return false;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {		
		hogar = getActivityParent().getHogar();
		rlt = hogarService.guardarLogTiempo(hogar,null,null,FRAGMENTO);
		
		cap100panel = enaho01Service.findCap100PanelByHogar(hogar, (Configuracion.nANHO-1)+"");
		
		//Date dFecha = hogarService.getFechaEntrevista(hogar);
		Date dFecha = enaho01Service.findFecha100(getActivity(),hogar);
		
		Periodo p = DateUtil.getUltimosMeses(12, dFecha);
		TextView tv = (TextView) ly107b.getChildAt(0);		
		String texto = tv.getText().toString();
		tv.setText(texto
				.replace("{0}",DateUtil.DateToNombreMes_Anho(p.getInicio()))
				.replace("{1}",DateUtil.DateToNombreMes_Anho(p.getFin()))
				);
		
		List<String> columnas = f.getNombresInputsEnTotal();
		RegistroImpl r = enaho01Service.findCap100ByHogar(hogar,columnas);
		f.update(r);
		
		actualizar107b();
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
			if(fv==null || StringUtil.esVacioONulo(fv.fecha100)) {
				Date fecha = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha);
				txtHora.setValue(hora);
			} else {
				Date fecha = enaho01Service.findFecha100(getActivity(),hogar);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}			
		} else {
			inFecha = null; inHora=null;			
		} // Modo DIGITADOR.docx
			
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			in106a.setRelevanciaFija(false);
			in106b.setRelevanciaFija(false);
			in107b.setRelevanciaFija(false);
			//in107e.setRelevanciaFija(false);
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
	
	public void actualizar107b() throws Exception {
//		List<String> columnas = new ArrayList<String>();
//		columnas.add("P107D1");
//		columnas.add("P107D2");
//		columnas.add("P107D3");
//		columnas.add("P107D4");
		List<String> columnas = f107b.getNombresInputsEnTotal();
		RegistroImpl r = enaho01Service.findCap100ByHogar(hogar,columnas);
		f107b.update(r);
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		//AndroidUtil.mostrarToast(getActivity(), JsonUtil.toJSON(f));
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "100", "1", this);
	}

	@Override
	public Integer getPaginaAnterior() throws Exception {
		int ord = Integer.parseInt(hogar.getOrden());		
		if(ord>1)
			return FragmentoEnaho.APERTURA_HOGAR1.ordinal();					
		return super.getPaginaAnterior();
	}
	
}
