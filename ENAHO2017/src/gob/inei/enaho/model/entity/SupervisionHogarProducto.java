package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class SupervisionHogarProducto
extends EntityWithoutID
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String conglome = null;
	public String vivienda = null;
	public String hogar = null;
	public String categoria = null;
	public String codigo = null;
	public Integer visita = null;
	public Integer tiene_error = null;
	public Integer tipo_error1 = null;
	public Integer tipo_error2 = null;
	public Integer tipo_error3 = null;
	public Integer tipo_error4 = null;
	public Integer tipo_error5 = null;
//	public String pe1 = null;
//	public String pe2 = null;
//	public String pe3 = null;
//	public String pe4 = null;
//	public String pe5 = null;
	public String observaciones;
//	public Integer ubicacion_error;
	public Integer ubicacion_error1;
	public Integer ubicacion_error2;
	public Integer ubicacion_error3;
	public Integer ubicacion_error4;
//	public String produc61;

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
