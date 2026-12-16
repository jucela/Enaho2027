package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_C 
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
			
			if(cap500.p514.equals("1")) {
				getActivityParent().continuar();	
			}
			else if(cap500.p514.equals("2")) {
				
				if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
					enaho01AService.limpiar516_518(miembro);
					getActivityParent().nextFragment(FragmentoEnaho.CAP500_D.ordinal());					
				}
				else if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
					enaho01AService.limpiar516_518(miembro);
					getActivityParent().nextFragment(FragmentoEnaho.CAP500_D.ordinal());					
				}
				else {
					if(		cap500.p5151.equals("2") 
							&& cap500.p5152.equals("2")
							&& cap500.p5153.equals("2")
							&& cap500.p5154.equals("2")
							&& cap500.p5155.equals("2")
							&& cap500.p5156.equals("2")
							&& cap500.p5157.equals("2")
							&& cap500.p5158.equals("2")
							&& cap500.p5159.equals("2")
							&& cap500.p51510.equals("2")
							&& cap500.p51511.equals("2")
							&& cap500.p51512.equals("2")
						) {
						enaho01AService.limpiar516_518(miembro);
						getActivityParent().nextFragment(FragmentoEnaho.CAP500_D.ordinal());
					}
					else {
						getActivityParent().continuar();
					}	
				}
							
			}
		}
		else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP500_3.ordinal());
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
		return miembro;
	}

	
}
