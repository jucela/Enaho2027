package gob.inei.enaho.fragment.enaho01b;

import java.util.Date;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class PercepcionProgramasFragment1
	extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_PERC_PROG1";
	private RegistroImpl rlt;
	
	Formulario f;
	public Hogar hogar;
	
	protected Cap200Entity miembro;	
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP040a;
	//Input1 inP040a;
	
	CheckGroupOtherField cgP040a;
	CheckGroupOtherFieldInput inP040a;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP0041;
	Input1 inP0041;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP042a;
	CheckGroupOtherField cgP042a;
	CheckGroupOtherFieldInput inP042a;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP0043;
	Input1 inP0043;	
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP0044;
	Input1 inP0044;
	
	@FieldAnnotation(orderIndex=6)
	public SpinnerField spnP045a;
	Input1 inP045a;
	
	@FieldAnnotation(orderIndex=7)
	public SpinnerField spnP045b;
	Input1 inP045b;
	
	GrupoInputImpl g040;
	LinearLayout ly40;	

//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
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
				enaho01BService.guardarCap1BB(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		g040 = new GrupoInputImpl(null);
		
		cgP040a = new CheckGroupOtherField(getActivity(), "0", altoComponente+10, 740);
		inP040a = new CheckGroupOtherFieldInput(cgP040a);
		
		inP040a.agregar("1", getResources().getString(R.string.campoena01b_cap_40p40a_1), "P40A_1")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_40p40a_2), "P40A_2")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_40p40a_3), "P40A_3")
		.agregar("4", getResources().getString(R.string.campoena01b_cap_40p40a_4), "P40A_4")
		.agregar("5", getResources().getString(R.string.campoena01b_cap_40p40a_5), "P40A_5")
		.agregar("6", getResources().getString(R.string.campoena01b_cap_40p40a_6), "P40A_6")		
		.agregarOtro("7", getResources().getString(R.string.campoena01b_cap_40p40a_7), "P40A_7"	, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P40A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P40A", "1", valor);				
			}
		})	
		.agregarExclusivo("8", getResources().getString(R.string.campoena01b_cap_40p40a_8), "P40A_8")
		.setValorPorDefecto("0")
		;
		
		inP040a.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.contains("8");
				inP0041.setRelevancia(r);				
				inP042a.setRelevancia(r);
				inP0043.setRelevancia(r);
				inP0044.setRelevancia(r);
			}
			
		})
		;
		f.agregar(inP040a);
		
		rgP0041 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_40p41_1,R.string.campoena01b_cap_40p41_2,R.string.campoena01b_cap_40p41_3,R.string.campoena01b_cap_40p41_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0041 = new RadioGroupOtherFieldInput(rgP0041)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.contains("4");				
				inP042a.setRelevancia(r);
				inP0043.setRelevancia(r);
				inP0044.setRelevancia(r);
			}
			
		})		
		;
		g040.agregar(inP0041);
		f.agregar("P41", inP0041);
		
		cgP042a = new CheckGroupOtherField(getActivity(), "0", altoComponente+10, 740);
		inP042a = new CheckGroupOtherFieldInput(cgP042a);
		inP042a.setMostrarValor(false);
		
		inP042a.agregar("1", getResources().getString(R.string.campoena01b_cap_40p42a_1), "P42A_1")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_40p42a_2), "P42A_2")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_40p42a_3), "P42A_3")
		.agregar("4", getResources().getString(R.string.campoena01b_cap_40p42a_4), "P42A_4")
		.agregar("5", getResources().getString(R.string.campoena01b_cap_40p42a_5), "P42A_5")
		.agregar("6", getResources().getString(R.string.campoena01b_cap_40p42a_6), "P42A_6")
		.agregar("7", getResources().getString(R.string.campoena01b_cap_40p42a_7), "P42A_7")
		.agregarOtro("8", getResources().getString(R.string.campoena01b_cap_40p42a_8), "P42A_8"	, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P42A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P42A", "1", valor);				
			}
		})	
		.agregarExclusivo("9", getResources().getString(R.string.campoena01b_cap_40p42a_9), "P42A_9")
		.setValorPorDefecto("0")
		;
		f.agregar(inP042a);
		

		rgP0043 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_40p43_1,R.string.campoena01b_cap_40p43_2,R.string.campoena01b_cap_40p43_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0043 = new RadioGroupOtherFieldInput(rgP0043)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.contains("1");
				inP0044.setRelevancia(r);
			}
			
		})
		;
		g040.agregar(inP0043);
		f.agregar("P43", inP0043);
				
		rgP0044 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_40p44_1,R.string.campoena01b_cap_40p44_2,R.string.campoena01b_cap_40p44_3,R.string.campoena01b_cap_40p44_4,R.string.campoena01b_cap_40p44_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0044 = new RadioGroupOtherFieldInput(rgP0044);		
		g040.agregar(inP0044);
		f.agregar("P44", inP0044);
			
		
		spnP045a = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		inP045a  = new SpinnerFieldInput(spnP045a)
		.agregar("", "")
		.agregar("1", getResources().getString(R.string.campoena01b_cap_40p45_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_40p45_2))		
		.agregar("3", getResources().getString(R.string.campoena01b_cap_40p45_3))		
		.agregar("4", getResources().getString(R.string.campoena01b_cap_40p45_4))		
		.agregar("5", getResources().getString(R.string.campoena01b_cap_40p45_5))		
		.agregar("6", getResources().getString(R.string.campoena01b_cap_40p45_6))		
		.agregar("7", getResources().getString(R.string.campoena01b_cap_40p45_7))		
		.agregar("8", getResources().getString(R.string.campoena01b_cap_40p45_8))		
		.agregar("9", getResources().getString(R.string.campoena01b_cap_40p45_9))		
		.agregar("10", getResources().getString(R.string.campoena01b_cap_40p45_10))
		;
		
		f.agregar("P45_1", inP045a);
		
		spnP045b = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		inP045b  = new SpinnerFieldInput(spnP045b)
		.agregar("", "")
		.agregar("1", getResources().getString(R.string.campoena01b_cap_40p45_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_40p45_2))		
		.agregar("3", getResources().getString(R.string.campoena01b_cap_40p45_3))		
		.agregar("4", getResources().getString(R.string.campoena01b_cap_40p45_4))		
		.agregar("5", getResources().getString(R.string.campoena01b_cap_40p45_5))		
		.agregar("6", getResources().getString(R.string.campoena01b_cap_40p45_6))		
		.agregar("7", getResources().getString(R.string.campoena01b_cap_40p45_7))		
		.agregar("8", getResources().getString(R.string.campoena01b_cap_40p45_8))		
		.agregar("9", getResources().getString(R.string.campoena01b_cap_40p45_9))		
		.agregar("10", getResources().getString(R.string.campoena01b_cap_40p45_10))
		;
		
		f.agregar("P45_2", inP045b);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_37));		
		contenedor.addView(ly40 = createQuestionSection(R.string.campoena01b_cap_40p40a,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.acepte_alternativas),cgP040a));
		LinearLayout ly41;
		contenedor.addView(ly41 = createQuestionSection(R.string.campoena01b_cap_40p41,Gravity.START|Gravity.CENTER_VERTICAL,rgP0041));
		inP0041.setContenedor(new ContenedorGoneView(ly41));
		LinearLayout ly42a;
		contenedor.addView(ly42a =createQuestionSection(R.string.campoena01b_cap_40p42a,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.acepte_alternativas),cgP042a));
		inP042a.setContenedor(new ContenedorGoneView(ly42a));
		LinearLayout ly43;
		contenedor.addView(ly43 = createQuestionSection(R.string.campoena01b_cap_40p43,Gravity.START|Gravity.CENTER_VERTICAL,rgP0043));
		inP0043.setContenedor(new ContenedorGoneView(ly43));
		LinearLayout ly44;
		contenedor.addView(ly44 = createQuestionSection(R.string.campoena01b_cap_40p44,Gravity.START|Gravity.CENTER_VERTICAL,rgP0044));
		inP0044.setContenedor(new ContenedorGoneView(ly44));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_45));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_40p45,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.campoena01b_cap_40p45a),spnP045a,createQuestionLabel(R.string.campoena01b_cap_40p45b),spnP045b));
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		hogar = this.getActivityParent().getHogar();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			if(adelantar) {
				//getActivityParent().avanzar();
				getActivityParent().nextFragment(FragmentoEnaho.C01B_CARATULA.ordinal());
			}
			else
				getActivityParent().retroceder();
			return false;
		}
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		CAMPOENA01B_B e = enaho01BService.findCap01BBEntity(hogar);
		Date fecha = enaho01BService.getFechaCap01BB(hogar);
		Periodo interv = DateUtil.getUltimosMeses(12,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly40, Util.getListHashMap("{1}", a+" a "+b));
		entityToFormulario(e, f);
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
	public String getTitulo() {
		return super.getTitulo()+" - PERCEPCION DEL HOGAR";
	}		

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "03", this);
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.C01B_CARATULA.ordinal();
	}
}
