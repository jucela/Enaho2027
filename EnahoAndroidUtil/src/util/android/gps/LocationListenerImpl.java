package util.android.gps;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.widget.Toast;

//http://www.elandroidelibre.com/2010/08/aprendiendo-android-v-inicializacion-a-la-api-del-gps.html
public abstract class LocationListenerImpl 
implements LocationListener
{	
	private final Context context;
	
	private static final float MIN_ACCURACY = 25.0f;
	
	int onLocationChanged = 0;
	boolean activado = true;
	
	// Current best location estimate
	protected Location mBestReading;

	public LocationListenerImpl(Context context) {
		super();
		this.context = context;	
	}
	
	
	@Override
	public void onLocationChanged(Location location) {	
		onLocationChanged++;
		
		//Determina si la nueva ubicación es mejor que la mejor estimación actual
		if (mBestReading==null
				|| location.getAccuracy() < mBestReading.getAccuracy()) {//si location es mejor que mBestReading
			
			Toast.makeText(context,"Calculando coordenada",Toast.LENGTH_SHORT ).show();

			//Actualiza la mejor estimación
			mBestReading = location;

			//Actualiza la pantalla
			//updateDisplay(location);		
						
			//si la precisión es menor que la mínima precisión, se considera a la ubicación actual suficientemente buena. Entonces anula el registro del oyente, porque ya no es necesario seguir escuchando nuevas ubicaciones
			if (mBestReading.getAccuracy() < MIN_ACCURACY) {			
				//manager.removeUpdates(this);					
				//Toast.makeText(context,"Coordenadas CALCULADAS",Toast.LENGTH_SHORT ).show();				
				onMejorCoordenadaCalculada(mBestReading);
			}
		}
	}
	
	public abstract void onMejorCoordenadaCalculada(Location location);
	
	public void onDetectandoSeñal() {
		if(onLocationChanged==0 && activado) {
			Toast.makeText(context,"Buscando señal GPS ...",Toast.LENGTH_SHORT ).show();
		}
	}
	

	@Override
	public void onStatusChanged(String provider, int status, Bundle extras) {
		//Toast.makeText(context,"onStatusChanged: Provider="+provider+" status="+status,Toast.LENGTH_SHORT ).show();
	}

	@SuppressLint("DefaultLocale")
	@Override
	public void onProviderEnabled(String provider) {
		activado = true;
		Toast.makeText(context,"Herramienta "+provider.toUpperCase()+" activada",Toast.LENGTH_SHORT ).show();
	}

	@SuppressLint("DefaultLocale")
	@Override
	public void onProviderDisabled(String provider) {
		activado = false;
		Toast.makeText(context,"Herramienta "+provider.toUpperCase()+" desactivada",Toast.LENGTH_SHORT ).show();
	}


	

		
}
