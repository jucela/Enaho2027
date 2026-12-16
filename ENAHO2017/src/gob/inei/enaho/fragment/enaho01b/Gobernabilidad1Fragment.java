package gob.inei.enaho.fragment.enaho01b;

import android.util.Log;
import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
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
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Gobernabilidad1Fragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB1";
	private RegistroImpl rlt;
	
	Formulario f;
	
	public Hogar hogar;
	protected Cap200Entity miembro;
	
	GrupoInputImpl g001;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP00101;
	Input1 inP00101;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP00102;
	Input1 inP00102;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP00103;
	Input1 inP00103;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP00104;
	Input1 inP00104;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP00105;
	Input1 inP00105;
	
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rgP00106;
	Input1 inP00106;
	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP00107;
	Input1 inP00107;
	
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgP00108;
	Input1 inP00108;
	
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgP00109;
	Input1 inP00109;
	
	@FieldAnnotation(orderIndex=10)
	public RadioGroupOtherField rgP001010;
	Input1 inP001010;
	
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
				enaho01BService.guardarCap1BA(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		

		g001 = new GrupoInputImpl(null);
		rgP00101 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00101 = new RadioGroupOtherFieldInput(rgP00101);
		g001.agregar(inP00101);
		f.agregar("P1_1", inP00101);
		
		rgP00102 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00102 = new RadioGroupOtherFieldInput(rgP00102);
		g001.agregar(inP00102);
		f.agregar("P1_2", inP00102);
		
		rgP00103 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00103 = new RadioGroupOtherFieldInput(rgP00103);
		g001.agregar(inP00103);
		f.agregar("P1_3", inP00103);
		
		rgP00104 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00104 = new RadioGroupOtherFieldInput(rgP00104);
		g001.agregar(inP00104);
		f.agregar("P1_4", inP00104);
		
		rgP00105 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00105 = new RadioGroupOtherFieldInput(rgP00105);
		g001.agregar(inP00105);
		f.agregar("P1_5", inP00105);
		
		rgP00106 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00106 = new RadioGroupOtherFieldInput(rgP00106);
		g001.agregar(inP00106);
		f.agregar("P1_6", inP00106);
		
		rgP00107 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00107 = new RadioGroupOtherFieldInput(rgP00107);
		g001.agregar(inP00107);
		f.agregar("P1_7", inP00107);
		
		rgP00108 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00108 = new RadioGroupOtherFieldInput(rgP00108);
		g001.agregar(inP00108);
		f.agregar("P1_8", inP00108);
		
		rgP00109 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP00109 = new RadioGroupOtherFieldInput(rgP00109);
		g001.agregar(inP00109);
		f.agregar("P1_9", inP00109);
		
		rgP001010 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP001010 = new RadioGroupOtherFieldInput(rgP001010);
		g001.agregar(inP001010);
		f.agregar("P1_10", inP001010);
		
		f.setRequeridoInicial(true);
		
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		// TODO Auto-generated method stub
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_titulo));		
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01b_cap_10);
		contenedor.addView(lblSubTitulo);
		
		LinearLayout q1 = createQuestionSection(R.string.campoena01b_cap_10p1_1,Gravity.START|Gravity.CENTER_VERTICAL,rgP00101);
		inP00101.setContenedor(new ContenedorGoneView(q1));
		LinearLayout q2 = createQuestionSection(R.string.campoena01b_cap_10p1_2,Gravity.START|Gravity.CENTER_VERTICAL,rgP00102);
		inP00102.setContenedor(new ContenedorGoneView(q2));
		LinearLayout q3 = createQuestionSection(R.string.campoena01b_cap_10p1_3,Gravity.START|Gravity.CENTER_VERTICAL,rgP00103); 
		inP00103.setContenedor(new ContenedorGoneView(q3));
		LinearLayout q4 = createQuestionSection(R.string.campoena01b_cap_10p1_4,Gravity.START|Gravity.CENTER_VERTICAL,rgP00104);
		inP00104.setContenedor(new ContenedorGoneView(q4));
		LinearLayout q5 = createQuestionSection(R.string.campoena01b_cap_10p1_5,Gravity.START|Gravity.CENTER_VERTICAL,rgP00105);
		inP00105.setContenedor(new ContenedorGoneView(q5));
		LinearLayout q6 = createQuestionSection(R.string.campoena01b_cap_10p1_6,Gravity.START|Gravity.CENTER_VERTICAL,rgP00106); 
		inP00106.setContenedor(new ContenedorGoneView(q6));
		LinearLayout q7 = createQuestionSection(R.string.campoena01b_cap_10p1_7,Gravity.START|Gravity.CENTER_VERTICAL,rgP00107);
		inP00107.setContenedor(new ContenedorGoneView(q7));
		LinearLayout q8 = createQuestionSection(R.string.campoena01b_cap_10p1_8,Gravity.START|Gravity.CENTER_VERTICAL,rgP00108); 
		inP00108.setContenedor(new ContenedorGoneView(q8));
		LinearLayout q9 = createQuestionSection(R.string.campoena01b_cap_10p1_9,Gravity.START|Gravity.CENTER_VERTICAL,rgP00109);
		inP00109.setContenedor(new ContenedorGoneView(q9));
		LinearLayout q10 = createQuestionSection(R.string.campoena01b_cap_10p1_10,Gravity.START|Gravity.CENTER_VERTICAL,rgP001010);
		inP001010.setContenedor(new ContenedorGoneView(q10));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p1,
				Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.campoena01b_cap_10_hint1),q1,q2,q3,q4,q5,q6,q7,q8,q9,q10));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p1_hint02));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		hogar = this.getActivityParent().getHogar();
		CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		entityToFormulario(e, f);	
		Log.d("inicio","entro a cargar datos gober01");
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			inP00101.setRelevanciaFija(false);
			inP00102.setRelevanciaFija(false);
			inP00103.setRelevanciaFija(false);
			inP00104.setRelevanciaFija(false);
			inP00105.setRelevanciaFija(false);
			
			inP00108.setRelevanciaFija(false);
			inP00109.setRelevanciaFija(false);			
		}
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
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "01", this);
	}

	@Override
	public Cap200Entity getMiembro() {		
		return miembro;
	}	
	
}
