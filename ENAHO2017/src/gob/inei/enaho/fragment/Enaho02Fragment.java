package gob.inei.enaho.fragment;

import gob.inei.enaho.model.entity.Cap200Entity;


public abstract class Enaho02Fragment 
extends FragmentFormEnaho {
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.02";
	}

	@Override
	public String getSubtitulo() {
		Cap200Entity m = getActivityParent().getMiembro();
		return super.getSubtitulo()+" Per.="+m.getOrdenNombresApellidosYMas();
	}
}
