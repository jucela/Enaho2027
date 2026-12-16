package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class OcupacionVerificacionEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String codperso;
	public String p208a;
	public String p301a;
	public String pregunta;
	public String descripcion;	
	
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {		
	}

}
