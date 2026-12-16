package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroE;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_H 
extends Enaho01AFragment {
	
	// TODO Agregar declaración de componentes aquí
	
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
//	private CAMPOENA01A_CAP_500 cap500;
	private Cap200Entity miembro;
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}

	
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		if(adelantar) {		
			getActivityParent().continuar();
		}
		else {
			CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
			
			if(cap500.getCuadroE(getActivity())==CuadroE.P556)
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_E.ordinal());
			else 
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_12.ordinal());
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
