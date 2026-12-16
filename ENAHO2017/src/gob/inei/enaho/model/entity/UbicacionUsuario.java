package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;


public class UbicacionUsuario 
extends EntityWithoutID 
implements IDetailEntityComponent
{
	private static final long serialVersionUID = 1L;
	public String usuario;
	public String serialtablet;
	public String latitudgps;
	public String longitudgps;
	public String fecha;
	public String estado;
	public String conglomerado;
	public String vivienda;
	public String hogar;
	public String resultado;
	public String modo;
	public String anho;
	public String bateria;
	public String simulado;
	public String version;
	public String tempbattery;
	public String conexion;
	public String enviado;


	@Override
	public void cleanEntity() {		
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	
}
