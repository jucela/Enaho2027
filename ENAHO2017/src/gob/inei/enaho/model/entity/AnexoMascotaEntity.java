package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Spinneable;

public class AnexoMascotaEntity 
extends EntityWithoutID 
implements Item, Spinneable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String pregunta;
	public String grupo;
	public String orden;
	public String masc118;//codigo ENAPROM de 6 digitos
	public String descripcion;
	public Integer es_titulo;
	
	@Override
	public String getCodigo() {
		return orden;
	}
	
	@Override
	public String getNombre() {
		return descripcion;
	}
	@Override
	public String getSpinnerLabel() {
		return descripcion;
		//return toString();
	}
	
	@Override
	public boolean isTitle() {
		return es_titulo!=null && es_titulo==1;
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
