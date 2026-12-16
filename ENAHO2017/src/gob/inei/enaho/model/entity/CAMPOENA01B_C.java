package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

public class CAMPOENA01B_C 
extends EntityWithoutID 
implements IDetailEntityComponent
{
	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar;
	public String codperso;
	public String codinfor;
	public String mo_bc;
	public String fecha01b_c;
//	public String dia;
//	public String mes;
//	public String año;
	public String p23_1;
	public String p24_1;
	public String p24_2;
	public String p24_3;
	public String p24_4;
	public String p24_5;
	public String p24_6;
	public String p24_7;
	public String p24_8;
	public String p24_9;
	public String p24_10;
	public String p24_11;
	public String p25;
	public String p26_1;
	public String p26_2;
	public String p26_3;
	public String p26_4;
	public String p26_5;
	public String p26_6;
	public String p26_7;
	public String p26_8;
	public String p26_9;
	public String p26_10;
	public String p26_11;
	public String p26_12;
	public String p26_13;
	public String p27_1;
	public String p27_2;
	public String p27_3;
	public String p27_4;
	public String p27_5;
	public String p27_6;
	public String p27_7;
	public String p28;
	public String p29_1;
	public String p29_2;
	public String p29_3;
	public String p29_4;
	public String p29_5;
	public String p29_6;
	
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
	
//	public boolean NoTieneFechaCap1B() {
//		return StringUtil.esVacioONulo(dia) || StringUtil.esVacioONulo(mes) || StringUtil.esVacioONulo(año);
//	}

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
