package gob.inei.enaho.model.entity; 

import gob.inei.dnce.components.EntityWithoutID;

import java.io.Serializable;
import java.math.BigDecimal;

public class CAMPOENA04_DETALLECALCULO extends EntityWithoutID implements Serializable{
    private static final long serialVersionUID = 1L; 
        
    public String conglome; 
    public String vivienda; 
    public String hogar; 
    public String codperso;
    public String activid; 
    public String modulo;
    public String norden;   
    public Integer codop;
    public BigDecimal cantidad; 
    public BigDecimal valoruni;
    public String frecuencia;

	public Integer getCodop() {
		return codop;
	}
	public void setCodop(Integer codop) {
		this.codop = codop;
	}
	public String getCantidad() {
		
		/*String cant = "";
		String scant = String.valueOf(cantidad);
		double dpart2 = Double.parseDouble(scant);
		dpart2 =   ( (int) Math.round(dpart2*100) ) / (double) 100;
		String[] parts = String.valueOf(dpart2).split("\\.");
		String part1 = parts[0];
		String part2 = parts[1];

		if (part2.length()==1) {
			cant=part1+"."+part2+"0";
		}
		if (part2.length()==2) {
			cant=part1+"."+part2;
		}
		if (part2.length()>2) {
			cant=part1+"."+part2.substring(0, 2);
		}
		return cant;*/
		return conversor(cantidad);
	}
	
	public Integer getiCantidad() {
		
		Integer cant = 0;
		String scant = String.valueOf(cantidad);
		double dcant = Double.parseDouble(scant);
		cant =   ((int) Math.round(dcant));

		return cant;
	}

	public void setCantidad(BigDecimal cantidad) {
		this.cantidad = cantidad;
	}
	public String getValoruni() {
		return conversor(valoruni);
	}
	
	public void setValoruni(BigDecimal valoruni) {
		this.valoruni = valoruni;
	}
	
	
	public String conversor(BigDecimal variable) {
		
		String cant = "";
		String scant = String.valueOf(variable);
		double dpart2 = Double.parseDouble(scant);
		dpart2 =   ( (int) Math.round(dpart2*100) ) / (double) 100;
		String[] parts = String.valueOf(dpart2).split("\\.");
		String part1 = parts[0];
		String part2 = parts[1];

		if (part2.length()==1) {
			cant=part1+"."+part2+"0";
		}
		if (part2.length()==2) {
			cant=part1+"."+part2;
		}
		if (part2.length()>2) {
			cant=part1+"."+part2.substring(0, 2);
		}
		return cant;
	}
	
	public String getFrecuencia() {
		return frecuencia;
	}
	public void setFrecuencia(String frecuencia) {
		this.frecuencia = frecuencia;
	}
	
	
}