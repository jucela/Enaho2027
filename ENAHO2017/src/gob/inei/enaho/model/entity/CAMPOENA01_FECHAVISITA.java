package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA01_FECHAVISITA 
extends EntityWithoutID
implements IDetailEntityComponent
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2082415709983066673L;
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String fecha100;
	public String fecha200;
	public String fecha700;
	public String fecha700a;
	public String fecha800;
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
		// TODO Auto-generated method stub
		
	}
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
}
