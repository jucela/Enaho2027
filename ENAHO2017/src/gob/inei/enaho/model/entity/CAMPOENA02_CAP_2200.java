package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2200
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		
		@FieldEntity(ignoreField=true, saveField=false)
		public static final String unidad[] = {"ALMUD","ARCO","ARROBA","ATADO","BANDEJA","BOLSA","CABEZA","CAJON","CAMION","CAMPANA","CARGA","CIENTO","CIENTOS",
			"CORTE","DOCENA","FANEGA","JABA","KILO","LATA","LIBRA","LITRO","MACETA","MANTA","MANTADA","PANERO","PAQUETE","PORCION",
			"QUINTAL","RACIMO","ROLLO","SACO","TABLON","TERCIO","TONELADA","UNIDAD","Otro"};
		
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		public String p2200a;
		public String p2200b;
		public BigDecimal p22001a;
		public String p22001b;
		public BigDecimal p22001c;
		public BigDecimal p22002a;
		public BigDecimal p22002a1;
		public String p22002b;
		public BigDecimal p22002c;
		public BigDecimal p22002c1;
		public String p22002d;
		public BigDecimal p22002e;
		public String p22002f;
		public BigDecimal p22002g;
		public String p22002h;
		public String p22002t;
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


		public String getCodperso() {
			return codperso;
		}


		public void setCodperso(String codperso) {
			this.codperso = codperso;
		}


		public String getP2200a() {
			return p2200a;
		}


		public void setP2200a(String p2200a) {
			this.p2200a = p2200a;
		}


		public String getCompleto() {
			return completo;
		}


		public void setCompleto(String completo) {
			this.completo = completo;
		}


		public String getProducto() {
			return producto;
		}


		public void setProducto(String producto) {
			this.producto = producto;
		}
		
		

}
