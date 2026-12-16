package gob.inei.enaho.fragment.enaho01;


import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.SpannableString;
import android.text.style.BulletSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.Cap100BAguaSeguraEntity;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap100_5_AguaSeguraFragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "100_5";
	private RegistroImpl rlt;
	
	//El área de Metodología pidió no incluir informante
	//public SpinnerField spnInformante;
	//SpinnerFieldInput inInformante;
	
	public RadioGroupOtherField rg110a1;//REENTREVISTA
	Input1 in110a1;//REENTREVISTA
	
	GridComponentEnaho grid110a;	
	GridComponentEnaho grid110b;
	public SpinnerField spn110a;
	Input1 in110a;
	ButtonComponent btnAgua;
	
	Hogar hogar;
	
	//@FieldAnnotation(orderIndex = 3)
	public RadioGroupOtherField rg110D;
	public RadioGroupOtherFieldInput in110D;
		
	public RadioGroupOtherField rg110D1;//REENTREVISTA
	public RadioGroupOtherFieldInput in110D1;//REENTREVISTA
	
	public RadioGroupOtherField rg110E;
	public RadioGroupOtherFieldInput in110E;
	
	TextField txtCalidad;
	TextField txtCodigo;
	TextView txt2;
	TextView txt3;
	TextView txt4;
	TextView txt5;
	TextView txt6;
	
	public DecimalField txt110am;
	Input1 in110am;
	
	public CheckBoxField cb110a_4;
	
	public String fechaInicio; 
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
		
	Formulario f;
	Formulario f2;
	//public Boolean activar110D;
	
	TextView tvReentrevista1;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 100 - AGUA SEGURA";
	}
	
	private void codificar110A(RegistroImpl reg) {
		try {
			
			double monto = Double.parseDouble(reg.getValorString("P110AM"));
			//DecimalFormat df = new DecimalFormat("#.00");
			//df.format(monto);
			if(monto<0.1)
				reg.agregar("P110A", "3");
			else if(monto<0.5)
				reg.agregar("P110A", "2");
			else if(monto<9)
				reg.agregar("P110A", "1");
			else {
				if(cb110a_4.isChecked())
					reg.agregar("P110A", "4");
				else
					reg.agregar("P110A", "9");
			}
		}
		catch(Exception e) {
			//Si ocurre una excepción ya no recodifica
		}
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getActivityParent());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				if(hogar!=null) {
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					if(f.isValido() && !in110am.getValor().equals("9.9"))
						reg.agregar("COMPLETO", "1");
					codificar110A(reg);
					enaho01Service.guardarCap100AguaSegura(reg);
					obtenerAgua();
					
					hogarService.guadarLogTiempo(rlt);
				}
			}
		});
		
		f2 = new Formulario(getActivityParent());
		f2.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				if(hogar!=null) {
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					if (in110am.getValor()!=null && in110am.getValor().equals("9.9")) {
						reg.agregar("P110D","9");
						reg.agregar("P110E","9");
					}
					if(f2.isValido())
						reg.agregar("COMPLETO", "1");															
					
					enaho01Service.guardarCap100(reg);
				}
			}
		});
	
		
//		spnInformante = EnahoUtil.getSpinnerField(getActivity(), altoComponente, 600);
//		inInformante = new SpinnerFieldInput(spnInformante);
//		f.agregar("CODINFOR", inInformante);
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			
			rg110a1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
			in110a1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110a1)
			.agregar("1", "SI")
			.agregar("2", "NO")
			.setEtiquetaCorta("110A1")
			.setOnCambioValorListener(new OnCambioValor1Listener() {				
				@Override
				public void onCambioValor(String valor) throws Exception {
					boolean r = "1".equals(valor);
					in110D.setRelevancia(r);
					in110D1.setRelevancia(r);
					//f2.setRelevancia(r);//no funciona cuando avanzo y retrocedo
				}
			})
			;
			f.agregar("P110A1", in110a1);
		}
		
		btnAgua = new ButtonComponent(getActivity());
		btnAgua.setSize(200, altoComponente);
		btnAgua.setText("Ver mas...");
		btnAgua.setOnClickListener(new View.OnClickListener() {			
			@Override	
			public void onClick(View v) {
					if (!txt4.isShown()) {
						txt4.setVisibility(View.VISIBLE);
						btnAgua.setText("Ocultar...");
						}
					else {
						txt4.setVisibility(View.GONE);
						btnAgua.setText("Ver mas...");
					}
					if (!txt5.isShown()) {
						txt5.setVisibility(View.VISIBLE);
						btnAgua.setText("Ocultar...");
						}
					else  {
						txt5.setVisibility(View.GONE);
						btnAgua.setText("Ver mas...");
					}
					
					if (!txt6.isShown()) {
						txt6.setVisibility(View.VISIBLE);
						btnAgua.setText("Ocultar...");
						}
					else {
						txt6.setVisibility(View.GONE);
						btnAgua.setText("Ver mas...");
					}
//					txt5.setVisibility(View.VISIBLE);
//					txt6.setVisibility(View.VISIBLE);
				
			}
		});
		
		txt110am = new DecimalField(getActivity())		
		.numeric(2, 1);
		txt110am.size(altoComponente, 150);
		in110am = new DecimalFieldInput(txt110am)
        .setOmitible(true, Input.MISSING_1_1)
        .addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				double monto = Double.parseDouble(valor);
				if (!(monto<3.5d)) return "NO PUEDE INGRESAR UN VALOR SUPERIOR A 3.4";
				return null;
			}
		});
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() { 
			@Override

			public void onCambioValor(String valor) throws Exception {
				
			if (in110am.getValor().equals("9.9")) {
				in110D.setRelevancia(false);
				in110E.setRelevancia(false);
			} else {
				in110D.setRelevancia(true);
				in110E.setRelevancia(true);
			} 

			if(in110am.getValor()!=null && !in110am.isVacio() && !in110am.getValor().equals(".") && !in110am.getValor().equals("9.9") && !in110am.getValor().equals("9") && !in110am.getValor().equals("9.")) {				 
			    double monto = Double.parseDouble(in110am.getValor());
			    	if (!(monto<3.5d)) getCuestionarioContext().mostrarMensaje("NO PUEDE INGRESAR UN VALOR SUPERIOR A 3.4");
			    	 					
			    }			
			}
		}; 
		
		((EditTextInput) in110am).setOnCambioTextoListener(listener);
		
		cb110a_4 = new CheckBoxField(this.getActivity());		
		cb110a_4.setText("4. No recuperada para evitar contacto con informante");
//		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
//		params.weight = 1.0f;
//		cb110a_4.setLayoutParams(params);
		cb110a_4.setTextSize(20);
							
		spn110a = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		in110a = new SpinnerFieldInput(spn110a)		
		.agregar("", "")
		.agregar("1", "Mayor o igual a 0.5 mg/Lt")
		.agregar("2", "De 0.1 mg/Lt a menos de 0.5 mg/Lt")
		.agregar("3", "0.0 mg/Lt")
		//.agregar("4", "No recuperada para evitar contacto con informante")
		.agregar("9", "OMISIÓN")
		.setOmitible(true, "9")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(txtCalidad!=null && txtCodigo!=null) {
					if(valor.equals("1")) {
						txtCalidad.setValue("SEGURO");
						txtCodigo.setValue("1");
					}
					else if(valor.equals("2")) {
						txtCalidad.setValue("INADECUADA DOSIFICACION DE CLORO");
						txtCodigo.setValue("2");
					}
					else if(valor.equals("3")) {
						txtCalidad.setValue("SIN CLORO");
						txtCodigo.setValue("3");
					}
					else {
						txtCalidad.setValue("");
						txtCodigo.setValue("");
					}
				}
			}
		})
		;
		f.agregar("P110A", in110a);
		
		grid110a = new GridComponentEnaho(this.getActivity(),2);
		grid110a.agregarLabelComponent(R.string.p110a1, altoComponente+50, 400);
		grid110a.addComponent(txt110am);
		
		grid110b = new GridComponentEnaho(this.getActivity(),2);
		grid110b.agregarLabelComponent(R.string.p110a1, altoComponente+50, 400);
		grid110b.addComponent(spn110a);
	
		grid110b.agregarLabelComponent(R.string.p110a2, altoComponente+50, 300);
		txtCalidad = grid110b.agregarTextField(altoComponente, 400).readOnly();
		grid110b.agregarLabelComponent(R.string.p110a3, altoComponente, 300);
		txtCodigo = grid110b.agregarTextField(altoComponente, 100).readOnly();
		
		hogar = getActivityParent().getHogar();
//		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());		
//		Integer year = Integer.valueOf(conglome.getAnho());
		f.agregar("P110AM", in110am);
		
		
		
		/*
		if (year.equals("2016")) {
			if (mes > 2) {
				f.agregar("P110AM", in110am);
			} else 
			if (mes == 2 && periodo == 4) {
				f.agregar("P110AM", in110am);
			} 
		} else {
			f.agregar("P110AM", in110am);
		}*/
		
		rg110D = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110D = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110D)
		.agregar("1", "El personal de la encuesta")
		.agregar("2", "El informante")
		.setEtiquetaCorta("110D")
		//.setOmitible(true, Input.MISSING_1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				in110D1.setRelevancia("2".equals(valor));
			}
		})
		;
		f2.agregar("P110D",in110D);
		
		rg110D1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110D1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110D1)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setEtiquetaCorta("110D1")
		//.setOmitible(true, Input.MISSING_1)
		;
		f2.agregar("P110D1",in110D1);
		
		rg110E = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110E = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110E)
		.agregar("1", "Grifo o caño")
		.agregar("2", "Cilindro de metal")
		.agregar("3", "Balde o batea de plástico")
		.agregar("4", "Tanque (sin filtro)")
		.agregar("5", "Tanque (con filtro)")
		.agregar("6", "Bidón, botella, etc")
		.agregarOtro("7", "Otro",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P110E", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P110E", "1", valor);
			}
			
		});
		//in110E.setOmitible(true, Input.MISSING_1);	
		f2.agregar("P110E",in110E);
		
		
		f2.setRequeridoInicial(true);
		inicializarFormulario(f);
	}
		
	@Override
	protected void onFinalizarCargaInicial() {
		//f.setGuardarOnCambioValor(true);
	}
	
	@SuppressLint("ResourceAsColor") protected void addComponents(LinearLayout contenedor) throws Exception {
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.p_agua_segura));	
		LinearLayout ly;
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {			
			contenedor.addView(createQuestionSection(
					createQuestionLabel(R.string.p_agua_segura_hint1)
					,tvReentrevista1=createQuestionLabel(R.string.p_agua_segura_hint2)
					,rg110a1
					));
		}
		else {
			//INTRODUCCION
			TextView tv2 = new TextView(getActivity());
			preguntaVineta(tv2,R.string.p_agua_segura_hint4_1);
		
			TextView tv3 = new TextView(getActivity());
			preguntaVineta(tv3,R.string.p_agua_segura_hint4_2);
			
			TextView tv4 = new TextView(getActivity());
			preguntaVineta(tv4,R.string.p_agua_segura_hint5);
			
			TextView tv5 = new TextView(getActivity());
			preguntaVineta(tv5,R.string.p_agua_segura_hint6);
			
			contenedor.addView(createQuestionSection(
					createQuestionLabel(R.string.p_agua_segura_hint1)
					,txt2=createQuestionLabel(R.string.p_agua_segura_hint2)
					,txt3=createQuestionLabel(R.string.p_agua_segura_hint3)
					,txt4= createQuestionLabel(R.string.p_agua_segura_hint4) //tv1
					,txt5=tv2 //createQuestionLabel(R.string.p_agua_segura_hint4_1)
					,txt6=tv3 //createQuestionLabel(R.string.p_agua_segura_hint4_2)
					//,btnAgua
					));
			
			//PREGUNTA 110A
			LinearLayout q1 = createQuestionSection(0,tv5,grid110b.component());
			LinearLayout q2 = createQuestionSection(0,tv4,grid110a.component());
			in110a.setContenedor(new ContenedorGoneView(q1));
			in110am.setContenedor(new ContenedorGoneView(q2));
			
			contenedor.addView(createQuestionSection(R.string.p110a,q1,q2,cb110a_4));
		}
		
		hogar = getActivityParent().getHogar();
//		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());		
//		Integer year = Integer.valueOf(conglome.getAnho());
		f.agregar("P110AM", in110am);
		
		//EXTRACCION DE LA MUESTRA
		LinearLayout ly110d;
		LinearLayout ly110e;		
		LinearLayout lytitulo = null;
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			LabelComponent lblTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.procedimiento_agua);
			contenedor.addView(lytitulo = createQuestionSection(lblTitulo));
		}
		else {
			LabelComponent lblTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.extraccion_agua);
			contenedor.addView(lytitulo = createQuestionSection(lblTitulo,EnahoUtil.getAviso(this.getActivity(), R.string.extraccion_agua_hint)));
			//contenedor.addView(lblTitulo);		
			//contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.extraccion_agua_hint));
		}
		
		contenedor.addView(ly110d = createQuestionSection(R.string.p110d,rg110D));
		contenedor.addView(ly = createQuestionSection(R.string.p110d1,rg110D1));
		in110D1.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly110e = createQuestionSection(R.string.p110e,rg110E));
		in110D.setContenedor(new ContenedorGoneView(ly110d, lytitulo));
		in110E.setContenedor(new ContenedorGoneView(ly110e));
	}
	
	public void preguntaVineta(TextView tv,int pregunta) {
		CharSequence t2 = getText(pregunta);
		SpannableString s2 = new SpannableString(t2);		
		s2.setSpan(new BulletSpan(15), 0, t2.length(), 0);	
		formatoTextView(tv);
		tv.setText(s2);		
	}
	
	public void formatoTextView(TextView tv) {
		tv.setPadding(14, 10, 7, 14);
		tv.setTextSize(getTextQuestionSize());
        tv.setTypeface(Typeface.DEFAULT_BOLD);		
	}
	
	@SuppressWarnings("unused")
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		boolean aplicarCapituloAgua = true;
		if(Configuracion.nANHO==2020) {
			aplicarCapituloAgua = !EnahoUtil.aplicarCuestionarioCovid(this.parent,hogar);
		}
		else if(Configuracion.nANHO==2021) {
			hogar = getActivityParent().getHogar();
			ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
			int mes = StringUtil.StringtoInt(c.mes);
			//solo para cuestionario completo
			aplicarCapituloAgua = mes>=7 && !EnahoUtil.aplicarCuestionarioCovidReducido(this.parent, hogar);
		}
		
		if(aplicarCapituloAgua) {
			return super.preCargarDatos(adelantar);
		}
		else {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		
		if (validaConexion()) {		
	//		txt4.setVisibility(View.GONE);
	//		txt5.setVisibility(View.GONE);
	//		txt6.setVisibility(View.GONE);
			
			hogar = getActivityParent().getHogar();
	//		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
	//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());		
	//		Integer year = Integer.valueOf(conglome.getAnho());	
			
			in110a.setRelevancia(false);			
			 
			in110D.setRelevancia(true);
			in110E.setRelevancia(true);
			//activar110D = true;
					
			 
			//Enaho2017
	//		inInformante.limpiarItems();		
	//		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaSpinner(hogar);		
	//		for(Cap200Entity c : lista) {
	//			inInformante.agregar(c.p201,c.getNombresApellidos());
	//		}
			
			Cap100BAguaSeguraEntity cagua = enaho01Service.findCap100AguaSeguraByHogar(hogar);
			entityToFormulario(cagua, f);
			if(cagua!=null)
				cb110a_4.setChecked("4".equals(cagua.p110a));
			
			fechaInicio = Util.getFechaActualToString();
			
			Cap100Entity cap100 = enaho01Service.findCap100EntityByHogar(getActivityParent().getHogar());
			entityToFormulario(cap100, f2);
			
			if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
				HogarEntity h = hogarService.findHogarEntityByHogar(hogar);
				in110a.setRelevanciaFija(false);
				in110am.setRelevanciaFija(false);
				cb110a_4.setVisibility(View.GONE);
				tvReentrevista1.setText("110A1. Sr(a). "+h.getNombreApellidosJefeHogar()+" ¿El(la) Sr(ta).  Encuestador(a) hizo la evaluación de los niveles de cloro en la muestra de agua que consume el hogar?");
				in110E.setRelevanciaFija(false);
			}
			else {
				in110D1.setRelevanciaFija(false);
			}
			
		} else {
			CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
			a.nextFragment(FragmentoEnaho.CAP100_4.ordinal());
		}
	}
	
	public void obtenerAgua() throws Exception{
		HogarEntity he = hogarService.findHogarEntityByHogar(hogar);	
		enahoWebService.invokeAguaService(getActivity(),hogar,he,fechaInicio,in110am.getValor());
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar() && f2.guardar();
		 
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return false;
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "P110A", "1", this);
	}
	
	public Boolean activoGps() {
		final LocationManager manager = (LocationManager)getActivity().getSystemService( Context.LOCATION_SERVICE );		
		return manager.isProviderEnabled( LocationManager.GPS_PROVIDER); 
		
	}
	
	public Boolean activoDatos() {
		ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);

		NetworkInfo activeNetwork = cm.getActiveNetworkInfo();		 
		return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
	}
	
	public Boolean tieneSim() {
		Boolean estado = true;
		TelephonyManager telMgr = (TelephonyManager)getActivity().getSystemService(Context.TELEPHONY_SERVICE);
	    int simState = telMgr.getSimState();
	            switch (simState) {
	                case TelephonyManager.SIM_STATE_ABSENT:
	                    estado = false;
	                    break;
	            }		 
		return estado;
	}
	
	public boolean isRedesEnabled() {
		ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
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
			if (!isGps && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener activo el GPS",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			
			Boolean isSim = tieneSim();
			if (!isSim && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener Chip en el tablet",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			
			Boolean isRed = isRedesEnabled();
			
			Boolean isConnected = activoDatos();
			if (isRed && !isConnected && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener activo el Plan de Datos",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
		}
		return true;
	}

	
}
