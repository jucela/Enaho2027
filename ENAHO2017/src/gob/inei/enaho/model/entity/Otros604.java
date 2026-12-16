package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros604 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p604n;
	public String p604n1;
	public String p604;
	public String p604a1;
	public String p604a2;
	public String p604a3;
	public String p604a4;
	public String p604a5;
	public String p604a6;
	public String p604a7;
	public String p604a8;	
	public BigDecimal p604b;
	public BigDecimal p604c;
	public String p604c2;
	public String p604c3;
	public String p604c4;
	public String p604c5;
	public String p604c6;
	public String p604c7;	

	public Otros604() {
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

	public String getP604n() {
		return p604n;
	}

	public void setP604n(String p604n) {
		this.p604n = p604n;
	}

	public String getP604n1() {
		return p604n1;
	}

	public void setP604n1(String p604n1) {
		this.p604n1 = p604n1;
	}

	public String getP604() {
		return p604;
	}

	public void setP604(String p604) {
		this.p604 = p604;
	}

	public String getP604a1() {
		return p604a1;
	}

	public void setP604a1(String p604a1) {
		this.p604a1 = p604a1;
	}

	public String getP604a2() {
		return p604a2;
	}

	public void setP604a2(String p604a2) {
		this.p604a2 = p604a2;
	}

	public String getP604a3() {
		return p604a3;
	}

	public void setP604a3(String p604a3) {
		this.p604a3 = p604a3;
	}

	public String getP604a4() {
		return p604a4;
	}

	public void setP604a4(String p604a4) {
		this.p604a4 = p604a4;
	}

	public String getP604a5() {
		return p604a5;
	}

	public void setP604a5(String p604a5) {
		this.p604a5 = p604a5;
	}

	public String getP604a6() {
		return p604a6;
	}

	public void setP604a6(String p604a6) {
		this.p604a6 = p604a6;
	}

	public String getP604a7() {
		return p604a7;
	}

	public void setP604a7(String p604a7) {
		this.p604a7 = p604a7;
	}

	public String getP604a8() {
		return p604a8;
	}

	public void setP604a8(String p604a8) {
		this.p604a8 = p604a8;
	}

	public String getP604b() {
		
		String cant = "";
		String scant = String.valueOf(p604b);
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

	public void setP604b(BigDecimal p604b) {
		this.p604b = p604b;
	}

	public BigDecimal getP604c() {
		return p604c;
	}

	public void setP604c(BigDecimal p604c) {
		this.p604c = p604c;
	}
	
	public String getP604c2() {
		
		String cant = "";
		String scant = String.valueOf(p604c2);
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

	
	public void setP604c2(String p604c2) {
		this.p604c2 = p604c2;
	}

	public String getP604c3() {
		String cant = "";
		String scant = String.valueOf(p604c3);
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

	public void setP604c3(String p604c3) {
		this.p604c3 = p604c3;
	}

	public String getP604c4() {
		String cant = "";
		String scant = String.valueOf(p604c4);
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

	public void setP604c4(String p604c4) {
		this.p604c4 = p604c4;
	}

	public String getP604c5() {
		String cant = "";
		String scant = String.valueOf(p604c5);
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

	public void setP604c5(String p604c5) {
		this.p604c5 = p604c5;
	}

	public String getP604c6() {
		String cant = "";
		String scant = String.valueOf(p604c6);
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

	public void setP604c6(String p604c6) {
		this.p604c6 = p604c6;
	}

	public String getP604c7() {
		String cant = "";
		String scant = String.valueOf(p604c7);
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

	public void setP604c7(String p604c7) {
		this.p604c7 = p604c7;
	}
	
	

}
