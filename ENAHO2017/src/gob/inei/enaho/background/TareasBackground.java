package gob.inei.enaho.background;

import android.os.AsyncTask;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.service.Enaho01AService;

public class TareasBackground 
extends AsyncTask<String, String, String> 
{
	
	public TareasBackground() {
		super();
	}

	protected void onPreExecute() {
		super.onPreExecute();
	}

	protected String doInBackground(String... args) {
		Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
		if (Configuracion.FUNCIONALIDAD_CIIU_CAP500) {
			//Cargando Diccionario de actividades
			AppContext.getServices().setDiccionarioOcupacion(enaho01AService.findDiccionarioActividad());
		}
				
//		try {
//			enaho01AService.corregirP500C_OtrosItem4();
//			//hogarService.corregirData()
//		} catch (SQLException e) {
//			manejarExcepcion(e);
//		}
		
		return null;
	}

//	private void manejarExcepcion(SQLException e) {
//		Log.e(this.getClass().toString(), e.toString(),e);
//	}

	protected void onPostExecute(String file_url) {
		//ToastMessage.msgBox(activity, "Copia BD generada", ToastMessage.MESSAGE_INFO,ToastMessage.DURATION_LONG);
	}

}