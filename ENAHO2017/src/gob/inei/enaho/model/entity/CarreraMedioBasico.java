package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CarreraMedioBasico 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String codcarrera;
  	public String nomcarrera;
  	public String nivel;
  	public String usucre;
  	public String feccre;
  	public String usureg;
  	public String fecreg;
  	public String fecenv;
	
  	/*
  	public static enum NivelEducativo {
  		SUPERIOR_NO_UNIVERSITARIO("1","5"),
  		SUPERIOR_UNIVERSITARIO("2","6")
  		;
  			
  		private final String codigo;
  		private final String codigoAlternativo;
  		
  		private NivelEducativo(String codigo, String codigoAlternativo) {
  			this.codigo = codigo;
  			this.codigoAlternativo = codigoAlternativo;
  		}

  		public String getCodigo() {
  			return codigo;
  		}
  		
		public String getCodigoAlternativo() {
			return codigoAlternativo;
		}		  		  		
  	}*/
  	
  	public String getNombre() {
  		return nomcarrera.trim();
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
	
}
