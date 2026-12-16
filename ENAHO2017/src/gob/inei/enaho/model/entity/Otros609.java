package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros609 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p609n;
	public String p609n1;
	public String p609;		
	public BigDecimal p609a;		

	public Otros609() {
	}

	@Override
	public boolean isTitle() {
		return false;
	}

	@Override
	public void cleanEntity() {
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getOcurrencia() {
		return ocurrencia;
	}

	public void setOcurrencia(String ocurrencia) {
		this.ocurrencia = ocurrencia;
	}

	public String getConglome() {
		return conglome;
	}

	public void setConglome(String conglome) {
		this.conglome = conglome;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getHogar() {
		return hogar;
	}

	public void setHogar(String hogar) {
		this.hogar = hogar;
	}

	public String getP609n() {
		return p609n;
	}

	public void setP609n(String p609n) {
		this.p609n = p609n;
	}

	public String getP609n1() {
		return p609n1;
	}

	public void setP609n1(String p609n1) {
		this.p609n1 = p609n1;
	}

	public String getP609() {
		return p609;
	}

	public void setP609(String p609) {
		this.p609 = p609;
	}

	public String getP609a() {
		String cant = "";
		String scant = String.valueOf(p609a);
		double dpart2 = Double.parseDouble(scant);
		String[] parts = String.valueOf(dpart2).split("\\.");
		String part1 = parts[0];
		String part2 = parts[1];

		if (part2.length()==1) {
			cant=part1+"."+part2;
		}
		if (part2.length()==0) {
			cant=part1+".0";
		}
		return cant;
	}

	public void setP609a(BigDecimal p609a) {
		this.p609a = p609a;
	}		

}
