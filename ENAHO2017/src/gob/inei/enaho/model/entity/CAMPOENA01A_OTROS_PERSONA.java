package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01A_OTROS_PERSONA 
extends EntityWithoutID 
implements Serializable, IDetailEntityComponent { 
    private static final long serialVersionUID = 1L; 
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String codperso=null; 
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
    public CAMPOENA01A_OTROS_PERSONA() {}
    
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {
		
	} 
} 
