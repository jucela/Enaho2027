package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class ConsumoPerCapitaEntity implements IDetailEntityComponent
{	
	public Integer numero;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p601a;	
	public String p601a1;
	public String p601a2;
	public String p601a3;
	public String p601a4;
	public String p601a5;	
	public String p601a6;
	public String p601a7;
	public Integer p601b1;
	public BigDecimal p601b2;	
	public Integer p601d1;
	public BigDecimal p601d2;
	public String descripcion;
	public Integer equiB;
	public Integer equiD;
	public Integer producto;	
	public Double consumoPercapita;
	public Double obtenidoPercapita;
	
	public ConsumoPerCapitaEntity() {		
	}
	
	public Integer getNumero() {
		if (numero == null) return 0;
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public Double getConsumoPercapita() {
		if (consumoPercapita == null) return 0.0;
		return consumoPercapita;
	}
	public void setConsumoPercapita(Double consumoPercapita) {
		this.consumoPercapita = consumoPercapita;
	}
	public Double getObtenidoPercapita() {
		if (obtenidoPercapita == null) return 0.0; 
		return obtenidoPercapita;
	}
	public void setObtenidoPercapita(Double obtenidoPercapita) {
		this.obtenidoPercapita = obtenidoPercapita;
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

	public String getP601a() {
		return p601a;
	}

	public void setP601a(String p601a) {
		this.p601a = p601a;
	}

	public String getP601a1() {
		return p601a1;
	}

	public void setP601a1(String p601a1) {
		this.p601a1 = p601a1;
	}

	public String getP601a2() {
		return p601a2;
	}

	public void setP601a2(String p601a2) {
		this.p601a2 = p601a2;
	}

	public String getP601a3() {
		return p601a3;
	}

	public void setP601a3(String p601a3) {
		this.p601a3 = p601a3;
	}

	public String getP601a4() {
		return p601a4;
	}

	public void setP601a4(String p601a4) {
		this.p601a4 = p601a4;
	}

	public String getP601a5() {
		return p601a5;
	}

	public void setP601a5(String p601a5) {
		this.p601a5 = p601a5;
	}

	public String getP601a6() {
		return p601a6;
	}

	public void setP601a6(String p601a6) {
		this.p601a6 = p601a6;
	}

	public String getP601a7() {
		return p601a7;
	}

	public void setP601a7(String p601a7) {
		this.p601a7 = p601a7;
	}

	public Integer getP601b1() {
		if (p601b1 == null) return 0;
		return p601b1;
	}

	public void setP601b1(Integer p601b1) {
		this.p601b1 = p601b1;
	}

	public BigDecimal getP601b2() {
		if (p601b2 == null) return BigDecimal.ZERO;
		return p601b2;
	}

	public void setP601b2(BigDecimal p601b2) {
		this.p601b2 = p601b2;
	}

	public Integer getP601d1() {
		if (p601d1 == null) return 0;
		return p601d1;
	}

	public void setP601d1(Integer p601d1) {
		this.p601d1 = p601d1;
	}

	public BigDecimal getP601d2() {
		if (p601d2 == null) return BigDecimal.ZERO;
		return p601d2;
	}

	public void setP601d2(BigDecimal p601d2) {
		this.p601d2 = p601d2;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getEquiB() {
		if (equiB == null) return 0;
		return equiB;
	}

	public void setEquiB(Integer equiB) {
		this.equiB = equiB;
	}

	public Integer getEquiD() {
		if (equiD == null) return 0;
		return equiD;
	}

	public void setEquiD(Integer equiD) {
		this.equiD = equiD;
	}

	public Integer getProducto() {
		return producto;
	}

	public void setProducto(Integer producto) {
		this.producto = producto;
	}

	@Override
	public boolean isTitle() {	
		return false;
	}
	@Override
	public void cleanEntity() {
	}
}
