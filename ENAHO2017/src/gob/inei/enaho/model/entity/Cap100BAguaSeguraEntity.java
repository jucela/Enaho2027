package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Cap100BAguaSeguraEntity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public BigDecimal visita;
	public String conglome; 
	public String vivienda; 
	public String hogar; 
	public String codinfor; 
	public String p110a;
	public String p110a1;
	public BigDecimal p110am;
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod;
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
	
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
