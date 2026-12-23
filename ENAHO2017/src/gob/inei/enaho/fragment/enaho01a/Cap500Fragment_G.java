package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroG;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_G 
extends Enaho01AFragment {
	
	// TODO Agregar declaración de componentes aquí
	
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	private CAMPOENA01A_CAP_500 cap500;
	private Cap200Entity miembro;
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();		
		CAMPOENA01A_CAP_500A cap500A = enaho01AService.findCap500AEntity(miembro);
		CAMPOENA01A_CAP_500B cap500B = enaho01AService.findCap500BEntity(miembro);
		cap500 = enaho01AService.findCap500Entity(miembro);
		
		if(adelantar) {
			/* ANTERIOR
			 ------------------------------------------------------
			|(G.)                                				   |  
			|* P507 <> 8,9,12,13 -> PASE A P556                    |
			|* P507 = 8,9,12,13 :  P513<15  -> PASE A P545A        |
			|                      P513>=15	: P506A = 1,2 -> P545A |
			|						          P506A = 3   -> P556  |
			 ------------------------------------------------------
			 */

			/* NUEVO A PARTIR 02/06/26
			 -----------------------------------------------------------------------
			|(G.)                                                                   |
			|* P507 = 8,9,12,13       -> PASE A P545A                             	|			              		
			|* P507 = 1,2,3,4,5,6,10,11 -> * P504B1 = 1 || P504B1 = Vacio -> PASE A P556  |   					
			|     						 * P504B1 = 2 -> PASE A P545A               |
			 -----------------------------------------------------------------------
			 */
			CuadroG c = cap500.getCuadroG();
			
			if(c==CuadroG.P556) {
				enaho01AService.limpiar545_555(miembro);
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_13A.ordinal());
			}else {
				getActivityParent().continuar();
			}
		}
		else {
			if (cap500B.tieneP552_P555()){
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_12.ordinal());
			}
			
			if(cap500A.tieneP544()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_10.ordinal());
			}
			
			if(cap500A.tieneP541_P543()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_9.ordinal());
			}
			else if(cap500A.tieneP538_P540()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_8.ordinal());
			}
			else if(cap500A.tieneP537()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_7.ordinal());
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
