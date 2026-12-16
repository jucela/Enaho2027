package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_D 
extends Enaho01AFragment {
	
	// TODO Agregar declaración de componentes aquí
	Cap200Entity miembro;
	CAMPOENA01A_CAP_500 cap500;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}
		

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			getActivityParent().continuar();
		}
		else {
			miembro = getActivityParent().getMiembro();
			cap500 = enaho01AService.findCap500Entity(miembro);
			
			if(cap500.tieneP516_P518()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_3A.ordinal());
			}
			else{
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_C.ordinal());
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {}
	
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
		return null;
	}
}
