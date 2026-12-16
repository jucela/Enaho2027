package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class PrecioExtremoEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
private static final long serialVersionUID = 1L;
	
	public String odei;
	public String producto;
	public String descripcion;
	public String precio_kilo;
	public String precio_minimo;
	public String precio_maximo;
	public String usucre;
	public String feccre;
	public String usureg;
	public String fecreg;
	public String fecenv;
	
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