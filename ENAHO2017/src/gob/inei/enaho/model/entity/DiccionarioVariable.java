package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class DiccionarioVariable extends EntityWithoutID
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String tabla = null;
	public String nombre = null;
	public Integer activo = null;
	public String etiqueta = null;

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
