package gob.inei.enaho.model.entity;

import java.math.BigDecimal;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CapMigracion200CEntity 
extends EntityWithoutID 
implements IDetailEntityComponent,Cloneable
{

	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String codigo;
	public String p16;
	public String p17a;
	public String p17b;
	public String p17c;
	public String p17d;	
	public String p18a;
	public String p18b;
	public String p19u;
	public String p19ns;
	public String p20;
	public String p20o;
	public String p21;
	public String p21o;	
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
		return filtrar(p17a)+" "+filtrar(p17b);
	}
	
	public String getApellidos() {
		return filtrar(p17c)+" "+filtrar(p17d);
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
