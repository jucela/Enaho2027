package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class SupervisionCap200
extends EntityWithoutID
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String conglome = null;
	public String vivienda = null;
	public String hogar = null;
	public String p201 = null;
	public String p201_orden = null;
	public String p201p = null;
	public Integer visita = null;
	public String p202a;
	public String p202b;
	public String p202c;
	public String p208a;
	public String p208b;

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	public String getNombres() {
		return p202a!=null ? p202a.trim() : "";
	}
	
	public String getApellidos() {
		return (p202b!=null ? p202b.trim() : "") +" "+ (p202c!=null ? p202c.trim() : "");
	}

	public String getNombresApellidos() {
		return getNombres()+" "+getApellidos();
	}
	
	public String getNombresApellidosEdad() {
		return getNombresApellidos()+ (p208a!=null?" ("+p208a+" años)":"")+ (p208b!=null?" ("+p208b+" meses)":"") ;
	}
}
