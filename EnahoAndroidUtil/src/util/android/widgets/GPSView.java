package util.android.widgets;

import util.android.form.respuesta.EditTextInput2;
import util.android.gps.LocationUtil;
import util.android.gps.SeteadorCoordenadas;

import com.androidutil.R;

import android.content.Context;
import android.location.Location;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

public class GPSView 
extends AbstractView2<EditTextInput2,GPSView>
{
	private static final String MISSING = "-99.9999999";
	
	public GPSView(Context context, AttributeSet attrs) {
		super(context, attrs);
		
		//setEtiqueta("");
	}
	
	@Override
	protected EditTextInput2 crearInput_agregarVistas() {
		
		
		LinearLayout ly = (LinearLayout)View.inflate(getContext(), R.layout.view_gps, null);
		
		EditTextInput2 inTextView2 = new EditTextInput2(
				(EditText)ly.findViewWithTag("latitud"),
				(EditText)ly.findViewWithTag("longitud")
				);
		
		inTextView2.getInput1().getView().setEnabled(false);
		inTextView2.getInput2().getView().setEnabled(false);
		
		inTextView2.getInput1().setMissing(MISSING);
		inTextView2.getInput2().setMissing(MISSING);
		inTextView2.setTituloPreguntaOmision("¿Desea omitir las coordenadas GPS?");
		
		/*
		etLatitud = new TextViewInput();
		etLatitud.getTextView().setEnabled(false);
		//etLatitud.getTextView().setText(MISSING);
		
		etLongitud = new TextViewInput();
		etLongitud.getTextView().setEnabled(false);
		//etLongitud.getTextView().setText(MISSING);
		*/
		
		Button btnCapturar = (Button)View.inflate(getContext(), R.layout.button, null);
		btnCapturar.setText(this.getResources().getString(R.string.capturar_gps));
		
		btnCapturar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				LocationUtil.setCoordenadas(getContext(), new SeteadorCoordenadas() {
					@Override
					public void setear(Location location) {
						String lat = location.getLatitude()+"";
						String lon = location.getLongitude()+"";
						setValor(lat,lon);
					}
				});				
			}
		});
		
		this.getLayoutEtiqueta().addView(btnCapturar);
		this.getLayoutRespuesta().addView(ly);
		
		return inTextView2;
	}

		
	public void setValor(String latitud, String longitud) {
		getInput().getInput1().getView().setText(latitud);
		getInput().getInput2().getView().setText(longitud);
	}

		
	/*
	public void setMissing() {
		String v;
		v = getInput().getInput1().getValor();
		if(v.equals("")) {
			getInput().getInput1().setValor(MISSING);
		}
				
		v = getInput().getInput2().getValor();
		if(v.equals("")) {
			getInput().getInput2().setValor(MISSING);
		}
	}
*/
	

}
