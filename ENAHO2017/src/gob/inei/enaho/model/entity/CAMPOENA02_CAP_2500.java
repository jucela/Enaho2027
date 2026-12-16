package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2500
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String p2500a;
		public String p2500b;
		public String p25001a;
		public String p25001b;
		public BigDecimal p25002a1;
		public String p25002a2;
		public BigDecimal p25002b1;
		public String p25002b2;
		public BigDecimal p25002c1;
		public String p25002c2;
		public BigDecimal p25002d1;
		public String p25002d2;
		public BigDecimal p25002e1;
		public String p25002e2;
		public BigDecimal p25002f1;
		public BigDecimal p25002g1;
		public String p25002g2;
		public BigDecimal p25002h1;
		public String p25002h2;
		public BigDecimal p25002i1;
		public String p25002i2;
		public BigDecimal p25002j1;
		public String p25002j2;
		public BigDecimal p25002k1;
		public String p25002k2;
		public BigDecimal p25002l1;
		public String p25002l2;
		public BigDecimal p25002m1;
		public String p25002m2;
		public BigDecimal p25002n1;
		public String p25002o1;
		public String p25002o2;
		public String p25002o3;
		public String p25002t;
		public String producto;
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

		@Override
		public String toString() {
			return p2500b == null ? producto : (p2500b+" "+producto);
		}

}
