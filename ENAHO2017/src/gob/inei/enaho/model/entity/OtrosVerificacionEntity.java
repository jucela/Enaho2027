package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class OtrosVerificacionEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String codperso;
	public String cuestionario;
	public String pregunta;
	public String ocurrencia;
	public String descripcion;
	public String actividad;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {		
	}

}
