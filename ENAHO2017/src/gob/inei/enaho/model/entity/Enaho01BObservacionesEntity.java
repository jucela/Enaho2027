package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;

import java.math.BigDecimal;

public class Enaho01BObservacionesEntity 
extends EntityWithoutID
{

	/**
	 * 
	 */
	public static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;			
	public String hogar;				
	public String modulo;				
	public String ocurrencia;			
	public String descripcion;			
	public String usuariodig;			
	public String fechadig;			
	public String usuariomod;			
	public String fechamod;			

}
