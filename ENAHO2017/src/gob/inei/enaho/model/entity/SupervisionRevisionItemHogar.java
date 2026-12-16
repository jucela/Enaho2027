package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class SupervisionRevisionItemHogar
extends EntityWithoutID
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String conglome = null;
	public String vivienda = null;
	public String hogar = null;
	public Integer item = null;
	public Integer visita = null;
	public Integer tipo_error1 = null;
	public Integer tipo_error2 = null;
	public Integer tipo_error3 = null;
	public Integer tipo_error4 = null;
	public String observaciones;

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
