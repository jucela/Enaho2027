package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;
import java.util.Locale;

import util.StringUtil;

public class Cap200Entity 
extends EntityWithoutID 
implements IDetailEntityComponent,Cloneable
{

	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p201;
	public String p201_orden;
	public String p201p;
	public String p202a;
	public String p202b;
	public String p202c;
	public String p203;
	public String p203a;
	public String p203b;
	public String p204;
	public String p205;
	public String p206;
	public String p207;
	public String p208a;
	public String p208b;
	public String p208a1;
	public String p208a2;
	public String p209;
	public String p210;
	public String p211a;
	public String p211c;
	public String p211d;
	public String p212;
	public String p213;
	public String p214;
	public String p215;
	public String p216;
	public String p217;
	public String p200t;
	public String informante;
	public String completo;
	public String usuariodig;
	public String fechadig;
	public String usuariomod;
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String telefono1;
	@FieldEntity(ignoreField=true, saveField=false)
	public String telefono2;
	@FieldEntity(ignoreField=true, saveField=false)
	public String activ;	
	@FieldEntity(ignoreField=true, saveField=false)
	public String activdesc;
	@FieldEntity(ignoreField=true, saveField=false)
	public String completoModulo4;
	@FieldEntity(ignoreField=true, saveField=false)
	public String completoModulo2;
	
	public int getEdadAños() {
		if(!StringUtil.esVacioONulo(p208a))
			return Integer.parseInt(p208a);
		else
			return 0;
	}

	public boolean isPersonaNueva() {
		return p216!=null && p216.equals("1");
	}
	
	public boolean viveEnElHogar() {
		return p217==null || p217.trim().isEmpty();
	}
	
	@Override
	public void cleanEntity() {
		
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
	
	public String getOrdenNombresApellidos() {
		return p201_orden+". "+getNombresApellidos();
	}
	
	public String getOrdenNombresApellidosYMas() {
		return p201_orden+". "+getNombresApellidosYMas();
	}
		
	public String getNombresApellidosYMas() {
		StringBuilder sb = new StringBuilder();
		sb.append(getNombresApellidos());
		sb.append(" ");		
		sb.append(getSexoEdad());		
		return sb.toString();
	}
	
	public String getSexoEdad() {
		StringBuilder sb = new StringBuilder();
		if(p208a!=null) {
			sb.append("(");			
			sb.append(getSexo().toUpperCase(Locale.getDefault()));
			if(p208a!=null) {
				sb.append(", ");
				sb.append(p208a);
				sb.append(" AÑOS");
			}
			else if(p208b!=null) {
				sb.append(", ");
				sb.append(p208b);
				sb.append(" MESES");
			}
			sb.append(")");
		}
		return sb.toString();
	}
	
	public String getSexo() {
		if(p207!=null) {
			if(p207.equals("1"))
				return "Hombre";
			if(p207.equals("2"))
				return "Mujer";			
		}
		
		return null;
	}
	
	public boolean isMujer() {
		return p207!=null && p207.equals("2");  
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean correspondeCap300() {
		return p212!=null && p212.equals("1");
	}
	
	public boolean correspondeCap300Internet() {
		return getEdadAños()>5;
	}
	
	public boolean correspondeCap400() {
		return p213!=null && p213.equals("1");
	}
	
	public boolean correspondeCap500() {
		return p214!=null && p214.equals("1");
	}

	public String getActiv() {
		return activ;
	}

	public void setActiv(String activ) {
		this.activ = activ;
	}

	public String getActivdesc() {
		if(activ.equals("1"))
			return "Principal";
		else if(activ.equals("2"))
			return "Secundaria";
		else
			return "";
		
	}

	public String getCompletoModulo4() {
		return completoModulo4;
	}

	public void setCompletoModulo4(String completoModulo4) {
		this.completoModulo4 = completoModulo4;
	}

	public Object clone() 
	{ 
		Object clone = null; 
		try { 
			clone = super.clone(); 
			} 
		catch(CloneNotSupportedException e) {
			
		}
			return clone;
	}

	public boolean debeTenerNucleoFamiliar() {
		return StringUtil.esVacioONulo(p217) && StringUtil.esVacioONulo(p203a);
	}

	public String getTelefono1() {
		return telefono1;
	}

	public String getTelefono2() {
		return telefono2;
	}
}
