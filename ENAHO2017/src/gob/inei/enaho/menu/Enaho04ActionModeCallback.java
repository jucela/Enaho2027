package gob.inei.enaho.menu;


import java.util.List;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import rmdl.util.tipodato.estructurado.string.decorator.general.StringDecorator;

public class Enaho04ActionModeCallback 
implements ActionMode.Callback
{
	private final AbstractCuestionarioFragmentActivity activity;	
	//private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	
	public Enaho04ActionModeCallback(AbstractCuestionarioFragmentActivity activity) {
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
		sb.append("ENAHO 04");
		sb.append(" C=");
		sb.append(miembro.conglome);
		sb.append(" V=");
		sb.append(miembro.vivienda);
		sb.append(" H=");
		sb.append(miembro.hogar);
		sb.append(" P=");
		sb.append(miembro.p201);
		
		mode.setTitle(sb.toString());		
				
		CAMPOENA04_CAP_1 cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ); 
		
		menu.add(0, 1, 1, "Cap10");
		if(cap1!=null) {
		
			cap1.e13a = cap1.e13a == null ? "" : cap1.e13a;
			cap1.e13b = cap1.e13b == null ? "" : cap1.e13b;
			cap1.e13c = cap1.e13c == null ? "" : cap1.e13c;
			
		if(cap1.e13a.equals("1")) {
			menu.add(0, 2, 1, "Cap20");			
		}
		
		if(cap1.e13b.equals("2")) {
			menu.add(0, 3, 1, "Cap30");		
		}
		
		if(cap1.e13c.equals("3")) {
			menu.add(0, 4, 1, "Cap40");	
		}
		
		List<CAMPOENA04_CAP_3> cap3 =  enaho04Service.findCap3Entity(miembro,miembro.activ); 
		
		if(cap3!=null && !cap3.isEmpty()) {
			SubMenu cap50 = menu.addSubMenu(0, 5, 1, "Cap50");	
			cap50.add(1, 1, 1, "P23A");
			String s8a = new StringDecorator(cap1.e8a).esVacioONulo() ? "0" : cap1.e8a;
			if(Integer.parseInt(s8a) > 1) {
			cap50.add(1, 2, 1, "P24A");
			}			
			cap50.add(1, 3, 1, "P25");
		}
		}
		return true;
	}
	
	@Override
	public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
		int g = item.getGroupId();
		if(g==0) {
			 switch (item.getItemId()) {
			 	case 1:
			 		activity.nextFragment(FragmentoEnaho.CAP10_1A.ordinal());
					break;	
			 	case 2:
			 		activity.nextFragment(FragmentoEnaho.CAP20_1.ordinal());
					break;
			 	case 3:
			 		activity.nextFragment(FragmentoEnaho.CAP30_1.ordinal());
					break;
			 	case 4:
			 		activity.nextFragment(FragmentoEnaho.CAP40_1.ordinal());
					break;
			 	/*case 2:
			 		activity.nextFragment(FragmentoEnaho.CAP300_4.ordinal());
			 		break;			
			 	case 3:
			 		activity.nextFragment(FragmentoEnaho.CAP300A_1.ordinal());
			 		break;			
			 	case 4:
			 		activity.nextFragment(FragmentoEnaho.CAP400_1.ordinal());
			 		break;			
			 	case 5:
			 		
			 		break;	*/		
		         default:
		             return false;
			 }
		}
		else if(g==1) {
			switch (item.getItemId()) {
				case 1:
					activity.nextFragment(FragmentoEnaho.CAP50_1.ordinal());
					break;	
				case 2:
					activity.nextFragment(FragmentoEnaho.CAP50_2.ordinal());
					break;
				case 3:
					activity.nextFragment(FragmentoEnaho.CAP50_3.ordinal());
					break;
			}
		}
			
		if(item.getSubMenu()==null)
			mode.finish();
		
		return true;
	}

	
}
