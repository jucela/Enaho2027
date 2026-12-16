package gob.inei.enaho.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.BinaryHttpResponseHandler;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestHandle;
import com.loopj.android.http.RequestParams;
import com.loopj.android.http.SyncHttpClient;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.conn.ssl.SSLSocketFactory;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.background.Importacion;
import gob.inei.enaho.common.App;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.fragment.rutas.MensajesFragment;
import gob.inei.enaho.fragment.rutas.PlanRutaFragment;
import gob.inei.enaho.http.BinaryHttpCallback;
import gob.inei.enaho.http.BinaryHttpResponse;
import gob.inei.enaho.http.ConsultaHoraListener;
import gob.inei.enaho.http.ConsultaInfoListener;
import gob.inei.enaho.http.ConsultaSubidosListener;
import gob.inei.enaho.http.DialogUtil;
import gob.inei.enaho.http.EnahoHttpClient;
import gob.inei.enaho.http.ExportacionListener;
import gob.inei.enaho.http.HttpCallback;
import gob.inei.enaho.http.HttpException;
import gob.inei.enaho.http.HttpParams;
import gob.inei.enaho.http.HttpResponse;
import gob.inei.enaho.http.NetworkUtil;
import gob.inei.enaho.model.domain.info.ConsultaInfo;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.reporte.Archivo;
import gob.inei.enaho.model.domain.reporte.ReporteSubidosListener;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.IncentivoEntity;
import gob.inei.enaho.model.entity.MensajesEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.PlanDeRutaEntity;
import gob.inei.enaho.model.entity.UbicacionUsuario;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.background.InfoGPS;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;


public class EnahoWebService {
		
	/**PRODUCCION*/
	private static final String SERVICE_URL_GPS_UPLOAD         		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/ubicacionGpsUsuario";
	private static final String SERVICE_URL_CONSULTA_INFO             = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/consultaInfo";	
	private static final String SERVICE_URL_CONSULTA_PLAN_RUTA 		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/consultaRuta";
	private static final String SERVICE_URL_GRABAR_RUTA 	   		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/grabarRuta";
	private static final String SERVICE_URL_ACTUALIZAR_RUTA    		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/actualizarRuta";
	private static final String SERVICE_URL_CONSULTA_HORA             = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/consultaHora";
	private static final String SERVICE_URL_CONSULTA_EXPORTACION	  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/consultaSubidos_v2";
	private static final String SERVICE_URL_EXPORTACION       		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/uploadMultiple_v2";	
	private static final String SERVICE_URL_DESCARGA		          = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/descargaBackup_v2";	
	private static final String SERVICE_AGUA                  		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/aguaService";
	
	/**OBJETOS PARA SINCRONIZACION DE SERVICE_URL_GPS_UPLOAD*/
	private static final Object GPS_SYNC_LOCK = new Object();//VISITA
	private static final Object GPS_UPLOAD_LOCK = new Object();//MARCO
	private static boolean gpsUploadEjecutando = false;//MARCO
	
	/*NO USADOS*/
	private static final String SERVICE_URL_DATA_INICIAL_REENTREVISTA = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/descargaDataInicialReentrevista";
	private static final String SERVICE_URL_CONSULTA                  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/consultaMensajes";
	private static final String SERVICE_URL_MENSAJES          		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/mensajes";
	private static final String SERVICE_URL_GRABAR_MENSAJE    		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/grabarRuta";
	private static final String SERVICE_URL_ACTUALIZAR_MENSAJE		  = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/actualizarRuta";
	
	/*MENSAJES*/
	private static final String TITLE_AVISO   		         = "Aviso.";
	private static final String MESSAGE_INFORMATION_INTERNET = "Se produjo un error. Verifique su conexión a Internet o vuelva a intentarlo en unos minutos.";
			
	private ViviendaService viviendaService;	
	private ConfiguracionService configuracionService;
	
	private void setAutorizacion(AsyncHttpClient cliente) throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException, KeyManagementException, UnrecoverableKeyException {
		cliente.setBasicAuth("Admin200786","Admin200786");
		
		//https://stackoverflow.com/questions/11573108/self-signed-certificate-and-loopj-for-android
		KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
        trustStore.load(null, null);
        SSLSocketFactory sf = new MySSLSocketFactory(trustStore);
        //sf.setHostnameVerifier(MySSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);        
        cliente.setSSLSocketFactory(sf);
	}
	
	public void invokeWSUploadFileExportacion1(final Activity activity, RequestParams params) throws Exception{		
		final ProgressDialog prgDialog = new ProgressDialog(activity);
		prgDialog.setMessage("Subiendo Archivo"+" Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);
		prgDialog.setMax(100);
        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        prgDialog.setCancelable(false);
        prgDialog.show();
        AsyncHttpClient client = new AsyncHttpClient();
        setAutorizacion(client);
        //client.setConnectTimeout(120000);
        final int DEFAULT_TIMEOUT = 30 * 1000;
        final int CONECTION_TIMEOUT = 20 * 1000;
        client.setConnectTimeout(CONECTION_TIMEOUT);
        client.setResponseTimeout(DEFAULT_TIMEOUT);
        client.setMaxRetriesAndTimeout(2, 5000);
        
        params.put("modo", AppContext.geModoLogueo(activity).getCodigo());
        params.put("base", AppContext.getSubsistema(activity).ordinal());
        
        params.put("pin", AppContext.getPIN());
        
        JSONObject jo = new JSONObject();
        
        String valor = configuracionService.findValor(Configuracion.INCENTIVO_EXPORTADO);
        if(!"1".equals(valor)) {        	
        	List<IncentivoEntity> lista = viviendaService.findIncentivos();
        	JSONArray ja = new JSONArray();
        	for(IncentivoEntity in: lista) {
        		JSONObject jo1 = new JSONObject();
        		jo1.put("conglome", in.conglome);
        		jo1.put("vivienda", in.vivienda);
        		jo1.put("i1", in.i1);
        		jo1.put("i1a", in.i1a);
        		jo1.put("i2", in.i2);
        		jo1.put("i2_otro", in.i2_otro);
        		jo1.put("i3", in.i3);
        		jo1.put("i3_otro", in.i3_otro);
        		ja.put(jo1);
        	}
        	jo.put("INCENTIVOS", ja);
        }
        params.put("json", jo.toString());
        
        String url = SERVICE_URL_EXPORTACION;  
        Log.e("ENVIO_EXPORTACION_PARAMETROS::", params.toString());    
        client.post(url,params ,new AsyncHttpResponseHandler() {
        	
        	@Override
        	public void onProgress(long bytesWritten, long totalSize) {
        	    long progressPercentage = (long)100*bytesWritten/totalSize;        	    
        	    prgDialog.setProgress((int) progressPercentage);
        	    super.onProgress(bytesWritten, totalSize);
        	}        	
        	
            @Override
            public void onSuccess(int statusCode, Header[] arg1, byte[] arg2) {
           	 prgDialog.hide();
           	 String str = "";
           	 String mensaje = "";
                try {                		 
                	if (arg2 != null) {
						str = new String(arg2, "UTF-8");
						Log.d("json: ","json: "+str);
		          		Log.d("statusCode: ","statusCode: "+statusCode);
		          		JSONObject obj = new JSONObject(str);
		          		mensaje = obj.getString("error_msg");
					}               	 	                 	 	                 	 	
               	 	 	if(statusCode == 200){
               	 	 		AlertDialog alertDialog = dialogoExporta(activity,"Archivos subidos correctamente:",mensaje);
	                    	alertDialog.show();
	                    	configuracionService.guardarValor(Configuracion.INCENTIVO_EXPORTADO,"1");
                        }
                        else{
                            Toast.makeText(activity.getApplicationContext(), "Hubo un error vuelva ha intentarlo en unos instantes", Toast.LENGTH_LONG).show();
                        }                         
                } catch (Exception e) {
                    Toast.makeText(activity.getApplicationContext(), "Hubo un error en el servidor!", Toast.LENGTH_LONG).show();
                    e.printStackTrace(); 
                }
            }
            
            @Override
            public void onFinish() {
            	
            }
            
            @Override
            public void onFailure(int statusCode, Header[] arg1, byte[] arg2,
					Throwable arg3) {
                prgDialog.hide();
                String str = null;
                //HttpResponseException hre = (HttpResponseException) arg3;
                //int statusCodeError = hre.getStatusCode();
                Log.d("status: ","status: "+statusCode);                
                Log.d("error: ","error: "+arg3.toString());
                //Log.d("status error: ","status code: "+statusCodeError);
                
				try {
					if (arg2 != null) {
						str = new String(arg2, "UTF-8");
						Log.d("json: ","json: "+str);
		          		Log.d("statusCode: ","statusCode: "+statusCode);
					}
				} catch (UnsupportedEncodingException e) {
					e.printStackTrace();
				}
          		
                if(statusCode == 404) 
                	Toast.makeText(activity.getApplicationContext(), "Recurso no encontrado", Toast.LENGTH_LONG).show();                
	            else if(statusCode == 500) {
	            	String mensaje = "Error en el Servidor";
	            	if(str!=null && str.contains("No space left on device"))
	            		mensaje += ": Falta espacio de almacenamiento.";
	                Toast.makeText(activity.getApplicationContext(), mensaje, Toast.LENGTH_LONG).show();
	            }
                else {
                	AlertDialog alertDialog = dialogoExporta(activity,"Error","Active la opción de Habilitar datos en la configuración o verifique su señal");
                	alertDialog.show();                    
                }
            }
        });
    }
		
	public void invokeConsultaUploadExportacion1(final ReporteSubidosListener contexto, String usuario) throws Exception{	
		RequestParams params = new RequestParams();	
		params.put("usuario", usuario);
		params.put("modo", AppContext.geModoLogueo(contexto.getActivity()).getCodigo());
        params.put("base", AppContext.getSubsistema(contexto.getActivity()).ordinal());
        
		final ProgressDialog prgDialog = new ProgressDialog(contexto.getActivity());
		prgDialog.setMessage("Consulta archivos subidos al servidor"+" Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);
		prgDialog.setMax(100);
        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        prgDialog.setCancelable(false);
        prgDialog.show();
        AsyncHttpClient client = new AsyncHttpClient();
        setAutorizacion(client);
        String url = SERVICE_URL_CONSULTA_EXPORTACION;
        client.post(url,params ,new JsonHttpResponseHandler() {
        	@SuppressWarnings("unchecked")
			@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {        	
				String listaJson = "";
        		prgDialog.hide();
				if (response != null) {					
					try {
						listaJson = response.getString("error_msg");
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}  
				Type listType = new TypeToken<List<Archivo>>(){}.getType();
				Gson googleJson = new Gson();
				List<Archivo> lista = (List<Archivo>) googleJson.fromJson(listaJson, listType);				
				contexto.abrirDialog(lista);
			}
        	
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {
				prgDialog.hide();
				AlertDialog alertDialog = dialogoExporta(contexto.getActivity(), "aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
				Log.d("ERROR", arg2.toString());				
			}
            
            
        });
   }
	
	public void invokeDownload1(final Activity activity, final String conglomerado, final String viv) throws KeyManagementException, NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, CertificateException, IOException {
		RequestParams params = new RequestParams();
		String usuario = AppContext.getNombreUsuarioLogueado();
		params.put("anho", Configuracion.nANHO+"");
		params.put("conglomerado", conglomerado);
		params.put("vivienda", viv);
		params.put("usuario", usuario);
		params.put("modo", AppContext.geModoLogueo(activity).getCodigo());
        params.put("base", AppContext.getSubsistema(activity).ordinal());
		
		final ProgressDialog prgDialog = new ProgressDialog(activity);
		prgDialog.setMessage("Consultando si tiene permisos,"+" Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);		
        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        prgDialog.setCancelable(false);
        prgDialog.show();
        
        AsyncHttpClient client = new AsyncHttpClient();
                
        setAutorizacion(client);
        //si el internet está muy lento se cancela el pedido, por ello se define tiempos de espera
        //(No me funciona. )
//        final int DEFAULT_TIMEOUT = 5 * 1000;
//        final int CONECTION_TIMEOUT = 5 * 1000;
//        client.setConnectTimeout(CONECTION_TIMEOUT);
//        client.setResponseTimeout(DEFAULT_TIMEOUT);
//        client.setMaxRetriesAndTimeout(2, 5000);
        
        String[] allowedContentTypes = new String[] { "application/zip", "application/octet-stream" };
        String url = SERVICE_URL_DESCARGA;
        //System.out.println(url);
        //System.out.println(params);
        client.post(url,params ,new BinaryHttpResponseHandler(allowedContentTypes) {
			@Override
			public void onFailure(int arg0, Header[] arg1, byte[] arg2, Throwable arg3) {
				prgDialog.hide();
				AlertDialog alertDialog;
				if (arg0 == 403)  
					alertDialog = dialogoExporta(activity,"aviso","No tiene los permisos para realizar esta operacion");
				else 
					alertDialog = dialogoExporta(activity,"aviso","Hubo un error, revise su conexion o intente en unos instantes");				
	        	alertDialog.show();
				Log.d("ERROR", arg3.toString());
			}

			@Override
			public void onSuccess(int arg0, Header[] arg1, byte[] arg2) {
				prgDialog.hide();
				OutputStream f;
				try {
					Log.d("arg1","arg1: "+arg1.toString());
					String rutadir = Configuracion.RUTA_BASE+"backups/"+Configuracion.nANHO+"-"+conglomerado+"-"+viv+".zip";
					f = new FileOutputStream(new File(rutadir));
					f.write(arg2); 
					f.close();
					List<File> fileList = new ArrayList<File>();
					File myFile = new File(rutadir);
					fileList.add(myFile);
					ViviendaEntity vivienda = viviendaService.findVivienda(conglomerado, viv);
					if(myFile.exists()) {
						Log.d("file","existe");
						if (vivienda!=null) viviendaService.eliminarVivienda(activity,vivienda);
						Importacion r = new Importacion(activity, "Importando información. ");
						r.setArchivos(fileList);
						r.setRecargarComboConglomerado(false);
						r.execute();						
					}
					else 
						Log.d("file","no existe");
					
				} catch (FileNotFoundException e) {				
					e.printStackTrace();
				} catch (IOException e) {
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}				
			}
			
			@Override
            public void onFinish() {
            	
            }
            
        });
    }
	
	public void invokeGpsUpload1(InfoGPS serviceGps){	
		System.out.println("JUCE_EWS: INVOQUE_GPS_UPLOAD");

		try {					
			LocationManager locationManager = (LocationManager) serviceGps.getSystemService(Context.LOCATION_SERVICE);				
			Location location = serviceGps.getLastBestLocation(locationManager);
            boolean statusOfGPS = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);	
			
            RequestParams params = new RequestParams();
			final String usuario = AppContext.getNombreUsuarioLogueado();
			String serial = EnahoUtil.getSerial(serviceGps.getBaseContext());
			params.put("usuario", usuario);
			params.put("serial", serial);
			params.put("estado", "");
			params.put("anho", Configuracion.nANHO);					
			params.put("conglomerado", "");
			params.put("vivienda", "");
			params.put("hogar", "");
			params.put("resultado", "");
			params.put("modo", "");
			params.put("bateria", String.valueOf(serviceGps.getBatteryLevel()));					
			params.put("simulado", ""+InfoGPS.isMockSettingsON(serviceGps.getApplicationContext()));					
			params.put("version", App.getInstance().getVersion(serviceGps.getApplicationContext()));					
			params.put("tempBattery", serviceGps.getTempBattery());
			params.put("conexion", serviceGps.getNetworkClass(serviceGps.getApplicationContext()));					
			params.put("hotspot", serviceGps.getApStatus());
			Log.d("hotspot", "hotspot:"+serviceGps.getApStatus());
			
			
    		final RegistroImpl reg = new RegistroImpl();
    		reg.agregar("USUARIO", usuario);
    		reg.agregar("SERIALTABLET",serial );
    		reg.agregar("FECHA",Util.getFechaActualToString());
    		reg.agregar("CONGLOMERADO","");
    		reg.agregar("VIVIENDA","" );
    		reg.agregar("HOGAR","" );
    		reg.agregar("RESULTADO","");
    		reg.agregar("MODO","999");
    		reg.agregar("ANHO",""+Configuracion.nANHO );
    		reg.agregar("BATERIA",String.valueOf(serviceGps.getBatteryLevel()) );
    		reg.agregar("SIMULADO",""+InfoGPS.isMockSettingsON(serviceGps.getApplicationContext()) );
    		reg.agregar("VERSION",""+App.getInstance().getVersion(serviceGps.getApplicationContext()) );
    		reg.agregar("TEMPBATTERY",serviceGps.getTempBattery() );
    		reg.agregar("CONEXION",serviceGps.getNetworkClass(serviceGps.getApplicationContext())+"-Off" );
    		reg.agregar("ESTADO","");
    		reg.agregar("ENVIADO","NO");
    					
						
			if (statusOfGPS) {
				if (location==null) {
					params.put("latitud", "-99.9999999");
					params.put("longitud", "-99.9999999");
		    		reg.agregar("LATITUDGPS","-99.9999999" );
		    		reg.agregar("LONGITUDGPS","-99.9999999" );
					//System.out.println("JUCE_EWS: WS_LAT1:"+location.getLatitude());
					//System.out.println("JUCE_EWS: WS_LONG1:"+location.getLongitude());
				} else {
					params.put("latitud", location.getLatitude());
					params.put("longitud", location.getLongitude());
		    		reg.agregar("LATITUDGPS",""+location.getLatitude() );
		    		reg.agregar("LONGITUDGPS",""+location.getLongitude() );
					//System.out.println("JUCE_EWS: WS_LAT2:"+location.getLatitude());
					//System.out.println("JUCE_EWS: WS_LONG2:"+location.getLongitude());
				}
				
			} else {
				params.put("latitud", "-1");
				params.put("longitud", "-1");
	    		reg.agregar("LATITUDGPS","-1" );
	    		reg.agregar("LONGITUDGPS","-1" );
				System.out.println("JUCE_EWS: WS_LAT:-1");
				System.out.println("JUCE_EWS: WS_LONG:-1");
			}
			params.put("fecha", Util.getFechaActualToString());
			
			
			System.out.println("JUCE_EWS:PARAMETROS->"+params.toString());
			SyncHttpClient client = new SyncHttpClient();			
	        setAutorizacion(client);	
	        	        
	        Log.e("JUCE_EWS:", reg.toString());
	        
	        client.post(SERVICE_URL_GPS_UPLOAD,params ,new JsonHttpResponseHandler() {
	        	@Override
	        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
					if (response != null) {					
						try {
							Log.e("JUCE_EW:ONSUCCES->OK", response.getString("error_msg"));
							System.out.println("JUCE_EWS:SONSUCCES->OK,"+response.getString("error_msg"));
							invokeGpsUploadListPoints(usuario);
						} catch (JSONException e) {
							e.printStackTrace();
						}
					}								
				}
	        	@Override
				public void onFailure(int arg0, Header[] arg1,String responseString, Throwable arg2) {	
					System.out.println("JUCE_EWS:ONFAILURE->STRING-REG:,"+reg.toString());
					viviendaService.saveLocationUser(reg);
                   // APARECE CUANDO ES UN ERROR 500
					Log.e("JUCE_EWS:ONFAILURE->STRING..:", "Status: " + arg0 + ", Resp: " + responseString);	
					System.out.println("JUCE_EWS:ONFAILURE->STRING...,"+responseString);

				}
	        	@Override
				public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {	
					System.out.println("JUCE_EWS:ONFAILURE->JSON-REG:,"+reg.toString());
					viviendaService.saveLocationUser(reg);
                   // APARECE CUANDO HAY NO HAY INTERNET
					Log.e("JUCE_EWS:ONFAILURE->JSON..:", "Status: " + arg0 + ", Resp: " + arg3);	

				}
	            
	        });
			
		//} catch (SQLException e) {
			//e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("JUCE_EWS:CATCH1,"+e);
		}
		        
   }
	
    public void invokeGpsUpload_incompleto1(Activity activity, String estado,String anho,String conglomerado, String vivienda, String hogar, String resultado, String modo) {		
	   System.out.println("JUCE_EWSI: INVOQUE_GPS_UPLOAD_INCOMPLETO");
	   LocationManager locationManager = (LocationManager) activity.getSystemService(Context.LOCATION_SERVICE);
		Criteria criteria = new Criteria();
		String mprovider = locationManager.getBestProvider(criteria, false);
		Location location = locationManager.getLastKnownLocation(mprovider);					
		boolean statusOfGPS = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);		            
		RequestParams params = new RequestParams();
		final RegistroImpl reg = new RegistroImpl();
		final String usuario = AppContext.getNombreUsuarioLogueado();
		String serial = EnahoUtil.getSerial(activity);
		params.put("usuario", usuario);
		params.put("serial", serial);
		params.put("estado", estado);
		params.put("anho", anho);
		params.put("conglomerado", conglomerado);
		params.put("vivienda", vivienda);
		params.put("hogar", hogar);
		params.put("resultado", resultado);
		params.put("modo", modo);
		params.put("bateria", "");
		params.put("simulado", "");
		params.put("version", "");
		params.put("tempBattery", "");
		params.put("conexion", "");
		if (statusOfGPS) {
			if (location==null) {
				params.put("latitud", "-99.9999999");
				params.put("longitud", "-99.9999999");
	    		reg.agregar("LATITUDGPS","-99.9999999");
	    		reg.agregar("LONGITUDGPS","-99.9999999");
			} else {
				params.put("latitud", location.getLatitude());
				params.put("longitud", location.getLongitude());
	    		reg.agregar("LATITUDGPS",""+location.getLatitude() );
	    		reg.agregar("LONGITUDGPS",""+location.getLongitude() );
			}
		} else {
			params.put("latitud", "-1");
			params.put("longitud", "-1");
    		reg.agregar("LATITUDGPS","-1");
    		reg.agregar("LONGITUDGPS","-1");
		}
		params.put("fecha", Util.getFechaActualToString());
		
		System.out.println("JUCE_EWSI:PARAMETROS->"+params.toString());
		
		reg.agregar("USUARIO", usuario);
		reg.agregar("SERIALTABLET",serial );
		reg.agregar("FECHA",Util.getFechaActualToString());		
		reg.agregar("CONGLOMERADO",conglomerado);
		reg.agregar("VIVIENDA",vivienda );
		reg.agregar("HOGAR",hogar);
		reg.agregar("RESULTADO",resultado);
		reg.agregar("MODO","999");
		reg.agregar("ANHO",anho);
		reg.agregar("BATERIA","" );
		reg.agregar("SIMULADO","");
		reg.agregar("VERSION","");
		reg.agregar("TEMPBATTERY","");
		reg.agregar("CONEXION","Off" );
		reg.agregar("ESTADO",""+estado);
		reg.agregar("ENVIADO","NO");
		
		try {
	        AsyncHttpClient client = new AsyncHttpClient();
	        setAutorizacion(client);	
	        client.post(SERVICE_URL_GPS_UPLOAD,params ,new JsonHttpResponseHandler() {
	        	@Override
	        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
					if (response != null) {					
						try {
							Log.d("OK", response.getString("error_msg"));		
							Log.e("JUCE_EWSI:ONSUCCES->OK", response.getString("error_msg"));
							System.out.println("JUCE_EWSI:SONSUCCES->OK,"+response.getString("error_msg"));
							invokeGpsUploadListPoints(usuario);
						} catch (JSONException e) {
							e.printStackTrace();
						}
					}								
				}
	        	@Override
				public void onFailure(int arg0, Header[] arg1,String responseString, Throwable arg2) {	
					System.out.println("JUCE_EWSI:ONFAILURE->STRING-REG:,"+reg.toString());
					viviendaService.saveLocationUser(reg);
                   // APARECE CUANDO ES UN ERROR 500
					Log.e("JUCE_EWSI:ONFAILURE->STRING:", "Status: " + arg0 + ", Resp: " + responseString);	
					System.out.println("JUCE_EWSI:ONFAILURE->STRING,"+responseString);
				}
	        	@Override
				public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {
					System.out.println("JUCE_EWSI:ONFAILURE->JSON-REG:,"+reg.toString());
					viviendaService.saveLocationUser(reg);
					Log.d("ERROR", arg2.toString());
	                   // APARECE CUANDO HAY NO HAY INTERNET
						Log.e("JUCE_EWSI:ONFAILURE->JSON:", "Status: " + arg0 + ", Resp: " + arg3);	
						//System.out.println("JUCE_EWSI:ONFAILURE->JSON,"+arg3.toString());SOLO PARA PRUEBAS,CUANDO ES ARG3 ES NULL SE CAE LA APP Y DICE REPORTAR PROBLEMA
				}
	            
	        });
		}
		catch(Exception ex) {
			ex.printStackTrace();
			System.out.println("JUCE_EWSI:CATCH->,"+ex);
		}
    }

    public void invokeGpsUploadListPoints1(String usuario) {
	    System.out.println("JUCE_EWS:INVOKE_GPS_UPLOAD_LIST_POINTS");
	    try {
	        // 1️ OBTENER LISTA DE PUNTOS NO ENVIADOS
	        List<UbicacionUsuario> listaPuntos = viviendaService.getListPointsNoEnviados(usuario);
	        if (listaPuntos == null || listaPuntos.isEmpty()) {
	            System.out.println("JUCE_EWS: No hay puntos pendientes por enviar.");
	            return;
	        }
	        // 2️ RECORRER LISTA Y ENVIAR CADA PUNTO
	        SyncHttpClient client = new SyncHttpClient();
	        setAutorizacion(client);

	        for (final UbicacionUsuario item : listaPuntos) {
	 		   RequestParams params = new RequestParams();
				params.put("usuario", item.usuario);
				params.put("serial", item.serialtablet);
				params.put("estado", item.estado);
				params.put("anho", item.anho);
				params.put("conglomerado", item.conglomerado);
				params.put("vivienda", item.vivienda);
				params.put("hogar", item.hogar);
				params.put("resultado", item.resultado);
				params.put("modo", item.modo);
				if(item.bateria.length()>6) {params.put("bateria", item.bateria.substring(0,5));}
				else {params.put("bateria", item.bateria);}
				params.put("simulado", item.simulado);
				params.put("version", item.version);
				params.put("tempBattery", item.tempbattery);
				params.put("conexion", item.conexion);
				params.put("latitud", item.latitudgps);
				params.put("longitud", item.longitudgps);
				params.put("fecha", item.fecha);

	            client.post(SERVICE_URL_GPS_UPLOAD, params, new JsonHttpResponseHandler() {

	                @Override
	                public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
	                    try {
	                        Log.d("JUCE_EWSX:ONSUCCES->LIST", response.toString());
	                        // 3️ ACTUALIZAR ESTADO LOCAL
	                        viviendaService.updateLocationUser(item.usuario,item.fecha);
	                    } catch (Exception e) {
	                        e.printStackTrace();
	                    }
	                }

	                @Override
	                public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {
	                    Log.e("JUCE_EWSX:ONFAILURE->LIST", "Status: " + statusCode + ", Resp: " + responseString);
	                    
	                }

	                @Override
	                public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
	                    Log.e("JUCE_EWSX:ONFAILURE->LIST_JSON", "Status: " + statusCode + ", Resp: " + errorResponse);
	     
	                }
	            });
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("JUCE_EWSX:CATCH_LIST," + e);
	    }
	}
   	
    public void importarDataInicial1(final FragmentActivity activity, final String conglomerado, final String vivienda) throws Exception{
		if(EnahoUtil.aplicarSubsistemaReentrevista(activity)) {
			RequestParams params = new RequestParams();
			String usuario = AppContext.getNombreUsuarioLogueado();
			params.put("anho", Configuracion.nANHO+"");
			params.put("conglomerado", conglomerado);
			params.put("vivienda", vivienda);
			params.put("usuario", usuario);
			
			final ProgressDialog prgDialog = new ProgressDialog(activity);
			prgDialog.setMessage("Consultando si tiene permisos,"+" Por favor espere...");
			prgDialog.setIndeterminate(false);
			prgDialog.setCancelable(false);		
	        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
	        prgDialog.setCancelable(false);
	        prgDialog.show();
	        
	        AsyncHttpClient client = new AsyncHttpClient();
	        setAutorizacion(client);        
//	        String[] allowedContentTypes = new String[] { "application/zip", "application/octet-stream" };
	        String url = SERVICE_URL_DATA_INICIAL_REENTREVISTA;
	        
	        client.post(url,params ,new JsonHttpResponseHandler() {
	        	@Override
	        	public void onSuccess(int statusCode, Header[] headers, JSONObject json) {
	        		prgDialog.hide();
					if (json != null) {					
						try {
							JSONObject json1 = new JSONObject(json.getString("error_msg"));
							String msj = json1.getString("mensaje");							
							Log.d("OK", msj);
							if(StringUtil.esVacioONulo(msj)) {
								msj = viviendaService.guardarDataInicialReentrevista(activity,conglomerado, vivienda,json1);								
							}
							if(StringUtil.esVacioONulo(msj)) {
								AlertDialog alertDialog = dialogoExporta(activity,"Aviso",msj);
								alertDialog.show();
							}
						} catch (Exception e) {
							AlertDialog alertDialog = dialogoExporta(activity,"Error",e.getMessage());
				        	alertDialog.show();
						}
					}				
				}
	        	@Override
				public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject json) {				
	        		prgDialog.hide();
					AlertDialog alertDialog;
					if (arg0 == 403)  
						alertDialog = dialogoExporta(activity,"aviso","No tiene los permisos para realizar esta operacion");
					else 
						alertDialog = dialogoExporta(activity,"aviso","Hubo un error, revise su conexion o intente en unos instantes");				
		        	alertDialog.show();
					Log.d("ERROR", json.toString());				
				}
	            
	        });
	        
		}
	}
	
	public void invokeConsultaTotalMensajes1(final MensajesFragment fragmento,PersonalEntity persona) throws Exception{
		RequestParams params = new RequestParams();		
		params.put("odei", persona.odei);
		
        SyncHttpClient client = new SyncHttpClient();
        setAutorizacion(client);        
        client.post(SERVICE_URL_MENSAJES,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
        		Log.d("ESTADO", ""+statusCode);
				String listaJson = "";
        		
				if (response != null) {			
					try {
						listaJson = response.getString("error_msg");
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}  
				fragmento.totalMensajes = ""+listaJson;
			}
        	
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				AlertDialog alertDialog = dialogoExporta(fragmento.getActivity(),"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
				Log.d("ERROR2", arg2.toString());
			}
        	
        	@Override
        	public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {        		
        		AlertDialog alertDialog = dialogoExporta(fragmento.getActivity(),"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
        	}
            
            
        });
    }	

	public void invokeConsultaListaMensajes1(final MensajesFragment fragmento, PersonalEntity persona, Integer totalServidor) throws Exception{
		RequestParams params = new RequestParams();		
		params.put("odei", persona.odei);
		params.put("totalmensajes", ""+totalServidor);
		
		final ProgressDialog prgDialog = new ProgressDialog(fragmento.getActivity());
		prgDialog.setMessage("Consultando Mensajes al servidor"+" Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);
		prgDialog.setMax(100);
        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        prgDialog.setCancelable(false);
        prgDialog.show();
        SyncHttpClient client = new SyncHttpClient();
        setAutorizacion(client);       
        client.post(SERVICE_URL_CONSULTA,params ,new JsonHttpResponseHandler() {
        	@SuppressWarnings("unchecked")
			@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
        		Log.d("ESTADO", ""+statusCode);
				String listaJson = "";
        		prgDialog.hide();
				if (response != null) {			
					try {
						listaJson = response.getString("error_msg");
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}  
				Type listType = new TypeToken<List<MensajesEntity>>(){}.getType();
				Gson googleJson = new Gson();
				fragmento.lista = (List<MensajesEntity>) googleJson.fromJson(listaJson, listType);					
			}
        	
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {
				prgDialog.hide();
				AlertDialog alertDialog = dialogoExporta(fragmento.getActivity(),"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
				Log.d("ERROR2", arg2.toString());
			}
        	
        	@Override
        	public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {
        		prgDialog.hide();
        		AlertDialog alertDialog = dialogoExporta(fragmento.getActivity(),"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
        	}
            
            
        });
   }
		
	public ConsultaInfo invokeConsultaInfo1(final Context context, String dni) throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException, KeyManagementException, UnrecoverableKeyException {
		final ConsultaInfo info = new ConsultaInfo(); 
		
		RequestParams params = new RequestParams();
		params.put("dni", dni);
		
        SyncHttpClient client = new SyncHttpClient();
        
       
        
        setAutorizacion(client);        
        
//        String urlServidor = Configuracion.URL_SERVIDOR_WEB_PRODUCCION;
//        String urlServidor = Configuracion.URL_SERVIDOR_WEB_DESARROLLO_RDC;
//        client.post(urlServidor+"/EnahoWeb/webresources/files/consultaInfo",params ,new JsonHttpResponseHandler() {
        client.post(SERVICE_URL_CONSULTA_INFO,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
//        		Log.d("ESTADO", ""+statusCode);
        		
				if (response != null) {			
					try {						
						JSONObject json = new JSONObject(response.getString("error_msg"));	
//						info.setUsuarioSistemaMonitoreo(json.getString("usuario"));
						info.setCorreoInformatica(json.getString("correo"));
						info.setUrlSistemaIntegrado(json.getString("sistema_integrado_url"));
						info.setUsuarioSistemaIntegrado(json.getString("sistema_integrado_usuario"));						
						info.setUrlSistemaMonitoreo(json.getString("sistema_monitoreo_url"));						
						info.setUsuarioSistemaMonitoreo(json.getString("sistema_monitoreo_usuario"));
						info.setUrlIdentificarEncuestador(json.getString("identificar_encuestador_url"));
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}
			}
        	
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				AlertDialog alertDialog = dialogoExporta(context,"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
				Log.d("ERROR2", arg2.toString());
			}
        	
        	@Override
        	public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {        		
        		AlertDialog alertDialog = dialogoExporta(context,"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
        	}            
            
        });
        
        return info;
    }
		
	public void invokeAguaService1(Context context, Hogar hogar, HogarEntity he, String fechaInicio, String p110a) throws Exception{
		RequestParams params = new RequestParams();
		String usuario = AppContext.getNombreUsuarioLogueado();
		String serial = EnahoUtil.getSerial(context);
		params.put("usuario", usuario);
		params.put("serial", serial);		
		params.put("anho", Configuracion.nANHO);
		params.put("conglomerado", hogar.getVivienda().getConglomerado().getCodigo());
		params.put("vivienda", hogar.getVivienda().getCodigo());
		params.put("hogar", hogar.getCodigoString());	
		params.put("fechaInicio", fechaInicio);		
		params.put("fechaFin", Util.getFechaActualToString());
		params.put("p110a", p110a);
		params.put("resultado", he.resfin);
		Log.d("resultado", "resultado: "+he.resfin);
		
		AsyncHttpClient client = new AsyncHttpClient();
		setAutorizacion(client);
        client.post(SERVICE_AGUA,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
				if (response != null) {					
					try {
						Log.d("OK", response.getString("error_msg"));						
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}								
			}
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				Log.d("ERROR", arg2.toString());				
			}
            
        });
    }
	
	public void invokeGrabarMensaje1(RequestParams params){		
		SyncHttpClient client = new SyncHttpClient();
        client.setBasicAuth("Admin200786","Admin200786");	
        client.post(SERVICE_URL_GRABAR_MENSAJE,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
				if (response != null) {					
					try {
						Log.d("OK", response.getString("error_msg"));						
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}								
			}
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				Log.d("ERROR", arg2.toString());				
			}
            
        });
	}
	
	public void invokeActualizarMensaje1(RequestParams params){		
		SyncHttpClient client = new SyncHttpClient();
        client.setBasicAuth("Admin200786","Admin200786");	
        client.post(SERVICE_URL_ACTUALIZAR_MENSAJE,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
				if (response != null) {					
					try {
						Log.d("OK", response.getString("error_msg"));						
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}								
			}
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				Log.d("ERROR", arg2.toString());				
			}	            
        });
    }	
	
	public void invokeGrabarNuevaRuta1(RequestParams params){		
		SyncHttpClient client = new SyncHttpClient();
        client.setBasicAuth("Admin200786","Admin200786");	
        client.post(SERVICE_URL_GRABAR_RUTA,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
				if (response != null) {					
					try {
						Log.d("OK", response.getString("error_msg"));						
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}								
			}
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				Log.d("ERROR", arg2.toString());				
			}
            
        });
	}
	
	public void invokeActualizarNuevaRuta1(RequestParams params){		
		SyncHttpClient client = new SyncHttpClient();
        client.setBasicAuth("Admin200786","Admin200786");	
        client.post(SERVICE_URL_ACTUALIZAR_RUTA,params ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
				if (response != null) {					
					try {
						Log.d("OK", response.getString("error_msg"));						
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}								
			}
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				Log.d("ERROR", arg2.toString());				
			}	            
        });
    }
	
	public void invokeConsultaUploadPlanRuta1(final PlanRutaFragment fragmento, RequestParams params){		
		final ProgressDialog prgDialog = new ProgressDialog(fragmento.getActivity());
		prgDialog.setMessage("Consulta de Plan de ruta al servidor"+" Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);
		prgDialog.setMax(100);
        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        prgDialog.setCancelable(false);
        prgDialog.show();
        SyncHttpClient client = new SyncHttpClient();
        client.setBasicAuth("Admin200786","Admin200786");        
        client.post(SERVICE_URL_CONSULTA_PLAN_RUTA,params ,new JsonHttpResponseHandler() {
        	@SuppressWarnings("unchecked")
			@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
        		Log.d("ESTADO", ""+statusCode);
				String listaJson = "";
        		prgDialog.hide();
				if (response != null) {			
					try {
						listaJson = response.getString("error_msg");
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}  
				Type listType = new TypeToken<List<PlanDeRutaEntity>>(){}.getType();
				Gson googleJson = new Gson();
				fragmento.lista = (List<PlanDeRutaEntity>) googleJson.fromJson(listaJson, listType);
				fragmento.tcCobertura.setData(fragmento.lista, "idRuta", "actividad","conglome","vivienda","fecha","horade","fechafin","horahasta","obv");
				fragmento.registerForContextMenu(fragmento.tcCobertura.getListView());	
			}
        	
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {
				prgDialog.hide();
				AlertDialog alertDialog = dialogoExporta(fragmento.getActivity(),"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
				Log.d("ERROR2", arg2.toString());
			}
        	
        	@Override
        	public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {
        		prgDialog.hide();
        		AlertDialog alertDialog = dialogoExporta(fragmento.getActivity(),"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
        	}
            
            
        });
   }
			
	public String consultaHoraServidor1(final Activity activity) throws Exception{				
        SyncHttpClient client = new SyncHttpClient();
        setAutorizacion(client);        
        final List<String> hora = new ArrayList<String>();
        //String urlServidor = Configuracion.URL_SERVIDOR_WEB_PRODUCCION;
        //String urlServidor = Configuracion.URL_SERVIDOR_WEB_DESARROLLO;
        //client.get(urlServidor+"/EnahoWeb/webresources/files/consultaHora" ,new JsonHttpResponseHandler() {
        client.get(SERVICE_URL_CONSULTA_HORA ,new JsonHttpResponseHandler() {
        	@Override
        	public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
//        		Log.d("ESTADO", ""+statusCode);
        		
				if (response != null) {			
					try {						
						hora.add(response.getString("hora"));
						Log.d("HORA", ""+response.getString("hora"));
//						info.setUsuarioSistemaMonitoreo(json.getString("usuario"));						
					} catch (JSONException e) {
						e.printStackTrace();
					}
				}
			}
        	
        	@Override
			public void onFailure(int arg0, Header[] arg1, Throwable arg2, JSONObject arg3) {				
				AlertDialog alertDialog = dialogoExporta(activity,"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
				Log.d("ERROR2", arg2.toString());
			}
        	
        	@Override
        	public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {        		
        		AlertDialog alertDialog = dialogoExporta(activity,"aviso","Hubo un error, revise su conexion o intente en unos instantes");
	        	alertDialog.show();
        	}            
            
        });
        
        return hora.get(0);
    }

	//NUEVOS SERVICIOS
	
	/*CONSULTA DE INFORMACIÓN*/
	public void invokeConsultaInfo(EnahoHttpClient client,final Activity activity, String dni,final ConsultaInfoListener listener){	
		HttpParams params = new HttpParams();
		if(dni!=null) {
			params.put("dni", dni);
		}
		
		Log.e("ENVIO_INFO_PARAMETROS:", params.toMap().toString());
		client.postAsync(
		SERVICE_URL_CONSULTA_INFO,
		params,
		new HttpCallback() {
			AlertDialog alertDialog;
			@Override
			public void onSuccess(HttpResponse response) {				
				 try {	
					 Log.e("SUCCES_INFO_STATUS:",""+response.getStatusCode());
				     Log.e("SUCCES_INFO_BODY:",""+response.getBody());			
				     JSONObject   obj  = new JSONObject(response.getBody());			
				     JSONObject   json = new JSONObject(obj.getString("error_msg"));				
				     ConsultaInfo info = new ConsultaInfo();
				     info.setCorreoInformatica(json.getString("correo"));			
				     info.setUrlSistemaIntegrado(json.getString("sistema_integrado_url"));			
				     info.setUsuarioSistemaIntegrado(json.getString("sistema_integrado_usuario"));			
				     info.setUrlSistemaMonitoreo(json.getString("sistema_monitoreo_url"));			
				     info.setUsuarioSistemaMonitoreo(json.getString("sistema_monitoreo_usuario"));			
				     info.setUrlIdentificarEncuestador(json.getString("identificar_encuestador_url"));			
				     listener.onSuccess(info);				
				 } catch (Exception e) {	
					 listener.onFailure(e);
					 Log.e("SUCCES_INFO_ERROR:",""+e);				     	
				 }			
			}			
			@Override
			public void onFailure(Exception e) {
				listener.onFailure(e);		
            	alertDialog = dialogResponse(activity,TITLE_AVISO,1,MESSAGE_INFORMATION_INTERNET);
            	alertDialog.show(); 
            	Log.e("FAILURE_INFO_ERROR:",""+e);
			}		
		});		
	}
	
	/*EXPORTACION DE VIVIENDA*/
	public void invokeWSUploadFileExportacion(final Activity activity, HttpParams params) throws Exception{	
		final ProgressDialog dialog = DialogUtil.showLoading(activity,"Exportando, Por favor,espere...");      
        params.put("modo", AppContext.geModoLogueo(activity).getCodigo());
        params.put("base", AppContext.getSubsistema(activity).ordinal());        
        params.put("pin", AppContext.getPIN());
        
        JSONObject jo = new JSONObject();
        
        String valor = configuracionService.findValor(Configuracion.INCENTIVO_EXPORTADO);
        if(!"1".equals(valor)) {        	
        	List<IncentivoEntity> lista = viviendaService.findIncentivos();
        	JSONArray ja = new JSONArray();
        	for(IncentivoEntity in: lista) {
        		JSONObject jo1 = new JSONObject();
        		jo1.put("conglome", in.conglome);
        		jo1.put("vivienda", in.vivienda);
        		jo1.put("i1", in.i1);
        		jo1.put("i1a", in.i1a);
        		jo1.put("i2", in.i2);
        		jo1.put("i2_otro", in.i2_otro);
        		jo1.put("i3", in.i3);
        		jo1.put("i3_otro", in.i3_otro);
        		ja.put(jo1);
        	}
        	jo.put("INCENTIVOS", ja);
        }
        params.put("json", jo.toString());
        Log.e("ENVIO_EXPORTACION_PARAMETROS:", params.toMap().toString());	
        EnahoHttpClient client = new EnahoHttpClient();
        client.postAsync(
                SERVICE_URL_EXPORTACION,
                params,
                new HttpCallback() {
                	AlertDialog alertDialog;
                    @Override
                    public void onSuccess(HttpResponse response) {
                    	DialogUtil.hideLoading(dialog);                  	
                    try {
    		            Log.e("SUCCES_EXPORT_STATUS:",""+response.getStatusCode());
    		            Log.e("SUCCES_EXPORT_BODY::",""+response.getBody());	
                          if (response.getStatusCode() == 200) {
                                configuracionService.guardarValor(Configuracion.INCENTIVO_EXPORTADO,"1");
                                alertDialog = dialogResponse(activity,"Exito.",3,"Se exporto el archivo correctamente!!");
        			        	alertDialog.show();              	            
                           }
                        } catch (Exception e) {
                        	alertDialog = dialogResponse(activity,"Aviso.",1,"Se produjo un problema al exportar.");
                        	alertDialog.show();
        		            Log.e("SUCCES_EXPORT_ERROR:",""+e);
                        }
                    }
                    @Override
                    public void onFailure(Exception e) {
                    	DialogUtil.hideLoading(dialog);
                    	alertDialog = dialogResponse(activity,TITLE_AVISO,1,MESSAGE_INFORMATION_INTERNET);
                    	alertDialog.show();
                    	Log.e("FAILURE_EXPORT_ERROR:",""+e);
                    }
                });        
    }
	
	/*CONSULTA DE VIVIENDAS EXPORTADAS*/
	public void invokeConsultaUploadExportacion(final Activity activity, String usuario, final ConsultaSubidosListener listener) throws Exception{	        
		HttpParams params = new HttpParams();
		params.put("usuario", usuario);
		params.put("modo", AppContext.geModoLogueo(activity).getCodigo());
        params.put("base", AppContext.getSubsistema(activity).ordinal());       

        Log.e("CONSULTA_EXPORT_PARAMETROS:", params.toMap().toString());
        EnahoHttpClient client = new EnahoHttpClient();	
        client.postAsync(
        	SERVICE_URL_CONSULTA_EXPORTACION,
        	params
        	,new HttpCallback() {	
        		AlertDialog alertDialog;
				@Override
				public void onSuccess(HttpResponse response){					
                    try {
    		            Log.e("SUCCES_LIST_EXPORT_STATUS:",""+response.getStatusCode());
    		            Log.e("SUCCES_LIST_EXPORT_BODY::",""+response.getBody());
                        JSONObject obj   = new JSONObject(response.getBody());
                        String listaJson = obj.getString("error_msg");//error_msg trae la data
                        Type listType    = new TypeToken<List<Archivo>>(){}.getType();
                        Gson gson = new Gson();
                        List<Archivo> lista = gson.fromJson(listaJson,listType);
                        listener.onSuccess(lista);
                    } catch (Exception e) {
                        Log.e("SUCCES_LIST_EXPORT_ERROR",""+e);
                        listener.onFailure(e);
                    }					
				}				
				@Override
				public void onFailure(Exception e) {
					Log.e("FAILURE_LIST_EXPORT_ERROR",""+e);
					alertDialog = dialogResponse(activity,TITLE_AVISO,1,MESSAGE_INFORMATION_INTERNET);
                	alertDialog.show();
                	listener.onFailure(e);
				}
			});
    }
		
	/*CONSULTA DE HORA DE SERVIDOR*/
	public void consultaHoraServidor(final ConsultaHoraListener listener) throws Exception{	
		EnahoHttpClient client = new EnahoHttpClient();		
        client.getAsync(
        		SERVICE_URL_CONSULTA_HORA,
            	new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){					
                        try {
        		            Log.e("SUCCES_HORA_STATUS:",""+response.getStatusCode());
        		            Log.e("SUCCES_HORA_BODY::",""+response.getBody());
                            JSONObject obj   = new JSONObject(response.getBody());
                            String hora      = obj.getString("hora");
                        	//String hora = response.getHour();
                            listener.onSuccess(hora);
                        } catch (Exception e) {
                            Log.e("SUCCES_HORA_ERROR",""+e);
                            listener.onFailure(e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    		        	Log.e("SUCCES_HORA_ERROR:",""+e);
    		        	listener.onFailure(e);
    				}
    			});        
    }
		
	/*ENVIAR RUTA*/
	public void invokeGrabarNuevaRuta(final Activity activity,HttpParams params){
		Log.e("ENVIO_RUTA_PARAMETROS:", "entro");
		Log.e("ENVIO_RUTA_PARAMETROS:", params.toMap().toString());
		EnahoHttpClient client = new EnahoHttpClient();		
        client.postAsync(
        		SERVICE_URL_GRABAR_RUTA,
            	params
            	,new HttpCallback() {
        			AlertDialog alertDialog;
    				@Override
    				public void onSuccess(HttpResponse response){   			
                        try {
       					 Log.e("SUCCES_ENVIO_RUTA_STATUS:",""+response.getStatusCode());
    				     Log.e("SUCCES_ENVIO_RUTA_BODY:",""+response.getBody());
       				     JSONObject   obj  = new JSONObject(response.getBody());			
    				     String respuesta = obj.getString("error_msg");
        					if(response.getStatusCode()==200 && respuesta.equals("ok")) {
        		        		alertDialog = dialogResponse(activity,"Exito.",3,"Se envió la RUTA correctamente!!");
        			        	alertDialog.show();
        					}
                        } catch (Exception e) {
                            Log.e("SUCCES_ENVIO_RUTA_ERROR:",""+e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    					alertDialog = dialogResponse(activity,TITLE_AVISO,1,MESSAGE_INFORMATION_INTERNET);
                    	alertDialog.show();
                    	Log.e("FAILURE_ENVIO_RUTA_ERROR:",""+e);
    				}
    			});
	}
	
	/*ACTUALIZAR RUTA*/
	public void invokeActualizarNuevaRuta(final Activity activity,HttpParams params){		
		Log.e("UPDATE_PARAMETROS:","entro");
		Log.e("UPDATE_PARAMETROS:", params.toMap().toString());
		EnahoHttpClient client = new EnahoHttpClient();
        client.postAsync(
        		SERVICE_URL_ACTUALIZAR_RUTA,
            	params
            	,new HttpCallback() {	
        			AlertDialog alertDialog;
    				@Override
    				public void onSuccess(HttpResponse response){   				
                        try {
          					 Log.e("SUCCES._UPDATE_RUTA_STATUS:",""+response.getStatusCode());
        				     Log.e("SUCCES._UPDATE_RUTA_BODY:",""+response.getBody());
          				     JSONObject   obj  = new JSONObject(response.getBody());			
        				     String respuesta = obj.getString("error_msg");
        					if(response.getStatusCode()==200 && respuesta.equals("ok")) {
        		        		alertDialog = dialogResponse(activity,"Exito.",3,"Se actualizó RUTA correctamente!!");
        			        	alertDialog.show();
        					}
                        } catch (Exception e) {
                            Log.e("CONSULTA_UPDATE_RUTA:",""+e);
                        }	
    				}				
    				@Override
    				public void onFailure(Exception e) {
    					alertDialog = dialogResponse(activity,TITLE_AVISO,1,MESSAGE_INFORMATION_INTERNET);
                    	alertDialog.show();
                    	Log.e("FAILURE_UPDATE_RUTA:",""+e);
    				}
    			});
    }
	
	/*CONSULTAR RUTA*/	
	public void invokeConsultaUploadPlanRuta(final PlanRutaFragment fragmento, HttpParams params){
		final ProgressDialog dialog = DialogUtil.showLoading(fragmento.getActivity(),"Consultando al servidor. Por favor,espere");
		EnahoHttpClient client = new EnahoHttpClient();
		Log.e("CONSULTA_RUTAS_PARAMETROS:", params.toMap().toString());
        client.postAsync(
        		SERVICE_URL_CONSULTA_PLAN_RUTA,
            	params
            	,new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){	
    					DialogUtil.hideLoading(dialog);
                        try {
                        	Log.e("SUCCES_LIST_RUTA_STATUS:",""+response.getStatusCode());
    				        Log.e("SUCCES_LIST_RUTA_BODY:",""+response.getBody());
       				        JSONObject   obj  = new JSONObject(response.getBody());			
            				String	listaJson = obj.getString("error_msg");//error_msg trae la data 
            				Type listType = new TypeToken<List<PlanDeRutaEntity>>(){}.getType();
            				Gson gson = new Gson();
            				List<PlanDeRutaEntity> lista = gson.fromJson(listaJson,listType);
            				fragmento.lista = lista;
            				fragmento.tcCobertura.setData(fragmento.lista, "idRuta", "actividad","conglome","vivienda","fecha","horade","fechafin","horahasta","obv");
            				fragmento.registerForContextMenu(fragmento.tcCobertura.getListView());
                        } catch (Exception e) {
                            Log.e("SUCCES_LIST_RUTA_ERROR:",""+e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    					DialogUtil.hideLoading(dialog);
    					Log.e("SUCCES_LIST_RUTA_ERROR:",""+e);    				}
    			});   
   }
	
	/*ENVIAR PUNTO GPS AL SERVIDOR Y GUARDAR LOCALMENTE*/
	public void invokeGpsUpload(final InfoGPS serviceGps){	
	    synchronized (GPS_UPLOAD_LOCK) {
	        // Ya existe un envío GPS periódico ejecutándose.No iniciamos otro.
	        if (gpsUploadEjecutando) {
	            Log.e("GPS_UPLOAD","YA EXISTE UN ENVIO GPS EN EJECUCION");
	            return;
	        }
	        gpsUploadEjecutando = true;
	    }
	    
	    new Thread(new Runnable() {
	        @Override
	        public void run() {
				try {					
					LocationManager locationManager = (LocationManager) serviceGps.getSystemService(Context.LOCATION_SERVICE);				
					Location location = serviceGps.getLastBestLocation(locationManager);
		            boolean statusOfGPS = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);				
					final String usuario = AppContext.getNombreUsuarioLogueado();
					String serial        = EnahoUtil.getSerial(serviceGps.getBaseContext());
					if(location!=null) {
			        Log.d("GPS_MOCK_JUCE", "GPS LAT=" + location.getLatitude());
			        Log.d("GPS_MOCK_JUCE", "GPS LNG=" + location.getLongitude());}
					else {
						Log.d("GPS_MOCK_JUCE", "LOCATION=NULL");
					}
					//SERVICIO
					HttpParams params = new HttpParams();
					params.put("usuario", usuario);
					params.put("serial", serial);
					params.put("estado", "");
					params.put("anho", Configuracion.nANHO);					
					params.put("conglomerado", "");
					params.put("vivienda", "");
					params.put("hogar", "");
					params.put("resultado", "");
					params.put("modo", "");
					params.put("bateria", String.valueOf(serviceGps.getBatteryLevel()));					
					//params.put("simulado", ""+InfoGPS.isMockSettingsON(serviceGps.getApplicationContext()));					
					params.put("simulado", ""+(location != null && location.isFromMockProvider()));
					params.put("version", App.getInstance().getVersion(serviceGps.getApplicationContext()));					
					params.put("tempBattery", serviceGps.getTempBattery());
					params.put("conexion", serviceGps.getNetworkClass(serviceGps.getApplicationContext()));					
					params.put("hotspot", serviceGps.getApStatus());		
					//LOCAL
		    		final RegistroImpl paramsDB = new RegistroImpl();
		    		paramsDB.agregar("USUARIO", usuario);
		    		paramsDB.agregar("SERIALTABLET",serial );
		    		paramsDB.agregar("FECHA",Util.getFechaActualToString());
		    		paramsDB.agregar("CONGLOMERADO","");
		    		paramsDB.agregar("VIVIENDA","" );
		    		paramsDB.agregar("HOGAR","" );
		    		paramsDB.agregar("RESULTADO","");
		    		paramsDB.agregar("MODO","999");
		    		paramsDB.agregar("ANHO",""+Configuracion.nANHO );
		    		paramsDB.agregar("BATERIA",String.valueOf(serviceGps.getBatteryLevel()) );
		    		//paramsDB.agregar("SIMULADO",""+InfoGPS.isMockSettingsON(serviceGps.getApplicationContext()) );
		    		paramsDB.agregar("SIMULADO",""+(location != null && location.isFromMockProvider()));
		    		paramsDB.agregar("VERSION",""+App.getInstance().getVersion(serviceGps.getApplicationContext()) );
		    		paramsDB.agregar("TEMPBATTERY",serviceGps.getTempBattery() );
		    		paramsDB.agregar("CONEXION",serviceGps.getNetworkClass(serviceGps.getApplicationContext())+"-Off" );
		    		paramsDB.agregar("ESTADO","");
		    		paramsDB.agregar("ENVIADO","NO");    					
								
					if (statusOfGPS) {
						if (location==null) {
							params.put("latitud", "-99.9999999");
							params.put("longitud", "-99.9999999");
				    		paramsDB.agregar("LATITUDGPS","-99.9999999" );
				    		paramsDB.agregar("LONGITUDGPS","-99.9999999" );
							System.out.println("SERVICE_GPS->LAT:-99.9999999|LONG:-99.9999999");
						} else {
							params.put("latitud", location.getLatitude());
							params.put("longitud", location.getLongitude());
				    		paramsDB.agregar("LATITUDGPS",""+location.getLatitude() );
				    		paramsDB.agregar("LONGITUDGPS",""+location.getLongitude() );
				    		System.out.println("SERVICE_GPS->LAT:"+location.getLatitude()+"|LONG:"+location.getLongitude());
						}				
					} else {
							params.put("latitud", "-1");
							params.put("longitud", "-1");
				    		paramsDB.agregar("LATITUDGPS","-1" );
				    		paramsDB.agregar("LONGITUDGPS","-1" );
				    		System.out.println("SERVICE_GPS->LAT:-1|LONG:-1");
					}
					params.put("fecha", Util.getFechaActualToString());	
					Log.e("CONSULTA_GPS_PARAMETROS:", ""+params.toMap().toString());	
					//NO HAY INTERNET
				    if (!NetworkUtil.isNetworkAvailable(serviceGps)) {
				        Log.e("INVOKE_GPS_UPLOAD:", "SIN INTERNET -> GUARDANDO LOCAL");
				        viviendaService.saveLocationUser(paramsDB);
				        return;
				    }
					//CON INTERNET									
					EnahoHttpClient client = new EnahoHttpClient();		
					HttpResponse response =client.postForm(SERVICE_URL_GPS_UPLOAD,params);
					
		            Log.e("RESPONSE_GPS_STATUS:",""+response.getStatusCode());
		            Log.e("RESPONSE_GPS_BODY:",""+response.getBody());
		            Log.e("RESPONSE_GPS_ERROR:",""+response.getErrorMessage());
		            
			        if (response.getStatusCode() == 200) {	 
			            invokeGpsUploadListPoints(usuario);
			        } else {
			        	Log.e("INVOKE_GPS_UPLOAD:", "CON INTERNET(ERROR SERVER) -> GUARDANDO LOCAL");
			            viviendaService.saveLocationUser(paramsDB);
			        }		
				} catch (Exception e) {
					e.printStackTrace();
					Log.e("TRYCATCH_GPS_RESPONSE_ERROR:",""+e);
				} finally {
	                synchronized (GPS_UPLOAD_LOCK) {gpsUploadEjecutando = false; }
				}	
				
	          }	
				
	        }, "GPS-Upload").start();
   }
	
	/*ENVIAR PUNTOS GPS (GUARDADOS) AL SERVIDOR */
    public void invokeGpsUploadListPoints(String usuario) {
    	synchronized (GPS_SYNC_LOCK) {
		    	Log.e("BACK:","ENTRA A SERVICIO DE PUNTOS OFFLINE");
			    try {
			        List<UbicacionUsuario> listaPuntos = viviendaService.getListPointsNoEnviados(usuario);
			        if (listaPuntos == null || listaPuntos.isEmpty()) {
			        	Log.e("BACK:","NO HAY PUNTOS PENDIENTES POR ENVIAR");
			            return;
			        }
		
			        for (final UbicacionUsuario item : listaPuntos) {
			 		   HttpParams params = new HttpParams();
						params.put("usuario", item.usuario);
						params.put("serial", item.serialtablet);
						params.put("estado", item.estado);
						params.put("anho", item.anho);
						params.put("conglomerado", item.conglomerado);
						params.put("vivienda", item.vivienda);
						params.put("hogar", item.hogar);
						params.put("resultado", item.resultado);
						params.put("modo", item.modo);
						if(item.bateria.length()>6) {params.put("bateria", item.bateria.substring(0,5));}
						else {params.put("bateria", item.bateria);}
						params.put("simulado", item.simulado);
						params.put("version", item.version);
						params.put("tempBattery", item.tempbattery);
						params.put("conexion", item.conexion);
						params.put("latitud", item.latitudgps);
						params.put("longitud", item.longitudgps);
						params.put("fecha", item.fecha);
						Log.e("CONSULTA_GPS_PARAMETROS_DB:",""+params.toMap().toString());
						
						EnahoHttpClient client = new EnahoHttpClient();		
						HttpResponse response =client.postForm(SERVICE_URL_GPS_UPLOAD,params);
			            Log.e("RESPONSE_GPSDB_STATUS:",""+response.getStatusCode());
			            Log.e("RESPONSE_GPSDB_BODY:",""+response.getBody());
			            Log.e("RESPONSE_GPSDB_ERROR:",""+response.getErrorMessage());
						
				        if (response.getStatusCode() == 200) {	 
				        	//JSONObject obj = new JSONObject(response.getBody());
				            //Log.e("CONSULTA_GPS_RESPONSE_POINT_SAVE:",obj.getString("error_msg"));
				            viviendaService.updateLocationUser(item.usuario,item.fecha);
				        } 
			        }
			    } catch (Exception e) {
			        e.printStackTrace();
			        Log.e("TRYCATCH_GPSDB_RESPONSE_ERROR:",""+e);
			    }
    	}			    
	}
	    
    /*ENVIAR PUNTOS GPS INCOMPLETO*/
    public void invokeGpsUpload_incompleto(final Activity activity,final String estado,final String anho,final String conglomerado,final String vivienda,final String hogar,final String resultado,final String modo) {
 	    new Thread(new Runnable() {
 	        @Override
 	        public void run() {
		 	   Log.e("BACK:","ENTRA A SERVICIO DE PUNTOS OFFLINE INCOMPLETO");
		 	   try {
		 	    LocationManager locationManager = (LocationManager) activity.getSystemService(Context.LOCATION_SERVICE);
		 		Criteria criteria = new Criteria();
		 		String mprovider = locationManager.getBestProvider(criteria, false);
		 		Location location = locationManager.getLastKnownLocation(mprovider);					
		 		boolean statusOfGPS = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);	 		
				if(location!=null) {
			        Log.d("GPS_MOCK_JUCE.", "GPS LAT=" + location.getLatitude());
			        Log.d("GPS_MOCK_JUCE.", "GPS LNG=" + location.getLongitude());}
					else {
						Log.d("GPS_MOCK_JUCE.", "LOCATION=NULL");
					}
			 		final String usuario = AppContext.getNombreUsuarioLogueado();
			 		String serial = EnahoUtil.getSerial(activity);
					//SERVICIO
					HttpParams params = new HttpParams();
			 		params.put("usuario", usuario);
			 		params.put("serial", serial);
			 		params.put("estado", estado);
			 		params.put("anho", anho);
			 		params.put("conglomerado", conglomerado);
			 		params.put("vivienda", vivienda);
			 		params.put("hogar", hogar);
			 		params.put("resultado", resultado);
			 		params.put("modo", modo);
			 		params.put("bateria", "");
			 		params.put("simulado", "");
			 		params.put("version", "");
			 		params.put("tempBattery", "");
			 		params.put("conexion", "");
				    //LOCAL
			 		final RegistroImpl paramsDB = new RegistroImpl();
			 		paramsDB.agregar("USUARIO", usuario);
			 		paramsDB.agregar("SERIALTABLET",serial );
			 		paramsDB.agregar("FECHA",Util.getFechaActualToString());		
			 		paramsDB.agregar("CONGLOMERADO",conglomerado);
			 		paramsDB.agregar("VIVIENDA",vivienda );
			 		paramsDB.agregar("HOGAR",hogar);
			 		paramsDB.agregar("RESULTADO",resultado);
			 		paramsDB.agregar("MODO","999");
			 		paramsDB.agregar("ANHO",anho);
			 		paramsDB.agregar("BATERIA","" );
			 		paramsDB.agregar("SIMULADO","");
			 		paramsDB.agregar("VERSION","");
			 		paramsDB.agregar("TEMPBATTERY","");
			 		paramsDB.agregar("CONEXION","Off" );
			 		paramsDB.agregar("ESTADO",""+estado);
			 		paramsDB.agregar("ENVIADO","NO");
			 		
			 		if (statusOfGPS) {
			 			if (location==null) {
			 				params.put("latitud", "-99.9999999");
			 				params.put("longitud", "-99.9999999");
			 	    		paramsDB.agregar("LATITUDGPS","-99.9999999");
			 	    		paramsDB.agregar("LONGITUDGPS","-99.9999999");
			 			} else {
			 				params.put("latitud", location.getLatitude());
			 				params.put("longitud", location.getLongitude());
			 	    		paramsDB.agregar("LATITUDGPS",""+location.getLatitude() );
			 	    		paramsDB.agregar("LONGITUDGPS",""+location.getLongitude() );
			 			}
			 		} else {
			 			params.put("latitud", "-1");
			 			params.put("longitud", "-1");
			     		paramsDB.agregar("LATITUDGPS","-1");
			     		paramsDB.agregar("LONGITUDGPS","-1");
			 		}
			 		params.put("fecha", Util.getFechaActualToString());
					Log.e("CONSULTA_GPS_IMCOMPLETO_PARAMETROS:",""+params.toMap().toString());		
					
					//NO HAY INTERNET
				    if (!NetworkUtil.isNetworkAvailable(activity)) {
				        Log.e("INVOKE_GPS_INCOMPLETO:", "SIN INTERNET -> GUARDANDO LOCAL");
				        viviendaService.saveLocationUser(paramsDB);
				        return;
				    }
					//CON INTERNET
					
					EnahoHttpClient client = new EnahoHttpClient();		
					HttpResponse response =client.postForm(SERVICE_URL_GPS_UPLOAD,params);
		            Log.e("ENVIO_GPSDB_IN_RESPONSE_STATUS:",""+response.getStatusCode());
		            Log.e("ENVIO_GPSDB_IN_RESPONSE_BODY:",""+response.getBody());
		            Log.e("ENVIO_GPSDB_IN_RESPONSE_ERROR:",""+response.getErrorMessage());
			        if (response.getStatusCode() == 200) {	 
			        	//JSONObject obj = new JSONObject(response.getBody());
			            //Log.e("CONSULTA_GPS_RESPONSE:",obj.getString("error_msg"));
			            invokeGpsUploadListPoints(usuario);
			        } 
			        else {
			            Log.e("INVOKE_GPS_INCOMPLETO:", "CON INTERNET(ERROR SERVER) -> GUARDANDO LOCAL");
			            viviendaService.saveLocationUser(paramsDB);
			        }
				} catch (Exception e) {
					e.printStackTrace();
					Log.e("TRYCATCH_GPSDBIN_RESPONSE_ERROR:",""+e);
				}
		 	   
 	        }
 	        
 	    }, "GPS-Incompl").start();
     }
    
	/*ENVIO DE AGUA*/
	public void invokeAguaService(Context context, Hogar hogar, HogarEntity he, String fechaInicio, String p110a) throws Exception{
		HttpParams  params = new HttpParams();
		String usuario = AppContext.getNombreUsuarioLogueado();
		String serial = EnahoUtil.getSerial(context);
		params.put("usuario", usuario);
		params.put("serial", serial);		
		params.put("anho", Configuracion.nANHO);
		params.put("conglomerado", hogar.getVivienda().getConglomerado().getCodigo());
		params.put("vivienda", hogar.getVivienda().getCodigo());
		params.put("hogar", hogar.getCodigoString());	
		params.put("fechaInicio", fechaInicio);		
		params.put("fechaFin", Util.getFechaActualToString());
		params.put("p110a", p110a);
		params.put("resultado", he.resfin);
		Log.e("CONSULTA_AGUA_PARAMETROS:",""+params.toMap().toString());
		//NO HAY INTERNET
	    if (!NetworkUtil.isNetworkAvailable(context)) {
	        Log.e("INVOKE_AGUA_SERVICE:", "SIN INTERNET");
	        return;
	    }
		//CON INTERNET
        EnahoHttpClient client = new EnahoHttpClient();		
        client.postAsync(
        		SERVICE_AGUA,
            	params
            	,new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){   				
                        try {
                         	Log.e("SUCCES_GRABAR_AGUA:", response.getBody());
                        	Log.e("SUCCES_GRABAR_AGUA_STATUS:", ""+response.getStatusCode());
                        } catch (Exception e) {
                            Log.e("SUCCES_GRABAR_AGUA","ERROR",e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    		        	Log.e("FAILURE_GRABAR_AGUA","ERROR",e);
    				}
    			});
    }
    
    /*IMPORTAR BACKUP DE SERVIDOR*/
	public void invokeDownload(final Activity activity,final String conglomerado,final String viv) {
	    HttpParams params = new HttpParams();
	    params.put("anho", String.valueOf(Configuracion.nANHO));
	    params.put("conglomerado", conglomerado);
	    params.put("vivienda", viv);
	    params.put("usuario", AppContext.getNombreUsuarioLogueado());
	    params.put("modo", AppContext.geModoLogueo(activity).getCodigo());
	    params.put("base", AppContext.getSubsistema(activity).ordinal());

	    final ProgressDialog prgDialog = new ProgressDialog(activity);
	    prgDialog.setMessage("Consultando si tiene permisos. Por favor espere...");
	    prgDialog.setIndeterminate(false);
	    prgDialog.setCancelable(false);
	    prgDialog.show();
	    
	    Log.e("IMPORTAR_BACKUP_PARAMETROS:", params.toMap().toString());
	    EnahoHttpClient client = new EnahoHttpClient();
	    client.downloadAsync(
	            SERVICE_URL_DESCARGA,
	            params,
	            new BinaryHttpCallback() {
	                @Override
	                public void onSuccess(BinaryHttpResponse response) {
	                    prgDialog.dismiss();
	                    try {
	                        byte[] data = response.getBody();
	                        Log.e("SUCCES_IMPORT_BACKUP_STATUS:", ""+response.getStatusCode());
	                        Log.e("SUCCES_IMPORT_BACKUP_BODY:", ""+response.getBody().toString());
	                        String rutaDir = Configuracion.RUTA_BASE
	                                + "backups/"
	                                + Configuracion.nANHO
	                                + "-"
	                                + conglomerado
	                                + "-"
	                                + viv
	                                + ".zip";

	                        File archivo = new File(rutaDir);
	                        FileOutputStream fos = new FileOutputStream(archivo);
	                        fos.write(data);
	                        fos.flush();
	                        fos.close();

	                        if (archivo.exists()) {
	                            Log.e("SUCCES_IMPORT_BACKUP_ESTADO:", "Archivo descargado");
	                            List<File> archivos = new ArrayList<File>();
	                            archivos.add(archivo);
	                            ViviendaEntity vivienda = viviendaService.findVivienda(conglomerado,viv);
	                            if (vivienda != null) {
	                                viviendaService.eliminarVivienda(activity,vivienda);
	                            }

	                            Importacion imp = new Importacion(activity,"Importando información.");
	                            imp.setArchivos(archivos);
	                            imp.setRecargarComboConglomerado(false);
	                            imp.execute();

	                        } else {
	                            Log.e("SUCCES_IMPORT_BACKUP_ESTADO:", "Archivo no encontrado");
	                            AlertDialog alert = dialogoExporta(activity,"Aviso","No se pudo guardar el archivo descargado.");
	                            alert.show();
	                        }
	                    } catch (Exception e) {
	                        Log.e("RESPONSE_IMPORT_ERROR:", "ERROR", e);
	                    }
	                }

	                @Override
	                public void onFailure(Exception e) {
	                    prgDialog.dismiss();
                        AlertDialog alertDialog;			        	
	                    if (e instanceof HttpException && ((HttpException) e).getStatusCode() == 403) {
	                        alertDialog = dialogResponse(activity,TITLE_AVISO,1,"No tiene los permisos para realizar esta operación o la vivienda no fue exportada al servidor.");
	                    } else {
	                    	alertDialog = dialogResponse(activity,TITLE_AVISO,1,MESSAGE_INFORMATION_INTERNET);
	                    }
	                    alertDialog.show();
	                    Log.e("FAILURE_IMPORT_BACKUP_ERROR:", ""+e);
	                }
	            });	    	    
	}
			
	//NO USADOS	
	/*CONSULTA DE TOTAL DE MENSAJES DEL BUZON (SIN USO)*/
	public void invokeConsultaTotalMensajes(final MensajesFragment fragmento,PersonalEntity persona) throws Exception{
		HttpParams params = new HttpParams();		
		params.put("odei", persona.odei);
		
        EnahoHttpClient client = new EnahoHttpClient();
        client.postAsync(
        		SERVICE_URL_MENSAJES,
            	params
            	,new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){					
                        try {
                        	Log.e("SUCCES_MENSAJES:", response.getBody()); //{"tag":"status","status":true,"error_msg":"1925"}
                            JSONObject obj   = new JSONObject(response.getBody());
                            String listaJson = obj.getString("error_msg");//error_msg trae la data
                            fragmento.totalMensajes = ""+listaJson;
                        } catch (Exception e) {
                            Log.e("SUCCES_MENSAJES:","ERROR",e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    		        	Log.e("FAILURE_MENSAJES:","ERROR",e);	
    				}
    			});
    }	
	
	/*CONSULTA DE LISTA DE MENSAJES DEL BUZON (SIN USO)*/
	public void invokeConsultaListaMensajes(final MensajesFragment fragmento, PersonalEntity persona, Integer totalServidor) throws Exception{
		HttpParams params = new HttpParams();		
		params.put("odei", persona.odei);
		params.put("totalmensajes", ""+totalServidor);
		
		final ProgressDialog prgDialog = new ProgressDialog(fragmento.getActivity());
		prgDialog.setMessage("Consultando Mensajes al servidor"+" Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);
		prgDialog.setMax(100);
        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        prgDialog.setCancelable(false);
        prgDialog.show();
       
        EnahoHttpClient client = new EnahoHttpClient();
        client.postAsync(
        		SERVICE_URL_CONSULTA,
            	params
            	,new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){				
                        try {
                        	Log.e("SUCCES_LIST_MENSAJES:", response.getBody());
                            JSONObject obj   = new JSONObject(response.getBody());
                            String listaJson = obj.getString("error_msg");//error_msg trae la data
                            Type listType    = new TypeToken<List<MensajesEntity>>(){}.getType();
                            Gson gson = new Gson();
                            List<MensajesEntity> lista = gson.fromJson(listaJson,listType);
                            fragmento.lista = lista;
                        } catch (Exception e) {
                            Log.e("SUCCES_LIST_MENSAJES","ERROR",e);
                        }
    				}				
    				@Override
    				public void onFailure(Exception e) {
    		        	Log.e("FAILURE_LIST_MENSAJES:","ERROR",e);	
    				}
    			});        
   }
	
	/*ENVIAR MENSAJE (SIN USO)*/
	public void invokeGrabarMensaje(HttpParams params){		
		Log.e("ENVIAR_MENSAJE_PARAMETROS:", params.toMap().toString());
		EnahoHttpClient client = new EnahoHttpClient();		
        client.postAsync(
        		SERVICE_URL_GRABAR_MENSAJE,
            	params
            	,new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){   				
                        try {
       				     JSONObject   obj  = new JSONObject(response.getBody());			
    				     String respuesta = obj.getString("error_msg");
        					if(response.getStatusCode()==200 && respuesta.equals("ok")) {
        					}else {
        						//AlertDialog alertDialog = dialogResponse(activity,"Aviso.",1,"Comprueba tu conexión a internet o inténtalo de nuevo más tarde.");
        			        	//alertDialog.show();
        					}
                        	Log.e("SUCCES_GRABAR_MENSAJE:", response.getBody());
                        	Log.e("SUCCES_GRABAR_MENSAJE_STATUS:", ""+response.getStatusCode());
                        } catch (Exception e) {
                            Log.e("CONSULTA_GRABAR_MENSAJE","ERROR",e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    		        	Log.e("CONSULTA_GRABAR_MSJ","ERROR",e);
    				}
    			});
	}
	
	/*ACTUALIZAR MENSAJE (SIN USO)*/
	public void invokeActualizarMensaje(HttpParams params){		
		EnahoHttpClient client = new EnahoHttpClient();
		Log.e("MENSAJE_UPDATE_PARAMETROS:", params.toMap().toString());
        client.postAsync(
        		SERVICE_URL_ACTUALIZAR_MENSAJE,
            	params
            	,new HttpCallback() {				
    				@Override
    				public void onSuccess(HttpResponse response){   				
                        try {
          				     JSONObject   obj  = new JSONObject(response.getBody());			
        				     String respuesta = obj.getString("error_msg");
        					if(response.getStatusCode()==200 && respuesta.equals("ok")) {
        					}else {
        					}
                        	Log.e("SUCCES_UPDATE_MENSAJE:", response.getBody());
                        	Log.e("SUCCES_UPDATE_MENSAJE_status:", ""+response.getStatusCode());
                        } catch (Exception e) {
                            Log.e("SUCCES_UPDATE_MENSAJE","ERROR",e);
                        }					
    				}				
    				@Override
    				public void onFailure(Exception e) {
    		        	Log.e("FAILURE_UPDATE","ERROR",e);
    				}
    			});
        
    }
	
    /*IMPORTAR DATA INCIAL DE SERVIDOR (REENTREVISTA) (NO FUE PROBADO PQ NO HAY REENTREVISTA)*/
    public void importarDataInicial(final FragmentActivity activity, final String conglomerado, final String vivienda) throws Exception{
		if(!EnahoUtil.aplicarSubsistemaReentrevista(activity)) {
			return;
		}
			HttpParams params = new HttpParams();
			String usuario = AppContext.getNombreUsuarioLogueado();
			params.put("anho", Configuracion.nANHO+"");
			params.put("conglomerado", conglomerado);
			params.put("vivienda", vivienda);
			params.put("usuario", usuario);
			
			final ProgressDialog prgDialog = new ProgressDialog(activity);
			prgDialog.setMessage("Consultando si tiene permisos. Por favor espere...");
			prgDialog.setIndeterminate(false);
			prgDialog.setCancelable(false);		
	        prgDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
	        prgDialog.setCancelable(false);
	        prgDialog.show();
	        
	        Log.e("CONSULTA_IMPORTAR_PARAMETROS:", params.toMap().toString());
	        EnahoHttpClient client = new EnahoHttpClient();
	        client.postAsync(
	                SERVICE_URL_DATA_INICIAL_REENTREVISTA,
	                params,
	                new HttpCallback() {
	                    @Override
	                    public void onSuccess(HttpResponse response) {
	                        prgDialog.dismiss();
	                        try {
	                            Log.e("DATA_INICIAL", response.getBody());
	                            if (response.getStatusCode() != 200) {
	                                AlertDialog alertDialog = dialogoExporta(activity,"Aviso","Error HTTP: " + response.getStatusCode());
	                                alertDialog.show();
	                                return;
	                            }
	                            JSONObject obj  = new JSONObject(response.getBody());
	                            JSONObject json = new JSONObject(obj.getString("error_msg"));
	                            String msj      = json.optString("mensaje");

	                            if (StringUtil.esVacioONulo(msj)) {
	                                msj = viviendaService.guardarDataInicialReentrevista(activity,conglomerado,vivienda,json);
	                            }

	                            if (!StringUtil.esVacioONulo(msj)) {
	                                AlertDialog alertDialog = dialogoExporta(activity,"Aviso",msj);
	                                alertDialog.show();
	                            }

	                        } catch (Exception e) {
	                            AlertDialog alertDialog = dialogoExporta(activity,"Error",e.getMessage());
	                            alertDialog.show();
	                        }
	                    }

	                    @Override
	                    public void onFailure(Exception e) {
	                        prgDialog.dismiss();
	                        Log.e("DATA_INICIAL", "ERROR", e);
	                        AlertDialog alertDialog;
	                        if (e instanceof HttpException && ((HttpException) e).getStatusCode() == 403) {
	                            alertDialog = dialogoExporta(activity,"Aviso","No tiene permisos para realizar esta operación");
	                        } else {
	                            alertDialog = dialogoExporta(activity,"Aviso","Hubo un error, revise su conexión o intente nuevamente.");
	                        }
	                        alertDialog.show();
	                    }
	                });        
	}
	
	private AlertDialog dialogoExporta(Context context,String titulo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(context).create();
    	alertDialog.setTitle(titulo);
    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}
	
	private AlertDialog dialogResponse(Context context,String titulo,int tipo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(context).create();
		LinearLayout layout = new LinearLayout(context);
		layout.setOrientation(LinearLayout.HORIZONTAL);
		layout.setGravity(Gravity.CENTER_VERTICAL);
		layout.setPadding(20, 20, 20, 20);

		ImageView img = new ImageView(context);		    	
    	if(tipo==1) {
    		img.setImageResource(R.drawable.info_32px);
    	}else if(tipo==2){
    		img.setImageResource(R.drawable.alerta_32px);
    	}else if(tipo==3){
    		img.setImageResource(R.drawable.check_32px);
    	}

		LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT);
		imgParams.rightMargin = 15;
		img.setLayoutParams(imgParams);

		TextView txt = new TextView(context);
		txt.setText(titulo);
		txt.setTextColor(Color.parseColor("#000000"));
		txt.setTextSize(20);
		txt.setTypeface(Typeface.DEFAULT_BOLD);
		txt.setGravity(Gravity.CENTER_VERTICAL);

		LinearLayout.LayoutParams txtParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT);
		txt.setLayoutParams(txtParams);

		layout.addView(img);
		layout.addView(txt);

		alertDialog.setCustomTitle(layout);
		
		

    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}

	public ViviendaService getViviendaService() {
		return viviendaService;
	}

	public void setViviendaService(ViviendaService viviendaService) {
		this.viviendaService = viviendaService;
	}

	public ConfiguracionService getConfiguracionService() {
		return configuracionService;
	}

	public void setConfiguracionService(ConfiguracionService configuracionService) {
		this.configuracionService = configuracionService;
	}
}
