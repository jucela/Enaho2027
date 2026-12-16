package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;
import gob.inei.enaho.fragment.enaho01.Cap700_800;

import java.math.BigDecimal;

public class Cap800BEntity 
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
	public String p802n;
	public String p802;
	public String p803;
	public String p804;
	public String p805;
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod;
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public Cap200Entity p802Bean;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String p803Nombre;	
	
	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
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
	public String getCodigo() {
		// TODO Auto-generated method stub
		return p802n;
	}
	@Override
	public String getCodigoPersona() {
		// TODO Auto-generated method stub
		return p802;
	}
	@Override
	public String getCodigoGrupo() {
		// TODO Auto-generated method stub
		return p803;
	}
	@Override
	public void setGrupo(String grupo) {
		// TODO Auto-generated method stub
		p803Nombre = grupo;
	}
	@Override
	public String getNombresApellidos() {
		// TODO Auto-generated method stub
		//return p802+" "+p802Bean.getNombresApellidos();
		return p802Bean.getOrdenNombresApellidos(); 
	}
	@Override
	public String getGrupo() {
		// TODO Auto-generated method stub
		return p803Nombre;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
