package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.Entity;

public class MesEntity 
extends Entity
{
	private static final long serialVersionUID = 1L;
	public String codigo;
	public String nombre;
	
	@Override
	public String toString() {
		return codigo==null? nombre : (codigo+" "+nombre);
	}

}
