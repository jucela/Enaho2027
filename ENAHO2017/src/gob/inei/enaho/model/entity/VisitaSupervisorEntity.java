package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;

public class VisitaSupervisorEntity 
extends AbstractVisitaEntity
{

	private static final long serialVersionUID = 7130674186424750606L;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public HogarEntity hogarEntity;

	public String tarea;
	public String subtarea;
//	public String subtarea2;
	public Integer permanencia_enc;
	
	//public String usuariodig;
	public String dni_sup;
	
	public String getUsuarioSupervision() {
		//return hogarEntity.codsuploc;
		return dni_sup;
	}
	
	public String getUsuarioEncuestador() {
		return dni_enc;
	}
	
	
}
