package gob.inei.enaho2027.activity;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho2027.R;
import paul.arian.fileselector.FileSelectionActivity;
import util.android.AndroidUtil;
import util.android.sqlite.SQLiteUtil;

public class AdminActivity extends Activity {

	private static final int RESTAURAR_BD = 1;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);		
		setContentView(R.layout.activity_admin);		
		Button btnRestaurarBD = (Button) findViewById(R.id.btnRestaurarBD);		
		btnRestaurarBD.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
				Intent intent = new Intent(getBaseContext(), FileSelectionActivity.class);
			
				File dirInicial = Configuracion.DIRECTORIO_COPIABD;
				
				intent.putExtra(FileSelectionActivity.START_FOLDER,dirInicial.toString());
				intent.putExtra("FILTER_EXTENSION", new String[] { "db", "zip" });
				startActivityForResult(intent, RESTAURAR_BD);	
			}
		});
	}
	
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		//if (resultCode != RESULT_OK)
		//	return;
		ArrayList<File> files = (ArrayList<File>) data
				.getSerializableExtra(FileSelectionActivity.FILES_TO_UPLOAD);
		
		if (files != null && files.size() == 0) {
			AndroidUtil.mostrarToast(getBaseContext(), "Ning\u00fan archivo ha sido seleccionado");
		}
		
		if (requestCode == RESTAURAR_BD) {
			try {
				File file = files.get(0);
				String bdname = AppContext.getNombreBaseDatos();
				SQLiteUtil.recuperarBD(getApplicationContext(),
	        			file.getAbsolutePath(), 
	        			bdname);
	        } catch (IOException e) {
	            Log.e(this.getClass().toString(), e.getMessage(), e);
	        }
		}
	}
}
