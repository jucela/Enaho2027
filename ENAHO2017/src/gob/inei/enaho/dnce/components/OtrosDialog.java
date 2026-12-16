package gob.inei.enaho.dnce.components;

import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

@Deprecated
//Mejor usar DetalleComponent que es mas general
public class OtrosDialog
extends DialogFragmentComponentWithoutXML
{

	private CAMPOENA01A_OTROS_PERSONA entity;
	
	public TextField txt;
	Input1 in;
				
	Formulario f;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				Cap200Entity miembro = new Cap200Entity();
				miembro.conglome = entity.conglome;
				miembro.vivienda = entity.vivienda;
				miembro.hogar = entity.hogar;
				miembro.p201 = entity.codperso;
				enaho01AService.guardarOtrosPersona(miembro, entity.pregunta, entity.ocurrencia, in.getValor());
			}
		});
				
		txt = new TextField(this.getActivity()).size(altoComponente, 500).centrar();
		in = new TextFieldInput(txt);
		f.agregar("DESCRIPCION",in);	
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.t_tel,txt));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		in.setValor(entity.descripcion);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}

	public CAMPOENA01A_OTROS_PERSONA getEntity() {
		return entity;
	}

	public void setEntity(CAMPOENA01A_OTROS_PERSONA entity) {
		this.entity = entity;
	}

}