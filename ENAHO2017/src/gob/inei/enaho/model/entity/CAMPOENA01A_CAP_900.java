package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CAMPOENA01A_CAP_900 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codperso;	
	public String p901;
	public String p902;
	public String completo;	
	public String usucre;
	public String feccre;
	public String usureg;
	public String fecreg;
	public String fecenv;
	public String visita;
	
	@Override
	public void cleanEntity() {		
	}

	@Override
	public boolean isTitle() {
		return false;
	}	
}
