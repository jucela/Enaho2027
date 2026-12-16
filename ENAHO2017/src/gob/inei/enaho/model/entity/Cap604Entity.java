package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap604Entity 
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
	public String p604n;
	public String p604n1;
	public String p604;
	public String p604a1;
	public String p604a2;
	public String p604a3;
	public String p604a4;
	public String p604a5;
	public String p604a6;
	public String p604a7;
	public String p604a8;
	public String p604_a1;
	public BigDecimal p604b;
	public BigDecimal p604c;
	public String p604c2;
	public String p604c3;
	public String p604c4;
	public String p604c5;
	public String p604c6;
	public String p604c7;	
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
		return p604n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p604;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p604n1;
	}
}
