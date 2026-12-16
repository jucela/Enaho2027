package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class Cap560Entity 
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
	public String codperso;
	public String p560n;
	public String p560;
	public String p560a1;
	public String p560a;
	public String p560c;
	public String p560d;
	public Integer p560e;
	public String p560f1;
	public String p560f2;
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
		return p560n;
	}
	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p560;
	}

	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
