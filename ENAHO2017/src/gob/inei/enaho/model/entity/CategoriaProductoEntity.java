package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CategoriaProductoEntity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public String codigo;
	public String descripcion;
	
	@FieldEntity(ignoreField=true, saveField=false)
	private String p601b;//para sacar un reporte

	@Override
	public boolean equals(Object obj) {
		CategoriaProductoEntity c = (CategoriaProductoEntity)obj;
		return codigo.equals(c.codigo);
	}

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
