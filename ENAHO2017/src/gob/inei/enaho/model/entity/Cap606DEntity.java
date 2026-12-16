package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap606DEntity 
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
	public String p606dn;
	public String p606dn1;
	public String p606d;
	public String p606e1;
	public String p606e2;
	public String p606e3;
	public String p606e4;
	public String p606e5;
	public String p606e6;
	public String p606e7;
	public String p606e8;
	public String p606_e1;
	public BigDecimal p606f;
	public BigDecimal p606g;
	public String p606g2;
	public String p606g3;
	public String p606g4;
	public String p606g5;
	public String p606g6;
	public String p606g7;	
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
		return p606dn;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p606d;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p606dn1;
	}
}
