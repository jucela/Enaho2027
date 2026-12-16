package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;

import java.math.BigDecimal;

public class Cap700CEntity 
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
	public String codinfor;
	public String p7101;
	public String p7102;
	public String p7103;
	public String p7104;
	public String p7105;
	public String p7106;
	public String p7107;
	public String p7108;
	public String p7109;
	public String p71010;
	public String p71011;
	public String p71012;
	public String p71013;
	public String p71014;
	public String p71015;
	public String p71023;
	public String p71024;
	public String p71025;
	public String p71026;
	public String p71027;
	public String p71028;
	public String p71029;
	public String p71030;
	public String p71031;
	public String p71032;
	public String p71033;
	public String p71034;
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71016="";//covid
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71017="";//covid
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71018="";//covid
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71019="";//covid
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71020="";//covid
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71021="";//covid
	@FieldEntity(ignoreField=true, saveField=false)
	public String p71022="";//covid
	public String p714;
	public String p715a;
	public String p715b;
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
}
