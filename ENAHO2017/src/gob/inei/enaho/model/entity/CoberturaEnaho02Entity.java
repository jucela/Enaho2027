package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaEnaho02Entity
extends EntityWithoutID
implements IDetailEntityComponent {
	private static final long serialVersionUID = 1L;
	
	//public String periodo;
	//public String conglome;
	
	public String nrovivienda;
	public String vivienda;
	public String hogar;
	/*public String resfin;
	public String nroreemplazo;*/
	public String p201;
	public String p202a;
	public String p202b;
	public String p507;
	public String p517;
	public String p5118;
	public String p5378;
	public String agricola;
	public String p2100_tot;
	public String p2100_ok;
	public String p2400_tot;
	public String p2400_ok;
	public String pecuaria;
	public String p2500_tot;
	public String p2500_ok;
	public String p2700_tot;
	public String p2700_ok;
	public String forestal;
	public String p2300_tot;
	public String p2300_ok;
	public String estado;
	public String tot;
	

	
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub	
	}
}