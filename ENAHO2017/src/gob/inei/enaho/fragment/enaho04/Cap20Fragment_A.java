package gob.inei.enaho.fragment.enaho04;


import android.widget.LinearLayout;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.activity.FragmentoEnaho;

public class Cap20Fragment_A 
extends Enaho04Fragment {
		
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	private CAMPOENA04_CAP_1 cap1; 
	private Cap200Entity miembro;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 20";
	}
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			miembro = getActivityParent().getMiembro();
			cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ);
			
			String c13a = cap1.e13a == null ? "" : cap1.e13a;
			String c13b = cap1.e13b == null ? "" : cap1.e13b;
			String c13c = cap1.e13c == null ? "" : cap1.e13c;
			String c8a = cap1.e8a == null ? "" : cap1.e8a;
			
			int n8a = 0;
			
			if(!c8a.isEmpty()) {
				n8a = Integer.parseInt(c8a);			
			}
			
			if(n8a <= 1) {
			enaho04Service.eliminarCap50Modulo24(cap1);
			}
			
			if(!c13a.equals("1")) {
				if(c13b.equals("2")) {
					getActivityParent().nextFragment(FragmentoEnaho.CAP30_1.ordinal());				
				}		
				else if(c13c.equals("3")) {
					getActivityParent().nextFragment(FragmentoEnaho.CAP40_1.ordinal());				
				}	
				else {
					getActivityParent().nextFragment(FragmentoEnaho.CAP50_1.ordinal());				
				}						
			}
			else {
				getActivityParent().continuar();			
			}		
		}
		else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP10_1A2.ordinal());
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
