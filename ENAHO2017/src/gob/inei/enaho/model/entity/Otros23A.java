package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class Otros23A implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String e23n;
	public String e23n1;
	public String e23a;		
	public Integer e23gg;		

	public Otros23A() {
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

	public String getE23n() {
		return e23n;
	}

	public void setE23n(String e23n) {
		this.e23n = e23n;
	}

	public String getE23n1() {
		return e23n1;
	}

	public void setE23n1(String e23n1) {
		this.e23n1 = e23n1;
	}

	public String getE23a() {
		return e23a;
	}

	public void setE23a(String e23a) {
		this.e23a = e23a;
	}

	public Integer getE23gg() {
		return e23gg;
	}

	public void setE23gg(Integer e23gg) {
		this.e23gg = e23gg;
	}
	
	

}
