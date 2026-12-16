package gob.inei.enaho.menu;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

public class Enaho02ActionModeCallback
implements ActionMode.Callback
{
	private final AbstractCuestionarioFragmentActivity activity;	
	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	//private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	public Enaho02ActionModeCallback(AbstractCuestionarioFragmentActivity activity) {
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
		sb.append("ENAHO 02");
		sb.append(" C=");
		sb.append(miembro.conglome);
		sb.append(" V=");
		sb.append(miembro.vivienda);
		sb.append(" H=");
		sb.append(miembro.hogar);
		sb.append(" P=");
		sb.append(miembro.p201);
		
		mode.setTitle(sb.toString());		
		int edad = Integer.parseInt(miembro.p208a);
		
		/*if(miembro.correspondeCap300()) {
			menu.add(0, 1, 1, "Cap2000");//300
			int edad = Integer.parseInt(miembro.p208a);			
			
			if(edad > 5) {
				menu.add(0, 2, 1, "Cap2100");//Cap300-Internet
			}	
		}*/
		
		Cap2000Entity cap2000 = enaho02Service.findCap2000Entity(miembro);
		
		if(edad >= 14) {  // @OBSERVACION P529 y ENAHO02-No se puede ingresar.docx  marisol dixit!
			menu.add(0, 1, 1, "Cap2000");
			if(cap2000!=null) {
				String s20001a = cap2000.p20001a == null ? "" : cap2000.p20001a;
				String s20001b = cap2000.p20001b == null ? "" : cap2000.p20001b;
				String s20001c = cap2000.p20001c == null ? "" : cap2000.p20001c;
				if(s20001a.equals("1")){ 
				menu.add(0, 2, 1, "Cap2100");
				menu.add(0, 3, 1, "Cap2200");
				}
				if(s20001c.equals("3")){ 
				menu.add(0, 4, 1, "Cap2300");
				
				}
				if(s20001a.equals("1") || s20001c.equals("3")){ 
				menu.add(0, 5, 1, "Cap2400");
				}
				if(s20001b.equals("2")){ 
				menu.add(0, 6, 1, "Cap2500");
				menu.add(0, 7, 1, "Cap2600");
				menu.add(0, 8, 1, "Cap2700");
				}				
				menu.add(0, 9, 1, "Cap2800A");
				menu.add(0, 10, 1, "Cap2800B");
			}
			
			
		}
		/*if(enaho01AService.corresponde300A(miembro))
			menu.add(0, 3, 1, "Cap2200");//Cap300A
		
		if(miembro.correspondeCap400())
			menu.add(0, 4, 1, "Cap2300");//Cap400
		
		if(miembro.correspondeCap500()) {
			SubMenu m500 = menu.addSubMenu(0, 5, 1, "Cap2400");//Cap500
			m500.add(1, 1, 1, "Cap2400");//Cap500
			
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
			 		activity.nextFragment(FragmentoEnaho.CAP2000_1.ordinal());
					break;
			 	case 2:
			 		activity.nextFragment(FragmentoEnaho.CAP2100_1.ordinal());
			 		break;
			 	case 3:
			 		activity.nextFragment(FragmentoEnaho.CAP2200_1.ordinal());
			 		break;
			 	case 4:
			 		activity.nextFragment(FragmentoEnaho.CAP2300_1.ordinal());
			 		break;
			 	case 5:
			 		activity.nextFragment(FragmentoEnaho.CAP2400_1.ordinal());
					break;
			 	case 6:
			 		activity.nextFragment(FragmentoEnaho.CAP2500_1.ordinal());
			 		break;
			 	case 7:
			 		activity.nextFragment(FragmentoEnaho.CAP2600_1.ordinal());
			 		break;
			 	case 8:
			 		activity.nextFragment(FragmentoEnaho.CAP2700_1.ordinal());
			 		break;
			 	case 9:
			 		activity.nextFragment(FragmentoEnaho.CAP2800_A.ordinal());
			 		break;
			 	case 10:
			 		activity.nextFragment(FragmentoEnaho.CAP2800_B.ordinal());	
			 		break;
		         default:
		             return false;
			 }
		}
		if(item.getSubMenu()==null)
			mode.finish();
		return true;
	}
}