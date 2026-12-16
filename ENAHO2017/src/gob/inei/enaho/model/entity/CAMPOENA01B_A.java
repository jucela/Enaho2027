package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.Item;

import java.math.BigDecimal;

import util.StringUtil;


public class CAMPOENA01B_A
extends EntityWithoutID 
implements IDetailEntityComponent, Item
{
	private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codperso;
	public String codinfor;
	public String mo_ba;
	public String fecha01b_a;
	//public String dia;
	//public String mes;
	//public String año;
	public String p1_1;
	public String p1_2;
	public String p1_3;
	public String p1_4;
	public String p1_5;
	public String p1_6;
	public String p1_7;
	public String p1_8;
	public String p1_9;
	public String p1_10;
	public String p1_11;
	public String p1_12;
	public String p1_13;
	public String p1_14;
	public String p1_15;
	public String p1_16;
	public String p1_17;
	public String p1_18;
	public String p1_19;
	public String p1_20;
	public String p1_21;
	public String p2_11;

	public Integer p2_12;
	public String p2_21;
	public Integer p2_22;
	public String p2_31;
	public Integer p2_32;
	public String p2_41;
	public Integer p2_42;
	public String p2_51;
	public Integer p2_52;
	public String p2_61;
	public Integer p2_62;
	public String p2_71;
	public Integer p2_72;
	public String p2_81;
	public Integer p2_82;
	public String p2_91;
	public Integer p2_92;
	public String p2_101;
	public String p2_101_1;
	public String p2_101_2;
	public Integer p2_102;
	
	public String p2_111;
	public Integer p2_112;
	public String p2_121;
	public Integer p2_122;
	public String p2_131;
	public Integer p2_132;
	public String p2_141;
	public Integer p2_142;
	public String p2_151;
	public Integer p2_152;
	public String p2_161;
	public Integer p2_162;
	
	public String p2_17;		
	public String p2a1_1;		
	public String p2a1_2;		
	public String p2a1_3;		
	public String p2a1_4;
	
	public String p2b1;
	public String p2c1;
	public String p2d1;
	public String p2e1;
	public String p2f1;
	public String p2b2;
	public String p2c2;
	public String p2d2;
	public String p2e2;
	public String p2f2;
	public String p2b3;
	public String p2c3;
	public String p2d3;
	public String p2e3;
	public String p2f3;
	public String p2b4;
	public String p2c4;
	public String p2d4;
	public String p2e4;
	public String p2f4;
	public String p2b5;
	public String p2c5;
	public String p2d5;
	public String p2e5;
	public String p2f5;
	public String p2b6;
	public String p2c6;
	public String p2d6;
	public String p2e6;
	public String p2f6;
	public String p2b7;
	public String p2c7;
	public String p2d7;
	public String p2e7;
	public String p2f7;
	public String p2b8;
	public String p2c8;
	public String p2d8;
	public String p2e8;
	public String p2f8;
	public String p2b9;
	public String p2c9;
	public String p2d9;
	public String p2e9;
	public String p2f9;
	public String p2b10;
	public String p2c10;
	public String p2d10;
	public String p2e10;
	public String p2f10;
	public String p2b11;
	public String p2c11;
	public String p2d11;
	public String p2e11;
	public String p2f11;
	public String p2b12;
	public String p2c12;
	public String p2d12;
	public String p2e12;
	public String p2f12;
	public String p2b13;
	public String p2c13;
	public String p2d13;
	public String p2e13;
	public String p2f13;
	public String p2b14;
	public String p2c14;
	public String p2d14;
	public String p2e14;
	public String p2f14;
	public String p2b15;
	public String p2c15;
	public String p2d15;
	public String p2e15;
	public String p2f15;
	public String p2b16;
	public String p2c16;
	public String p2d16;
	public String p2e16;
	public String p2f16;
	public String p2b17;
	public String p2c17;
	public String p2d17;
	public String p2e17;
	public String p2f17;
	
	public String p3;		
	public String p4;			
	public String p5_1; 		
	public String p5_2;		
	public String p5_3; 		
	public String p5_4;		
	public String p5_5;		
	public String p6;		
	public String p7;  		
	public String p8_1;		
	public String p8_2;		
	public String p8_3;		
	public String p8_4;		
	public String p9; 			
	public String p10_1; 		
	public String p10_2;		
	public String p10_3;	
	public String p10_4;	
	public String p21;       
//	public String p22_1;		
//	public String p22_2;		
//	public String p22_3;		
//	public String p22_4;		
//	public String p22_5;		
//	public String p22_6;		
//	public String p22_7;		
//	public String p22_8;		
//	public String p22_9;		
//	public String p22a_1;		
//	public String p22a_2;		
//	public String p22a_3;		
//	public String p22a_4;		
//	public String p22a_5;		
//	public String p22a_6;		
//	public String p22a_7;		
//	public String p22a_8;		
//	public String p22a_9;	
	
	public String p22_b1;
	public String p22_b2_1;
	public String p22_b2_2;
	public String p22_b2_3;
	public String p22_b2_4;
	public String p22_b2_5;
	public String p22_b2_6;
	public String p22_b2_7;
	public String p22_b2_8;
	public String p22_b2_9;
	public String p22_b2_10;
	public String p22_b2_11;
	public String p22_b2_12;
	public String p22_b2_13;
	public String p22_b2_14;
	public String p22_b2_15;
	public String p22_b2_16;
	public String p22_b2_17;
	public String p22_b2_18;
	public String p22_b2_19;
	public String p22_b2_20;
	
	public String p22s1;
	public String p22s2;
	public String p22s3_1;
	public String p22s3_2;
	public String p22s3_3;
	public String p22s3_4;
	public String p22s3_5;
	public String p22s3_6;
	public String p22s3_7;
	
	public String completo;	
	public String usuariodig;	 
	public String fechadig; 
	public String usuariomod;	 
	public String fechamod;
//	public String usucre;	
//	public String feccre;		
//	public String usureg;		
//	public String fecreg;		
//	public String fecenv;		
	public BigDecimal visita;
	
	public boolean isDiligenciadoUomitido() {
		return "1".equals(completo) || "00".equals(codinfor);
	}
	
	public boolean NoTieneFechaCap1B() {
		//return StringUtil.esVacioONulo(dia) || StringUtil.esVacioONulo(mes) || StringUtil.esVacioONulo(año);
		return StringUtil.esVacioONulo(fecha01b_a);
	}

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
	public String getCodigo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}

}
