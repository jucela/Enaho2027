package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class Otros414 implements IDetailEntityComponent {
	/**
	 * 
	 */
	public String descripcion;
	public String ocurrencia;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p414n;
	public String p414n1;
	public String p414;
	public String p4151;
	public String p4152;
	public String p4153;
	public String p4154;
	public String p4155;
	public String p4156;
	public String p4157;
	public String p4158;	
	public String p4159;
	public String p41510;
	public String p41511;
	public BigDecimal p416;
	public BigDecimal p418;
	public String p4182;
	public String p4183;
	public String p4184;
	public String p4185;
	public String p4186;
	public String p4187;	
	public String p4188;
	public String p41810;
	public String p41811;
	
	public BigDecimal p4182_dec;
	public BigDecimal p4183_dec;
	public BigDecimal p4184_dec;
	public BigDecimal p4185_dec;
	public BigDecimal p4186_dec;
	public BigDecimal p4187_dec;	
	public BigDecimal p4188_dec;
	public BigDecimal p41810_dec;	
	public BigDecimal p41811_dec;

	public Otros414() {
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

	public String getP414n() {
		return p414n;
	}

	public void setP414n(String p414n) {
		this.p414n = p414n;
	}

	public String getP414n1() {
		return p414n1;
	}

	public void setP414n1(String p414n1) {
		this.p414n1 = p414n1;
	}

	public String getP414() {
		return p414;
	}

	public void setP414(String p414) {
		this.p414 = p414;
	}

	public String getP4151() {
		return p4151;
	}

	public void setP4151(String p4151) {
		this.p4151 = p4151;
	}

	public String getP4152() {
		return p4152;
	}

	public void setP4152(String p4152) {
		this.p4152 = p4152;
	}

	public String getP4153() {
		return p4153;
	}

	public void setP4153(String p4153) {
		this.p4153 = p4153;
	}

	public String getP4154() {
		return p4154;
	}

	public void setP4154(String p4154) {
		this.p4154 = p4154;
	}

	public String getP4155() {
		return p4155;
	}

	public void setP4155(String p4155) {
		this.p4155 = p4155;
	}

	public String getP4156() {
		return p4156;
	}

	public void setP4156(String p4156) {
		this.p4156 = p4156;
	}

	public String getP4157() {
		return p4157;
	}

	public void setP4157(String p4157) {
		this.p4157 = p4157;
	}

	public String getP4158() {
		return p4158;
	}

	public void setP4158(String p4158) {
		this.p4158 = p4158;
	}

	public String getP4159() {
		return p4159;
	}

	public void setP4159(String p4159) {
		this.p4159 = p4159;
	}	

	public String getP41510() {
		return p41510;
	}

	public void setP41510(String p41510) {
		this.p41510 = p41510;
	}

	public String getP41511() {
		return p41511;
	}

	public void setP41511(String p41511) {
		this.p41511 = p41511;
	}

	public String getP416() {
		String cant = "";
		String scant = String.valueOf(p416);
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

	public void setP416(BigDecimal p416) {
		this.p416 = p416;
	}

	public BigDecimal getP418() {
		return p418;
	}

	public void setP418(BigDecimal p418) {
		this.p418 = p418;
	}

	public String getP4182() {
		String cant = "";
		String scant = String.valueOf(p4182);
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

	public void setP4182(String p4182) {
		this.p4182 = p4182;
	}

	public String getP4183() {
		String cant = "";
		String scant = String.valueOf(p4183);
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

	public void setP4183(String p4183) {
		this.p4183 = p4183;
	}

	public String getP4184() {
		String cant = "";
		String scant = String.valueOf(p4184);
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

	public void setP4184(String p4184) {
		this.p4184 = p4184;
	}

	public String getP4185() {
		String cant = "";
		String scant = String.valueOf(p4185);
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

	public void setP4185(String p4185) {
		this.p4185 = p4185;
	}

	public String getP4186() {
		String cant = "";
		String scant = String.valueOf(p4186);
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

	public void setP4186(String p4186) {
		this.p4186 = p4186;
	}

	public String getP4187() {
		String cant = "";
		String scant = String.valueOf(p4187);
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

	public void setP4187(String p4187) {
		this.p4187 = p4187;
	}

	public String getP4188() {
		String cant = "";
		String scant = String.valueOf(p4188);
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

	public void setP4188(String p4188) {
		this.p4188 = p4188;
	}
	
	public String getP41810() {
		String cant = "";
		String scant = String.valueOf(p41810);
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

	public void setP41810(String p41810) {
		this.p41810 = p41810;
	}

	public String getP41811() {
		String cant = "";
		String scant = String.valueOf(p41811);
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

	public void setP41811(String p41811) {
		this.p41811 = p41811;
	}

	public void setP4182_dec(BigDecimal p4182_dec) {
		this.p4182_dec = p4182_dec;
	}
	
	public String getP4182_dec() {
		String cant = "";
		String scant = String.valueOf(p4182_dec);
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

	public void setP4183_dec(BigDecimal p4183_dec) {
		this.p4183_dec = p4183_dec;
	}

	public String getP4183_dec() {
		String cant = "";
		String scant = String.valueOf(p4183_dec);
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

	public void setP4184_dec(BigDecimal p4184_dec) {
		this.p4184_dec = p4184_dec;
	}

	public String getP4184_dec() {
		String cant = "";
		String scant = String.valueOf(p4184_dec);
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

	public void setP4185_dec(BigDecimal p4185_dec) {
		this.p4185_dec = p4185_dec;
	}

	public String getP4185_dec() {
		String cant = "";
		String scant = String.valueOf(p4185_dec);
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

	public void setP4186_dec(BigDecimal p4186_dec) {
		this.p4186_dec = p4186_dec;
	}

	public String getP4186_dec() {
		String cant = "";
		String scant = String.valueOf(p4186_dec);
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

	public void setP4187_dec(BigDecimal p4187_dec) {
		this.p4187_dec = p4187_dec;
	}

	public String getP4187_dec() {
		String cant = "";
		String scant = String.valueOf(p4187_dec);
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

	public void setP4188_dec(BigDecimal p4188_dec) {
		this.p4188_dec = p4188_dec;
	}
	
	public String getP4188_dec() {
		String cant = "";
		String scant = String.valueOf(p4188_dec);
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
	
	public void setP41810_dec(BigDecimal p41810_dec) {
		this.p41810_dec = p41810_dec;
	}
	
	public String getP41810_dec() {
		String cant = "";
		String scant = String.valueOf(p41810_dec);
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

	public void setP41811_dec(BigDecimal p41811_dec) {
		this.p41811_dec = p41811_dec;
	}
	
	public String getP41811_dec() {
		String cant = "";
		String scant = String.valueOf(p41811_dec);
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
	
}
