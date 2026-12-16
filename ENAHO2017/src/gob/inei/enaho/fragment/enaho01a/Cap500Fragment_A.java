package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_A 
extends Enaho01AFragment {
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private CAMPOENA01A_CAP_500 cap500;
	private Cap200Entity miembro;
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			miembro = getActivityParent().getMiembro();
			cap500 = enaho01AService.findCap500(getActivityParent().getHogar(), miembro.p201);
			System.out.println("JUCEF1:"+cap500+"/");
			System.out.println("JUCEF2:"+getActivityParent().getHogar().getVivienda().getConglomerado().getCodigo()+"/");
			System.out.println("JUCEF3:"+getActivityParent().getHogar().getVivienda().getCodigo()+"/");
			System.out.println("JUCEF4:"+getActivityParent().getHogar().getCodigoString()+"/");
			System.out.println("JUCEF5:"+miembro.p201+"/");
			
			if(cap500.saltoA545()) {
				//AndroidUtil.mostrarToast(getActivity(), "IR A PREGUNTA 545");
				enaho01AService.limpiar505_544(miembro);
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_11.ordinal());
			}
			else {
				getActivityParent().continuar();
			}
		}
		else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP500_1.ordinal());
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
