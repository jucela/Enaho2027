package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap300AEntity 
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
	public String p311n;
	public String p311n1;
	public String p311;
	public String p311a1;
	public String p311a2;
	public String p311a3;
	public String p311a4;
	public String p311a5;
	public String p311a6;
	public String p311a7;	
	public Integer p311b;
	public Integer p311c;
	public String p311d2;
	public String p311d3;
	public String p311d4;
	public String p311d5;
	public String p311d6;
	public String p311d7;
	public String p311e;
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
		return p311n;
	}
	@Override
	public String getValor() {
		return p311;
	}	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getSubCodigo() {
		return p311n1;
	}
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {		
	}
}
