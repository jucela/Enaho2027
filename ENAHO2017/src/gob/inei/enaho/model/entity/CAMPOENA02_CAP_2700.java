package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2700
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String p2700a;
		public String p2700b;
		public String p2700c;
		public String p2700d;
		public String p2700e;
		public String p2700f;
		public String p2700g;
		public String completo;
		public String usuariodig;
		public String fechadig; 
		public String usuariomod;	 
		public String fechamod;
//		public String usucre;	
//		public String feccre;		
//		public String usureg;		
//		public String fecreg;		
//		public String fecenv;		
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
