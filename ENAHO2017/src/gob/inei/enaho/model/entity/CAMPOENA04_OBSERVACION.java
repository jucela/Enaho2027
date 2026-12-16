package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA04_OBSERVACION extends EntityWithoutID implements Serializable{
	
    private static final long serialVersionUID = 1L; 
    
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String codperso=null; 
    public String modulo=null;
    public String activid=null; 
    public String pregunta=null;
    public String ocurrencia=null; 
    public String descripcion=null;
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

} 
