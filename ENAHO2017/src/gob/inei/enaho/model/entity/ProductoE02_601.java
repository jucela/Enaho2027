package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.Entity;

public class ProductoE02_601 extends Entity
{	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	
	public Integer id;
	public String flag02;
	public String produc02;
	public String produc61;
	public String p601a;	
	
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getFlag02() {
		return flag02;
	}
	public void setFlag02(String flag02) {
		this.flag02 = flag02;
	}
	public String getProduc02() {		
		return produc02;
	}
	public void setProduc02(String produc02) {
		this.produc02 = produc02;
	}
	public String getProduc61() {		
		return produc61;
	}
	public void setProduc61(String produc61) {
		this.produc61 = produc61;
	}
	public String getP601a() {		
		return p601a;
	}
	public void setP601a(String p601a) {
		this.p601a = p601a;
	}
		
}
