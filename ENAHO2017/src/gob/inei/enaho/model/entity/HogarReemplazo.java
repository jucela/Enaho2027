package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class HogarReemplazo 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String tipovivienda;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String hogar_orden;
	public String resfin;	
	
	@Override
	public void cleanEntity() {
		
	}
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	
}
