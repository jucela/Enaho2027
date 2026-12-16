package gob.inei.enaho.fragment;

import gob.inei.enaho.model.entity.Cap200Entity;


public abstract class Enaho04Fragment 
extends FragmentFormEnaho {
	
	public abstract Cap200Entity getMiembro();
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.04";
	}
             
	@Override
	public String getSubtitulo() {
		Cap200Entity m = getActivityParent().getMiembro();
		return super.getSubtitulo()+" Per.="+m.getOrdenNombresApellidosYMas();
	}
	
	@Override
	public void abrirObservaciones() {
		Cap200Entity m = getActivityParent().getMiembro();
		getActivityParent().abrirObservacionesEnaho04(m, "001", "1", this);
	}
}
