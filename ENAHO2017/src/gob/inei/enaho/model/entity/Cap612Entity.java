package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap612Entity 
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
	public String p612n;
	public String p612n1;
	public String p612;
	public BigDecimal p612a;
	public String p612b;
	public String p612c;
	public String p612c1;
	public BigDecimal p612g;
	public BigDecimal p612h;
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
		return p612n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p612;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return p612n1;
	}
}
