package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Cap200AdicionalEntity 
extends EntityWithoutID 
implements IDetailEntityComponent,Cloneable
{

	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p201;
	public Integer p88_1;
	public Integer p88_2;
	public Integer p88_3;
	public Integer p88_4;
	public Integer p88_5;
	
	public String usuariodig;
	public String fechadig;
	public String usuariomod;
	public String fechamod;
//	public String horainidig;
//	public String horafindig;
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
