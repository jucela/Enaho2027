package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class HojaControl2000 implements IDetailEntityComponent
{	
	public String tot2100;
	public String tot2200;
	public String tot2300;	
	public String tot2400;	
	public String tot2500;
	public String tot2600;
	public String tot2700;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {
	}
	
		
}
