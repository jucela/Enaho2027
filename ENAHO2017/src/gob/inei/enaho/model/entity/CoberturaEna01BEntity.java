package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaEna01BEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	
	public String periodo;
	public String conglome;
	public String nrovivienda;
	public String vivienda;
	public String hogar;
	public String resfin;
	public String nroreemplazo;
	public String gobernabilidad;
	public String transparencia;
	public String percepcion;
	public String estado;
	
	@Override
	public boolean isTitle() {	
		return false;
	}
	@Override
	public void cleanEntity() {
	}

}
