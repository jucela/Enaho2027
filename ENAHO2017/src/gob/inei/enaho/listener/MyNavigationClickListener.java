package gob.inei.enaho.listener;

import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.listeners.NavigationClickListener;
import gob.inei.enaho2027.activity.CoberturaFragmentActivity;
import gob.inei.enaho2027.activity.CopiaDBFragmentActivity;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.ExportacionFragmentActivity;
import gob.inei.enaho2027.activity.ImportacionFragmentActivity;
import gob.inei.enaho2027.activity.InfoActivity;
import gob.inei.enaho2027.activity.ReemplazoFragmentActivity;
import gob.inei.enaho2027.activity.VerificacionFragmentActivity;
import android.content.Intent;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

public class MyNavigationClickListener extends NavigationClickListener {
	public MasterActivity masterActivity;
	
	public MyNavigationClickListener(MasterActivity activity, int opcionId,
			ListView drawerList, DrawerLayout drawerLayout) {
		super(activity, opcionId, drawerList, drawerLayout);
		masterActivity = activity;
	}
	
	@Override
	public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
		boolean finalizarActividad = true;
		Intent i = null;
		switch (position) {
		case 0:				
			i = new Intent(getActivity(), InfoActivity.class);
			finalizarActividad = false;
			break;
		case 1:				
			i = new Intent(getActivity(), CuestionarioFragmentActivity.class);
			break;
		case 2:
			i = new Intent(getActivity(), CoberturaFragmentActivity.class);
			break;		
		case 3:
			i = new Intent(getActivity(), ExportacionFragmentActivity.class);
			break;	
		case 4:
			getActivity().uploadData();//importacion
			break;		
		case 5:
			getActivity().uploadMarco();//cargar muestra
			break;
		case 6:
			i = new Intent(getActivity(), ReemplazoFragmentActivity.class);
			break;
		case 7:
			getActivity().importarDataCargaCompartida();
			//i = new Intent(getActivity(), ImportacionFragmentActivity.class);
			break;
		case 8:
			i = new Intent(getActivity(), VerificacionFragmentActivity.class);
			break;
		case 9:
			i = new Intent(getActivity(), CopiaDBFragmentActivity.class);
			//copiaDB();
			//mostrarDialog("La Base de datos se copio Correctamente");
			break;	
		default:
			i = null;
			break;
		}		
		if (i == null) {
			return;
		}
		getDrawerList().setItemChecked(position, true);
		getDrawerLayout().closeDrawer(getDrawerList());
		//int j = getOpcionId();
		if (position != getOpcionId()) {
			getActivity().startActivity(i);
			if(finalizarActividad)
				getActivity().finish();
		} else {
			getActivity().nextFragment(0);
		}
	}
		
	
	

}
