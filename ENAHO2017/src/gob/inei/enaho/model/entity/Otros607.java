package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros607 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p607n;
	public String p607n1;
	public String p607;
	public String p607a1;
	public String p607a2;
	public String p607a3;
	public String p607a4;
	public String p607a5;
	public String p607a6;
	public String p607a7;
	public String p607a8;	
	public BigDecimal p607b;
	public BigDecimal p607c;
	public String p607c2;
	public String p607c3;
	public String p607c4;
	public String p607c5;
	public String p607c6;
	public String p607c7;	

	public Otros607() {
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

	public String getP607n() {
		return p607n;
	}

	public void setP607n(String p607n) {
		this.p607n = p607n;
	}

	public String getP607n1() {
		return p607n1;
	}

	public void setP607n1(String p607n1) {
		this.p607n1 = p607n1;
	}

	public String getP607() {
		return p607;
	}

	public void setP607(String p607) {
		this.p607 = p607;
	}

	public String getP607a1() {
		return p607a1;
	}

	public void setP607a1(String p607a1) {
		this.p607a1 = p607a1;
	}

	public String getP607a2() {
		return p607a2;
	}

	public void setP607a2(String p607a2) {
		this.p607a2 = p607a2;
	}

	public String getP607a3() {
		return p607a3;
	}

	public void setP607a3(String p607a3) {
		this.p607a3 = p607a3;
	}

	public String getP607a4() {
		return p607a4;
	}

	public void setP607a4(String p607a4) {
		this.p607a4 = p607a4;
	}

	public String getP607a5() {
		return p607a5;
	}

	public void setP607a5(String p607a5) {
		this.p607a5 = p607a5;
	}

	public String getP607a6() {
		return p607a6;
	}

	public void setP607a6(String p607a6) {
		this.p607a6 = p607a6;
	}

	public String getP607a7() {
		return p607a7;
	}

	public void setP607a7(String p607a7) {
		this.p607a7 = p607a7;
	}

	public String getP607a8() {
		return p607a8;
	}

	public void setP607a8(String p607a8) {
		this.p607a8 = p607a8;
	}

	public String getP607b() {
		
		String cant = "";
		String scant = String.valueOf(p607b);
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

	public void setP607b(BigDecimal p607b) {
		this.p607b = p607b;
	}

	public BigDecimal getP607c() {
		return p607c;
	}

	public void setP607c(BigDecimal p607c) {
		this.p607c = p607c;
	}
	
	public String getP607c2() {
		
		String cant = "";
		String scant = String.valueOf(p607c2);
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

	
	public void setP607c2(String p607c2) {
		this.p607c2 = p607c2;
	}

	public String getP607c3() {
		String cant = "";
		String scant = String.valueOf(p607c3);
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

	public void setP607c3(String p607c3) {
		this.p607c3 = p607c3;
	}

	public String getP607c4() {
		String cant = "";
		String scant = String.valueOf(p607c4);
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

	public void setP607c4(String p607c4) {
		this.p607c4 = p607c4;
	}

	public String getP607c5() {
		String cant = "";
		String scant = String.valueOf(p607c5);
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

	public void setP607c5(String p607c5) {
		this.p607c5 = p607c5;
	}

	public String getP607c6() {
		String cant = "";
		String scant = String.valueOf(p607c6);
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

	public void setP607c6(String p607c6) {
		this.p607c6 = p607c6;
	}

	public String getP607c7() {
		String cant = "";
		String scant = String.valueOf(p607c7);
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

	public void setP607c7(String p607c7) {
		this.p607c7 = p607c7;
	}
	
	

}
