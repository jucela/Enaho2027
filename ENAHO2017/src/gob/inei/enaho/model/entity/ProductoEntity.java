package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ProductoEntity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public String categoria;
	public String codigo;
	public String produc61;//codigo ENAPROM de 6 digitos
	public String descripcion;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String cantidad;
	
	@Override
	public String toString() {
		return codigo==null? descripcion : (codigo+" "+descripcion);
	}

	public String getCantidad() {
		return cantidad;
	}

	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}

	@Override
	public boolean isTitle() {
		return false;
	}

	@Override
	public void cleanEntity() {
				
	}
	
	public String getCategoriaCodigo() {
		return categoria+codigo;
	}

	@Override
	public boolean equals(Object obj) {
		ProductoEntity p = (ProductoEntity) obj;
		return categoria.equals(p.categoria) && codigo.equals(p.codigo);
	}

}
