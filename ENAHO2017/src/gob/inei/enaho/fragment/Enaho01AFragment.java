package gob.inei.enaho.fragment;

import gob.inei.enaho.model.entity.Cap200Entity;

public abstract class Enaho01AFragment 
extends FragmentFormEnaho 
implements Enaho01AContext
{		
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.01A";
	}
	
	@Override
	public String getSubtitulo() {
		Cap200Entity m = getActivityParent().getMiembro();
		return super.getSubtitulo()+" Per.="+m.getOrdenNombresApellidosYMas();
	}

	public void actualizarEspecifique() throws Exception {
		
	}

}
