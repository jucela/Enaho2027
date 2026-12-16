package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.Entity;

public class PeriodoEntity 
extends Entity
{	
	private static final long serialVersionUID = 1L;
	public String periodo;
	public String periodo_desc;
	
	@Override
	public String toString() {
		return periodo_desc;
	}	

}
