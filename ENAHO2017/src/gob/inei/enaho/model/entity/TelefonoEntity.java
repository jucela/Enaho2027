package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class TelefonoEntity 
extends EntityWithoutID 
implements IDetailEntityComponent,Cloneable
{

	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p201;	
	public Integer orden;
	public Integer cap;
	public String telefono;
	
	@Override
	public void cleanEntity() {
		
	}
	
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

}
