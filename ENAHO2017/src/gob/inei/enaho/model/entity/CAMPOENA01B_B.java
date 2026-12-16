package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;


public class CAMPOENA01B_B
extends EntityWithoutID 
implements IDetailEntityComponent
{
	private static final long serialVersionUID = 1L;
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String codperso;
	public String codinfor;	
	public String fecha01b_b;
//	public String dia;
//	public String mes;
//	public String año;
//	public String p30a;
//	public String p30b;
//	public String p30c_1;
//	public String p30c_2;
//	public String p30c_3;
//	public String p30c_4;
//	public String p30c_5;
//	public String p30c_6;
//	public String p30c_7;
	public String p32;
	public String p33_1;
	public String p33_2;
	public String p34;
	public String p34a;
	public String p34b;
	public String p34c;
	public String p34d;
	public String p37;
	public Integer p38a1;
	public String p38a;
	public String p39b1;
	public String p39b2;
	public String p40a_1;
	public String p40a_2;
	public String p40a_3;
	public String p40a_4;
	public String p40a_5;
	public String p40a_6;
	public String p40a_7;
	public String p40a_8;
	public String p41;
	public String p42a_1;
	public String p42a_2;
	public String p42a_3;
	public String p42a_4;
	public String p42a_5;
	public String p42a_6;
	public String p42a_7;
	public String p42a_8;
	public String p42a_9;
	public String p43;
	public String p44;
	public String p45_1;
	public String p45_2;	
	public String completo;	
	public String usuariodig;	 
	public String fechadig; 
	public String usuariomod;	 
	public String fechamod;
	public String usucre;	
//	public String feccre;		
//	public String usureg;		
//	public String fecreg;		
//	public String fecenv;		
	public BigDecimal visita;
	
	//public boolean NoTieneFechaCap1B() {
	//	return StringUtil.esVacioONulo(dia) || StringUtil.esVacioONulo(mes) || StringUtil.esVacioONulo(año);
	//}
	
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
