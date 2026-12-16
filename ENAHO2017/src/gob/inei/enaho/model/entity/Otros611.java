package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros611 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p611n;
	public String p611n1;
	public String p611;
	public String p611a1;
	public String p611a2;
	public String p611a3;
	public String p611a4;
	public String p611a5;
	public String p611a6;
	public String p611a7;
	public String p611a8;	
	public BigDecimal p611b;
	public BigDecimal p611c;
	public String p611c2;
	public String p611c3;
	public String p611c4;
	public String p611c5;
	public String p611c6;
	public String p611c7;	

	public Otros611() {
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

	public String getP611n() {
		return p611n;
	}

	public void setP611n(String p611n) {
		this.p611n = p611n;
	}

	public String getP611n1() {
		return p611n1;
	}

	public void setP611n1(String p611n1) {
		this.p611n1 = p611n1;
	}

	public String getP611() {
		return p611;
	}

	public void setP611(String p611) {
		this.p611 = p611;
	}

	public String getP611a1() {
		return p611a1;
	}

	public void setP611a1(String p611a1) {
		this.p611a1 = p611a1;
	}

	public String getP611a2() {
		return p611a2;
	}

	public void setP611a2(String p611a2) {
		this.p611a2 = p611a2;
	}

	public String getP611a3() {
		return p611a3;
	}

	public void setP611a3(String p611a3) {
		this.p611a3 = p611a3;
	}

	public String getP611a4() {
		return p611a4;
	}

	public void setP611a4(String p611a4) {
		this.p611a4 = p611a4;
	}

	public String getP611a5() {
		return p611a5;
	}

	public void setP611a5(String p611a5) {
		this.p611a5 = p611a5;
	}

	public String getP611a6() {
		return p611a6;
	}

	public void setP611a6(String p611a6) {
		this.p611a6 = p611a6;
	}

	public String getP611a7() {
		return p611a7;
	}

	public void setP611a7(String p611a7) {
		this.p611a7 = p611a7;
	}

	public String getP611a8() {
		return p611a8;
	}

	public void setP611a8(String p611a8) {
		this.p611a8 = p611a8;
	}

	public String getP611b() {
		
		String cant = "";
		String scant = String.valueOf(p611b);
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

	public void setP611b(BigDecimal p611b) {
		this.p611b = p611b;
	}

	public BigDecimal getP611c() {
		return p611c;
	}

	public void setP611c(BigDecimal p611c) {
		this.p611c = p611c;
	}
	
	public String getP611c2() {
		
		String cant = "";
		String scant = String.valueOf(p611c2);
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

	
	public void setP611c2(String p611c2) {
		this.p611c2 = p611c2;
	}

	public String getP611c3() {
		String cant = "";
		String scant = String.valueOf(p611c3);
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

	public void setP611c3(String p611c3) {
		this.p611c3 = p611c3;
	}

	public String getP611c4() {
		String cant = "";
		String scant = String.valueOf(p611c4);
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

	public void setP611c4(String p611c4) {
		this.p611c4 = p611c4;
	}

	public String getP611c5() {
		String cant = "";
		String scant = String.valueOf(p611c5);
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

	public void setP611c5(String p611c5) {
		this.p611c5 = p611c5;
	}

	public String getP611c6() {
		String cant = "";
		String scant = String.valueOf(p611c6);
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

	public void setP611c6(String p611c6) {
		this.p611c6 = p611c6;
	}

	public String getP611c7() {
		String cant = "";
		String scant = String.valueOf(p611c7);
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

	public void setP611c7(String p611c7) {
		this.p611c7 = p611c7;
	}
	
	

}
