package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Fin01AFragment 
extends Enaho01AFragment {
	
	private Cap200Entity miembro;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - FIN";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {
		
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
		return false;
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		miembro = getActivityParent().getMiembro();
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return true;
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {		
		return true;
	}
	
	@Override
	public void abrirObservaciones() {
		
	}
	
	//No se puede retroceder
	@Override
	public Integer getPaginaAnterior() throws Exception {
		return null;
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.C01A_CARATULA.ordinal();
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}
