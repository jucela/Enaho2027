package gob.inei.enaho.fragment.enaho01a;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.RegistroImpl;
import android.widget.LinearLayout;

public class Cap500Fragment_D1 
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
		if(adelantar) {
			miembro = getActivityParent().getMiembro();			
			cap500 = enaho01AService.findCap500(getActivityParent().getHogar(), miembro.p201);
			/*
			 -----------------------------------------
			|(D1.)                                    |  
			|* P507 = 8,9,12,13       -> PASE A (G)   |
			|* P507 = 1,2,3,4,6,10,11 -> PASE A P521C |
			 -----------------------------------------
			 */
			if(cap500.recuadroD1paseG()) {
				enaho01AService.limpiar523_544(miembro);
				//FALTA LIMPIAR 521C Y 521C SI PASA A G
				
				RegistroImpl reg = new RegistroImpl();				
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				reg.agregar("COMPLETO", "1");				
				enaho01AService.guardarCap500(reg,true);
				
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_G.ordinal());
			}
			else {
				getActivityParent().continuar();		
			}
		}
		else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP500_4.ordinal());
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
