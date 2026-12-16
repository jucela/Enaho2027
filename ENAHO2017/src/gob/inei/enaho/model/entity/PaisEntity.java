package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;

public class PaisEntity 
extends EntityWithoutID {

	private static final long serialVersionUID = 1L;
	public String codpais;
	public String nompais;
	public String codcontinente;

	@Override
	public String toString() {
		return codpais!=null && !codpais.equals("0") ? codpais+" "+nompais:nompais;
	}

}
