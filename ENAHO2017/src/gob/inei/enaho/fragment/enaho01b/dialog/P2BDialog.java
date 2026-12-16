package gob.inei.enaho.fragment.enaho01b.dialog;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P2BDialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private Cap200Entity miembro;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();

	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP2c;
	Input1 inP2c;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP2d;
	Input1 inP2d;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP2e;
	Input1 inP2e;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP2f;
	Input1 inP2f;		
	
	public Hogar hogar;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		final String p1 = "P2B"+codigo;
		final String p2 = "P2C"+codigo;
		final String p3 = "P2D"+codigo;
		final String p4 = "P2E"+codigo;
		final String p5 = "P2F"+codigo;
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar(p1, "1");
				enaho01BService.guardarCap1BA(reg);
			}
		});
		
		rgP2c = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP2c = new RadioGroupOtherFieldInput(rgP2c)		 
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2c_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2c_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2c_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2c_4))
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.equals("4");
				inP2d.setRelevancia(r);				
				inP2e.setRelevancia(r);
			}
			
		})
		;
		f.agregar(p2, inP2c);
		
		rgP2d = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP2d = new RadioGroupOtherFieldInput(rgP2d)		 
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2d_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2d_2))
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");				
				inP2e.setRelevancia(r);
			}
		})

		;
		f.agregar(p3, inP2d);
		
		rgP2e = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP2e = new RadioGroupOtherFieldInput(rgP2e)		 
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2e_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2e_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2e_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2e_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2e_5))
		.agregar("6", getResources().getString(R.string.campoena01b_cap_10p2e_6))		
		.agregarOtro("7", getResources().getString(R.string.campoena01b_cap_10p2e_7),new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, p4, "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, p4, "1", valor);
			}
		})
		;
		f.agregar(p4, inP2e);
		
		rgP2f = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP2f = new RadioGroupOtherFieldInput(rgP2f)		 
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2f_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2f_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2f_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2f_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2f_5))
		;
		f.agregar(p5, inP2f);		
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly2d;
		LinearLayout ly2e;
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p2c,rgP2c));		
		contenedor.addView(ly2d = createQuestionSection(R.string.campoena01b_cap_10p2d,rgP2d));
		inP2d.setContenedor(new ContenedorGoneView(ly2d));
		contenedor.addView(ly2e = createQuestionSection(R.string.campoena01b_cap_10p2e,rgP2e));
		inP2e.setContenedor(new ContenedorGoneView(ly2e));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p2f,rgP2f));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((Enaho01BFragment) this.getParent()).getMiembro();
		CAMPOENA01B_A cap = enaho01BService.findCap01BAEntity(hogar);
		UtilDNCE.entityToFormulario(cap, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	
}
