package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class DiccionarioTabla extends EntityWithoutID
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String nombre = null;
	public Integer desde_anho = null;
	public Integer cod_tipo = null;
	public String descripcion = null;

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
