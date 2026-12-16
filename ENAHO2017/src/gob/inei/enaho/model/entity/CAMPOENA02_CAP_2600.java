package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2600
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		@FieldEntity(ignoreField=true, saveField=false)
		public static final String unidad[] = {"ARROBA" , "BELLON" , "BOTELLA" , "DOCENA" , "KILO" , "LATA" , "LIBRA" , "LITRO" , "MOLDE" , "PRENSA" , "QUINTAL" , "SACO" , "UNIDAD" , "Otro"}; 
				
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String p2600a;
		public String p2600b;
		public BigDecimal p26001a;		
		public String p26001b;
		public BigDecimal p26001c;
		public BigDecimal p26002a;
		public Integer p26002b;
		public BigDecimal p26002c;
		public Integer p26002d;
		public BigDecimal p26002e;
		public Integer p26002f;
		public BigDecimal p26002g;
		public String p26002h;
		public String p26002t;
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
		
		@FieldEntity(ignoreField=true, saveField=false)
		public String productoPadre;
		@Override
		public boolean isTitle() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public void cleanEntity() {
			// TODO Auto-generated method stub
			
		}
		
		public String getP2600a() {
			return p2600a;
		}

		public void setP2600a(String p2600a) {
			this.p2600a = p2600a;
		}

		public String getCodperso() {
			return codperso;
		}

		public void setCodperso(String codperso) {
			this.codperso = codperso;
		}

		public String getProducto() {
			if(producto=="" || producto==null) {
				return producto;
			}
			return producto.trim();
		}

		public void setProducto(String producto) {
			this.producto = producto;
		}

		public String getProductoPadre() {
			return productoPadre.trim();
		}

		public void setProductoPadre(String productoPadre) {
			this.productoPadre = productoPadre;
		}

		public String getP26002h() {
			return p26002h;
		}

		public void setP26002h(String p26002h) {
			this.p26002h = p26002h;
		}

}
