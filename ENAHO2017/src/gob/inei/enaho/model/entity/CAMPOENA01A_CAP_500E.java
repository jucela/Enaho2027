package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.io.Serializable;
import java.math.BigDecimal;

public class CAMPOENA01A_CAP_500E extends EntityWithoutID 
implements Serializable, Item{ 
    private static final long serialVersionUID = 1L; 
    
    public String  conglome=null; 
    public String  vivienda=null; 
    public String  hogar=null; 
    public String  codperso=null; 
    public String  p560n=null; 
    public String  p560=null; 
    public String  p560a1=null; 
    public String  p560a=null; 
    public String  p560c=null; 
    public BigDecimal p560d=null; 
    public String  p560e=null; 
    public String  p560f1=null; 
    public String  p560f2=null; 
    public String  completo;
    public String  usuariodig;
	public String  fechadig;
	public String  usuariomod;	 
	public String  fechamod;
//	public String usucre;
//	public String feccre;
//	public String usureg;
//	public String fecreg;
//	public String fecenv;
	public BigDecimal visita;
    public CAMPOENA01A_CAP_500E() {}
    
	@Override
	public String getCodigo() {
		return p560n;
	}
	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p560;
	}

	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}

} 
