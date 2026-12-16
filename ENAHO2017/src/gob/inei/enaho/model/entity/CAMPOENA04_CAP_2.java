package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA04_CAP_2 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codperso;
	public String activid;
	public String modulo;
	public String norden;
	public String producto;
	public String frecuenc;
	public String precio;
	public String montotot;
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
	private String nomfrecuenc;
	
	public String getModulo() {
		return modulo;
	}



	public void setModulo(String modulo) {
		this.modulo = modulo;
	}



	public String getNorden() {
		return norden;
	}



	public void setNorden(String norden) {
		this.norden = norden;
	}



	public String getProducto() {
		return producto;
	}



	public void setProducto(String producto) {
		this.producto = producto;
	}



	public String getPrecio() {
		return precio;
	}



	public void setPrecio(String precio) {
		this.precio = precio;
	}



	public String getMontotot() {
		return montotot;
	}



	public void setMontotot(String montotot) {
		this.montotot = montotot;
	}




	public String getUsuariodig() {
		return usuariodig;
	}



	public void setUsuariodig(String usuariodig) {
		this.usuariodig = usuariodig;
	}



	public String getUsuariomod() {
		return usuariomod;
	}



	public void setUsuariomod(String usuariomod) {
		this.usuariomod = usuariomod;
	}


	
	@Override
	public void cleanEntity() {
		
	}



	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}



	public String getConglome() {
		return conglome;
	}



	public void setConglome(String conglome) {
		this.conglome = conglome;
	}



	public BigDecimal getVisita() {
		return visita;
	}



	public void setVisita(BigDecimal visita) {
		this.visita = visita;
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



	public String getFrecuenc() {
		return frecuenc;
	}

	public void setFrecuenc(String frecuenc) {
		this.frecuenc = frecuenc;
	}

	public void setNomfrecuenc(String nomfrecuenc) {
		this.nomfrecuenc = nomfrecuenc;
	}


	public String getNomfrecuenc() {
					
		return this.nomfrecuenc;	
	}

	
}
