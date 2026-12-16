package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.Item;

public class SupervisionHogarAnexo601
extends EntityWithoutID
implements IDetailEntityComponent,Item {

	private static final long serialVersionUID = 1L;
	public String conglome = null;
	public String vivienda = null;
	public String hogar = null;
	public String categoria = null;
	public String codigo = null;
	public String nombre = null;
	public String produc61 = null;
	public Integer visita = null;
	public Integer tiene_error = null;
	public Integer tipo_error1 = null;
	public Integer tipo_error2 = null;
	public Integer tipo_error3 = null;
	public Integer tipo_error4 = null;
	public Integer tipo_error5 = null;
	public String observaciones;
	public Integer ubicacion_error1;
	public Integer ubicacion_error2;
	public Integer ubicacion_error3;
	public Integer ubicacion_error4;

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getCodigo() {
		return categoria+codigo;
	}

	@Override
	public String getSubCodigo() {
		return null;
	}

	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return nombre;
	}

	@Override
	public String getValor() {
		return tiene_error+"";
	}
}
