package gob.inei.enaho.dnce.components.input;

import android.support.v4.app.Fragment;
import gob.inei.dnce.components.ButtonComponent;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;

public abstract class SubItems 
{
	
	private final Fragment fragmento;
//	private final String [] codigos;
	private ButtonComponent btn;
	
	public SubItems(Fragment fragmento) {
		this.fragmento = fragmento;	
//		this.codigos = codigos;
	}
		
	public Fragment getFragmento() {
		return fragmento;
	}

	protected abstract void definirCheckGroup(CheckGroupOtherFieldInput in) throws Exception;

	protected abstract void cargarDatos(Formulario f) throws Exception;

	protected abstract void onGuardar(RegistroImpl reg) throws Exception;
	
	protected abstract String getEtiquetaCheckGroupOtherField();

	public ButtonComponent getBtn() {
		return btn;
	}

	public void setBtn(ButtonComponent btn) {
		this.btn = btn;
	}

//	protected abstract void onLimpiar() throws Exception;
	
}
