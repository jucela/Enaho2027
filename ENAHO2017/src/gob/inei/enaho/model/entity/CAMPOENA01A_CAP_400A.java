package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01A_CAP_400A extends EntityWithoutID 
implements Serializable, Item{ 
    private static final long serialVersionUID = 1L; 
    
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String codperso=null; 
    public String p414n=null;
    public String p414n1=null;
    public String p414=null; 
    public String p4151=null; 
    public String p4152=null; 
    public String p4153=null; 
    public String p4154=null; 
    public String p4155=null; 
    public String p4156=null; 
    public String p4157=null; 
    public String p4158=null; 
    public String p4159=null; 
    public String p41510=null;
    public String p41511=null;
    public BigDecimal p416=null; 
    public String p417=null; 
    public BigDecimal p418=null;
    
    public BigDecimal p4182=null;
    public BigDecimal p4183=null;
    public BigDecimal p4184=null;
    public BigDecimal p4185=null;
    public BigDecimal p4186=null;
    public BigDecimal p4187=null;
    public BigDecimal p4188=null;
    public BigDecimal p41810=null;
    public BigDecimal p41811=null;
    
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
	
    public CAMPOENA01A_CAP_400A() {}
	@Override
	public String getCodigo() {
		return p414n;
	}
	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getValor() {
		// TODO Auto-generated method stub
		return p414;
	}
	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
} 
