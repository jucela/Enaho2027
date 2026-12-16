package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_PRODSUBPRO
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;	
		public String capitulo;
		public String orden;
		public String producto;
		public String subproducto;
		public String nomsubproducto;
		
		public BigDecimal visita;
		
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
