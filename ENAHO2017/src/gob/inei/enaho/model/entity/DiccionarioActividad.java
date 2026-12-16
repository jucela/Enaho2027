package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class DiccionarioActividad 
extends EntityWithoutID 
implements IDetailEntityComponent{
	
	private static final long serialVersionUID = 1L;

	public String palabra;
  	public String usucre;
  	public String feccre;
  	public String usureg;
  	public String fecreg;
  	public String fecenv;
	
  	
  	public String getNombre() {
  		return palabra.trim();
  	}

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
