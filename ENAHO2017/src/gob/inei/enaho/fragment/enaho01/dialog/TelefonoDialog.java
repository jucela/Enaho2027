package gob.inei.enaho.fragment.enaho01.dialog;

import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.TelefonoEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class TelefonoDialog
extends DialogFragmentComponentWithoutXML
{
	private Cap200Entity miembro;
	private int cap;
	private TelefonoEntity entity;
	
	public TextField txt;
	Input1 in;
				
	Formulario f;
	
//	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
		
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				enaho01Service.guardarTelefono(miembro, entity.orden, cap, reg.getValorString("TELEFONO"));
			}
		});
				
		txt = new TextField(this.getActivity()).size(altoComponente, 500).soloTelefono().centrar();
		in = new TextFieldInput(txt).addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty() ) {
					int n = valor.length();
					if(!(n==6 || n==7 || n==9)) {
						return "El teléfono '"+valor+"' debe tener 6, 7 u 9 dígitos";
					}
				}
				return null;
			}
		});
		in.setRequerido(true);
		f.agregar("TELEFONO",in);	
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.t_tel,txt));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		in.setValor(entity.telefono);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}

	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setMiembro(Cap200Entity miembro) {
		this.miembro = miembro;
	}

	public int getCap() {
		return cap;
	}

	public void setCap(int cap) {
		this.cap = cap;
	}

	public TelefonoEntity getEntity() {
		return entity;
	}

	public void setEntity(TelefonoEntity entity) {
		this.entity = entity;
	}

}