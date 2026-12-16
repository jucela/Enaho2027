package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;

public class CargoEntity
extends EntityWithoutID 
{
	
	private static final long serialVersionUID = 1L;
	public String cargo;
	public String nomcargo;
	public String abrcargo;
	
//	public String usuariodig; 
//    public String fechadig;
//    public String usuariomod; 
//    public String fechamod;
    
	@Override
	public String toString() {
		return cargo==null? nomcargo : cargo+" "+nomcargo;
	}
	
	
}
