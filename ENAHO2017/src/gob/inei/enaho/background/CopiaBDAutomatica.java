package gob.inei.enaho.background;


import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.dao.MyDatabaseHelper;

import java.io.File;
import java.io.IOException;

import android.app.Activity;
import android.os.AsyncTask;
import android.util.Log;

public class CopiaBDAutomatica 
extends AsyncTask<String, String, String> 
{
	
	private Activity activity;
	private boolean generado; 
	private final String archivo;
	
	public CopiaBDAutomatica(Activity activity, String archivo) {
		super();
		this.activity = activity;
		this.archivo = archivo;
	}

	protected void onPreExecute() {
		super.onPreExecute();
	}

	protected String doInBackground(String... args) {
		generado = false;
		creaCopiaSDExterna();
		return null;
	}
	
	protected void onPostExecute(String file_url) {
		if(generado)
			ToastMessage.msgBox(activity, "Copia BD generada en memoria MicroSD", ToastMessage.MESSAGE_INFO,ToastMessage.DURATION_LONG);
	}

	public void creaCopiaSDExterna() {
		
		File[] files = activity.getExternalFilesDirs("/");
		
		if(files.length>1 && files[1]!=null) {
		
		File carpetaExterna = new File(files[1].getParent(),"CopiaSeguridad");
		if (!carpetaExterna.exists()) {
			carpetaExterna.mkdirs(); 
		}
				File dst = new File(carpetaExterna,archivo);
				
				try {
					if (dst.exists()) {
						dst.delete();
					}
					dst.createNewFile();
					
					
				} catch (IOException e) {
					Log.e("IOException", "exception en el metodo createNewFile()");
				}
		
				String rutaBD = activity.getApplicationContext().getDatabasePath( 
						MyDatabaseHelper.DATABASE_NAME).getAbsolutePath();
		
				try {
					Util.copyZip(new File(rutaBD), dst);
					generado = true;
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}		
		
	}	
	
}
