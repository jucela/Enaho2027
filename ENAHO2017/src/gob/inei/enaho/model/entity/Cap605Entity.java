package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap605Entity 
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
	public String p605n;
	public String p605n1;
	public String p605;
	public String p605a1;
	public String p605a2;
	public String p605a3;
	public String p605a4;
	public String p605a5;
	public String p605a6;
	public BigDecimal p605b;
	public BigDecimal p605c;
	public String p605c2;
	public String p605c3;
	public String p605c4;
	public String p605c5;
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
		return p605n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p605;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p605n1;
	}
}
