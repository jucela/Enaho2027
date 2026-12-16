package gob.inei.enaho2027.activity;

import gob.inei.enaho2027.R;
import util.android.AndroidUtil;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;

public class VerificarAplicacionesActivity 
extends Activity
{

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		setContentView(R.layout.activity_verificar_aplicaciones);
			
		inicializar();
	}
	
	private void inicializar() {
		inicializar(R.id.imgWPSOffice,R.id.chkWPSOffice,"cn.wps.moffice_eng");
		inicializar(R.id.imgCalculator,R.id.chkCalculator,"pnapp.pncalc.free");
		inicializar(R.id.imgDisk,R.id.chkDisk,"com.google.android.diskusage");
		inicializar(R.id.imgAnydesk,R.id.chkAnydesk,"com.anydesk.anydeskandroid");
		inicializar(R.id.imgGboard,R.id.chkGBoard,"com.google.android.inputmethod.latin");
		inicializar(R.id.imgGoogle,R.id.chkGoogle,"com.google.android.googlequicksearchbox");
		inicializar(R.id.imgMiBitel,R.id.chkMiBitel,"com.bitel.selfcare");		
		inicializar(R.id.imgGpsTest,R.id.chkGpsTest,"com.chartcross.gpstest");		
		
	}
	
	private void inicializar(int btnImgId, int chkId, final String packageName) {
		ImageButton btnimg = (ImageButton) findViewById(btnImgId);
		final CheckBox chk = (CheckBox) findViewById(chkId);
		chk.setChecked(AndroidUtil.isAppInstalada(getApplicationContext(), packageName));
		chk.setClickable(false);
		btnimg.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
//				if(AndroidUtil.isAppInstalada(getApplicationContext(), packageName)) {					
//					Toast.makeText(getApplicationContext(),"'"+chk.getText()+"' ya se encuentra instalado", Toast.LENGTH_LONG).show();        		         	     	     	
//         		}   else { 
//         			VerificarAplicacionesActivity.this.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + packageName)));
//         		}
				
				VerificarAplicacionesActivity.this.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + packageName)));
				
			}
		});
	}

	@Override
	protected void onResume() {		
		super.onResume();
		inicializar();
	}
	
	

}
