package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;

import util.StringUtil;

public class Cap100Entity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String p105a;
	public BigDecimal p105b;
	public BigDecimal p106;
	public String p106a;
	public String p106b;
	public String p107b1;
	public String p107c11;
	public String p107c12;
	public String p107c13;
	public String p107c14;
	public String p107c15;
	public String p107c16;
	public String p107c17;
	public String p107c18;
	public String p107c19;
	public String p107c110;
	public BigDecimal p107d1;
	public String p107b2;
	public String p107c21;
	public String p107c22;
	public String p107c23;
	public String p107c24;
	public String p107c25;
	public String p107c26;
	public String p107c27;
	public String p107c28;
	public String p107c29;
	public String p107c210;
	public BigDecimal p107d2;
	public String p107b3;
	public String p107c31;
	public String p107c32;
	public String p107c33;
	public String p107c34;
	public String p107c35;
	public String p107c36;
	public String p107c37;
	public String p107c38;
	public String p107c39;
	public String p107c310;
	public BigDecimal p107d3;
	public String p107b4;
	public String p107c41;
	public String p107c42;
	public String p107c43;
	public String p107c44;
	public String p107c45;
	public String p107c46;
	public String p107c47;
	public String p107c48;
	public String p107c49;
	public String p107c410;
	public BigDecimal p107d4;
	
	public String p107e;
	
	public String p110;
	public String p110a;
	public String p110c;	
	public String p110c1;
	public String p110c2;
	public String p110c3;
	public String p110d;
	public String p110d1;
	public String p110e;
	public String p110f;
	public String p110g;
	
	//public String p110a1;
	public String p111;
	//public String p111a;
	public String p112_1;
	public String p112_2;
	public String p112_3;
	public String p112_4;
	public String p112_5;
	public String p112_6;
	public String p112_7;
	public String p112a;
	public String p113_1;
	public String p113_2;
	public String p113_3;
	public String p113_4;
	public String p113_5;
	public String p113_6;
	public String p113_7;
	public String p113_8;
	public String p113_9;
	public String p113a;
	public String p114_1;
	public String p114_2;
	public String p114_3;
	public String p114_4;
	public String p114_5;
	public String p114_6;
	public String p114a;
	public String p114b;
	public String p114b_1;
	public String p114b_2;
	public String p114b_3;
	
	public String completo;
	
	public String usuariodig;			
	public String fechadig;			
	public String usuariomod;			
	public String fechamod;
	
	//@FieldEntity(ignoreField=true, saveField=false)
	//private Hogar hogarBean;

	@Override
	public void cleanEntity() {
		
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean tieneP105A_107E() {
		return !StringUtil.esVacioONulo(p105a);
	}
	
}

