package gob.inei.enaho.model.entity; 

import gob.inei.dnce.components.EntityWithoutID;

import java.io.Serializable;
import java.math.BigDecimal;

public class CAMPOENA02_DETALLECALCULO extends EntityWithoutID implements Serializable{
    private static final long serialVersionUID = 1L; 
        
    public String conglome; 
    public String vivienda; 
    public String hogar; 
    public String codperso; 
    public String capitulo;
    public String codprod;
    public Integer pregunta; 
    public Integer codop;
    public BigDecimal cantidad; 
    public BigDecimal valoruni;
    public BigDecimal canlechedia;
    public BigDecimal canlechemes;
    public BigDecimal canlechesem;
    public BigDecimal canquesodia;
    public BigDecimal canquesomes;
    public BigDecimal canquesosem;
    public BigDecimal canmanteqdia;
    public BigDecimal canmanteqmes;
    public BigDecimal canmanteqsem;
    
    public Integer trabajador;
    public Integer dia;
    public Integer pagoxdia;
    public BigDecimal pespecie;
    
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
	public String getCanlechedia() {
		return conversor(canlechedia);
	}
	public void setCanlechedia(BigDecimal canlechedia) {
		this.canlechedia = canlechedia;
	}
	public String getCanlechemes() {
		return conversor(canlechemes);
	}
	public void setCanlechemes(BigDecimal canlechemes) {
		this.canlechemes = canlechemes;
	}
	public String getCanlechesem() {
		return conversor(canlechesem);
	}
	public void setCanlechesem(BigDecimal canlechesem) {
		this.canlechesem = canlechesem;
	}
	public String getCanquesodia() {
		return conversor(canquesodia);
	}
	public void setCanquesodia(BigDecimal canquesodia) {
		this.canquesodia = canquesodia;
	}
	public String getCanquesomes() {
		return conversor(canquesomes);
	}
	public void setCanquesomes(BigDecimal canquesomes) {
		this.canquesomes = canquesomes;
	}
	public String getCanquesosem() {
		return conversor(canquesosem);
	}
	public void setCanquesosem(BigDecimal canquesosem) {
		this.canquesosem = canquesosem;
	}
	public String getCanmanteqdia() {
		return conversor(canmanteqdia);
	}
	public void setCanmanteqdia(BigDecimal canmanteqdia) {
		this.canmanteqdia = canmanteqdia;
	}
	public String getCanmanteqmes() {
		return conversor(canmanteqmes);
	}
	public void setCanmanteqmes(BigDecimal canmanteqmes) {
		this.canmanteqmes = canmanteqmes;
	}
	public String getCanmanteqsem() {
		return conversor(canmanteqsem);
	}
	public void setCanmanteqsem(BigDecimal canmanteqsem) {
		this.canmanteqsem = canmanteqsem;
	}
	public Integer getTrabajador() {
		return trabajador;
	}
	public void setTrabajador(Integer trabajador) {
		this.trabajador = trabajador;
	}
	public Integer getDia() {
		return dia;
	}
	public void setDia(Integer dia) {
		this.dia = dia;
	}
	public Integer getPagoxdia() {
		return pagoxdia;
	}
	public void setPagoxdia(Integer pagoxdia) {
		this.pagoxdia = pagoxdia;
	}
	public String getPespecie() {
		return conversor(pespecie);
	}
	public void setPespecie(BigDecimal pespecie) {
		this.pespecie = pespecie;
	}
	
	
	
}