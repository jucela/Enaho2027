package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class IngresosHogarEntity implements IDetailEntityComponent
{	
	public Integer numero;
	public String codigo;	
	public String actividad;
	public Integer e13a;
	public Integer e13b;
	public Integer e13c;
	public Integer wtot14;
	public Integer wtot15;
	public Integer wtot16;
	public Integer wtot17;
	public Integer wtot18;
	public Integer wtot19;
	public Integer wtot20;
	public Integer wtot21;
	public Integer wtot22;
	public Integer wtot23;
	public Integer wtot09;
	public String p505;
	public String p505b;
	public String p506;
	public String p510a;
	public String p510b;
	public String p516;
	public String p517b;
	public String p517c;
	
	public IngresosHogarEntity() {		
	}
	
	@Override
	public boolean isTitle() {	
		return false;
	}
	@Override
	public void cleanEntity() {
	}
	
	public Integer getNumero() {
		if (numero == null) return 0;
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	
	public String getP505() {
		if (p505 == null) return "";		
		return p505;
	}

	public void setP505(String p505) {
		this.p505 = p505;
	}

	public String getP505b() {
		if (p505b == null) return "";
		return p505b;
	}

	public void setP505b(String p505b) {
		this.p505b = p505b;
	}

	public String getP510a() {
		if (p510a == null) return "";
		return p510a;
	}

	public void setP510a(String p510a) {
		this.p510a = p510a;
	}

	public String getP510b() {
		if (p510b == null) return "";
		return p510b;
	}

	public void setP510b(String p510b) {
		this.p510b = p510b;
	}

	public String getP516() {
		if (p516 == null) return "";
		return p516;
	}

	public void setP516(String p516) {
		this.p516 = p516;
	}

	public String getP517b() {
		if (p517b == null) return "";
		return p517b;
	}

	public void setP517b(String p517b) {
		this.p517b = p517b;
	}

	public String getP517c() {
		if (p517c == null) return "";
		return p517c;
	}

	public void setP517c(String p517c) {
		this.p517c = p517c;
	}

	public String getP506() {
		if (p506 == null) return "";
		return p506;
	}

	public void setP506(String p506) {
		this.p506 = p506;
	}

	public Integer getE13a() {
		return e13a;
	}

	public void setE13a(Integer e13a) {
		this.e13a = e13a;
	}

	public Integer getE13b() {
		return e13b;
	}

	public void setE13b(Integer e13b) {
		this.e13b = e13b;
	}

	public Integer getE13c() {
		return e13c;
	}

	public void setE13c(Integer e13c) {
		this.e13c = e13c;
	}

	public Integer getWtot14() {
		return wtot14;
	}

	public void setWtot14(Integer wtot14) {
		this.wtot14 = wtot14;
	}

	public Integer getWtot15() {
		return wtot15;
	}

	public void setWtot15(Integer wtot15) {
		this.wtot15 = wtot15;
	}

	public Integer getWtot16() {
		return wtot16;
	}

	public void setWtot16(Integer wtot16) {
		this.wtot16 = wtot16;
	}

	public Integer getWtot17() {
		return wtot17;
	}

	public void setWtot17(Integer wtot17) {
		this.wtot17 = wtot17;
	}

	public Integer getWtot18() {
		return wtot18;
	}

	public void setWtot18(Integer wtot18) {
		this.wtot18 = wtot18;
	}

	public Integer getWtot19() {
		return wtot19;
	}

	public void setWtot19(Integer wtot19) {
		this.wtot19 = wtot19;
	}

	public Integer getWtot20() {
		return wtot20;
	}

	public void setWtot20(Integer wtot20) {
		this.wtot20 = wtot20;
	}

	public Integer getWtot21() {
		return wtot21;
	}

	public void setWtot21(Integer wtot21) {
		this.wtot21 = wtot21;
	}

	public Integer getWtot22() {
		return wtot22;
	}

	public void setWtot22(Integer wtot22) {
		this.wtot22 = wtot22;
	}

	public Integer getWtot23() {
		return wtot23;
	}

	public void setWtot23(Integer wtot23) {
		this.wtot23 = wtot23;
	}

	public Integer getWtot09() {
		return wtot09;
	}

	public void setWtot09(Integer wtot09) {
		this.wtot09 = wtot09;
	}
	
}
