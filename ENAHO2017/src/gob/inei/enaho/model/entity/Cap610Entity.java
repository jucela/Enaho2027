package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap610Entity 
extends EntityWithoutID
implements Item
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p610n;
	public String p610n1;
	public String p610;
	public String p610a1;
	public String p610a2;
	public String p610a3;
	public String p610a4;
	public String p610a5;
	public String p610a6;
	public String p610a7;
	public String p610a8;
	public String p610_a1;
	public BigDecimal p610b;
	public BigDecimal p610c;
	public String p610c2;
	public String p610c3;
	public String p610c4;
	public String p610c5;
	public String p610c6;
	public String p610c7;
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
	@Override
	public String getCodigo() {
		// TODO Auto-generated method stub
		return p610n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p610;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p610n1;
	}
}
