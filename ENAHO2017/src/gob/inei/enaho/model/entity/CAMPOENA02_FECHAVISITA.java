package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_FECHAVISITA
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String fecha_visita;
		//public String ddia;
		//public String dmes;
		//public String danio;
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
		
		//public boolean NoTieneFechaEna02() {
		//	return StringUtil.esVacioONulo(ddia) || StringUtil.esVacioONulo(dmes) || StringUtil.esVacioONulo(danio);
		//}


		@Override
		public void cleanEntity() {
			// TODO Auto-generated method stub
			
		}

}
