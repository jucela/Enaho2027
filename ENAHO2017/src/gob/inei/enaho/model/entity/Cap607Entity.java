package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap607Entity 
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
	public String p607n;
	public String p607n1;
	public String p607;
	public String p607a1;
	public String p607a2;
	public String p607a3;
	public String p607a4;
	public String p607a5;
	public String p607a6;
	public String p607a7;
	public String p607a8;
	public String p607_a1;
	public BigDecimal p607b;
	public BigDecimal p607c;
	public String p607c2;
	public String p607c3;
	public String p607c4;
	public String p607c5;
	public String p607c6;
	public String p607c7;	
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
		return p607n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p607;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p607n1;
	}
}
