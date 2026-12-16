package gob.inei.enaho.fragment.enaho01a;

import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500D;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.util.Date;

import util.android.form.respuesta.CheckBoxInput;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap500Fragment_018_P558H 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_18";
	private RegistroImpl rlt;
	
	public CheckGroupOtherField cgP558H1;
	CheckGroupOtherFieldInput inP558H1;

	public CheckGroupOtherField cgP558H2;
	CheckGroupOtherFieldInput inP558H2;

	public CheckGroupOtherField cgP558H3;
	CheckGroupOtherFieldInput inP558H3;

	public CheckGroupOtherField cgP558H4;
	CheckGroupOtherFieldInput inP558H4;

	public CheckGroupOtherField cgP558H5;
	CheckGroupOtherFieldInput inP558H5;

	public CheckGroupOtherField cgP558H6;
	CheckGroupOtherFieldInput inP558H6;

	public CheckGroupOtherField cgP558H7;
	CheckGroupOtherFieldInput inP558H7;

	public CheckGroupOtherField cgP558H8;
	CheckGroupOtherFieldInput inP558H8;

	public CheckGroupOtherField cgP558H9;
	CheckGroupOtherFieldInput inP558H9;

	public CheckGroupOtherField cgP558H10;
	CheckGroupOtherFieldInput inP558H10;

	public CheckGroupOtherField cgP558H11;
	CheckGroupOtherFieldInput inP558H11;

	public CheckGroupOtherField cgP558H12;
	CheckGroupOtherFieldInput inP558H12;
	
	public TextField txtP558H10;
	
	public TextField txtP558H11;
	
	public TextField txtP558H12;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500D cap;
	
	LabelComponent ly558h;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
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
				
//				if (!intxtP558H10.isVacio()) enaho01AService.guardarOtrosPersona(miembro, "P558H1", "10", intxtP558H10.getValorRelevante());
//				if (!intxtP558H11.isVacio()) enaho01AService.guardarOtrosPersona(miembro, "P558H1", "11", intxtP558H11.getValorRelevante());
//				if (!intxtP558H12.isVacio()) enaho01AService.guardarOtrosPersona(miembro, "P558H1", "12", intxtP558H12.getValorRelevante());
				enaho01AService.guardarCap500D(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		

		
		inP558H1 = agregar588h("1");
		cgP558H1 = inP558H1.getView();
		
		inP558H2 = agregar588h("2");
		cgP558H2 = inP558H2.getView();
		
		inP558H3 = agregar588h("3");
		cgP558H3 = inP558H3.getView();
		
		inP558H4 = agregar588h("4");
		cgP558H4 = inP558H4.getView();
		
		inP558H5 = agregar588h("5");
		cgP558H5 = inP558H5.getView();
		
		inP558H6 = agregar588h("6");
		cgP558H6 = inP558H6.getView();
		
		inP558H7 = agregar588h("7");
		cgP558H7 = inP558H7.getView();
		
		inP558H8 = agregar588h("8");
		cgP558H8 = inP558H8.getView();
		
		inP558H9 = agregar588h("9");
		cgP558H9 = inP558H9.getView();
		
		///////////////////////////////////
		
		CheckText ct;
		
		ct = agregar588hOtro("10");
		cgP558H10 = ct.inCg.getView();
		txtP558H10 = ct.inTxt.getView();
		
		ct = agregar588hOtro("11");
		cgP558H11 = ct.inCg.getView();
		txtP558H11 = ct.inTxt.getView();
		
		ct = agregar588hOtro("12");
		cgP558H12 = ct.inCg.getView();
		txtP558H12 = ct.inTxt.getView();
		
		
		
		f.setRequeridoInicial(true);
		
	}
	
	private static class CheckText {
		CheckGroupOtherFieldInput inCg;
		TextFieldInput inTxt;
	}
	
	private CheckText agregar588hOtro(final String codigo) throws Exception {
		CheckText ct = new CheckText();
		
		CheckGroupOtherFieldInput inCg = agregar588h(codigo);	
		TextField inTxt = new TextField(this.getActivity()).maxLength(100).size(altoComponente, 500);
		final TextFieldInput inOtro = new TextFieldInput(inTxt);
		inOtro.setEtiquetaCorta("Pregunta "+codigo);
		inOtro.setRequerido(true);
		f.agregar(inOtro);//no agregar inOtro a inCg, sino cambia cada vez que se cambia un check
		
		ct.inCg = inCg;
		ct.inTxt = inOtro;
		
		CheckBoxInput cbNoComprar = inCg.getUltimoCheckBoxInput();
		
		cbNoComprar.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty()) {					
					boolean r = !valor.equals("6");					
					if (codigo.equals("10"))
						if (valor.equals("6")) {
							cgP558H11.getCheckBoxField("6").setChecked(true);
							cgP558H11.getCheckBoxField("6").setReadOnly(true);
							cgP558H12.getCheckBoxField("6").setChecked(true);
							cgP558H12.getCheckBoxField("6").setReadOnly(true);
							txtP558H11.setValue("");
							txtP558H11.setReadOnly(true);							
							txtP558H11.setBackgroundColor(getResources().getColor(R.color.achurado));
							txtP558H12.setValue("");
							txtP558H12.setReadOnly(true);							
							txtP558H12.setBackgroundColor(getResources().getColor(R.color.achurado));
						} else {
							cgP558H11.getCheckBoxField("6").setChecked(false);
							cgP558H11.getCheckBoxField("6").setReadOnly(false);
							cgP558H12.getCheckBoxField("6").setChecked(false);
							cgP558H12.getCheckBoxField("6").setReadOnly(false);							
							txtP558H11.setReadOnly(false);
							txtP558H11.setBackgroundColor(getResources().getColor(R.color.cajaweb));
							txtP558H11.setTextColor(getResources().getColor(R.color.black));
							txtP558H12.setReadOnly(false);
							txtP558H12.setBackgroundColor(getResources().getColor(R.color.cajaweb));
							txtP558H12.setTextColor(getResources().getColor(R.color.black));
						}
					if (codigo.equals("11"))
						if (valor.equals("6")) {
							cgP558H12.getCheckBoxField("6").setChecked(true);
							cgP558H12.getCheckBoxField("6").setReadOnly(true);
							txtP558H12.setValue("");
							txtP558H12.setReadOnly(true);							
							txtP558H12.setBackgroundColor(getResources().getColor(R.color.achurado));
						} else {							
							cgP558H12.getCheckBoxField("6").setChecked(false);
							cgP558H12.getCheckBoxField("6").setReadOnly(false);
							txtP558H12.setReadOnly(false);
							txtP558H12.setBackgroundColor(getResources().getColor(R.color.cajaweb));
							txtP558H12.setTextColor(getResources().getColor(R.color.black));
						}
					
					if(inOtro.getValor().isEmpty())  
						inOtro.setRelevancia(r);
				}					
			}
		});
				
		inOtro.setSubInputListener(new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558H1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P558H1", codigo, valor);
			}
		});
		
		
		
		return ct;
	}
	
	private CheckGroupOtherFieldInput agregar588h(final String codigo) throws Exception {
		CheckGroupOtherField cg = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );		 
		CheckGroupOtherFieldInput in = new CheckGroupOtherFieldInput(cg);
		in
		.agregar("1", R.string.campoena01a_cap_500p558h1,"P558H"+codigo+"_1")
		.agregar("2", R.string.campoena01a_cap_500p558h2,"P558H"+codigo+"_2")
		.agregar("3", R.string.campoena01a_cap_500p558h3,"P558H"+codigo+"_3")
//		.agregar("4", R.string.campoena01a_cap_500p558h4,"P558H"+codigo+"_4")
		.agregar("7", R.string.campoena01a_cap_500p558h7,"P558H"+codigo+"_7")
		.agregar("8", R.string.campoena01a_cap_500p558h8,"P558H"+codigo+"_8")
		.agregarOtro("5", R.string.campoena01a_cap_500p558h5,"P558H"+codigo+"_5", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558H", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P558H", codigo, valor);
			}
		})
		.agregarExclusivo("6", R.string.campoena01a_cap_500p558h6,"P558H"+codigo+"_6");
		
		f.agregar(in);
		
		return in;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(ly558h = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p558h));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_1,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H1));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_2,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H2));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_3,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H3));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_4,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H4));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_5,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H5));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_6,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H6));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_7,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H7));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_8,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H8));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_9,Gravity.START|Gravity.CENTER_VERTICAL,cgP558H9));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_10,Gravity.START|Gravity.CENTER_VERTICAL,txtP558H10,cgP558H10));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_11,Gravity.START|Gravity.CENTER_VERTICAL,txtP558H11,cgP558H11));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558h_12,Gravity.START|Gravity.CENTER_VERTICAL,txtP558H12,cgP558H12));		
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
		
		miembro = getActivityParent().getMiembro();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}		

		if(enaho01AService.correspondeInclusionFinanciera(miembro)) {
			return true;
		}
		
		if(adelantar) {
			f.setRelevancia(false);
			getActivityParent().continuar();
		}
		else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP500_17.ordinal());
		}
		return false;
	}

	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		//miembro = getActivityParent().getMiembro();
		cap500 = enaho01AService.findCap500Entity(miembro);
		cap = enaho01AService.findCap500DEntity(miembro);		
		entityToFormulario(cap, f);
		
		Date fecha = cap500.getFechaEntrevistaCapitulo();
		Periodo p = DateUtil.getUltimosMeses(12, fecha) ;		
		replaceText(ly558h, Util.getListHashMap("$",p.getInicioFinStringNombreMes_Anho()));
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
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
