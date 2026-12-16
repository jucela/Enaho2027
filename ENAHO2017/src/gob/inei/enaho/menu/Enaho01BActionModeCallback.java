package gob.inei.enaho.menu;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

public class Enaho01BActionModeCallback 
implements ActionMode.Callback
{
	private final AbstractCuestionarioFragmentActivity activity;	
	//private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	public Enaho01BActionModeCallback(AbstractCuestionarioFragmentActivity activity) {
		this.activity = activity;
	}
	
	@Override
	public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
		// TODO Auto-generated method stub
		return false;
	}
	
	@Override
	public void onDestroyActionMode(ActionMode mode) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public boolean onCreateActionMode(ActionMode mode, Menu menu) {
		
		CuestionarioFragmentActivity ca = (CuestionarioFragmentActivity) activity;
		Cap200Entity miembro = ca.getMiembro();
		
		StringBuilder sb = new StringBuilder();
		sb.append("ENAHO 01B");
		sb.append(" C=");
		sb.append(miembro.conglome);
		sb.append(" V=");
		sb.append(miembro.vivienda);
		sb.append(" H=");
		sb.append(miembro.hogar);
		sb.append(" P=");
		sb.append(miembro.p201);
		
		mode.setTitle(sb.toString());		
		
		menu.add(0, 1, 1, "Gobernabilidad");
		menu.add(0, 2, 1, "Democracia");
		menu.add(0, 3, 1, "Discriminacion");
		menu.add(0, 4, 1, "Corrupción");
				
				
		/*if(enaho01AService.corresponde300A(miembro))
			menu.add(0, 3, 1, "Cap300A");
		
		if(miembro.correspondeCap400())
			menu.add(0, 4, 1, "Cap400");
		
		if(miembro.correspondeCap500()) {
			SubMenu m500 = menu.addSubMenu(0, 5, 1, "Cap500");
			m500.add(1, 1, 1, "Cap500");
			
			CAMPOENA01A_CAP_500 cap =  enaho01AService.findCap500Entity(miembro);
			if(cap!=null) {
				if(cap.corresponde505OcupacionPrincipal())
					m500.add(1, 2, 1, "Cap500-Ocupacion Principal");
				if(cap.corresponde503OcupacionSecundaria())
					m500.add(1, 3, 1, "Cap500-Ocupacion Secundaria");
			}
		}*/

		return true;
	}
	
	@Override
	public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
		int g = item.getGroupId();
		if(g==0) {
			 switch (item.getItemId()) {
			 	case 1:
			 		activity.nextFragment(FragmentoEnaho.GOBERNABILIDAD.ordinal());
					break;			
			 	case 2:
			 		activity.nextFragment(FragmentoEnaho.GOBERNABILIDAD_2.ordinal());
			 		break;			
			 	case 3:
			 		activity.nextFragment(FragmentoEnaho.GOBERNABILIDAD_3.ordinal());
			 		break;			
			 	/*R
			 	case 4:
			 		activity.nextFragment(FragmentoEnaho.CAP400_1.ordinal());
			 		break;			
			 	case 5:
			 		
			 		break;	*/		
		         default:
		             return false;
			 }
		}
		/*else if(g==1) {
			switch (item.getItemId()) {
				case 1:
					activity.nextFragment(FragmentoEnaho.CAP500_1.ordinal());
					break;	
				case 2:
					activity.nextFragment(FragmentoEnaho.CAP500_2.ordinal());
					break;
				case 3:
					activity.nextFragment(FragmentoEnaho.CAP500_3.ordinal());
					break;
			}
		}*/
			
		if(item.getSubMenu()==null)
			mode.finish();
		
		return true;
	}

	
}
