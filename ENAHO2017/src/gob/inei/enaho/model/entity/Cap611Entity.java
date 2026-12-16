package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap611Entity 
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
	public String p611n;
	public String p611n1;
	public String p611;
	public String p611a1;
	public String p611a2;
	public String p611a3;
	public String p611a4;
	public String p611a5;
	public String p611a6;
	public String p611a7;
	public String p611_a1;
	public BigDecimal p611b;
	public BigDecimal p611c;
	public String p611c2;
	public String p611c3;
	public String p611c4;
	public String p611c5;
	public String p611c6;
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
		return p611n;
	}
	@Override
	public String getNombre() {
		return null;
	}
	@Override
	public String getValor() {
		return p611;
	}
	@Override
	public String getSubCodigo() {
		return p611n1;
	}
}
