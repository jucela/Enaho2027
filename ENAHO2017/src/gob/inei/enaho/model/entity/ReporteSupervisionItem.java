package gob.inei.enaho.model.entity;


import gob.inei.dnce.components.Entity;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ReporteSupervisionItem
//extends EntityWithoutID
extends Entity
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
//	public Integer id = null;
	public String nroPregunta = null;
	public String pregunta    = null;
	public String item        = null;
	public String persona     = null;
	public String tipo        = null;
	public String ubicacion   = null;
	public String observacion = null;
	


	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}
	
}
