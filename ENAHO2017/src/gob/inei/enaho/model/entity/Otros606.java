package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros606 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p606n;
	public String p606n1;
	public String p606;
	public String p606a1;
	public String p606a2;
	public String p606a3;
	public String p606a4;
	public String p606a5;
	public String p606a6;
	public String p606a7;
	public String p606a8;	
	public BigDecimal p606b;
	public BigDecimal p606c;
	public String p606c2;
	public String p606c3;
	public String p606c4;
	public String p606c5;
	public String p606c6;
	public String p606c7;	

	public Otros606() {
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

	public String getP606n() {
		return p606n;
	}

	public void setP606n(String p606n) {
		this.p606n = p606n;
	}

	public String getP606n1() {
		return p606n1;
	}

	public void setP606n1(String p606n1) {
		this.p606n1 = p606n1;
	}

	public String getP606() {
		return p606;
	}

	public void setP606(String p606) {
		this.p606 = p606;
	}

	public String getP606a1() {
		return p606a1;
	}

	public void setP606a1(String p606a1) {
		this.p606a1 = p606a1;
	}

	public String getP606a2() {
		return p606a2;
	}

	public void setP606a2(String p606a2) {
		this.p606a2 = p606a2;
	}

	public String getP606a3() {
		return p606a3;
	}

	public void setP606a3(String p606a3) {
		this.p606a3 = p606a3;
	}

	public String getP606a4() {
		return p606a4;
	}

	public void setP606a4(String p606a4) {
		this.p606a4 = p606a4;
	}

	public String getP606a5() {
		return p606a5;
	}

	public void setP606a5(String p606a5) {
		this.p606a5 = p606a5;
	}

	public String getP606a6() {
		return p606a6;
	}

	public void setP606a6(String p606a6) {
		this.p606a6 = p606a6;
	}

	public String getP606a7() {
		return p606a7;
	}

	public void setP606a7(String p606a7) {
		this.p606a7 = p606a7;
	}

	public String getP606a8() {
		return p606a8;
	}

	public void setP606a8(String p606a8) {
		this.p606a8 = p606a8;
	}

	public String getP606b() {		
		String cant = "";
		String scant = String.valueOf(p606b);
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

	public void setP606b(BigDecimal p606b) {
		this.p606b = p606b;
	}

	public BigDecimal getP606c() {
		return p606c;
	}

	public void setP606c(BigDecimal p606c) {
		this.p606c = p606c;
	}
	
	public String getP606c2() {
		
		String cant = "";
		String scant = String.valueOf(p606c2);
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

	
	public void setP606c2(String p606c2) {
		this.p606c2 = p606c2;
	}

	public String getP606c3() {
		String cant = "";
		String scant = String.valueOf(p606c3);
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

	public void setP606c3(String p606c3) {
		this.p606c3 = p606c3;
	}

	public String getP606c4() {
		String cant = "";
		String scant = String.valueOf(p606c4);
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

	public void setP606c4(String p606c4) {
		this.p606c4 = p606c4;
	}

	public String getP606c5() {
		String cant = "";
		String scant = String.valueOf(p606c5);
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

	public void setP606c5(String p606c5) {
		this.p606c5 = p606c5;
	}

	public String getP606c6() {
		String cant = "";
		String scant = String.valueOf(p606c6);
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

	public void setP606c6(String p606c6) {
		this.p606c6 = p606c6;
	}

	public String getP606c7() {
		String cant = "";
		String scant = String.valueOf(p606c7);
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

	public void setP606c7(String p606c7) {
		this.p606c7 = p606c7;
	}
	
	

}
