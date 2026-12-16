package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class NivelSuperior 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String codi;
	public String entidad;
	public String ciudad;
	public String departamento;
	public String tipo;
	public String coddpto;
	public String entidad_corto;
	
  	public String usucre;
  	public String feccre;
  	public String usureg;
  	public String fecreg;
  	public String fecenv;
	
	public enum Tipo1Institucion {
  		INSTITUTO_SUPERIOR_TECNOLOGICO("4"),
  		INSTITUTO_SUPERIOR_PEDAGOGICO("5"),
  		UNIVERSIDAD("6"),
  		INSTITUTO_SUPERIOR_FORMACION_ARTISTICA("7")
  		;
  			
  		private final String codigo;
  		
  		private Tipo1Institucion(String codigo) {
  			this.codigo = codigo;
  		}

		public String getCodigo() {
			return codigo;
		}
  		  		
  	}
	
	public enum Tipo2Institucion {
		ESTATAL("1"),
		NO_ESTATAL("2")
		;
		
		private final String codigo;
		
		private Tipo2Institucion(String codigo) {
			this.codigo = codigo;
		}
		
		public String getCodigo() {
			return codigo;
		}
		
	}
	
	public String getLocalidad() {
		return ciudad+" / "+departamento;
	}
	
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	public String getNombre() {
		return entidad.trim();
	}
		
}
