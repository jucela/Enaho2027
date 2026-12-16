package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.widget.LinearLayout;

public class Cap500Fragment_F 
extends Enaho01AFragment {
	
	// TODO Agregar declaración de componentes aquí
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	private CAMPOENA01A_CAP_500 cap500;
	private Cap200Entity miembro;
	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}

	/*@Override
	public String getTitulo() {
		return "Fragmento F";
	}*/
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		
		if(adelantar) {
			/*
			 ----------------------------------------------------------
			|(F.)                                					   |  
			|* P517 =  Empty -> PASE A P544 (Solo Activity principal)  |
			|* P507 <> Empty -> PASE A P537							   |
			 ----------------------------------------------------------
			 */
			cap500 = enaho01AService.findCap500Entity(miembro);
			String c514 = cap500.p514 == null ? "" : cap500.p514;
			String c5151 = cap500.p5151 == null ? "" : cap500.p5151;
			String c5152 = cap500.p5152 == null ? "" : cap500.p5152;
			String c5153 = cap500.p5153 == null ? "" : cap500.p5153;
			String c5154 = cap500.p5154 == null ? "" : cap500.p5154;
			String c5155 = cap500.p5155 == null ? "" : cap500.p5155;
			String c5156 = cap500.p5156 == null ? "" : cap500.p5156;
			String c5157 = cap500.p5157 == null ? "" : cap500.p5157;
			String c5158 = cap500.p5158 == null ? "" : cap500.p5158;
			String c5159 = cap500.p5159 == null ? "" : cap500.p5159;
			String c51510 = cap500.p51510 == null ? "" : cap500.p51510;
			String c51511 = cap500.p51511 == null ? "" : cap500.p51511;
			String c51512 = cap500.p51512 == null ? "" : cap500.p51512;
		
			boolean pasarIngresoOcupacionSecundaria = false;
			
			if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
				if(c514.equals("2")) {
					pasarIngresoOcupacionSecundaria = true;
				}
			}
			else {
				if(c514.equals("2")   && (
				   c5151.equals("2")  && 
				   c5152.equals("2")  && 
				   c5153.equals("2")  && 
				   c5154.equals("2")  && 
				   c5155.equals("2")  && 
				   c5156.equals("2")  && 
				   c5157.equals("2")  && 
				   c5158.equals("2")  && 
				   c5159.equals("2")  && 
				   c51510.equals("2") && 
				   c51511.equals("2") && 
				   c51512.equals("2")
				   )){
					pasarIngresoOcupacionSecundaria = true;
				}
			}
			
			if(pasarIngresoOcupacionSecundaria) {
				enaho01AService.limpiar537_543(miembro);
				this.getActivityParent().nextFragment(FragmentoEnaho.CAP500_10.ordinal());
			}
			else {
				getActivityParent().continuar();	
			}
			
		}
		else {
			CAMPOENA01A_CAP_500A cap500A = enaho01AService.findCap500AEntity(miembro);
			
			if(cap500A.p535!=null)
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_6.ordinal());
			else if(cap500A.paseF_desdeP528()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_5.ordinal());
			} else getActivityParent().nextFragment(FragmentoEnaho.CAP500_5.ordinal());
			//getActivityParent().nextFragment(FragmentoEnaho.CAP500_5.ordinal());
		}
		return true;//para que continue con cargarDatosOrThrow()
	}


	@Override	
	public void cargarDatosOrThrow() throws Exception {
		
	}
	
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
