package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;

import java.math.BigDecimal;

public class Cap700AEntity 
extends EntityWithoutID
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p700i;
	public String p701;
	public String p7011;
	public String p7012;
	public String p7013;
	public String p7014;
	public String p7015;
	public String p7016;
	public String p7017;
	public String p7018;
	public String p7019;
	@FieldEntity(ignoreField=true, saveField=false)
	public String p70110="";//covid
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
}
