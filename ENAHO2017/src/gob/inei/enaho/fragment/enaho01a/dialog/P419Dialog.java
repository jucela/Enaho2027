package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.RadioGroupInput;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P419Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_400 cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg419b;
	RadioGroupInput in419b;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);	
								
				enaho01AService.guardarCap400(reg,true);
			}
		});
				
		rg419b = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_400p419b_1, R.string.campoena01a_cap_400p419b_2, R.string.campoena01a_cap_400p419b_3, R.string.campoena01a_cap_400p419b_4, R.string.campoena01a_cap_400p419b_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in419b = new RadioGroupOtherFieldInput(rg419b)
		;		
		f.agregar("P419B"+codigo,in419b);
				
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p419b,rg419b));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		cap = enaho01AService.findCap400Entity(miembro);
		UtilDNCE.entityToFormulario(cap, f);
		
		if(codigo.matches("[6-7]"))
			in419b.setRelevancia("1", false);
		if(codigo.matches("[5-7]"))
			in419b.setRelevancia("3", false);
		if(codigo.matches("[1-4,6,7]"))
			in419b.setRelevancia("5", false);
		
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	
}
