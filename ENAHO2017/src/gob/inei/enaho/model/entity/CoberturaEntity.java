package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
private static final long serialVersionUID = 1L;
	
	public String periodo;
	public String conglome;
	public String nrovivienda;
	public String vivienda;
	public String hogar;
	public String resfin;
	public String nroreemplazo;
	public String cap100;
	public String cap200;
	public String cap602;
	public String cap602a;
	public String cap603;
	public String cap604;
	public String cap605;
	public String cap606;
	public String cap607;
	public String cap606d;
	public String cap609;
	public String cap610;
	public String cap611;
	public String cap612;
	public String cap612a;
	public String cap700;
	public String cap710;
	public String cap800;
	public String cap130;
	public String cap900;
	public String estado;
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
