package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class Cap130Entity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public Integer ubicacion;
	public Integer periodo;
	
	public String codinfor;
	public String p130_1;
	public String p130_2;
	public String p130_3;
	public String p130_4;
	public String p130_5;
	public String p130_6;
	public String p130_6a;
	public String p130_7;
	public String p130_7a;
	public String p130_8;
	public String p130_8a;
	public String p130_obs;
		
	public String completo;
	
	public String usuariodig;			
	public String fechadig;			
	public String usuariomod;			
	public String fechamod;
	
		@Override
	public void cleanEntity() {
		
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
}

