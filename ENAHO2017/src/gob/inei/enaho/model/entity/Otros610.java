package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros610 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p610n;
	public String p610n1;
	public String p610;
	public String p610a1;
	public String p610a2;
	public String p610a3;
	public String p610a4;
	public String p610a5;
	public String p610a6;
	public String p610a7;
	public String p610a8;	
	public BigDecimal p610b;
	public BigDecimal p610c;
	public String p610c2;
	public String p610c3;
	public String p610c4;
	public String p610c5;
	public String p610c6;
	public String p610c7;	

	public Otros610() {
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

	public String getP610n() {
		return p610n;
	}

	public void setP610n(String p610n) {
		this.p610n = p610n;
	}

	public String getP610n1() {
		return p610n1;
	}

	public void setP610n1(String p610n1) {
		this.p610n1 = p610n1;
	}

	public String getP610() {
		return p610;
	}

	public void setP610(String p610) {
		this.p610 = p610;
	}

	public String getP610a1() {
		return p610a1;
	}

	public void setP610a1(String p610a1) {
		this.p610a1 = p610a1;
	}

	public String getP610a2() {
		return p610a2;
	}

	public void setP610a2(String p610a2) {
		this.p610a2 = p610a2;
	}

	public String getP610a3() {
		return p610a3;
	}

	public void setP610a3(String p610a3) {
		this.p610a3 = p610a3;
	}

	public String getP610a4() {
		return p610a4;
	}

	public void setP610a4(String p610a4) {
		this.p610a4 = p610a4;
	}

	public String getP610a5() {
		return p610a5;
	}

	public void setP610a5(String p610a5) {
		this.p610a5 = p610a5;
	}

	public String getP610a6() {
		return p610a6;
	}

	public void setP610a6(String p610a6) {
		this.p610a6 = p610a6;
	}

	public String getP610a7() {
		return p610a7;
	}

	public void setP610a7(String p610a7) {
		this.p610a7 = p610a7;
	}

	public String getP610a8() {
		return p610a8;
	}

	public void setP610a8(String p610a8) {
		this.p610a8 = p610a8;
	}

	public String getP610b() {
		
		String cant = "";
		String scant = String.valueOf(p610b);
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

	public void setP610b(BigDecimal p610b) {
		this.p610b = p610b;
	}

	public BigDecimal getP610c() {
		return p610c;
	}

	public void setP610c(BigDecimal p610c) {
		this.p610c = p610c;
	}
	
	public String getP610c2() {
		
		String cant = "";
		String scant = String.valueOf(p610c2);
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

	
	public void setP610c2(String p610c2) {
		this.p610c2 = p610c2;
	}

	public String getP610c3() {
		String cant = "";
		String scant = String.valueOf(p610c3);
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

	public void setP610c3(String p610c3) {
		this.p610c3 = p610c3;
	}

	public String getP610c4() {
		String cant = "";
		String scant = String.valueOf(p610c4);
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

	public void setP610c4(String p610c4) {
		this.p610c4 = p610c4;
	}

	public String getP610c5() {
		String cant = "";
		String scant = String.valueOf(p610c5);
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

	public void setP610c5(String p610c5) {
		this.p610c5 = p610c5;
	}

	public String getP610c6() {
		String cant = "";
		String scant = String.valueOf(p610c6);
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

	public void setP610c6(String p610c6) {
		this.p610c6 = p610c6;
	}

	public String getP610c7() {
		String cant = "";
		String scant = String.valueOf(p610c7);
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

	public void setP610c7(String p610c7) {
		this.p610c7 = p610c7;
	}
	
	

}
