package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class Cap100PanelEntity extends EntityWithoutID 
implements IDetailEntityComponent {	
	
private static final long serialVersionUID = 1L;
	
	public String anho;
	public String mes;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String ubigeo;
	public String dominio;
	public String estrato;
	public String p101;
	public String p102a;
	public String p103;
	public String p103a;
	public String p104;
	public String p104a;
	public String p105a;
	public String p106a;
	public String p110;
	public String p110a;
	public String p111;
	public String p112_1;
	public String p112_2;
	public String p112_3;
	public String p112_4;
	public String p112_5;
	public String p112_6;
	public String p112_7;
	public String p112a;
	public String p113a;
	public String alert;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {
	}		

}