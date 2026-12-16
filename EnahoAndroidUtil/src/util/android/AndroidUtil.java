package util.android;


//Controles. Visualizar/Ocultar un control en un layout
//http://yoandroido.blogspot.com/2012/05/controles-visualizarocultar-un-control.html

import util.patron.command.Command1;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.util.Log;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Toast;

/**
*
* @author Ramón De la Cruz Lázaro
*/
public abstract class AndroidUtil 
{		
	
	public static String getVersionName(Context context) throws NameNotFoundException {
		PackageInfo pinfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
		return pinfo.versionName;
	}
	
	/**
	 * Activación EXPLICITA
	 */
	public static void abrirActivity(Context context, Class<?> activityClass) {
		Intent i = new Intent(context,activityClass);
		context.startActivity(i);
	}
	
	//El teclado se oculta solo para la actividad invocada
	public static void ocultarTeclado(Activity activity) {
		activity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
    }
	
	public static void ocultarTeclado(Dialog dialog) {
		dialog.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
	}	
	
	public static void mostrarToast(Context context, String mensaje) {
		Toast toast = Toast.makeText(context,mensaje,Toast.LENGTH_LONG);
		toast.setGravity(Gravity.CENTER|Gravity.CENTER, 0, 0);
		toast.show();
	}
	
	public static void mostrarExcepcionEnToast(Context context, Exception e) {
		//Log.d(TAG,e.getMessage());
		//Aplicacion.log(e);
		mostrarToast(context,"ERROR: "+e.toString());
		mostrarExcepcionEnLogCat(e);		
	}
	
	public static void mostrarExcepcionEnLogCat(Exception e) {
		Log.e("CuestionarioActivity", "ERROR: ", e);//Lo muestra como error
		//e.printStackTrace();//lo muestra como Warning
	}
	
	/*
	public static void mostrarExcepcionEnDialog(Context context, Exception e) {
		final Dialog dialog = new Dialog(context);
		dialog.setContentView(R.layout.dialog_error);
		dialog.setTitle("ERROR");		
		TextView tv = (TextView) dialog.findViewById(R.id.tvMensaje);
		tv.setText(ExceptionUtil.getStackTrace(e));
						
		dialog.show();
		
		e.printStackTrace();
		
		ThreadUtil.dormirHilo(5*1000);
	}*/


	
	public static void escribirPreferencias(Activity activity, String nombre, Command1<SharedPreferences.Editor> comando) throws Exception  {
		SharedPreferences sharedPref = activity.getSharedPreferences(nombre,Context.MODE_PRIVATE);
		SharedPreferences.Editor editor = sharedPref.edit();		
		//editor.putInt("abc", 1);
		comando.execute(editor);
		editor.commit();
	}
	
	public static SharedPreferences leerPreferencias(Activity activity, String nombre) {
		return activity.getSharedPreferences(nombre,Context.MODE_PRIVATE);
	}
	
	//isAppInstalled("com.simexusa.campusmaps_full");
	//https://stackoverflow.com/questions/3922606/detect-an-application-is-installed-or-not
	public static boolean isAppInstalada(Context context, String packageName) {
	    try {
	    	context.getPackageManager().getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
	    } catch (PackageManager.NameNotFoundException e) {
	    	return false;
	    }
	    return true;
	}

	
	
}
