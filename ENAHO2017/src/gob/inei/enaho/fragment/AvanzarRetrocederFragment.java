package gob.inei.enaho.fragment;


import gob.inei.dnce.components.FragmentFormWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import android.widget.LinearLayout;

public class AvanzarRetrocederFragment 
extends FragmentFormWithoutXML {

	
	@Override
	protected void buildFields() throws Exception {}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {		
		MasterActivity ma = (MasterActivity) getActivity();
		
		int f = ma.getCurPage();
		if(adelantar)			
			ma.nextFragment(f+1);
		else
			ma.nextFragment(f-1);
		return false;
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}


}
