package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CapMigracion200BEntity 
extends EntityWithoutID 
implements IDetailEntityComponent,Cloneable
{

	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String codigo;
	public String p3;
	public String p4a;
	public String p4b;
	public String p4c;
	public String p4d;
	public String p5;
	public String p6a;
	public String p6b;
	public String p7a;
	public String p7b;
	public String p8u;
	//public String p8p;
	public String p8ns;
	public String p9;
	public String p9o;
	public String p10;
	public String p10o;
	public String p11;	
	public String p12;
	public String p13;
	public String p13o;
	public String completo;
	public String usuariodig;
	public String fechadig;
	public String usuariomod;
	public String fechamod;
//	public String horainidig;
//	public String horafindig;
	
	@Override
	public void cleanEntity() {
		
	}
	
	private String filtrar(String p) {
		return p!=null ? p.trim() : "";
	}
	
	public String getNombres() {
		return filtrar(p4a)+" "+filtrar(p4b);
	}
	
	public String getApellidos() {
		return filtrar(p4c)+" "+filtrar(p4d);
	}

	public String getNombresApellidos() {
		return getNombres()+" "+getApellidos();
	}
	
	
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	
}
