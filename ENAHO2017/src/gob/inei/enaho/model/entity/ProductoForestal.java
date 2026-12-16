package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ProductoForestal implements IDetailEntityComponent
{	
	public String id;
	public String p2300a;
	public String descripcion;
	public String p23002a;
	public String p23002b;
	public String p23002c;
	public String codperso;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {
	}
	
	public String getDescripcion() {
		return descripcion.trim();
	}
		
}
