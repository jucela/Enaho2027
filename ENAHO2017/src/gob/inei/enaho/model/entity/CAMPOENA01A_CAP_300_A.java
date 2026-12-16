package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01A_CAP_300_A extends EntityWithoutID implements Serializable{ 
    private static final long serialVersionUID = 1L; 
        
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String codperso=null; 
    public String codinfor=null; 
    public String p317=null; 
    public String p318=null; 
    public String p319=null; 
    public String p319a=null; 
    public String p320=null; 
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
    public CAMPOENA01A_CAP_300_A() {} 
} 
