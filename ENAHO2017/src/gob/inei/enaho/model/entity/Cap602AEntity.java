package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap602AEntity 
extends EntityWithoutID
implements Item
{

	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p602an;
	public String p602a1;
	public BigDecimal p602a2;
	public BigDecimal p602b2;
	public BigDecimal p602c2;
	public String p602da1;
	public String p602da2;
	public String p602da3;
	public String p602e3;
	public String p602e4;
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
		return p602an;
	}	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		return p602a1;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
