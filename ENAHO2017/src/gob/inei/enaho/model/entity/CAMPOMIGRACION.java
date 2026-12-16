package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CAMPOMIGRACION 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codinfor;	
	public String p200b1;
	public String p200c14;
	public String completo;	
	public String visita;
	
	@Override
	public void cleanEntity() {		
	}

	@Override
	public boolean isTitle() {
		return false;
	}	
}
