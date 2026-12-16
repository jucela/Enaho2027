package gob.inei.enaho.fragment;

import gob.inei.enaho.model.entity.Cap200Entity;


public abstract class Enaho01BFragment 
extends FragmentFormEnaho {
	
	public abstract Cap200Entity getMiembro();
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.01B";
	}

	@Override
	public String getSubtitulo() {
		//Cap200Entity m = getActivityParent().getMiembro();
		//return super.getSubtitulo()+" Per.="+m.getOrdenNombresApellidosYMas();
		return super.getSubtitulo();
	}
	
}
