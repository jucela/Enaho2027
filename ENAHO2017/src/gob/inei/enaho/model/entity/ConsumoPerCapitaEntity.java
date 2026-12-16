package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ConsumoPerCapitaEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p601a;
	public String p601b;
	public String p601a1;
	public String p601a2;
	public String p601a3;
	public String p601a4;
	public String p601a5;
	public String p601a6;
	public String p601a7;
	public String p601b1;
	public String p601b2;
	public String p601b3;
	public String p601b4;
	public String p601c;
	public String p601d1;
	public String p601d2;
	public String p601d3;
	public String produc61;
	public String precio;
	public String estado;
	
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