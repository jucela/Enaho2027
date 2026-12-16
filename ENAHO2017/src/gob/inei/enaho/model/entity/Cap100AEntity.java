package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;

import java.math.BigDecimal;

public class Cap100AEntity 
extends EntityWithoutID 
{

	private static final long serialVersionUID = 1L;

	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p117;
	public String p117_1;
	public BigDecimal p117_2;
	public BigDecimal p117_3;
	public BigDecimal p117_4;
	public String p117_5;	
	public String completo;
	
	public String usuariodig;			
	public String fechadig;			
	public String usuariomod;			
	public String fechamod;	
	public String movil; 
	public BigDecimal horainidig;
	public BigDecimal horafindig;
}
