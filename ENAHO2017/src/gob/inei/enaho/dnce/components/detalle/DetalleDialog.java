package gob.inei.enaho.dnce.components.detalle;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;

public abstract class DetalleDialog<D>
extends DialogFragmentComponentWithoutXML
{

	private D entity;
					
	public D getEntity() {
		return entity;
	}

	public void setEntity(D entity) {
		this.entity = entity;
	}

}