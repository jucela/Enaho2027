package gob.inei.enaho.fragment.enaho01a;

import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroE;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_E 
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
			/*
			 ---------------------------------------------------------------------
			|(E.)                                                                 |  
			|* P507 = 1,2   -> PASE A P530                                        |
			|* P507 = 3,4,6,11 : P511 = 10 -> PASE A P528                            |
			|				  P511 = 12 -> PASE A P556                            |
			| 				  P511 = 10 y/o (1,2,3,4,5,6,7,8,9,11) -> PASE A P523 |
			 ---------------------------------------------------------------------
			 */
			CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
			CuadroE cuadro = cap500.getCuadroE(getActivity());
			
			if(cuadro!=null) {
	//			getActivityParent().setCuadroE(cuadro);
				
				switch(cuadro) {
				case P530:
					enaho01AService.limpiar523_529(miembro);					
					getActivityParent().nextFragment(FragmentoEnaho.CAP500_5A.ordinal());
					return false;
				case P528:
					enaho01AService.limpiar523_524(miembro);
				case P523:	//SE DESCOMENTO
					getActivityParent().continuar();//SE DESCOMENTO
					break;//SE DESCOMENTO
				case P556:
					enaho01AService.limpiar523_555(miembro);
					getActivityParent().nextFragment(FragmentoEnaho.CAP500_13A.ordinal());
					break;
				default:
					break;
				}
			}
			else {
				getActivityParent().continuar();
			}
		}
		else {
			//getActivityParent().nextFragment(FragmentoEnaho.CAP500_4A.ordinal());
			getActivityParent().retroceder();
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
