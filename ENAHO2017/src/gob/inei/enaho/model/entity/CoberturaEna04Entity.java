package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CoberturaEna04Entity extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	
	/*public String periodo;
	public String conglome; */
	public String nrovivienda;
	public String vivienda;
	public String hogar;
//	public String resfin;
	public String p201;
	public String actividad;
	public String p202a;
	public String p202b;
	public String p507;
	public String p510a;
	public String p510b;
	public String p5117;
	public String p517;
	public String p517b;
	public String p517c;
	public String e13a;
	public String e13b;
	public String e13c;
	public String e20;
	public String e30;
	public String e40;
	public String e50;	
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
