package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CAMPOENA02_REPORTE
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String cap;
		public String producto;
		public String p2100b;
		public String p21002e;
		public String p21002m;
		public String p21001b;
		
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
