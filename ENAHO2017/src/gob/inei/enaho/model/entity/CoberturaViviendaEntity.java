package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaViviendaEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	
	public String vivienda;
	public String nrovivienda;	
	public String conglome;
	public String nroreemplazo;
	public String nrohogares; 	
	public String hogares;
	public String estado;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	
	@Override
	public void cleanEntity() {
	}

}
