package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01B_A_221 
extends EntityWithoutID 
implements Serializable, Item{ 
    private static final long serialVersionUID = 1L; 
    
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    
    public Integer p221n=null;
    public String p221=null;
    public String p22a1_1=null;
    public String p22a1_2=null;
    public String p22a1_3=null;
    public String p22a1_4=null;
    public String p22a1_5=null;
    public String p22a1_6=null;
    public String p22a1_7=null;
    public String p22a1_8=null;
    public String p22a1_9=null;
    public String p22a1_10=null;
    public String p22a1_11=null;
    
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
	@Override
	public String getCodigo() {
		return p221n+"";
	}
	@Override
	public String getSubCodigo() {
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
		return p221+"";
	}
	
    
} 
