package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;

public class SupervisionParametrosEvaluacionEntity 
extends EntityWithoutID 
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Integer id;
	public Integer seccion_id;
	public Integer item_id;
	public Integer opcion;
	public Integer codigo;
	public String descripcion;
	public Integer tipo_otro;	
	
}