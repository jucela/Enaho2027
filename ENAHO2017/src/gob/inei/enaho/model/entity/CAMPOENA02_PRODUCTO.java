package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class CAMPOENA02_PRODUCTO
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		public String flag;
		public String ccod1;
		public String ccod2;
		public String v4;
		public String flah;
		public String ccoda;
		public String ccodb;
		public String descripcion;
		public String concatcod;
		
		@Override
		public boolean isTitle() {
			return false;
		}


		@Override
		public void cleanEntity() {
		}


		public String getDescripcion() {
			return descripcion;
		}


		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}


}
