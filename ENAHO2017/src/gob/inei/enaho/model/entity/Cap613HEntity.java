package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

public class Cap613HEntity 
extends EntityWithoutID
implements Item
{

	private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p613hn;
	public String p613h;
	public String p613h1;
	public String p613h2;
	public String p613h3;
	public String p613h4;
	public String p613h5;
	public String completo;
	public BigDecimal visita;
	@Override
	public String getCodigo() {
		return p613hn;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		return p613h;
	}

}
