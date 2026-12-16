package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros606d implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p606dn;
	public String p606dn1;
	public String p606d;
	public String p606e1;
	public String p606e2;
	public String p606e3;
	public String p606e4;
	public String p606e5;
	public String p606e6;
	public String p606e7;
	public String p606e8;	
	public BigDecimal p606f;
	public BigDecimal p606g;
	public String p606g2;
	public String p606g3;
	public String p606g4;
	public String p606g5;
	public String p606g6;
	public String p606g7;	

	public Otros606d() {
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

	public String getP606dn() {
		return p606dn;
	}

	public void setP606dn(String p606dn) {
		this.p606dn = p606dn;
	}

	public String getP606dn1() {
		return p606dn1;
	}

	public void setP606dn1(String p606dn1) {
		this.p606dn1 = p606dn1;
	}

	public String getP606d() {
		return p606d;
	}

	public void setP606d(String p606d) {
		this.p606d = p606d;
	}

	public String getP606e1() {
		return p606e1;
	}

	public void setP606e1(String p606e1) {
		this.p606e1 = p606e1;
	}

	public String getP606e2() {
		return p606e2;
	}

	public void setP606e2(String p606e2) {
		this.p606e2 = p606e2;
	}

	public String getP606e3() {
		return p606e3;
	}

	public void setP606e3(String p606e3) {
		this.p606e3 = p606e3;
	}

	public String getP606e4() {
		return p606e4;
	}

	public void setP606e4(String p606e4) {
		this.p606e4 = p606e4;
	}

	public String getP606e5() {
		return p606e5;
	}

	public void setP606e5(String p606e5) {
		this.p606e5 = p606e5;
	}

	public String getP606e6() {
		return p606e6;
	}

	public void setP606e6(String p606e6) {
		this.p606e6 = p606e6;
	}

	public String getP606e7() {
		return p606e7;
	}

	public void setP606e7(String p606e7) {
		this.p606e7 = p606e7;
	}

	public String getP606e8() {
		return p606e8;
	}

	public void setP606e8(String p606e8) {
		this.p606e8 = p606e8;
	}

	public String getP606f() {
		String cant = "";
		String scant = String.valueOf(p606f);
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

	public void setP606f(BigDecimal p606f) {
		this.p606f = p606f;
	}

	public BigDecimal getP606g() {
		return p606g;
	}

	public void setP606g(BigDecimal p606g) {
		this.p606g = p606g;
	}

	public String getP606g2() {
		String cant = "";
		String scant = String.valueOf(p606g2);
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

	public void setP606g2(String p606g2) {
		this.p606g2 = p606g2;
	}

	public String getP606g3() {
		String cant = "";
		String scant = String.valueOf(p606g3);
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

	public void setP606g3(String p606g3) {
		this.p606g3 = p606g3;
	}

	public String getP606g4() {
		String cant = "";
		String scant = String.valueOf(p606g4);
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

	public void setP606g4(String p606g4) {
		this.p606g4 = p606g4;
	}

	public String getP606g5() {
		String cant = "";
		String scant = String.valueOf(p606g5);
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

	public void setP606g5(String p606g5) {
		this.p606g5 = p606g5;
	}

	public String getP606g6() {
		String cant = "";
		String scant = String.valueOf(p606g6);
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

	public void setP606g6(String p606g6) {
		this.p606g6 = p606g6;
	}

	public String getP606g7() {
		String cant = "";
		String scant = String.valueOf(p606g7);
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

	public void setP606g7(String p606g7) {
		this.p606g7 = p606g7;
	}
	
	
}
