package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.enaho.common.FechaCapituloUtil;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;

public class CAMPOENA01A_CAP_300 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar; 
	public String codperso;
	public String codinfor;
	public String p300t;
	public String p300a;
	public String p300a1;
	public String p300a11;
	public String p300a12;
	public String p300a13;
	public String p300a14;
	public String p300a15;
	public String p300a16;
	public String p300a17;
	public String p300a18;
	public String p300a19;
	public String p300a110;
	public String p301a; 
	public String p301b; 
	public String p301c; 
	public String p301d; 
	public String p301a0; 
	public String p301a1;
	public String p301a2;
	public String p301b0; 
	public String p301b1;
	public String p301b2;
	public String p301b3;
	public String p302;
	public String p302x; 
	public String p302a; 
	public String p302b;
	public String p303;
	public String p304a;
	public String p304b;
	public String p304c;
	public String p304d;
	public String p305;
	public String p306;
	public String p308a;
	public String p308b;
	public String p308c;
	public String p308d;
	public String p307;
	public String p307c;
	public String p307d;
	public String p308b1;
	public String p308b2;
	public String p308b3;
	public String p308b4;
	public String p308b5;
	public String p310a;
//	public String p310a1;
	public String p310b;
	public String p310b1;
	public String p310c;
	public String p310c10;
	public String p310c11;
	public String p310c12;
	public String p310d1;
	public String p310d2; 
	public String p310e0;
	public String p310e1;
	public String p310e2; 
	public String p310e3; 
	public String p3121;
	public String p3121a1;
	public String p3121a2;
	public String p3121a3;
	public String p3121a4;
	public String p3121a5;
	public String p3121a6;
	public BigDecimal p3121b;
	public BigDecimal p3121c;
	
	public BigDecimal p3121c2;
	public BigDecimal p3121c3;
	public BigDecimal p3121c4;
	public BigDecimal p3121c5;
	public BigDecimal p3121c6;
	
	public BigDecimal p3121d;
	public String p3122;
	public String p3122a1;
	public String p3122a2;
	public String p3122a3;
	public String p3122a4;
	public String p3122a5;
	public String p3122a6;
	public BigDecimal p3122b; 
	public BigDecimal p3122c;
	
	public BigDecimal p3122c2;
	public BigDecimal p3122c3;
	public BigDecimal p3122c4;
	public BigDecimal p3122c5;
	public BigDecimal p3122c6;
	
	public BigDecimal p3122d; 
	public String p313;
	public String p313b1;
	public String p313b2;
	public String p313b3;
	public String p313b4;
	public String p313b5;
	public String p314a;
	public String p314b1;
	public String p314b2;
	public String p314b3;
	public String p314b4;
	public String p314b5;
	public String p314b6;
	public String p314b7;
	public String p314b1_1;
	public String p314b1_2;
	public String p314b1_3;
	public String p314b1_4;
	public String p314b1_5;
	public String p314b1_6;
	public String p314b1_7;
	public String p314b1_8;
	public String p314b1_9;
	public String p314c;
	public String p314d;
	public String p3151;
	public String p3152;
	public String p3153;
	public String p3154;
	public String p3155;
	public String p3156;
	public BigDecimal p315a;
	public BigDecimal p315b;
	
	public BigDecimal p315b2;
	public BigDecimal p315b3;
	public BigDecimal p315b4;
	public BigDecimal p315b5;
	public BigDecimal p315b6;
	
	
	public String p3161;
	public String p3162;
	public String p3163;
	public String p3164;
	public String p3165;
	public String p3166;
	public String p3167;
	public String p3168;
	public String p3169;
	public String p31610;
	public String p31611;
	public String p31612;
	
	public String p316a1;
	public String p316a2;
	public String p316a3;
	public String p316a4;
	public String p316a5;
	public String p316a6;
		
	public String p308c1;
	public String p308c2;
	
	public String fecha300;
	//public String dia;
	//public String mes;
	//public String año;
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
	
	public String p316b;
	public String p316c1;
	public String p316c2;
	public String p316c3;
	public String p316c4;
	public String p316c5;
	public String p316c6;
	public String p316c7;
	public String p316c8;
	public String p316c9;
	public String p316c10;
	
	
	//@FieldEntity(ignoreField=true, saveField=false)
	//public static String PATRON_FECHA_CAP300 = "dd/MM/yyyy hh:mm:ss a";
	
	@Override
	public void cleanEntity() {
		
	}



	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	
	public Date getFechaEntrevistaCapitulo() throws ParseException {
		return FechaCapituloUtil.getFecha(fecha300);
	}
	
}
