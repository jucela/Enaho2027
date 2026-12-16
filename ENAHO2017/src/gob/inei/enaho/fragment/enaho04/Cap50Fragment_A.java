package gob.inei.enaho.fragment.enaho04;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap50Fragment_A 
extends Enaho04Fragment {
	
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	private CAMPOENA04_CAP_1 cap1; 
	private Cap200Entity miembro;
	String c13a;
	String c13b;
	String c13c;
	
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
		
		c13a = cap1.e13a == null ? "" : cap1.e13a;
		c13b = cap1.e13b == null ? "" : cap1.e13b;
		c13c = cap1.e13c == null ? "" : cap1.e13c;
		
		if(adelantar) {
			/*if(!c13c.equals("3")) {		
				getActivityParent().nextFragment(FragmentoEnaho.CAP50_1.ordinal());				
			}
			else {*/
				getActivityParent().continuar();			
		   //	}
		}
		else {
			if(c13c.equals("3")) {
				String tv = cap1.e20ggt;
				if(tv == null || tv.equals("") )
					getActivityParent().nextFragment(FragmentoEnaho.CAP40_1.ordinal());
				else
					getActivityParent().nextFragment(FragmentoEnaho.CAP40_3.ordinal());
			}		
			else if(c13b.equals("2")) {
				String tv = cap1.e17ggt;
				if(tv == null || tv.equals("") )
					getActivityParent().nextFragment(FragmentoEnaho.CAP30_1.ordinal());
				else
					getActivityParent().nextFragment(FragmentoEnaho.CAP30_3.ordinal());
			}
			else if(c13a.equals("1")) {
				String tv = cap1.e14ggt;
				if(tv == null || tv.equals("") )
					getActivityParent().nextFragment(FragmentoEnaho.CAP20_1.ordinal());
				else
					getActivityParent().nextFragment(FragmentoEnaho.CAP20_3.ordinal());
			}
			else { 
				getActivityParent().nextFragment(FragmentoEnaho.CAP10_1A2.ordinal());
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
