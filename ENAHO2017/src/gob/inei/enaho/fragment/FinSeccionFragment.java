package gob.inei.enaho.fragment;

import gob.inei.enaho2027.activity.FragmentoEnaho;

public class FinSeccionFragment 
extends PlantillaFragment {

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			getActivityParent().nextFragment(FragmentoEnaho.MARCO.ordinal());
			return false;
		}			
		return super.preCargarDatos(adelantar);
	}
				
	
}
