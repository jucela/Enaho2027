package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;

public class LOG_HOGAR_CAMBIOS 
extends EntityWithoutID
{
	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar;
	public String tabla;
	public String fuente;
	public String json_clave;
	public String json_dif;
	public BigDecimal visita;
}
