package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2100
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		@FieldEntity(ignoreField=true, saveField=false)
		public static final String unidad[] = {"ALMUD","ARCO","ARROBA","ATADO","BANDEJA","BOLSA","CABEZA","CAJON","CAMION","CAMPANA","CARGA","CIENTO","CIENTOS",
												"CORTE","DOCENA","FANEGA","JABA","KILO","LATA","LIBRA","MACETA","MANTA","MANTADA","PANERO","PAQUETE","PORCION",
												"QUINTAL","RACIMO","ROLLO","SACO","TABLON","TERCIO","TONELADA","UNIDAD","Otro"};
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		
		public String p2100a;
		public String p2100b;
		public BigDecimal p21001a;
		public String p21001b;
		public BigDecimal p21001c;
		public BigDecimal p21002a;
		public BigDecimal p21002a1;
		public String p21002b;
		public BigDecimal p21002c;
		public String p21002d;
		public BigDecimal p21002e;
		public BigDecimal p21002e1;
		public String p21002f;
		public BigDecimal p21002g;
		public String p21002h;
		public BigDecimal p21002i;
		public String p21002j;
		public BigDecimal p21002k;
		public BigDecimal p21002k1;
		public BigDecimal p21002k2;
		public BigDecimal p21002k3;
		public BigDecimal p21002k4;
		public BigDecimal p21002k5;
		public String p21002l;
		public String p21002l1;
		public String p21002l2;
		public String p21002l3;
		public String p21002l4;
		public String p21002l5;
		public BigDecimal p21002m;
		public String p21002n;
		public String p21002t;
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


		public String getP2100a() {
			return p2100a;
		}


		public void setP2100a(String p2100a) {
			this.p2100a = p2100a;
		}


		public String getCodperso() {
			return codperso;
		}


		public void setCodperso(String codperso) {
			this.codperso = codperso;
		}


		public String getProducto() {
			return producto;
		}


		public void setProducto(String producto) {
			this.producto = producto;
		}


}
