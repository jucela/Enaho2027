package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA02_CAP_2000A
extends EntityWithoutID 
implements IDetailEntityComponent
{
		private static final long serialVersionUID = 1L;
		public String conglome;
		public String vivienda;
		public String hogar;
		public String codperso;
		
		public String     p2005a;
		public BigDecimal p2005b;
		public String     p2005c1;
		public String p2005c2;
		public String p2005c3;
		public String p2005c4;
		public String p2005c5;
		public String p2005c6;
		public String p2005c7;
		public String p2005d;
		public String p2005e;
		public String p2005f1;
		public String p2005f2;
		public String p2005f3;
		public String p2005f4;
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


		public String getP2005a() {
			return p2005a;
		}


		public void setP2005a(String p2005a) {
			this.p2005a = p2005a;
		}


		public String getCodperso() {
			return codperso;
		}


		public void setCodperso(String codperso) {
			this.codperso = codperso;
		}


		public Double getP2005b() {
			return Double.valueOf(p2005b==null? "0.0":p2005b.toString());
		}
		
		public String getP2005bValor() {
			String p5bvalor = "";

			String p5b = String.valueOf(p2005b);
			double dpart2 = Double.parseDouble(p5b);
			String[] parts = String.valueOf(dpart2).split("\\.");
			String part1 = parts[0];
			String part2 = parts[1];
			
			
			if (part2.length()==1) {
				p5bvalor=part1+"."+part2+"00";
			}
			if (part2.length()==2) {
				p5bvalor=part1+"."+part2+"0";
			}
			if (part2.length()==3) {
				p5bvalor=part1+"."+part2;
			}
			
			return p5bvalor;
		}
}
