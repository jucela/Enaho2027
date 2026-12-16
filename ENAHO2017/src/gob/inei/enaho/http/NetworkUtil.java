package gob.inei.enaho.http;

import java.net.HttpURLConnection;
import java.net.URL;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

public class NetworkUtil {

    /**
     * Verifica si el dispositivo tiene una red activa.
     * Puede ser Wi-Fi o datos móviles.
     */
    public static boolean isNetworkAvailable(Context context) {

        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

            if (connectivityManager == null) {
                Log.e("NETWORK", "ConnectivityManager es null");
                return false;
            }

            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();

            if (networkInfo != null && networkInfo.isConnected()) {

                if (networkInfo.getType() == ConnectivityManager.TYPE_WIFI) {
                    Log.e("NETWORK", "CONEXION: WIFI");
                } else if (networkInfo.getType() == ConnectivityManager.TYPE_MOBILE) {
                    Log.e("NETWORK", "CONEXION: DATOS MOVILES");
                } else {
                    Log.e("NETWORK", "CONEXION: OTRO TIPO");
                }
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
            Log.e("NETWORK_ERROR","Error verificando conexion: " + e);
        }
        Log.e("NETWORK", "SIN CONEXION DE RED");
        return false;
    }


    /**
     * Verifica si realmente existe acceso a Internet.
     *
     * Esta llamada realiza una conexion de red, por lo que NO debe
     * ejecutarse en el hilo principal.
     */
    public static boolean isInternetAvailable() {
        HttpURLConnection connection = null;
        try {
            URL url = new URL("https://webapp.inei.gob.pe");

            connection = (HttpURLConnection) url.openConnection();

            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);
            connection.setRequestMethod("HEAD");
            connection.setUseCaches(false);

            int responseCode = connection.getResponseCode();

            Log.e("INTERNET","HTTP RESPONSE: " + responseCode);

            return responseCode >= 200 && responseCode < 400;

        } catch (Exception e) {
            Log.e("INTERNET_ERROR","No hay acceso a Internet: " + e);
            return false;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
