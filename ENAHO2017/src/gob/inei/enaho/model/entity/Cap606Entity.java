package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap606Entity 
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
	public String p606n;
	public String p606n1;
	public String p606;
	public String p606a1;
	public String p606a2;
	public String p606a3;
	public String p606a4;
	public String p606a5;
	public String p606a6;
	public String p606a7;
	public String p606a8;
	public String p606_a1;
	public BigDecimal p606b;
	public BigDecimal p606c;
	public String p606c2;
	public String p606c3;
	public String p606c4;
	public String p606c5;
	public String p606c6;
	public String p606c7;	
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
		return p606n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p606;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p606n1;
	}
}
