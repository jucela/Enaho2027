package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.CapturadorGPS;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho2027.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.widget.Toast;

public class LatitudLongitudEnaho 
extends GridComponentEnaho
{

	public static final String MISSING = "-99.9999999";
	private final CapturadorGPS tracker;
	private final TextField txtLatitud;
	private final TextField txtLongitud;
	
	private LatitudLongitudListener listener;
	//private View.OnClickListener onCapturarCoordenadasNoMissingListener;	
	
	 public LatitudLongitudEnaho(Context context, AttributeSet attrs) {
	    this(context);
	 }
	
	@SuppressWarnings("deprecation")
	public LatitudLongitudEnaho(Context context) {
		super(context, 2);
		
		tracker = new CapturadorGPS(context);
		
		int alto = 54;
		int ancho1 = 150;
		int ancho2 = 250;
		
		this.agregarLabelComponent(R.string.latitud, alto, ancho1);
		txtLatitud = this.agregarTextField(alto,ancho2).readOnly();
		
		this.agregarLabelComponent(R.string.longitud, alto, ancho1);
		txtLongitud = this.agregarTextField(alto, ancho2).readOnly();
		
		ButtonComponent btnGPS = EnahoUtil.getButtonComponent(context,alto,R.string.btn_gps);
		
		btnGPS.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				try {
					capturarGPS();
				} catch (Exception e) {
					manejarExcepcion(e);
				}
			}
		});
		
		this.addComponent(btnGPS,2);
		
		this.buildTable();
	}
	
	private void manejarExcepcion(Exception e) {
		String mensaje = "ERROR: "+e.toString();
		
		Toast toast = Toast.makeText(getContext(),mensaje,Toast.LENGTH_LONG);
		toast.setGravity(Gravity.CENTER|Gravity.CENTER, 0, 0);
		toast.show();
		
		e.printStackTrace();
	}
	
	private void capturarGPS() throws Exception {
		if (!tracker.canGetLocation()) {
			txtLatitud.setText(MISSING);
			txtLongitud.setText(MISSING);
			//txtGPSALTITUDE.setText("9999999999");
		}
		if (tracker.getLatitude() == 0) {
			txtLatitud.setText(MISSING);
			txtLongitud.setText(MISSING);
			//txtGPSALTITUDE.setText("9999999999");
		} else {//COORDENADAS NO MISSING
						
			/*
			Log.e(getClass().getSimpleName(),
					"GPS: " + Util.getText(tracker.getLatitude()) + " - "
							+ Util.getText(tracker.getLongitude()));
			boolean existeGPS = getCuestionarioService().existeGPS(
					Util.getText(tracker.getLatitude()),
					Util.getText(tracker.getLongitude()), "9999999999");
			if (existeGPS) {
				ToastMessage.msgBox(getActivity(),
						"Punto GPS ya existente, intente tomar otro",
						ToastMessage.MESSAGE_INFO, ToastMessage.DURATION_SHORT);
				txtGPSLATITUDE.setText("9999999999");
				txtGPSLONGITUDE.setText("9999999999");
				txtGPSALTITUDE.setText("9999999999");
			} else {
				txtGPSLATITUDE.setText(Util.getText(tracker.getLatitude()));
				txtGPSLONGITUDE.setText(Util.getText(tracker.getLongitude()));
				txtGPSALTITUDE.setText(Util.getText(tracker.getAltitude()));
			}
			*/
			
			String latitudPrevia = txtLatitud.getText().toString();
			String longitudPrevia = txtLongitud.getText().toString();
			
			//RAMON
			boolean existenCoordenadasPreviamente = 
					!(latitudPrevia.isEmpty() || latitudPrevia.equals(MISSING)) &&
					!(longitudPrevia.isEmpty() || longitudPrevia.equals(MISSING)) 
					;
			
			String latitud = Util.getText(tracker.getLatitude());			
			txtLatitud.setText(latitud);
			
			String longitud = Util.getText(tracker.getLongitude());
			txtLongitud.setText(longitud);
			
			//RAMON
			if(listener!=null) {	
				//if(!latitud.equals(MISSING) && !longitud.equals(MISSING))
				listener.onSetCoordenadasGPSNoMissing(latitud, longitud, existenCoordenadasPreviamente);
			}
		}
	}

	public TextField getTxtLatitud() {
		return txtLatitud;
	}

	public TextField getTxtLongitud() {
		return txtLongitud;
	}

	public void setListener(LatitudLongitudListener listener) {
		this.listener = listener;
	}

	
	
}