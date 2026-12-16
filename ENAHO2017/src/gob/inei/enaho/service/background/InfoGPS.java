package gob.inei.enaho.service.background;

import gob.inei.dnce.util.CapturadorGPS;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.diagnostico.DiagnosticoEstado;
import gob.inei.enaho.diagnostico.DiagnosticoLogger;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Binder;
import android.os.IBinder;
import android.provider.Settings;
import android.provider.Settings.SettingNotFoundException;
import android.telephony.TelephonyManager;
import android.util.Log;
 
public class InfoGPS extends Service {
	
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
		
	private Timer temporizador = new Timer();
	private static final long INTERVALO_ACTUALIZACION = 1000 * 60 * 10; // 10 minutos

//	private static final String MISSING = "-99.9999999";
	public CapturadorGPS tracker ;
	private Integer nrocaptura=0;
//	private Handler handler;
	private String latitud;
	private String longitud;
	private Integer modo;
//	private String conglome;
//	private String vivienda;
//	private String hogar;
//	private Integer visita;
//	private String tipo_visita;
//	private String nombre_fragmento;
	private CuestionarioFragmentActivity actividad;
	private SensorManager mSensorManager;
//	private Sensor mTemperature;
	
	private IBinder myBinder = new LocalBinder();
		
	public InfoGPS() {
		
	}
	
	@Override
	public int onStartCommand(Intent intent, int flags, int startId) {			
//		conglome = actividad.getConglomeGps(); 
//		vivienda = actividad.getVisitaGps();  
//		hogar = actividad.getHogarGps();  
//		visita = Integer.parseInt(actividad.getVisitaGps()); 
//		tipo_visita = actividad.getTipo_visitaGps();
//		nombre_fragmento = actividad.getNombreFragmento();		
		nrocaptura = actividad.getNro_captura();
		return super.onStartCommand(intent, flags, startId);
		
	}

	@Override
	public void onCreate() {
		super.onCreate();
		
	}
 
	@Override
	public void onDestroy() {
		pararTracker();
		super.onDestroy();
	}
	
	@Override
	public IBinder onBind(Intent intent) {
	       
	       return myBinder;
	}
 
	private void iniciarTracker() {
		System.out.println("JUCE_IGPS: INICIAR_TRACKER");
		tracker = new CapturadorGPS(this);
		
		try {
			modo =Settings.Secure.getInt(getContentResolver(), Settings.Secure.LOCATION_MODE);
		} catch (SettingNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		temporizador.scheduleAtFixedRate(new TimerTask() {
			public void run() {
				nrocaptura++;
				if(actividad!=null) {
					actividad.setNro_captura(nrocaptura);
					//nombre_fragmento = actividad.getNombreFragmento();				
				}
				
				/*
				try {
					capturarGPS();
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				*/				
				
				Log.d("JUCE_IGPS:Mensaje","test GPS");				
				Log.d("JUCE_IGPS:Mensaje","test modo"+modo);
				Log.d("JUCE_IGPS:Mensaje","test latitud" + latitud);
				Log.d("JUCE_IGPS:Mensaje","test longitud" + longitud);
				DiagnosticoEstado.setPantalla("InfoGPS");
				enahoWebService.invokeGpsUpload(InfoGPS.this);
				
			}
		}, 0, INTERVALO_ACTUALIZACION);
	}
	
	public static Boolean isMockSettingsON(Context context) {
	    if (Settings.Secure.getString(context.getContentResolver(),Settings.Secure.ALLOW_MOCK_LOCATION).equals("0"))
	        return false;
	    else
	        return true;
	}
	
	public Boolean getApStatus() {
		final WifiManager wifiManager = (WifiManager) getSystemService(Context.WIFI_SERVICE);
		int apState = 0;
		try {
			apState = (Integer) wifiManager.getClass().getMethod("getWifiApState").invoke(wifiManager);
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		}		
		if (apState == 13) return true;
		 else return false; 
	}
	

	
	public String getNetworkClassx(Context context) {
	    TelephonyManager mTelephonyManager = (TelephonyManager)
	            context.getSystemService(Context.TELEPHONY_SERVICE);
	    try {
		    int networkType = mTelephonyManager.getNetworkType();
		    switch (networkType) {
		        case TelephonyManager.NETWORK_TYPE_GPRS:
		        	return "G";
		        case TelephonyManager.NETWORK_TYPE_EDGE:
		        	return "E";
		        case TelephonyManager.NETWORK_TYPE_CDMA:
		        case TelephonyManager.NETWORK_TYPE_1xRTT:
		        case TelephonyManager.NETWORK_TYPE_IDEN:
		            return "2G";
		        case TelephonyManager.NETWORK_TYPE_UMTS:
		        case TelephonyManager.NETWORK_TYPE_EVDO_0:
		        case TelephonyManager.NETWORK_TYPE_EVDO_A:
		        case TelephonyManager.NETWORK_TYPE_HSDPA:
		        case TelephonyManager.NETWORK_TYPE_HSUPA:
		        case TelephonyManager.NETWORK_TYPE_HSPA:
		        case TelephonyManager.NETWORK_TYPE_EVDO_B:
		        case TelephonyManager.NETWORK_TYPE_EHRPD:
		        case TelephonyManager.NETWORK_TYPE_HSPAP:
		            return "3G";
		        case TelephonyManager.NETWORK_TYPE_LTE:
		            return "4G";
		        case 20:
		        	return "5G";
		        default:
		            return "Wifi";
		    } 
	    } catch (Exception e) {
	    	return "Sin Señal";
		}	    
	}
	
	public String getNetworkClass(Context context) {
	    ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
	    NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
	    
	    if (activeNetwork == null || !activeNetwork.isConnected()) {
	        return "No Red";
	    }
	    
	    if (activeNetwork.getType() == ConnectivityManager.TYPE_WIFI) {
	        return "Wifi";
	    }
	    
	    if (activeNetwork.getType() == ConnectivityManager.TYPE_MOBILE) {
	        TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
	        int networkType = tm.getNetworkType();
	        switch (networkType) {
	            case TelephonyManager.NETWORK_TYPE_GPRS:
	            case TelephonyManager.NETWORK_TYPE_EDGE:
	                return "2G";
	            case TelephonyManager.NETWORK_TYPE_CDMA:
	            case TelephonyManager.NETWORK_TYPE_1xRTT:
	            case TelephonyManager.NETWORK_TYPE_IDEN:
	                return "2G";
	            case TelephonyManager.NETWORK_TYPE_UMTS:
	            case TelephonyManager.NETWORK_TYPE_EVDO_0:
	            case TelephonyManager.NETWORK_TYPE_EVDO_A:
	            case TelephonyManager.NETWORK_TYPE_HSDPA:
	            case TelephonyManager.NETWORK_TYPE_HSUPA:
	            case TelephonyManager.NETWORK_TYPE_HSPA:
	            case TelephonyManager.NETWORK_TYPE_EVDO_B:
	            case TelephonyManager.NETWORK_TYPE_EHRPD:
	            case TelephonyManager.NETWORK_TYPE_HSPAP:
	                return "3G";
	            case TelephonyManager.NETWORK_TYPE_LTE:
	                return "4G";
	            case 20:  // NETWORK_TYPE_NR (5G)
	                return "5G";
	            default:
	                return "Movil";
	        }
	    }
	    
	    return "Otro";
	}
	
	public Location getLastBestLocation(LocationManager locationManager) {
	    Location locationGPS = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
	    Location locationNet = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);

	    if (locationGPS != null) {
	        Log.d("GPS_MOCK", "GPS LAT=" + locationGPS.getLatitude());
	        Log.d("GPS_MOCK", "GPS LNG=" + locationGPS.getLongitude());
	        Log.d("GPS_MOCK", "GPS TIME=" + locationGPS.getTime());
	        Log.d("GPS_MOCK", "GPS MOCK=" + locationGPS.isFromMockProvider());
	    }

	    if (locationNet != null) {
	        Log.d("GPS_MOCK", "NET LAT=" + locationNet.getLatitude());
	        Log.d("GPS_MOCK", "NET LNG=" + locationNet.getLongitude());
	        Log.d("GPS_MOCK", "NET TIME=" + locationNet.getTime());
	        Log.d("GPS_MOCK", "NET MOCK=" + locationNet.isFromMockProvider());
	    }
	    
	    long GPSLocationTime = 0;
	    if (null != locationGPS) { GPSLocationTime = locationGPS.getTime(); }

	    long NetLocationTime = 0;

	    if (null != locationNet) {
	        NetLocationTime = locationNet.getTime();
	    }

	    if ( 0 < GPSLocationTime - NetLocationTime ) {
	    	Log.d("GPS_MOCK", "RETORNA GPS");
	        return locationGPS;
	    }
	    else {
	    	Log.d("GPS_MOCK", "RETORNA NETWORK");
	        return locationNet;
	    }
	}
	
	public float getBatteryLevel() {
	    Intent batteryIntent = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
	    int level = batteryIntent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
	    int scale = batteryIntent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);

	    // Error checking that probably isn't needed but I added just in case.
	    if(level == -1 || scale == -1) {
	        return -1;
	    }

	    return ((float)level / (float)scale) * 100.0f; 
	}
	
	public String getTempBattery() {
	    Intent batteryIntent = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
	    int level = batteryIntent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1);
	    float tempTwo = ((float) level) / 10;
	    return ""+tempTwo; 
	}
	
	public String getTempSystem() {
		mSensorManager = (SensorManager)getSystemService(SENSOR_SERVICE);
		//mTemperature= mSensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
	    //return mTemperature.toString();
		List<Sensor> sensors = mSensorManager.getSensorList(Sensor.TYPE_ALL);
	    for (Sensor sensor : sensors) {
	        Log.d("sensor","Sensor: " + sensor.getName() + "\n");
	    }
	    return "";
	}
	
	
 /*
	private void capturarGPS() throws Exception {	
//		if  (!tracker.isGPSEnabled()) {
//			latitud = "-1";
//			longitud = "-1";
//		} else { 
			if (!tracker.canGetLocation()) {
				//-1 apagado
				latitud = MISSING;
				longitud = MISSING;
				//txtGPSALTITUDE.setText("9999999999");
			}
			else if (tracker.getLatitude() == 0) {
				//0 no encontro el numero de satelites adecuado
				latitud = MISSING;
				longitud = MISSING;
				//txtGPSALTITUDE.setText("9999999999");
			} else {//COORDENADAS NO MISSING
				latitud = Util.getText(tracker.getLatitude());			
				longitud = Util.getText(tracker.getLongitude());
				//RAMON
			}
		//}
	}
	*/
	
	private void pararTracker() {
		if (temporizador != null)
			temporizador.cancel();
	}

	
	public class LocalBinder extends Binder {
        public InfoGPS getService() {
            return InfoGPS.this;
        }
    }
	

	public void setData(CuestionarioFragmentActivity actividad) {
		this.actividad = actividad;
		System.out.println("JUCE_IGPS: SETDATA");
		iniciarTracker();
		
	}

}