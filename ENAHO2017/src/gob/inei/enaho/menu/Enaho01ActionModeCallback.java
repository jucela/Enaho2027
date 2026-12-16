package gob.inei.enaho.menu;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.fragment.SeguridadAlimentariaFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

public class Enaho01ActionModeCallback 
implements ActionMode.Callback
{
	private final AbstractCuestionarioFragmentActivity activity;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	public Enaho01ActionModeCallback(AbstractCuestionarioFragmentActivity activity) {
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
		
		//MenuInflater inflater = mode.getMenuInflater();
        //inflater.inflate(R.menu.context_menu, menu);
		
		CuestionarioFragmentActivity ca = (CuestionarioFragmentActivity) activity;
		Hogar h = ca.getHogar();
		
		StringBuilder sb = new StringBuilder();
		sb.append("ENAHO 01");
		sb.append(" C=");
		String conglome = h.getVivienda().getConglomerado().getCodigo();
		sb.append(conglome);
		sb.append(" V=");
		sb.append(h.getVivienda().getCodigo());
		sb.append(" H=");
		sb.append(h.getCodigoString());
		
		mode.setTitle(sb.toString());		
		
		try {		
			if(enaho01Service.isCompletoAperturaHogar(h)) {
				menu.add(0, 1, 1, "Cap100");
			}
		
			if(enaho01Service.isCompletoCap100(h)) {
				menu.add(0, 2, 1, "Cap100-Agua");								
				//menu.add(0, 3, 1, "Cap200");
			}
			
			if(enaho01Service.isCompletoCap100Agua(h)) {
				menu.add(0, 11, 1, "Cap.Mascota");
				menu.add(0, 3, 1, "Cap200");
			}
			
			if(enaho01Service.isCompletoCap200(h) && EnahoUtil.aplicarCap600(ca)) {
				SubMenu cap600 = menu.addSubMenu(0, 4, 1, "CAP600");				
				cap600.add(1, 0, 1, "Cap600");
				
				if(enaho01Service.isCompletoCap600(h)) {
					cap600.add(1, 1, 1, "Cap601");
					cap600.add(1, 14, 1, "Cap601-Recuperación");
				}
				
				cap600.add(1, 2, 1, "Cap602");
				cap600.add(1, 3, 1, "Cap603");
				cap600.add(1, 4, 1, "Cap604");
				cap600.add(1, 5, 1, "Cap605");
				cap600.add(1, 6, 1, "Cap606");
				cap600.add(1, 7, 1, "Cap606D");
				cap600.add(1, 8, 1, "Cap607");
				cap600.add(1, 9, 1, "Cap609");
				cap600.add(1, 10, 1, "Cap610");
				cap600.add(1, 11, 1, "Cap611");
				cap600.add(1, 12, 1, "Cap612");
				cap600.add(1, 13, 1, "Cap612I");
				
				menu.add(0, 5, 1, "Cap700");
				menu.add(0, 6, 1, "Cap700A");
				
				if(EnahoUtil.aplicarCuestionarioCovidReducido(ca, h)) {
//					menu.add(0, 101, 1, "311-312");
//					menu.add(0, 102, 1, "414");					
				}
				else {
					menu.add(0, 7, 1, "Cap800");
					
					if(SeguridadAlimentariaFragment.mostrar(conglome)){
						menu.add(0, 10, 1, "CapInsAlimentaria");
					}
	//				if(Cap900Fragment.mostrar(conglome))
	//					menu.add(0, 8, 1, "Cap900");					
				}
				
				if(EnahoUtil.aplicarCuestionarioMigrante(conglome) && enaho01Service.isCompletoCapMigracion(h))
					menu.add(0, 9, 1, "CapMigración");
				
//				if(EnahoUtil.aplicarCuestionarioCovid(ca, h)) {
//					menu.add(0, 103, 1, "Teléfonos");
//				}
			}
			
		} catch (Exception e) {
			ca.manejarExcepcion(e);
		}
		
		return true;
	}
	
	@Override
	public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
		int g = item.getGroupId();
		if(g==0) {
			 switch (item.getItemId()) {
			 	case 1:
			 		activity.nextFragment(FragmentoEnaho.CAP100_1.ordinal());
					break;			
				case 2:
					activity.nextFragment(FragmentoEnaho.CAP100_5_AGUA_SEGURA.ordinal());
					break;			
				case 3:
					activity.nextFragment(FragmentoEnaho.CAP200.ordinal());
					break;			
				case 4:
					//activity.nextFragment(FragmentoEnaho.CAP600.ordinal());
					break;
				case 5:
					activity.nextFragment(FragmentoEnaho.CAP700.ordinal());
					break;
				case 6:
					activity.nextFragment(FragmentoEnaho.CAP700A.ordinal());
					break;
				case 7:
					activity.nextFragment(FragmentoEnaho.CAP800.ordinal());
					break;
				case 8:
//					activity.nextFragment(FragmentoEnaho.CAP900.ordinal());
					break;
				case 9:
					//activity.nextFragment(FragmentoEnaho.CAPMIGRACION.ordinal());
					break;	
				case 10:
					activity.nextFragment(FragmentoEnaho.CAP109_4SEG_ALIM.ordinal());
					break;
				case 11:
					activity.nextFragment(FragmentoEnaho.CAP100_5.ordinal());
					break;
				case 101:
					//activity.nextFragment(FragmentoEnaho.CAP300_5.ordinal());
					break;
				case 102:
					//activity.nextFragment(FragmentoEnaho.CAP400_6A.ordinal());	
					break;
//				case 103:
//					activity.nextFragment(FragmentoEnaho.CAP_TELEFONOS.ordinal());	
//					break;	
		        default:
		             return false;
			 }
		}
		else if(g==1) {
			switch (item.getItemId()) {
				case 0:
					activity.nextFragment(FragmentoEnaho.CAP600.ordinal());
					break;			
			 	case 1:
			 		activity.nextFragment(FragmentoEnaho.CAP601.ordinal());
					break;			
				case 2:
					activity.nextFragment(FragmentoEnaho.CAP602.ordinal());
					break;			
				case 3:
					activity.nextFragment(FragmentoEnaho.CAP603.ordinal());
					break;			
				case 4:
					activity.nextFragment(FragmentoEnaho.CAP604.ordinal());
					break;
				case 5:
					activity.nextFragment(FragmentoEnaho.CAP605.ordinal());
					break;
				case 6:
					activity.nextFragment(FragmentoEnaho.CAP606.ordinal());
					break;
				case 7:
					activity.nextFragment(FragmentoEnaho.CAP606D.ordinal());
					break;
				case 8:
					activity.nextFragment(FragmentoEnaho.CAP607.ordinal());
					break;
				case 9:
					activity.nextFragment(FragmentoEnaho.CAP609.ordinal());
					break;
				case 10:
					activity.nextFragment(FragmentoEnaho.CAP610.ordinal());
					break;
				case 11:
					activity.nextFragment(FragmentoEnaho.CAP611.ordinal());
					break;
				case 12:
					activity.nextFragment(FragmentoEnaho.CAP612.ordinal());
					break;
				case 13:
					activity.nextFragment(FragmentoEnaho.CAP612I.ordinal());
					break;
				case 14:
			 		activity.nextFragment(FragmentoEnaho.CAP601_RECUPERACION.ordinal());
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

