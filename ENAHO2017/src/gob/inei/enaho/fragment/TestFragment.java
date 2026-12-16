package gob.inei.enaho.fragment;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.ui.GPSDialog;
import gob.inei.dnce.interfaces.IGPSDialog;
import gob.inei.dnce.util.CapturadorGPS;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho2027.R;

import java.util.Map;

import android.view.View;
import android.widget.LinearLayout;

public class TestFragment 
extends FragmentFormEnaho 
implements IGPSDialog
{
	
	CapturadorGPS tracker;
	
	@Override
	protected void buildFields() throws Exception {
		tracker = new CapturadorGPS(getActivity());
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		ButtonComponent btn = EnahoUtil.getButtonComponent(getActivity(), altoComponente, R.string.aceptar);
		contenedor.addView(createQuestionSection(btn));
		btn.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
              android.support.v4.app.FragmentManager fm = TestFragment.this.getFragmentManager();
              GPSDialog gps = GPSDialog.newInstance(TestFragment.this, tracker).estilo(gob.inei.dnce.R.style.btnStyleHeaderGreen).estiloBoton(gob.inei.dnce.R.style.btnStyleButtonGreen)
                                             .property(IGPSDialog.ACCURACY).property(IGPSDialog.BEARING);
              gps.setAncho(MATCH_PARENT);
              gps.show(fm, "gpsDialog");

			}
		});
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		// TODO Auto-generated method stub
		
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return false;
	}

	@Override
	public String getTitulo() {
		return null;
	}


	@Override
	public FragmentForm getForm() {
		return this;
	}

	@Override
	public void postShow(Map<String, String> properties) {
		
	}

	@Override
	public boolean grabarSinValidar() {
		// TODO Auto-generated method stub
		return false;
	}			
	
}
