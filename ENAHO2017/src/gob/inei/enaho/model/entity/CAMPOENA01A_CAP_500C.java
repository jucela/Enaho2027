package gob.inei.enaho.model.entity; 
import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01A_CAP_500C 
extends EntityWithoutID 
implements Serializable, Item{ 
    private static final long serialVersionUID = 1L; 
    
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String codperso=null; 
    public Integer p559n=null; 
    public String p559=null;
    public String p559t=null; 
    public Integer p559a=null; 
    public String p559b=null; 
    public String p559c=null; 
    public BigDecimal p559d=null; 
    public String p559e=null; 
    public Integer p559f1=null; 
    public Integer p559f2=null; 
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
	
	@FieldEntity(ignoreField=true, saveField=false)
	public static final int P509N_PRIMER_OTRO = 5;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String nombreOtro;
	
    public CAMPOENA01A_CAP_500C() {}
    
	@Override
	public String getCodigo() {
		return p559n+"";
	}
	
	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p559;
	}

	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}

	
} 
