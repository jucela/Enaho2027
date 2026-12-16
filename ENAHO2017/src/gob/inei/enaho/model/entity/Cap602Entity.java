package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap602Entity 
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
	public String p602n;
	public String p602;
	public String p602a;
	public String p602b;
	public String p602c;
	public String p602d1;
	public String p602d2;
	public String p602d3;	
	public BigDecimal p602e1;
	public BigDecimal p602e2;
	public String p602d1_3;	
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
		return p602n;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		return p602;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
