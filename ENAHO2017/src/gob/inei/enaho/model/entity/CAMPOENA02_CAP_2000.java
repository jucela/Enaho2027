package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2000
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String codinfor;
		public String p20001a;
		public String p20001b;
		public String p20001c;
		public String p20002;
		public String p20002a1;
		public BigDecimal p20002b1;
		public String p20002a2;
		public BigDecimal p20002b2;
		public String p20002a3;
		public BigDecimal p20002b3;
		public String p20002c;
		public String p2200;
		public String p2600;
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
