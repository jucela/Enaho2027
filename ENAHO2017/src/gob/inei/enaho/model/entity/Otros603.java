package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros603 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p603n;
	public String p603n1;
	public String p603;
	public String p603a1;
	public String p603a2;
	public String p603a3;
	public String p603a4;
	public String p603a5;
	public String p603a6;
	public String p603a7;
	public String p603a8;	
	public BigDecimal p603b;
	public BigDecimal p603c;
	public String p603c2;
	public String p603c3;
	public String p603c4;
	public String p603c5;
	public String p603c6;
	public String p603c7;	

	public Otros603() {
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

	public String getP603n() {
		return p603n;
	}

	public void setP603n(String p603n) {
		this.p603n = p603n;
	}

	public String getP603n1() {
		return p603n1;
	}

	public void setP603n1(String p603n1) {
		this.p603n1 = p603n1;
	}

	public String getP603() {
		return p603;
	}

	public void setP603(String p603) {
		this.p603 = p603;
	}

	public String getP603a1() {
		return p603a1;
	}

	public void setP603a1(String p603a1) {
		this.p603a1 = p603a1;
	}

	public String getP603a2() {
		return p603a2;
	}

	public void setP603a2(String p603a2) {
		this.p603a2 = p603a2;
	}

	public String getP603a3() {
		return p603a3;
	}

	public void setP603a3(String p603a3) {
		this.p603a3 = p603a3;
	}

	public String getP603a4() {
		return p603a4;
	}

	public void setP603a4(String p603a4) {
		this.p603a4 = p603a4;
	}

	public String getP603a5() {
		return p603a5;
	}

	public void setP603a5(String p603a5) {
		this.p603a5 = p603a5;
	}

	public String getP603a6() {
		return p603a6;
	}

	public void setP603a6(String p603a6) {
		this.p603a6 = p603a6;
	}

	public String getP603a7() {
		return p603a7;
	}

	public void setP603a7(String p603a7) {
		this.p603a7 = p603a7;
	}

	public String getP603a8() {
		return p603a8;
	}

	public void setP603a8(String p603a8) {
		this.p603a8 = p603a8;
	}	
	
	public String getP603b() {
		
		String cant = "";
		String scant = String.valueOf(p603b);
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

	public void setP603b(BigDecimal p603b) {
		this.p603b = p603b;
	}

	public BigDecimal getP603c() {
		return p603c;
	}

	public void setP603c(BigDecimal p603c) {
		this.p603c = p603c;
	}
	
	public String getP603c2() {
		
		String cant = "";
		String scant = String.valueOf(p603c2);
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

	
	public void setP603c2(String p603c2) {
		this.p603c2 = p603c2;
	}

	public String getP603c3() {
		String cant = "";
		String scant = String.valueOf(p603c3);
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

	public void setP603c3(String p603c3) {
		this.p603c3 = p603c3;
	}

	public String getP603c4() {
		String cant = "";
		String scant = String.valueOf(p603c4);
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

	public void setP603c4(String p603c4) {
		this.p603c4 = p603c4;
	}

	public String getP603c5() {
		String cant = "";
		String scant = String.valueOf(p603c5);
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

	public void setP603c5(String p603c5) {
		this.p603c5 = p603c5;
	}

	public String getP603c6() {
		String cant = "";
		String scant = String.valueOf(p603c6);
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

	public void setP603c6(String p603c6) {
		this.p603c6 = p603c6;
	}

	public String getP603c7() {
		String cant = "";
		String scant = String.valueOf(p603c7);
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

	public void setP603c7(String p603c7) {
		this.p603c7 = p603c7;
	}
	
	

}
