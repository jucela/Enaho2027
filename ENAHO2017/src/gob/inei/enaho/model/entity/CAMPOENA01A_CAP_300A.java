package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.Item;

import java.io.Serializable;
import java.math.BigDecimal;
public class CAMPOENA01A_CAP_300A extends EntityWithoutID implements Serializable, Item{ 
    private static final long serialVersionUID = 1L; 

    public String conglome=null; 
    public String vivienda=null;
    public String hogar=null;
    public String codperso=null;
    public String p311n=null;
    public String p311n1=null;
    public String p311=null;
    public String p311a1=null; 
    public String p311a2=null;
    public String p311a3=null;
    public String p311a4=null;
    public String p311a5=null;
    public String p311a6=null;
    public String p311a7=null;
    public Integer p311b=null;
    public String p311c=null;
    public Integer p311d=null;
    public Integer p311d2=null;
    public Integer p311d3=null;
    public Integer p311d4=null;
    public Integer p311d5=null;
    public Integer p311d6=null;
    public Integer p311d7=null;   
    public Integer p311e=null;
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
    public CAMPOENA01A_CAP_300A() {}
    
    @Override
	public String getCodigo() {
		return p311n;
	}
	@Override
	public String getValor() {
		return p311;
	}		
	@Override
	public String getSubCodigo() {
		return p311n1;
	}

	@Override
	public String getNombre() {
		return null;
	}
    
} 
