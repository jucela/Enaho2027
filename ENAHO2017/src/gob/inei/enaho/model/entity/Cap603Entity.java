package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap603Entity 
extends EntityWithoutID
implements Item, IDetailEntityComponent
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p603n;
	public String p603n1;
	public String p603;
	public String p603a1;
	public String p603a2;
	public String p603a3;
	public String p603a4;
	public String p603a5;
	public String p603a6;
	public String p603a7;
	public String p603a8;
	public String p603_a1;
	public BigDecimal p603b;
	public BigDecimal p603c;
	public String p603c2;
	public String p603c3;
	public String p603c4;
	public String p603c5;
	public String p603c6;
	public String p603c7;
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
		return p603n;
	}
	@Override
	public String getValor() {
		return p603;
	}	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getSubCodigo() {
		return p603n1;
	}
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {		
	}
}
