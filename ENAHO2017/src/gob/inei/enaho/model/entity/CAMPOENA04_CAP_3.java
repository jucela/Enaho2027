package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

public class CAMPOENA04_CAP_3 
extends EntityWithoutID 
implements IDetailEntityComponent, Item
{

	private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codperso;
	public String activid;
	public String e23n;
	public String e23n1;
	public String e23a;
	public String e23c;
	public String e23g;
	public String e23gg;
	public String completo;
	public String usuariodig; 
	public String fechadig;
	public String usuariomod; 
	public String fechamod;
//	public String usucre;
//	public String feccre;
//	public String usureg;
//	public String fecreg;
//	public String fecenv;
	public BigDecimal visita;

	
	@Override
	public void cleanEntity() {
		
	}


	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}


	@Override
	public String getCodigo() {
		// TODO Auto-generated method stub
		return e23n;
	}

	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return e23n;
	}


	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return e23a;
	}


	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return e23n1;
	}
	
}
