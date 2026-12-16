package gob.inei.enaho.menu;

import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

public class Enaho01AActionModeCallback 
implements ActionMode.Callback
{
	private final AbstractCuestionarioFragmentActivity activity;	
	//private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	public Enaho01AActionModeCallback(AbstractCuestionarioFragmentActivity activity) {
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
		try {
			CuestionarioFragmentActivity ca = (CuestionarioFragmentActivity) activity;
			Cap200Entity miembro = ca.getMiembro();
			
			StringBuilder sb = new StringBuilder();
			sb.append("ENAHO 01A");
			sb.append(" C=");
			sb.append(miembro.conglome);
			sb.append(" V=");
			sb.append(miembro.vivienda);
			sb.append(" H=");
			sb.append(miembro.hogar);
			sb.append(" P=");
			sb.append(miembro.p201);
			
			mode.setTitle(sb.toString());		
						
			if(miembro.correspondeCap300()) {
				menu.add(0, 1, 1, "Cap300");
				if(!EnahoUtil.aplicarSubsistemaReentrevista(activity)) {
					if(miembro.correspondeCap300Internet()) {
						menu.add(0, 2, 1, "Cap300-Internet");
					}
				}
			}
			
			if(!EnahoUtil.aplicarSubsistemaReentrevista(activity)) {
				if(enaho01AService.corresponde300A(miembro))
					menu.add(0, 3, 1, "Cap300A");
			}
			
			if(miembro.correspondeCap400()) {
				menu.add(0, 4, 1, "Cap400");
				if(!EnahoUtil.aplicarSubsistemaReentrevista(activity)) {
					menu.add(0, 4, 2, "Cap400-P88");
				}
			}
			
			if(miembro.correspondeCap500()) {
				menu.add(0, 5, 1, "Cap500");
				/*
				
				SubMenu m500 = menu.addSubMenu(0, 5, 1, "Cap500");
								
				m500.add(1, 1, 1, "Cap500");
				SubMenu m500Principal;
				SubMenu m500Secundario;
				SubMenu m500Desocupado;
				CAMPOENA01A_CAP_500 cap =  enaho01AService.findCap500Entity(miembro);*/
				/*if(cap!=null) {
					
					m500.add(2,1,1,"501 - 504");
					m500.add(2,2,2,"505 - 513A");
					m500.add(2,3,3,"514 - 515");
					m500.add(2,4,4,"516 - 518");
					m500.add(2,5,1,"519 - 521B");
					m500.add(2,6,1,"521C - 521D");
					m500.add(2,7,1,"523 - 529");
					m500.add(2,8,1,"530 - 536");
					m500.add(2,8,1,"537");
					m500.add(2,8,1,"538 - 540");
					m500.add(2,8,1,"541 - 543");
					m500.add(2,8,1,"544");
					m500.add(2,8,1,"545 - 551");
					m500.add(2,8,1,"552 - 555");
					m500.add(2,8,1,"556");
					m500.add(2,8,1,"557");
					m500.add(2,8,1,"558");
					m500.add(2,8,1,"558A - 558D1");
					m500.add(2,8,1,"558E 558G");
					m500.add(2,8,1,"558H");
					m500.add(2,8,1,"559");
					m500.add(2,8,1,"560");
					
					if(cap.corresponde505OcupacionPrincipal()) {
						//m500Principal = m500.addSubMenu(1, 2, 1, "Cap500-Ocupacion Principal");
						//m500Principal.add(2,1,1,"501 - 504");
						//m500Principal.add(2,2,2,"505 - 513A");
						//m500Principal.add(2,3,3,"514 - 515");
						//m500Principal.add(2,4,4,"516 - 518");						
												
					}
					if(cap.corresponde503OcupacionSecundaria()) {
						//m500Secundario = m500.addSubMenu(1, 3, 1, "Cap500-Ocupacion Secundaria");
						//m500Secundario.add(2,5,1,"501 - 504");
						//m500Secundario.add(2,6,1,"505 - 513A");
						//m500Secundario.add(2,7,1,"514 - 515");
						//m500Secundario.add(2,8,1,"516 - 518");						
					}
					if(enaho01AService.correspondeInclusionFinanciera(miembro)) {
						//m500.addSubMenu(1, 9, 1, "Cap500-Inclusión Financiera");
					}
				} */
			}
			
			//menu.add(0, 6, 1, "Fin");
		
		} catch (Exception e) {
			activity.manejarExcepcion(e);
		}

		return true;
	}
	
	@Override
	public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
		int g = item.getGroupId();
		
		if(g==0) {
			 switch (item.getItemId()) {
			 	case 1:
			 		activity.nextFragment(FragmentoEnaho.CAP300_1.ordinal());
					break;			
			 	case 2:
			 		activity.nextFragment(FragmentoEnaho.CAP300_4.ordinal());
			 		break;			
			 	case 3:
			 		activity.nextFragment(FragmentoEnaho.CAP300A_1.ordinal());
			 		break;			
			 	case 4:
			 		if(item.getOrder()==1) {
				 		activity.nextFragment(FragmentoEnaho.CAP400_1.ordinal());
				 		break;			
			 		}
			 		else if(item.getOrder()==2) {
			 			activity.nextFragment(FragmentoEnaho.CAP400_7.ordinal());
				 		break;
			 		}
			 	case 5:
			 		CuestionarioFragmentActivity a =  (CuestionarioFragmentActivity)activity;
			 		a.abrirPagina(a);
			 		break;
//			 	case 6:
//			 		activity.nextFragment(FragmentoEnaho.C01A_FIN.ordinal());
//			 		break;	
		        default:
		             return false;
			 }
		}
		else if(g==1) {
			switch (item.getItemId()) {
				case 1:
					//activity.nextFragment(FragmentoEnaho.CAP500_1.ordinal());
					break;	
				case 2:
					//activity.nextFragment(FragmentoEnaho.CAP500_2.ordinal());
					break;
				case 3:
					//activity.nextFragment(FragmentoEnaho.CAP500_3.ordinal());
					break;
				case 9:
					//activity.nextFragment(FragmentoEnaho.CAP500_17.ordinal());
					break;
			}
		}
			
		if(item.getSubMenu()==null)
			mode.finish();
		
		return true;
	}

	
}
