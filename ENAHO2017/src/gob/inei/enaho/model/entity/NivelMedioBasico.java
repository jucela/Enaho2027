package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class NivelMedioBasico 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String codi;
	public String entidad;
	public String ciudad;
	public String departamento;
	public String tipo;
	public String coddpto;
	public String entidad_corto;
	
  	public String usucre;
  	public String feccre;
  	public String usureg;
  	public String fecreg;
  	public String fecenv;
	
	
	
	public String getLocalidad() {
		return ciudad+" / "+departamento;
	}
	
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	public String getNombre() {
		return entidad.trim();
	}
		
}
