package gob.inei.enaho.fragment.supervisor;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class SupervisorManejoCuestionario 
extends Enaho01Fragment {
	
	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rgObs4;
	private static final String OBS4 = "OBS4";
	RadioGroupOtherFieldInput inObs4;
	
	@FieldAnnotation(orderIndex = 2)
	public RadioGroupOtherField rgObs5;
	private static final String OBS5 = "OBS5";
	RadioGroupOtherFieldInput inObs5;
	
	@FieldAnnotation(orderIndex = 3)
	public RadioGroupOtherField rgObs6;
	private static final String OBS6 = "OBS6";
	RadioGroupOtherFieldInput inObs6;
	
	private Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	Formulario f;
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getActivityParent());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {				
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
			}
		});
		
		rgObs4 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
		rgObs4.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inObs4 = new RadioGroupOtherFieldInput(rgObs4);
		inObs4.agregar("1", "Malo");
		inObs4.agregar("2", "Regular");
		inObs4.agregar("3", "Buena");
		inObs4.agregar("4", "Muy buena");
		inObs4.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, OBS4, "0", valor);					
			}
		});
		f.agregar(inObs4);
				
		rgObs5 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
		rgObs5.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inObs5 = new RadioGroupOtherFieldInput(rgObs5);
		inObs5.agregar("1", "Malo");
		inObs5.agregar("2", "Regular");
		inObs5.agregar("3", "Buena");
		inObs5.agregar("4", "Muy buena");
		inObs5.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, OBS5, "0", valor);					
			}
		});
		f.agregar(inObs5);
		
		rgObs6 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
		rgObs6.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inObs6 = new RadioGroupOtherFieldInput(rgObs6);
		inObs6.agregar("1", "Malo");
		inObs6.agregar("2", "Regular");
		inObs6.agregar("3", "Buena");
		inObs6.agregar("4", "Muy buena");
		inObs6.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, OBS6, "0", valor);					
			}
		});
		f.agregar(inObs6);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.P_sup_obs4,rgObs4));
		contenedor.addView(createQuestionSection(R.string.P_sup_obs5,rgObs5));
		contenedor.addView(createQuestionSection(R.string.P_sup_obs6,rgObs6));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		
		String val;		
		val = enaho01Service.findDescripcionOtrosHogarById(hogar, OBS4, "0");
		inObs4.setValor(val);

		val = enaho01Service.findDescripcionOtrosHogarById(hogar, OBS5, "0");
		inObs5.setValor(val);

		val = enaho01Service.findDescripcionOtrosHogarById(hogar, OBS6, "0");
		inObs6.setValor(val);
	}		
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.MARCO.ordinal();
	}

	@Override
	protected void onFinalizarCargaInicial() {
//		f.setGuardarOnCambioValor(true);
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar();
	}

	@Override
	public String getTitulo() {
		return "Supervisión - Manejo de cuestionarios";
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
}
