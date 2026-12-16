package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_017_P558E;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500D;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P558E2Dialog
extends DialogFragmentComponentItem
{

	Cap500Fragment_017_P558E ff;
	Formulario f;
	private CAMPOENA01A_CAP_500D cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rg558E3;
	Input1 in558E3;
	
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
				enaho01AService.guardarCap500D(reg);
			}
		});
		
		rg558E3 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in558E3 = new RadioGroupOtherFieldInput(rg558E3)
		;
		f.agregar("P558E3_"+codigo, in558E3);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p558e3,Gravity.LEFT|Gravity.CENTER_VERTICAL,rg558E3));
		in558E3.setContenedor(new ContenedorGoneView(ly));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		ff = (Cap500Fragment_017_P558E)this.getParent();
//		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();		
		cap = enaho01AService.findCap500DEntity(miembro);
		
		UtilDNCE.entityToFormulario(cap, f);
	}	
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean b = f.guardar();
		//ff.setRelevanciaP558FB();
		return b;
	}	

}
