package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.Entity;

public class OdeiEntity
extends Entity 
{
	
	private static final long serialVersionUID = 1L;
	public String cododei;
	public String nomodei;
	public String ccdd;
	@Override
	public String toString() {
		return cododei==null? nomodei : cododei+" "+nomodei;
	}
	
	
}
