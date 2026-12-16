package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ItemOtroEntity 
implements IDetailEntityComponent
{
	public String key;
	
	public String label;

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

}
