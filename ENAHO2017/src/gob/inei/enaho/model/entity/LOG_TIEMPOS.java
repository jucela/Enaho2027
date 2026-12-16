package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;

public class LOG_TIEMPOS 
extends EntityWithoutID
{
	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar;
	public String fragmento;
	public String codperso;
	public String json_clave;
	public BigDecimal visita;
}
