package gob.inei.enaho.model.entity;

import java.util.ArrayList;
import java.util.List;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import rmdl.util.base.matematicas.e_fundamentos.logica.clasica.orden1.Predicado1;
import rmdl.util.funcion.string.FuncionParseada;
import rmdl.util.funcion.string.StringParseableDecorator;
import rmdl.util.tipodato.estructurado.coleccion.ColeccionDecorator;

public class DiccionarioSeccion
//extends EntityWithoutID
extends Entity
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
//	public Integer id = null;
	public Integer seccion_padre = null;
	public Integer orden = null;
	public String nombre = null;
	public String etiqueta = null;
	public String reglas = null;
	public Integer item_anterior = null;
	
	@FieldEntity(saveField=false)
	public String reglas_seccion = null;
	@FieldEntity(ignoreField=true, saveField=false)
	private List<FuncionParseada> listReglas;
	
	@FieldEntity(ignoreField=true, saveField=false)
	private boolean tieneItemsParaObservaciones;
	
	@FieldEntity(ignoreField=true, saveField=false)
	private int nivel;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public DiccionarioSeccion seccionPadreNivel2;

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	public String getNombreEtiqueta() {		
		return getNombreEtiqueta(this.nombre);
	}
	
	public String getNombreEtiqueta(String nombre) {
		return nombre!=null ? nombre+". "+etiqueta : etiqueta;
	}
	
	public List<FuncionParseada> getListaReglas() {
		if(this.reglas!=null) {
			return new StringParseableDecorator(this.reglas).parsearFunciones();
		}
		else {
			return new ArrayList<FuncionParseada>();
		}
	}

	public boolean tieneRegla(final String regla) throws Exception {
		if(this.reglas!=null) {
			if(listReglas==null) {
				listReglas = new ArrayList<FuncionParseada>();
				listReglas.addAll(getListaReglas());				
				if(this.reglas_seccion!=null) {
					listReglas.addAll(new StringParseableDecorator(this.reglas_seccion).parsearFunciones());
				}
			}
			//return listReglas.contains(regla);
			return new ColeccionDecorator<FuncionParseada>(listReglas).alguno(new Predicado1<FuncionParseada>() {				
				@Override
				public boolean valorVerdad(FuncionParseada obj) {
					return regla.equals(obj.getNombre());
				}
			});
		}
		else {
			return false;
		}
	}

	public boolean isTieneItemsParaObservaciones() {
		return this.tieneItemsParaObservaciones;
	}
	public void setTieneItemsParaObservaciones(boolean tieneItemsParaObservaciones) {
		this.tieneItemsParaObservaciones = tieneItemsParaObservaciones;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}
	
	

}
