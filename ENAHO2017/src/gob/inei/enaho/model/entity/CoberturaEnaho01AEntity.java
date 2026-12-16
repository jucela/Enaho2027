package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaEnaho01AEntity
extends EntityWithoutID
implements IDetailEntityComponent {
	private static final long serialVersionUID = 1L;
	
	public String periodo;
	public String conglome;
	
	public String nrovivienda;
	public String vivienda;
	public String hogar;
	public String resfin;
	public String nroreemplazo;
	
	public String tot200;
	public String tot300;
	public String dig300;
	public String tot400;
	public String dig400;
	public String tot500;
	public String dig500;
	public String estado;
	public String tot;

	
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