package gob.inei.enaho.fragment.enaho01b;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class Gobernabilidad2Fragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB2";
	private RegistroImpl rlt;
	
	Formulario f;	
	public Hogar hogar;
	protected Cap200Entity miembro;
	
	GrupoInputImpl g001;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP001011;
	Input1 inP001011;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP001012;
	Input1 inP001012;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP001013;
	Input1 inP001013;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP001014;
	Input1 inP001014;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP001015;
	Input1 inP001015;
	
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rgP001016;
	Input1 inP001016;
	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP001017;
	Input1 inP001017;
	
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgP001018;
	Input1 inP001018;
	
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgP001019;
	Input1 inP001019;
	
	@FieldAnnotation(orderIndex=10)
	public RadioGroupOtherField rgP001020;
	Input1 inP001020;
	
	@FieldAnnotation(orderIndex=11)
	public RadioGroupOtherField rgP001021;
	Input1 inP001021;
	
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	protected void buildFields() throws Exception {
		// TODO Auto-generated method stub
		
		f = new Formulario(getCuestionarioContext());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				enaho01BService.guardarCap1BA(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		g001 = new GrupoInputImpl(null);
		
		rgP001011 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001011 = new RadioGroupOtherFieldInput(rgP001011);
		g001.agregar(inP001011);
		f.agregar("P1_11", inP001011);
		
		rgP001012 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001012 = new RadioGroupOtherFieldInput(rgP001012);
		g001.agregar(inP001012);
		f.agregar("P1_12", inP001012);
		
		rgP001013 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001013 = new RadioGroupOtherFieldInput(rgP001013);
		g001.agregar(inP001013);
		f.agregar("P1_13", inP001013);
		
		rgP001014 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001014 = new RadioGroupOtherFieldInput(rgP001014);
		g001.agregar(inP001014);
		f.agregar("P1_14", inP001014);
		
		rgP001015 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001015 = new RadioGroupOtherFieldInput(rgP001015);
		g001.agregar(inP001015);
		f.agregar("P1_15", inP001015);
		
		rgP001016 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001016 = new RadioGroupOtherFieldInput(rgP001016);
		g001.agregar(inP001016);
		f.agregar("P1_16", inP001016);
		
		rgP001017 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001017 = new RadioGroupOtherFieldInput(rgP001017);
		g001.agregar(inP001017);
		f.agregar("P1_17", inP001017);
		
		rgP001018 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001018 = new RadioGroupOtherFieldInput(rgP001018);
		g001.agregar(inP001018);
		f.agregar("P1_18", inP001018);
		
		rgP001019 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001019 = new RadioGroupOtherFieldInput(rgP001019);
		g001.agregar(inP001019);
		f.agregar("P1_19", inP001019);
		
		rgP001020 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001020 = new RadioGroupOtherFieldInput(rgP001020);
		g001.agregar(inP001020);
		f.agregar("P1_20", inP001020);
		
		rgP001021 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001021 = new RadioGroupOtherFieldInput(rgP001021);
		g001.agregar(inP001021);
		f.agregar("P1_21", inP001021);		
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		// TODO Auto-generated method stub
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p1_hint01));
		
		LinearLayout q11 = createQuestionSection(R.string.campoena01b_cap_10p1_11,Gravity.START|Gravity.CENTER_VERTICAL,rgP001011); 
		LinearLayout q12 = createQuestionSection(R.string.campoena01b_cap_10p1_12,Gravity.START|Gravity.CENTER_VERTICAL,rgP001012);
		LinearLayout q13 = createQuestionSection(R.string.campoena01b_cap_10p1_13,Gravity.START|Gravity.CENTER_VERTICAL,rgP001013); 
		LinearLayout q14 = createQuestionSection(R.string.campoena01b_cap_10p1_14,Gravity.START|Gravity.CENTER_VERTICAL,rgP001014);
		LinearLayout q15 = createQuestionSection(R.string.campoena01b_cap_10p1_15,Gravity.START|Gravity.CENTER_VERTICAL,rgP001015);		
		LinearLayout q16 = createQuestionSection(R.string.campoena01b_cap_10p1_16,Gravity.START|Gravity.CENTER_VERTICAL,rgP001016); 
		LinearLayout q17 = createQuestionSection(R.string.campoena01b_cap_10p1_17,Gravity.START|Gravity.CENTER_VERTICAL,rgP001017);
		LinearLayout q18 = createQuestionSection(R.string.campoena01b_cap_10p1_18,Gravity.START|Gravity.CENTER_VERTICAL,rgP001018); 
		LinearLayout q19 = createQuestionSection(R.string.campoena01b_cap_10p1_19,Gravity.START|Gravity.CENTER_VERTICAL,rgP001019);
		LinearLayout q20 = createQuestionSection(R.string.campoena01b_cap_10p1_20,Gravity.START|Gravity.CENTER_VERTICAL,rgP001020);
		LinearLayout q21 = createQuestionSection(R.string.campoena01b_cap_10p1_21,Gravity.START|Gravity.CENTER_VERTICAL,rgP001021);
		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p1,
				Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.campoena01b_cap_10_hint1),q11,q12,q13,q14,q15,q16,q17,q18,q19,q20,q21));

	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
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
		miembro = getActivityParent().getMiembro();
		hogar = this.getActivityParent().getHogar();
		CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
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
		return super.getTitulo()+" - GOBERNABILIDAD";
	}
	
	public void onchangeP2(FieldComponent comp) throws Exception {
		//String valor = comp.getValue().toString();	
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "01", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}
