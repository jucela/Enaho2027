package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;
import gob.inei.enaho.fragment.enaho01.Cap700_800;

import java.math.BigDecimal;

public class Cap700BEntity 
extends EntityWithoutID
implements Cap700_800, Item
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p702n;
	public String p702;
	public String p703;
	public String p704;
	public String p705;
	public String p706_1;
	public String p706_2;
	public String p706_3;
	public String p706_4;
	public String p706_5;
	public String p706a_1;
	public String p706a_2;
	public String p706a_3;
	public String p706a_4;
	public String p706a_5;
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public Cap200Entity p702Bean;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String p703Nombre;
	
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	
	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public String getNombresApellidos() {
		//return p702+" "+p702Bean.getNombresApellidos();
		return p702Bean.getOrdenNombresApellidos();
	}
	
	@Override
	public String getCodigo() {
		return p702n;
	}
	@Override
	public String getCodigoPersona() {
		return p702;
	}

	@Override
	public String getCodigoGrupo() {
		return p703;
	}

	@Override
	public void setGrupo(String grupo) {
		p703Nombre = grupo;
	}

	

	@Override
	public String getGrupo() {
		return p703Nombre;
	}

	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
