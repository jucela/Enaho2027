package util.android.gps;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.widget.Toast;

public class MiLocationManager {

	private static final long ONE_MIN = 1000 * 60;
	private static final long TWO_MIN = ONE_MIN * 2;
	private static final long FIVE_MIN = ONE_MIN * 5;
	private static final long MEASURE_TIME = TWO_MIN;//1000 * 30;
	private static final long POLLING_FREQ = 1000 * 10;
	
	private static final float MIN_LAST_READ_ACCURACY = 500.0f;
	private static final float MIN_DISTANCE = 10.0f;
	
	private final Context context;
	private final LocationManager manager;	
	private LocationListenerImpl listener;
	
	//private final Timer timer = new Timer();	
	@SuppressWarnings("rawtypes")
	private ScheduledFuture listenerScheduled;
	private final ScheduledExecutorService scheduler;
		
	public MiLocationManager(final Context context, LocationManager manager) {
		this.manager = manager;
		this.context = context;
		listener = null;
		
		//scheduler = Executors.newScheduledThreadPool(1);
		scheduler = Executors.newSingleThreadScheduledExecutor();
	}

	public void removerLocationListener() {
		if(listener!=null) {
			manager.removeUpdates(listener);
			listenerScheduled.cancel(true);
		}
	}


	//Registra el listener en los proveedores de locación
	//Determina si la mejor estimación actual es de baja precisión, o fue tomada hace más de 2 minutos
	//Determina si la lectura inicial es "good enough" (suficientemente buena)
	public void registrarLocationListener(final SeteadorCoordenadas seteador) {	
		if(manager==null)
			return ;
		
		//removerLocationListener();
		
		Location mBestReading = bestLastKnownLocation(MIN_LAST_READ_ACCURACY, FIVE_MIN);
								
		if (mBestReading==null || mBestReading.getAccuracy() > MIN_LAST_READ_ACCURACY
				|| mBestReading.getTime() < System.currentTimeMillis() - TWO_MIN) {
			
			//Toast.makeText(context,"registrarLocationListener",Toast.LENGTH_SHORT ).show();
			
			listener = new LocationListenerImpl(context) {
				
				@Override
				public void onMejorCoordenadaCalculada(Location location) {					
					removerLocationListener();
					seteador.setear(location);
				}
			};
			
			//LECTURA INICIAL
			listener.mBestReading = mBestReading;

			// Register for network location updates. Registra listener para proveedor de red
			manager.requestLocationUpdates(
					LocationManager.NETWORK_PROVIDER, POLLING_FREQ, MIN_DISTANCE, listener);

			// Register for GPS location updates. Registra listener para proveedor GPS
			//SecurityException REQUIERE: android.permission.ACCESS_FINE_LOCATION
			manager.requestLocationUpdates(
					LocationManager.GPS_PROVIDER, POLLING_FREQ,	MIN_DISTANCE, listener);
			
			//Toast.makeText(context,"Proveedores registrados",Toast.LENGTH_SHORT ).show();
			
			
			final Handler handler = new Handler();
		     
			//repeticion de la tarea
			//REGISTRANDO LISTENER DE onDetectandoSeñal() cada 10 segundos
			final Runnable tarea1 = new Runnable() {
				public void run() { 					
					handler.post(new Runnable() {						
						@Override
						public void run() {
							listener.onDetectandoSeñal();
						}
					});	
				}
			};
			listenerScheduled = scheduler.scheduleAtFixedRate(tarea1, 0, 10, TimeUnit.SECONDS);
			
			//finalizacion de los listeners
			//programa un ejecutable para desregistrar los listeners después de un periodo fijo
			// Schedule a runnable to unregister location listeners
			scheduler.schedule(new Runnable() {
				@Override
				public void run() {
					handler.post(new Runnable() {						
						@Override
						public void run() {
							int minutos = (int)(MEASURE_TIME/(1000*60));
							Toast.makeText(context,"Medición cancelada. Pasó mas de "+minutos+" minutos.",Toast.LENGTH_SHORT ).show();
							
							//Log.i(TAG, "location updates cancelled");
							removerLocationListener();
						}
					});					
				}
			}, MEASURE_TIME, TimeUnit.MILLISECONDS);
			
			
			
		}
		else {
			Toast.makeText(context,"Asignando Lectura anterior",Toast.LENGTH_SHORT ).show();
			seteador.setear(mBestReading);
		}
		
	}
	
	// Get the last known location from all providers
	// return best reading is as accurate as minAccuracy and
	// was taken no longer then minTime milliseconds ago
	
	// Obtiene la última mejor ubicación conocida de todos los proveedores
	// Devuelve la lectura más exacta que cumpla con ciertos criterios.
	// Si no hay medidas que cumplan los criterios devuelve null.
	/**
	 * 
	 * @param manager
	 * @param minAccuracy Mínima exactitud de la lectura
	 * @param minTime Mínimo tiempo desde la mejor última lectura Si la última lectura he hizo hace más de minTime entonces no vale. 
	 * @return
	 */
	private Location bestLastKnownLocation(float minAccuracy, long minTime) {

		Location bestResult = null;
		float bestAccuracy = Float.MAX_VALUE;
		long bestTime = Long.MIN_VALUE;

		List<String> matchingProviders = manager.getAllProviders();

		for (String provider : matchingProviders) {

			Location location = manager.getLastKnownLocation(provider);

			if (location != null) {

				float accuracy = location.getAccuracy();
				long time = location.getTime();

				if (accuracy < bestAccuracy) {

					bestResult = location;
					bestAccuracy = accuracy;
					bestTime = time;

				}
			}
		}

		// Return best reading or null
		if (bestAccuracy > minAccuracy || bestTime < minTime) {
			return null;
		} else {
			return bestResult;
		}
	}
}
