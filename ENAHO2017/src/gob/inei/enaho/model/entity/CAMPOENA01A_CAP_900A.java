package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CAMPOENA01A_CAP_900A 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar;		
	public String p903;
	public String p904;
	public String p905;
	public String p906;
	public String p907a;
	public String p907b;
	public String p908;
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
