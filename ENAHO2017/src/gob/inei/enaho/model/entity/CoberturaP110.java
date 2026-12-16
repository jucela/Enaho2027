package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaP110 extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;	
	
	public String conglome;
	public String p110;
	public String totalp110;
	public String total;
	public String porcentp110;
	
	@Override
	public boolean isTitle() {	
		return false;
	}
	@Override
	public void cleanEntity() {
	}

}
