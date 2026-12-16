package gob.inei.enaho.fragment.enaho04;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap50Fragment_003A 
extends Enaho04Fragment {
	
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	private CAMPOENA04_CAP_1 cap1; 
	private Cap200Entity miembro;
	String c8a;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 50";
	}
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		
		miembro = getActivityParent().getMiembro();
		cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ);
		
		if(adelantar) {
			getActivityParent().continuar();	
			
			/*if(!c13c.equals("3")) {		
				getActivityParent().nextFragment(FragmentoEnaho.CAP50_1.ordinal());				
			}
			else {*/
				
		   //	}						
		}
		else {
			c8a = cap1.e8a == null ? "" : cap1.e8a;
			int n8a = 0;
			if(!c8a.isEmpty()) {
			 n8a = Integer.parseInt(c8a);
			}
			
			if(n8a > 1) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP50_2.ordinal());					
			}
			
			else {
				getActivityParent().nextFragment(FragmentoEnaho.CAP50_1.ordinal());	
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}


	@Override	
	public void cargarDatosOrThrow() throws Exception {	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return true;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
