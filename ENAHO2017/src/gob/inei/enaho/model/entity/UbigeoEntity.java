package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class UbigeoEntity extends EntityWithoutID
implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String ubigeo = null;
	public String ccdd = null;
	public String ccpp = null;
	public String ccdi = null;
	public String departamento = null;
	public String provincia = null;
	public String distrito = null;

	public UbigeoEntity() {
	}

	@Override
	public String toString() {
		if (ccpp == null && ccdi == null) {
			return ccdd != null ? ccdd + " - " + departamento : departamento;
		} else if (ccdi == null) {
			return ccpp != null ? ccpp + " - " + provincia : provincia;
		} else {
			return ccdi != null ? ccdi + " - " + distrito : distrito;
		}
	}
	
	public boolean isIndefinido() {
		return ccdd==null && ccpp==null && ccdi==null;
	}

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
