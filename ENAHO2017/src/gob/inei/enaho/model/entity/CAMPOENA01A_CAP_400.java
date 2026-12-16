package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.enaho.common.FechaCapituloUtil;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;

import util.StringUtil;
import util.date.DateUtil;
public class CAMPOENA01A_CAP_400 extends EntityWithoutID implements Serializable{ 
    private static final long serialVersionUID = 1L; 
    
    public String conglome=null;
    public String vivienda=null;
    public String hogar=null;
    public String codperso=null; 
    public String codinfor=null;
    public String p400a1=null; 
    public String p400a2=null; 
    public String p400a3=null; 
    public String p401c=null; 
    public String p401d1=null; 
    public String p401d2=null; 
    public String p401d3=null; 
    public String p401d4=null; 
    public String p401d5=null; 
    public String p401d6=null; 
    public String p401d7=null; 
    public String p401d8=null; 
    public String p401d9=null; 
    public String p401e1=null; 
    public String p401e2=null; 
    public String p401e3=null; 
    public String p401e4=null; 
    public String p401e5=null; 
    public String p401e6=null; 
    public String p401e7=null; 
    public String p401f=null; 
    public String p401g=null; 
    public String p401g1=null;
    public String p401g2=null;
    public String p401h1=null; 
    public String p401h2=null; 
    public String p401h3=null; 
    public String p401h4=null; 
    public String p401h5=null; 
    public String p401h6=null; 
    public String p401h11=null; 
    public String p401h12=null; 
    public String p401h13=null; 
    public String p401h14=null; 
    public String p401h15=null; 
    public String p401h16=null;
    public String p401h17=null;
    public String p401=null;
    public String p401i1=null;
    public String p401i2=null;
    public String p401i3=null;    
    public String p402a1=null; 
    public String p402a2=null; 
    public String p402a3=null; 
    public String p402a4=null; 
    public String p402a5=null; 
    public String p4031=null; 
    public String p4032=null; 
    public String p4033=null; 
    public String p4034=null; 
    public String p4035=null; 
    public String p4036=null; 
    public String p4037=null; 
    public String p4038=null; 
    public String p4039=null; 
    public String p40310=null; 
    public String p40311=null; 
    public String p40313=null; 
    public String p40314=null; 
    public String p4041=null; 
    public String p4042=null; 
    public String p4043=null; 
    public String p4044=null; 
    public String p4045=null; 
    public String p4046=null; 
    public String p4061=null; 
    public String p4061d=null;
    public String p4062=null; 
    public String p4062d=null;
    public String p4063=null; 
    public String p4063d=null;
    public String p4064=null; 
    public String p4064d=null;
    public String p4065=null; 
    public String p4065d=null;
    public String p407e=null;
    public String p4047=null; 
    public String p407f1=null; 
    public String p407f2=null; 
    public String p407g1=null; 
    public String p407g2=null; 
    public String p407h1=null; 
    public String p407h2=null; 
    public String p407h3=null;
    public String p407i1=null;
    public String p407i2=null;
    public String p4091=null; 
    public String p4092=null; 
    public String p4093=null; 
    public String p4094=null; 
    public String p4095=null; 
    public String p4096=null; 
    public String p4097=null; 
    public String p4098=null; 
    public String p4099=null; 
    public String p40910=null; 
    public String p40911=null; 
    public String p4131=null; 
    public String p4131a=null; 
    public String p4132=null; 
    public String p4132a=null; 
    public String p4133=null; 
    public String p4133a=null; 
    public String p4134=null; 
    public String p4134a=null;
    public String p413f=null;
    public String p413f1=null;
    public String p413g=null;
    public String p413g1=null;
    public String p413g2=null;
    public String p413g3=null;
    public String p413g4=null;    
    public String p4191=null;
    public String p4192=null;
    public String p4193=null; 
    public String p4194=null; 
    public String p4195=null; 
    public String p4196=null; 
    public String p4197=null; 
    public String p4198=null; 
    public String p419b1=null; 
    public String p419b2=null; 
    public String p419b3=null; 
    public String p419b4=null; 
    public String p419b5=null; 
    public String p419b6=null; 
    public String p419b7=null; 
    public String p419b8=null; 
    public String p4201=null;
    public String p4202=null;
//    public String p422=null;
    public String c101=null;
    public String c102=null;
    public String c103=null;
    public String fecha400=null; 
//    public String dia=null; 
//    public String mes=null; 
//    public String año=null; 
    public String completo=null;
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
	
//	@FieldEntity(ignoreField=true, saveField=false)
//	public static String PATRON_FECHA_CAP400 = "dd/MM/yyyy hh:mm:ss a";
	
    public CAMPOENA01A_CAP_400() {} 
    
    public Date getFechaNacimientoDate() throws ParseException {
    	return DateUtil.StringToDate(getFechaNacimiento());
    }
    
    public String getFechaNacimiento() {
    	if(p400a1.equals("99"))
    		p400a1 = "01";
    	if(p400a2.equals("99"))
    		p400a2 = "01";
    	return p400a1+"/"+p400a2+"/"+p400a3;
    }
	
    public Date getFechaEntrevistaCapitulo() throws ParseException {
		return FechaCapituloUtil.getFecha(fecha400);
	}

	public boolean p413gEsVacio() {
		return StringUtil.esVacioONulo(p413g1)
				&& StringUtil.esVacioONulo(p413g2)
				&& StringUtil.esVacioONulo(p413g3)
				&& StringUtil.esVacioONulo(p413g4)
				;
	}
    
} 
