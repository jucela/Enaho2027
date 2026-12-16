package gob.inei.enaho.fragment.enaho01a.dialog;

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
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P406DDialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_400 cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	public RadioGroupOtherField rg406d;
	Input1 in406d;
	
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
		
		rg406d = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_400p406_d1, R.string.campoena01a_cap_400p406_d2, R.string.campoena01a_cap_400p406_d3, R.string.campoena01a_cap_400p406_d4, R.string.campoena01a_cap_400p406_d5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in406d = new RadioGroupOtherFieldInput(rg406d)
		.setEtiquetaCorta("P406"+codigo+"D")
		;		
		f.agregar("P406"+codigo+"D",in406d);		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p406_d,rg406d));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		cap = enaho01AService.findCap400Entity(miembro);
		UtilDNCE.entityToFormulario(cap, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	
}
