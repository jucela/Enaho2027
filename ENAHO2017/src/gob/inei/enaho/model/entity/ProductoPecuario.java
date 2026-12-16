package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ProductoPecuario implements IDetailEntityComponent
{	
	public String id;
	public String p2500a;
	public String producto;	
	public String p2500b;	
	public String p25002o3;
	public String codperso;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {
	}
	
	public String getDescripcion() {
		return producto.trim();
	}
		
}
