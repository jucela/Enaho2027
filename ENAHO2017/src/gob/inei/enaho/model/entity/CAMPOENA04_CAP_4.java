package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA04_CAP_4 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codperso;
	public String activid;	
	public String e24a;
	public String e24b;
	public String e24c;
	public String e24d;
	public String e24e1;
	public String e24e2;
	public String e24f;	
	public String e24g;
	public String e24h;
	public String e24i;	
	public String completo;
	public String usuariodig; 
	public String fechadig;
	public String usuariomod; 
	public String fechamod;
//	public String usucre;
//	public String feccre;
//	public String usureg;
//	public String fecreg;
//	public String fecenv;
	public BigDecimal visita;

	@FieldEntity(ignoreField=true, saveField=false)
	private String nomDescSexo;
	
	
	@Override
	public void cleanEntity() {
		
	}

	

	public String getConglome() {
		return conglome;
	}


	public void setConglome(String conglome) {
		this.conglome = conglome;
	}


	public String getCodperso() {
		return codperso;
	}


	public void setCodperso(String codperso) {
		this.codperso = codperso;
	}


	public String getActivid() {
		return activid;
	}


	public void setActivid(String activid) {
		this.activid = activid;
	}


	public String getE24a() {
		return e24a;
	}


	public void setE24a(String e24a) {
		this.e24a = e24a;
	}


	public String getE24b() {
		return e24b;
	}


	public void setE24b(String e24b) {
		this.e24b = e24b;
	}


	public String getE24c() {
		return e24c;
	}


	public void setE24c(String e24c) {
		this.e24c = e24c;
	}


	public String getE24d() {
		return e24d;
	}


	public void setE24d(String e24d) {
		this.e24d = e24d;
	}


	public String getE24e1() {
		return e24e1;
	}


	public void setE24e1(String e24e1) {
		this.e24e1 = e24e1;
	}


	public String getE24e2() {
		return e24e2;
	}


	public void setE24e2(String e24e2) {
		this.e24e2 = e24e2;
	}


	public String getE24f() {
		return e24f;
	}


	public void setE24f(String e24f) {
		this.e24f = e24f;
	}


	public String getE24g() {
		return e24g;
	}


	public void setE24g(String e24g) {
		this.e24g = e24g;
	}


	public String getE24h() {
		return e24h;
	}


	public void setE24h(String e24h) {
		this.e24h = e24h;
	}


	public String getE24i() {
		return e24i;
	}


	public void setE24i(String e24i) {
		this.e24i = e24i;
	}


	public String getCompleto() {
		return completo;
	}


	public void setCompleto(String completo) {
		this.completo = completo;
	}


	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}



	public String getNomDescSexo() {
		return nomDescSexo;
	}



	public void setNomDescSexo(String nomDescSexo) {
		this.nomDescSexo = nomDescSexo;
	}
	
}
