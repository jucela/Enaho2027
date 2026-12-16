package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.domain.tiempo.PeriodoTrabajo;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.StringUtil;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Cap300AFragment_001_P317_ECE 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "300A";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1) 
	public TextField txtP300AN; 
	@FieldAnnotation(orderIndex=2) 
	public SpinnerField spnP300AI; 
	SpinnerFieldInput inP300AI;
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP317;
	Input1 in317;
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rgP318;
	Input1 in318;
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rgP319;
	Input1 in319;
	@FieldAnnotation(orderIndex=6) 
	public SpinnerField spnP319A;
	Input1 in319a;
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rgP320;
	Input1 in320;
	@FieldAnnotation(orderIndex=8) 
	public TextField txtP320_O;
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_300_A cap;
	
	LinearLayout ly300A_tit;
	LinearLayout ly300A_subtit;
	LinearLayout ly317;
	LabelComponent ly318_tit;
	LinearLayout ly318;
	LinearLayout ly319;
	LinearLayout ly320;
	//public int edad_max_nino=13;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 300A";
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
				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap300A(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inP300AI.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
			
		// TODO Inicializar componentes aquí
		txtP300AN = new TextField(this.getActivity()).size(altoComponente+10, 800).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP300AN);
		
		spnP300AI=EnahoUtil.getSpinnerField(getActivity(), altoComponente,600);
		inP300AI = new SpinnerFieldInput(spnP300AI);		
		f.agregar("CODINFOR",inP300AI);
		
		rgP317=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in317 = new RadioGroupOtherFieldInput(rgP317);
		f.agregar("P317",in317);
		
		rgP318=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in318 = new RadioGroupOtherFieldInput(rgP318)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in319.setRelevancia(r);
				in320.setRelevancia(r);
			}
		})
		;
		f.agregar("P318",in318);
		
		rgP319=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in319 = new RadioGroupOtherFieldInput(rgP319)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in319a.setRelevancia(r);
				in320.setRelevancia(r);
			}
		})
		;
		f.agregar("P319",in319);
		
		spnP319A = new SpinnerField(this.getActivity()).size(altoComponente+20, 400);
		in319a = new SpinnerFieldInput(spnP319A)		
		.agregar("01", "Enero")
		.agregar("02", "Febrero")
		.agregar("03", "Marzo")
		.agregar("04", "Abril")
		.agregar("05", "Mayo")
		.agregar("06", "Junio")
		.agregar("07", "Julio")
		.agregar("08", "Agosto")
		.agregar("09", "Setiembre")
		.agregar("10", "Octubre")
		.agregar("11", "Noviembre")
		.agregar("12", "Diciembre")
		.agregar("99", "No recuerda")
		.setOmitible(true,"99")
		;
		in319.agregar(in319a);
		f.agregar("P319A",in319a);
		
		rgP320=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		txtP320_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);		
		in320 = new RadioGroupOtherFieldInput(rgP320)
		.agregar("1", R.string.campoena01a_cap_300A_320_1)
		.agregar("6", R.string.campoena01a_cap_300A_320_6)
		.agregar("7", R.string.campoena01a_cap_300A_320_7)
		.agregar("3", R.string.campoena01a_cap_300A_320_3)
		.agregar("4", R.string.campoena01a_cap_300A_320_4)
		.agregarOtro("5", getActivity().getResources().getString(R.string.campoena01a_cap_300A_320_5), new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P320", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P320", "1", valor);
			}
		})
		;		
		f.agregar("P320",in320);
		
		f.setRequeridoInicial(true);
		
	}
		
	@SuppressWarnings("unused")
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();	
		
		//@Observacion {obs1 Yamile 27-01-2016.docx} {2}		
		if(!miembro.correspondeCap300()) {
			if(!miembro.correspondeCap400() && !miembro.correspondeCap500()) {
				getActivityParent().nextFragment(FragmentoEnaho.C01A_FIN.ordinal());
			}
			else {
				getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
			}
			return false;
		}
		
		PeriodoTrabajo pt = hogarService.findPeriodoTrabajo(miembro.conglome);
		
		boolean debeAparecerModulo300A = Configuracion.FUNCIONALIDAD_ECE;
		
		if(Configuracion.nANHO==2019) {
			if(pt.mes<=3) {//Se aplicará desde ABRIL
				debeAparecerModulo300A = false;
			}
		}
		if(Configuracion.nANHO==2021) {
			if(pt.mes>3) {//Ya no se aplicará desde ABRIL
				debeAparecerModulo300A = false;
			}
		}
		
//		if(Configuracion.nANHO==2022) {
//			debeAparecerModulo300A = false;
//		}
		
		CAMPOENA01A_CAP_300 cap300 = enaho01AService.findCap300Entity(miembro);
		int nivelEducativo = StringUtil.StringtoInt(cap300.p304a);		
		if(nivelEducativo==7 ) {
			debeAparecerModulo300A = false;
		}
		
		/*
		int edad_max_nino = 13;
		
		//int edad = Integer.parseInt(miembro.p208a);
		int edad = StringUtil.StringtoInt(miembro.p208a);
		
		int meses = 0;
		if(miembro.p208b!=null) {
			meses = Integer.parseInt(miembro.p208b);			
		}
		
		Date fec_reg = DateUtil.StringToDate( miembro.fecreg) ;
		int mes_actual = DateUtil.DateToMes(fec_reg);
		
		if(meses< mes_actual ) {
			edad-= 1;			
		}
		*/
		
		if(!enaho01AService.corresponde300A(miembro) /*|| edad > edad_max_nino */) {
			debeAparecerModulo300A = false;
		}
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			debeAparecerModulo300A = false;
		}
		
		if(!debeAparecerModulo300A) {
			if(adelantar) {
				enaho01AService.limpiar300A(miembro);
				//getActivityParent().nextFragment(FragmentoEnaho.CAP400_1.ordinal());
				getActivityParent().avanzar();
			}
			else {
				//getActivityParent().nextFragment(FragmentoEnaho.CAP300_4.ordinal());
				getActivityParent().retroceder();
			}
			return false;
		}	
		
		return super.preCargarDatos(adelantar);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {
		ly300A_tit = new LinearLayout(getActivity()) ;
		ly300A_tit.addView(EnahoUtil.getSubTituloCapitulo(getActivity(),R.string.campoena01a_cap_300A_tit));
		contenedor.addView(ly300A_tit);
		
		ly300A_subtit = new LinearLayout(getActivity()) ;
		ly300A_subtit.addView(EnahoUtil.getSubTituloCapituloIzquierda(getActivity(), R.string.campoena01a_cap_300A_subtit));			
		contenedor.addView(ly300A_subtit);
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300Ap300n,txtP300AN));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300Ap300i,spnP300AI));
		contenedor.addView(ly317 = createQuestionSection(R.string.campoena01a_cap_300A_317,rgP317));
		contenedor.addView(ly318_tit = EnahoUtil.getAvisoIZquierdo(getActivity(), R.string.campoena01a_cap_300A_318_tit));
		contenedor.addView(ly318 = createQuestionSection(R.string.campoena01a_cap_300A_318,rgP318));
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_300A_319_tit));
		contenedor.addView(ly319 = createQuestionSection(R.string.campoena01a_cap_300A_319,rgP319));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300A_319a,spnP319A));
		contenedor.addView(ly320 = createQuestionSection(R.string.campoena01a_cap_300A_320,rgP320));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		txtP300AN.setValue(miembro.p201_orden+" "+miembro.getNombresApellidos()+" "+miembro.getSexoEdad());
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap300A(miembro);		
		inP300AI.limpiarItems();
		inP300AI.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {			
			inP300AI.agregar(c.p201, c.getOrdenNombresApellidos());
		}
		
		cap = enaho01AService.findCap300AEntity(miembro);
		entityToFormulario(cap, f);
				
		PeriodoTrabajo pt = hogarService.findPeriodoTrabajo(miembro.conglome);
				
		String cAnhoECE = Configuracion.ECE_ANHO;
		String cMes1ECE = Configuracion.ECE_MES1;
		String cMes2ECE = Configuracion.ECE_MES2;
		String cAnhoPasado = String.valueOf(pt.anho - 1);
		
		replaceText(ly300A_tit, Util.getListHashMap("#",cAnhoECE));
		replaceText(ly300A_subtit, Util.getListHashMap("#",cAnhoECE));
		replaceText(ly317, Util.getListHashMap("$",miembro.getNombres(),"#",cAnhoECE));
		replaceText(ly318_tit, Util.getListHashMap("$",cAnhoPasado));
		replaceText(ly318, Util.getListHashMap("$",miembro.getNombres(),"#",cMes1ECE,"@",cMes2ECE,"%",cAnhoECE));		
		replaceText(ly319, Util.getListHashMap("$",miembro.getNombres(),"#",cMes1ECE,"@",cMes2ECE,"%",cAnhoECE));
		replaceText(ly320, Util.getListHashMap("$",miembro.getNombres(),"%",cAnhoECE));
		//recuadroE();
	}
		
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300A", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
