package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.enaho01.Cap800Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap800BEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P800Dialog
extends DialogFragmentComponentWithoutXML
{
	private String p802n;
	private String p802;
	private String p803;
	
	public TextField txtPersona;
	
	public RadioGroupOtherField rg804;
	Input1 in804;
	
	public RadioGroupOtherField rg805;
	Input1 in805;
	
	Formulario f;
	private Hogar hogar;	
	public String fecha;
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("P802N", p802n);
				
				reg.agregar("P802", p802);
				reg.agregar("P803", p803);
				
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap800Personas(reg);
				
				enaho01Service.guardarFecha800(getActivity(),hogar, fecha);
			}
		});
		
		txtPersona = EnahoUtil.getTextField(getActivity(), altoComponente)
				.size(altoComponente, 600).readOnly();
						
		rg804 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in804 = new RadioGroupOtherFieldInput(rg804)
		.agregar("1", "Dirigente/representante?")
		.agregar("2", "Miembro activo?")
		.agregar("3", "Miembro no activo?")
		.agregarOtro("4", "Otro?", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P804", p802n);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P804", p802n, valor);				
			}
		})
		;
		f.agregar("P804",in804);
		
		rg805 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in805 = new RadioGroupOtherFieldInput(rg805)
		.agregar("1", "Fue elegido en proceso de elección?")
		.agregar("2", "Por amistad?")
		.agregar("3", "Fue designado o seleccionado?")
		.agregar("4", "Porque pagó?")
		.agregar("5", "Por afiliación?")
		.agregarOtro("6", "Otro?", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P805", p802n);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P805", p802n, valor);				
			}
		})
		;
		f.agregar("P805",in805);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.persona, txtPersona));
		contenedor.addView(createQuestionSection(R.string.p804, rg804));
		contenedor.addView(createQuestionSection(R.string.p805, rg805));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
						
		Cap200Entity persona = enaho01Service.findCap200EntityByID(hogar, p802);
		txtPersona.setValue(persona.getOrdenNombresApellidosYMas());
		
		Cap800BEntity e = enaho01Service.findCap800PersonaEntity(hogar,p802,p803);
		UtilDNCE.entityToFormulario(e, f);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		((Cap800Fragment)getParent()).limpiarGrupoProgramas();
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap800Fragment)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getP802n() {
		return p802n;
	}

	public void setP802n(String p802n) {
		this.p802n = p802n;
	}

	public String getP802() {
		return p802;
	}

	public void setP802(String p802) {
		this.p802 = p802;
	}

	public String getP803() {
		return p803;
	}

	public void setP803(String p803) {
		this.p803 = p803;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	
	
}
