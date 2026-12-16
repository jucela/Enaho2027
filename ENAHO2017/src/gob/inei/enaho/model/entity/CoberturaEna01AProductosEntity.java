package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaEna01AProductosEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	
	/*public String periodo;
	public String conglome; */
	public String nrovivienda;
	public String vivienda;
	public String hogar;
	public String resfin;
	public String nroreemplazo;
	public String p601Ok;
	public String p601_1;
	public String p601_2;	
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
