package gob.inei.enaho.model.entity;

import java.util.Locale;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class MiembrosAptos01B implements IDetailEntityComponent
{	
	public String p201;
	public String p201_orden;
	public String p202a;
	public String p202b;
	public String p208a; //edad
	public String dianac;
	public String mesnac;
	public String seleccion;
		
	public MiembrosAptos01B() {	
	}
	
	public String getP201() {
		return p201;
	}
	public void setP201(String p201) {
		this.p201 = p201;
	}
	public String getP202a() {
		return p202a;
	}
	public void setP202a(String p202a) {
		this.p202a = p202a;
	}
	public String getP202b() {
		return p202b;
	}
	public void setP202b(String p202b) {
		this.p202b = p202b;
	}
	public String getP208a() {
		return p208a;
	}
	public void setP208a(String p208a) {
		this.p208a = p208a;
	}
	public String getDianac() {
		return dianac;
	}
	public void setDianac(String dianac) {
		this.dianac = dianac;
	}
	public String getMesnac() {
		return mesnac;
	}
	public void setMesnac(String mesnac) {
		this.mesnac = mesnac;
	}
	public String getSeleccion() {
		return seleccion;
	}
	public void setSeleccion(String seleccion) {
		this.seleccion = seleccion;
	}
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {		
	}

	public String getNombres() {
		return p202a!=null ? p202a.trim() : "";
	}
	
	public String getApellidos() {
		return (p202b!=null ? p202b.trim() : ""); //+" "+ (p202c!=null ? p202c.trim() : "");
	}

	public String getNombresApellidos() {
		return getNombres()+" "+getApellidos();
	}
	
	public String getNombresApellidosYMas() {
		StringBuilder sb = new StringBuilder();
		sb.append(getNombresApellidos());
		sb.append(" ");		
		sb.append(getEdad());		
		return sb.toString();
	}
	
	public String getEdad() {
		StringBuilder sb = new StringBuilder();
		if(p208a!=null) {
			sb.append("(");
			if(p208a!=null) {
				sb.append(p208a);
				sb.append(" AÑOS");
			}
			sb.append(")");
		}
		return sb.toString();
	}
		
}
