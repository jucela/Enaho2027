package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01A_OBSERVACIONES_PERSONA extends EntityWithoutID implements Serializable, IDetailEntityComponent { 
    private static final long serialVersionUID = 1L; 
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String persona=null; 
    public String modulo=null; 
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
    public CAMPOENA01A_OBSERVACIONES_PERSONA() {}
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
