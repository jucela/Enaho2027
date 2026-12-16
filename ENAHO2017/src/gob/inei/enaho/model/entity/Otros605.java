package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros605 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p605n;
	public String p605n1;
	public String p605;
	public String p605a1;
	public String p605a2;
	public String p605a3;
	public String p605a4;
	public String p605a5;
	public String p605a6;
	public String p605a7;
	public String p605a8;	
	public BigDecimal p605b;
	public BigDecimal p605c;
	public String p605c2;
	public String p605c3;
	public String p605c4;
	public String p605c5;
	public String p605c6;
	public String p605c7;	

	public Otros605() {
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

	public String getP605n() {
		return p605n;
	}

	public void setP605n(String p605n) {
		this.p605n = p605n;
	}

	public String getP605n1() {
		return p605n1;
	}

	public void setP605n1(String p605n1) {
		this.p605n1 = p605n1;
	}

	public String getP605() {
		return p605;
	}

	public void setP605(String p605) {
		this.p605 = p605;
	}

	public String getP605a1() {
		return p605a1;
	}

	public void setP605a1(String p605a1) {
		this.p605a1 = p605a1;
	}

	public String getP605a2() {
		return p605a2;
	}

	public void setP605a2(String p605a2) {
		this.p605a2 = p605a2;
	}

	public String getP605a3() {
		return p605a3;
	}

	public void setP605a3(String p605a3) {
		this.p605a3 = p605a3;
	}

	public String getP605a4() {
		return p605a4;
	}

	public void setP605a4(String p605a4) {
		this.p605a4 = p605a4;
	}

	public String getP605a5() {
		return p605a5;
	}

	public void setP605a5(String p605a5) {
		this.p605a5 = p605a5;
	}

	public String getP605a6() {
		return p605a6;
	}

	public void setP605a6(String p605a6) {
		this.p605a6 = p605a6;
	}

	public String getP605a7() {
		return p605a7;
	}

	public void setP605a7(String p605a7) {
		this.p605a7 = p605a7;
	}

	public String getP605a8() {
		return p605a8;
	}

	public void setP605a8(String p605a8) {
		this.p605a8 = p605a8;
	}

	public String getP605b() {
		
		String cant = "";
		String scant = String.valueOf(p605b);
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

	public void setP605b(BigDecimal p605b) {
		this.p605b = p605b;
	}

	public BigDecimal getP605c() {
		return p605c;
	}

	public void setP605c(BigDecimal p605c) {
		this.p605c = p605c;
	}
	
	public String getP605c2() {
		
		String cant = "";
		String scant = String.valueOf(p605c2);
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

	
	public void setP605c2(String p605c2) {
		this.p605c2 = p605c2;
	}

	public String getP605c3() {
		String cant = "";
		String scant = String.valueOf(p605c3);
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

	public void setP605c3(String p605c3) {
		this.p605c3 = p605c3;
	}

	public String getP605c4() {
		String cant = "";
		String scant = String.valueOf(p605c4);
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

	public void setP605c4(String p605c4) {
		this.p605c4 = p605c4;
	}

	public String getP605c5() {
		String cant = "";
		String scant = String.valueOf(p605c5);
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

	public void setP605c5(String p605c5) {
		this.p605c5 = p605c5;
	}

	public String getP605c6() {
		String cant = "";
		String scant = String.valueOf(p605c6);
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

	public void setP605c6(String p605c6) {
		this.p605c6 = p605c6;
	}

	public String getP605c7() {
		String cant = "";
		String scant = String.valueOf(p605c7);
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

	public void setP605c7(String p605c7) {
		this.p605c7 = p605c7;
	}
	
	

}
