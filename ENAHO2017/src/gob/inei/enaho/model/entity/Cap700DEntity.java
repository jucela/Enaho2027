package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;
import gob.inei.enaho.fragment.enaho01.Cap700_800;

import java.math.BigDecimal;

public class Cap700DEntity 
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
	public String p711n;
	public String p711;
	public String p712;
	public String p713a;
	public String p713b;
	public String p713c;
	public String p713d;
	public String p713e;	
	public String completo;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod; 
	public String movil;
	public String horainidig;
	public String horafindig;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public Cap200Entity p711Bean;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String p712Nombre;
	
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
		return p711n;
	}
	@Override
	public String getCodigoPersona() {
		// TODO Auto-generated method stub
		return p711;
	}
	@Override
	public String getCodigoGrupo() {
		// TODO Auto-generated method stub
		return p712;
	}
	@Override
	public void setGrupo(String grupo) {
		p712Nombre = grupo;
	}
	@Override
	public String getNombresApellidos() {
		//return p711+" "+p711Bean.getNombresApellidos();
		return p711Bean.getOrdenNombresApellidos(); 
	}
	
	@Override
	public String getGrupo() {
		return p712Nombre;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
