package gob.inei.enaho.http;

import android.util.Base64;
import android.util.Log;
import gob.inei.enaho.diagnostico.HttpDiagnostic;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

import java.net.HttpURLConnection;
import java.net.URL;

import java.util.Iterator;
import java.util.Map;

import javax.net.ssl.HttpsURLConnection;

import org.json.JSONObject;


import java.io.IOException;

import java.net.URLEncoder;

import android.os.Handler;
import android.os.Looper;



public class EnahoHttpClient {
		    private static final int CONNECT_TIMEOUT = 20000;
		    private static final int READ_TIMEOUT = 30000;
		    private volatile HttpsURLConnection currentConnection;
		    private volatile boolean cancelled = false;
		
		    private String usuario;
		    private String password;
		    
		    private Handler mainHandler = new Handler(Looper.getMainLooper());
				    
		    public EnahoHttpClient(){
		    }
		    
		    public void setBasicAuth(String usuario,String password){
			this.usuario = usuario;
			this.password = password;
		    }
		    
		    private void configurarAutenticacion(){
		        if(usuario == null){
		        	usuario = HttpConfig.USER;
		        }
		        if(password == null){
		        	password = HttpConfig.PASSWORD;
		        }
		    }
		    
		    
		    
		    //POST
		    /**************/
		    public HttpResponse postForm(String urlString,Map<String,String> params) throws Exception {
		    	cancelled = false;
		    	configurarAutenticacion();
		    	HttpsURLConnection conn = null;		
		    	
		        long inicio = System.currentTimeMillis();/*Diagnostico*/
		        HttpDiagnostic.inicio("POST", urlString);/*Diagnostico*/
		    	
				try {			
					URL url = new URL(urlString);
					//conn = (HttpsURLConnection) url.openConnection();
					conn = (HttpsURLConnection) url.openConnection();
					currentConnection = conn;
					conn.setRequestMethod("POST");
					conn.setConnectTimeout(CONNECT_TIMEOUT);
					conn.setReadTimeout(READ_TIMEOUT);			
					conn.setDoOutput(true);
					conn.setDoInput(true);			
					conn.setRequestProperty(
					"Content-Type",
					"application/x-www-form-urlencoded");
					conn.setRequestProperty(
					"Accept",
					"application/json");
		
					// Basic Auth	
					String auth = usuario + ":" + password;			
					String basic =
					Base64.encodeToString(auth.getBytes("UTF-8"),Base64.NO_WRAP);
					conn.setRequestProperty(
					"Authorization",
					"Basic " + basic);
					
					// Enviar parámetros			
					OutputStream os = conn.getOutputStream();			
					BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
					writer.write(buildQuery(params));			
					writer.flush();
					writer.close();
					os.close();
					
					// Leer respuesta	
					int status = conn.getResponseCode();			
					InputStream is;
					
					if(status >= HttpURLConnection.HTTP_BAD_REQUEST){
					is = conn.getErrorStream();
					}else{
					is = conn.getInputStream();
					}
					
					String body = readStream(is);	
					HttpDiagnostic.fin("POST",urlString,status,System.currentTimeMillis()-inicio);/*Diagnostico*/
					return new HttpResponse(status, body);
				
				}
				catch(Exception e){
				    HttpDiagnostic.error("POST",urlString,e,System.currentTimeMillis()-inicio);/*Diagnostico*/
				    throw e;
				}
				finally {			
					if(conn != null){
					conn.disconnect();
				    }
					 currentConnection = null;
				}			
			}
		    
		    private String buildQuery(Map<String,String> params) throws Exception {
		        StringBuilder sb = new StringBuilder();
		        boolean first = true;
		        
		        for (Map.Entry<String, String> entry : params.entrySet()) {
		            if (!first) {
		                sb.append("&");
		            }

		            first = false;

		            String key = entry.getKey();
		            String value = entry.getValue();

		            if (key == null) {
		                key = "";
		            }

		            if (value == null) {
		                value = "";
		            }
		            sb.append(URLEncoder.encode(key, "UTF-8"));
		            sb.append("=");
		            sb.append(URLEncoder.encode(value, "UTF-8"));
		        }
		        return sb.toString();
		    }
		    
		    private String readStream(InputStream is) throws IOException {
		        if(is == null){
		            return "";
		        }
		        BufferedReader br = new BufferedReader( new InputStreamReader(is));
		        StringBuilder sb = new StringBuilder();
		        String line;

		        while((line = br.readLine()) != null){
		            sb.append(line);
		        }
		        br.close();
		        return sb.toString();
		    }
		    
		    private void writeFormField(
		            DataOutputStream out,
		            String boundary,
		            String name,
		            String value) throws Exception {

		        //out.writeBytes("--" + boundary + "\r\n");
		    	out.write(("--" + boundary + "\r\n").getBytes("UTF-8"));
		        out.writeBytes(
		                "Content-Disposition: form-data; name=\"" +
		                name + "\"\r\n");
		        out.writeBytes("\r\n");

		        out.write(value == null
		                ? "".getBytes("UTF-8")
		                : value.getBytes("UTF-8"));

		        out.writeBytes("\r\n");
		    }
		    
		    private void writeFileField(
		            DataOutputStream out,
		            String boundary,
		            String fieldName,
		            File file) throws Exception {

		        //out.writeBytes("--" + boundary + "\r\n");
		        out.write(("--" + boundary + "\r\n").getBytes("UTF-8"));
		        out.writeBytes(
		                "Content-Disposition: form-data; name=\"" +
		                fieldName +
		                "\"; filename=\"" +
		                file.getName() +
		                "\"\r\n");

		        out.writeBytes(
		                "Content-Type: application/octet-stream\r\n");

		        out.writeBytes("\r\n");

		        FileInputStream fis = new FileInputStream(file);
		        byte[] buffer = new byte[8192];
		        int len;

		        while ((len = fis.read(buffer)) != -1) {
		            out.write(buffer, 0, len);
		        }

		        fis.close();
		        out.writeBytes("\r\n");

		    }
		    	    
		    /*ASINCRONO*/
		    public HttpResponse postForm(String urlString,HttpParams params) throws Exception {		    	
		    	if (params.hasFiles()) {
		    		Log.e("HTTP", "USANDO MULTIPART");
		            return postMultipart(urlString,params);
		        }
		    	 Log.e("HTTP", "USANDO URLENCODED");
		    	return postForm(urlString, params.toMap());
	    	}		    
		    
		    /*SINCRONO*/
		    public void postAsync(
		            final String url,
		            final HttpParams params,
		            final HttpCallback callback) {
		    	
		        //postAsync(url, params.toMap(), callback);
		        executeAsync(
		                new HttpRequest() {
		                    @Override
		                    public HttpResponse execute() throws Exception {
		                        return postForm(url, params);
		                    }
		                },
		                callback
		            );
		    }
		    		    			
		    //GET
		    /************/		    
		    /*ASINCRONO*/
		    public HttpResponse getForm(String urlString) throws Exception {
		    	cancelled = false;
		        configurarAutenticacion();
		        HttpsURLConnection conn = null;

		        try {
		            URL url = new URL(urlString);
		            conn = (HttpsURLConnection) url.openConnection();
		            currentConnection = conn;
		            conn.setRequestMethod("GET");
		            conn.setConnectTimeout(CONNECT_TIMEOUT);
		            conn.setReadTimeout(READ_TIMEOUT);

		            conn.setDoInput(true);
		            conn.setRequestProperty("Accept", "application/json");

		            String auth = usuario + ":" + password;
		            String basic = Base64.encodeToString(
		                    auth.getBytes("UTF-8"),
		                    Base64.NO_WRAP);

		            conn.setRequestProperty("Authorization","Basic " + basic);
		            int status = conn.getResponseCode();

		            InputStream is;

		            if (status >= HttpURLConnection.HTTP_BAD_REQUEST) {
		                is = conn.getErrorStream();
		            } else {
		                is = conn.getInputStream();
		            }

		            String body = readStream(is);
		            return new HttpResponse(status, body);

		        } finally {
		            if (conn != null) {
		                conn.disconnect();
		            }
		            
		            currentConnection = null;
		        }
		    }
		    
		    /*SÍNCRONO*/
		    public void getAsync(
		            final String url,
		            final HttpCallback callback) {

		        executeAsync(
		            new HttpRequest() {
		                @Override
		                public HttpResponse execute() throws Exception {
		                    return getForm(url);
		                }
		            },
		            callback
		        );
		    }
		    
		    //MANEJADOR HILOS
		    private void executeAsync(
		            final HttpRequest request,
		            final HttpCallback callback) {
		        new Thread(new Runnable() {
		            @Override
		            public void run() {
		                try {
		                    final HttpResponse response = request.execute();
		                    if (cancelled) {
		                        return;
		                    }

		                    if (callback != null) {
		                        mainHandler.post(new Runnable() {
		                           @Override
		                           public void run() {
		                           //callback.onSuccess(response);
		                            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
		                                  callback.onSuccess(response);
		                                } else {
		                                  callback.onFailure(new HttpException(response.getStatusCode(),response.getBody()));
	                                    }
		                            }
		                        });
		                    }
		                } catch (final Exception e) {
		                    if (cancelled) {
		                        return;
		                    }

		                    if (callback != null) {
		                        mainHandler.post(new Runnable() {
		                            @Override
		                            public void run() {
		                                callback.onFailure(e);
		                            }
		                        });
		                    }
		                }
		            }
		        }).start();
		    }
		    		    
		    //MULTIPART
		    /************/
	        private HttpResponse postMultipart(
		            String urlString,
		            HttpParams params) throws Exception {

		        configurarAutenticacion();
		        HttpsURLConnection conn = null;
		        
		        long inicio = System.currentTimeMillis();/*Diagnostico*/
		        HttpDiagnostic.inicio("POST-MULTIPART", urlString);/*Diagnostico*/
		        
		        try {
		            URL url = new URL(urlString);
		            conn = (HttpsURLConnection) url.openConnection();
		            currentConnection = conn;

		            //String boundary = "===" + System.currentTimeMillis() + "===";
		            String boundary = "Boundary" + System.currentTimeMillis();

		            conn.setRequestMethod("POST");
		            conn.setDoInput(true);
		            conn.setDoOutput(true);
		            conn.setUseCaches(false);
		            //conn.setChunkedStreamingMode(0);
		            conn.setConnectTimeout(CONNECT_TIMEOUT);
		            conn.setReadTimeout(READ_TIMEOUT);
		            conn.setRequestProperty(
		                    "Content-Type",
		                    "multipart/form-data; boundary=" +
		                    boundary);

		            String auth = usuario + ":" + password;
		            Log.e("CREDENTIALES:->",""+auth);

		            String basic = Base64.encodeToString(auth.getBytes("UTF-8"),Base64.NO_WRAP);

		            conn.setRequestProperty("Authorization","Basic " + basic);

		            Log.e("CONTENT_TYPE:->",conn.getRequestProperty("Content-Type"));
		            Log.e("HEADER_AUTH:->", conn.getRequestProperty("Authorization"));
		            DataOutputStream out = new DataOutputStream(conn.getOutputStream());

		            for (Map.Entry<String, Object> e : params.toObjectMap().entrySet()) {
		                Object value = e.getValue();
		                if (value == null) {
		                    writeFormField(out,boundary,e.getKey(),"");
		                }else if (value instanceof File) {
		                    writeFileField(out,boundary,e.getKey(),(File) value);
		                }else if (value instanceof File[]) {
		                    File[] files = (File[]) value;
		                    for (File f : files) {
		                        writeFileField(out,boundary,e.getKey(),f);
		                    }
		                }else {
		                    writeFormField(out,boundary,e.getKey(),String.valueOf(value));
		                }
		            }
		            out.writeBytes("--" + boundary + "--\r\n");
		            out.flush();
		            out.close();
		            int status = conn.getResponseCode();

		            InputStream is;
		            if (status >= HttpURLConnection.HTTP_BAD_REQUEST) {
		                is = conn.getErrorStream();
		            } else {
		                is = conn.getInputStream();
		            }

		            String body = readStream(is);
		            HttpDiagnostic.fin("POST-MULTIPART",urlString,status,System.currentTimeMillis()-inicio);/*Diagnostico*/
		            return new HttpResponse(status,body);

		        }
				catch(Exception e){
				    HttpDiagnostic.error("POST-MULTIPART",urlString,e,System.currentTimeMillis()-inicio);/*Diagnostico*/
				    throw e;
				}		        
		        finally {
		            if (conn != null) {
		                conn.disconnect();
		            }
		            currentConnection = null;
		        }
		    }

		    
		    //DOWNLOAD
		    /***********/
	        private byte[] readBytes(InputStream is) throws IOException {
	            if (is == null) {
	                return new byte[0];
	            }

	            ByteArrayOutputStream bos = new ByteArrayOutputStream();

	            byte[] buffer = new byte[8192];
	            int len;

	            while ((len = is.read(buffer)) != -1) {
	                bos.write(buffer, 0, len);
	            }

	            is.close();
	            return bos.toByteArray();
	        }
	        
		    public void downloadAsync(
		            final String urlString,
		            final HttpParams params,
		            final BinaryHttpCallback callback) {
		        new Thread(new Runnable() {
		            @Override
		            public void run() {
		                try {
		                    final BinaryHttpResponse response = postBinary(urlString, params);
		                    if (cancelled) {
		                        return;
		                    }
		                    mainHandler.post(new Runnable() {
		                        @Override
		                        public void run() {
		                            if (response.getStatusCode() >= 200 &&
		                                response.getStatusCode() < 300) {
		                                callback.onSuccess(response);
		                            } else {
		                                callback.onFailure( new HttpException(response.getStatusCode(),  ""));
		                            }
		                        }
		                    });
		                } catch (final Exception e) {
		                    if (cancelled) {
		                        return;
		                    }
		                    mainHandler.post(new Runnable() {
		                        @Override
		                        public void run() {
		                        	callback.onFailure(e);
		                        }
		                    });
		                }
		            }
		        }).start();
		    }
		    
		    private BinaryHttpResponse postBinary(
		            String urlString,
		            HttpParams params) throws Exception {

		        configurarAutenticacion();
		        HttpsURLConnection conn = null;
		        
		        long inicio = System.currentTimeMillis();/*Diagnostico*/
		        HttpDiagnostic.inicio("POST-BINARY", urlString);/*Diagnostico*/
		        
		        try {
		            URL url = new URL(urlString);
		            conn = (HttpsURLConnection) url.openConnection();
		            currentConnection = conn;
		            conn.setRequestMethod("POST");
		            conn.setConnectTimeout(CONNECT_TIMEOUT);
		            conn.setReadTimeout(READ_TIMEOUT);
		            conn.setDoOutput(true);
		            conn.setDoInput(true);
		            conn.setRequestProperty(
		                    "Content-Type",
		                    "application/x-www-form-urlencoded");

		            String auth = usuario + ":" + password;
		            String basic = Base64.encodeToString(auth.getBytes("UTF-8"),Base64.NO_WRAP);

		            conn.setRequestProperty("Authorization","Basic " + basic);
		            OutputStream os = conn.getOutputStream();
		            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
		            writer.write(buildQuery(params.toMap()));

		            writer.flush();
		            writer.close();
		            os.close();

		            int status = conn.getResponseCode();
		            InputStream is;

		            if (status >= HttpURLConnection.HTTP_BAD_REQUEST) {
		                is = conn.getErrorStream();
		            } else {
		                is = conn.getInputStream();
		            }
		            byte[] data = readBytes(is);
		            HttpDiagnostic.fin("POST-BINARY",urlString,status,System.currentTimeMillis()-inicio);/*Diagnostico*/
		            return new BinaryHttpResponse(status, data);

		        }
				catch(Exception e){
				    HttpDiagnostic.error("POST-BINARY",urlString,e,System.currentTimeMillis()-inicio);/*Diagnostico*/
				    throw e;
				}		        
		        finally {
		            if (conn != null) {
		                conn.disconnect();
		            }
		            currentConnection = null;
		        }

		    }
		    
		    
			public void cancel() {
				cancelled = true;
			    try {
			        if (currentConnection != null) {
			            currentConnection.disconnect();
			        }
			    } catch (Exception e) {
			        Log.e("HTTP", "Error cancelando conexión", e);
			    }
			}
		    //ENVIARA
//		    HttpParams params = new HttpParams();
//		    params.put("usuario", usuario);
//		    params.put("modo", "1");
//		    params.put("json", json);
//		    params.put("file", listOfFiles);
		    
		    
}
