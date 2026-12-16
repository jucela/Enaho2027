package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

public class OtroMascotaEntity 
extends EntityWithoutID 
implements Item
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p118a;
	public String nombre_otro;
	public String usuariodig;
	public String fechadig; 
	public String usuariomod;
	public String fechamod;
	public String movil;
	
	@Override
	public String getCodigo() {
		return p118a;
	}
	@Override
	public String getNombre() {
		return nombre_otro;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
