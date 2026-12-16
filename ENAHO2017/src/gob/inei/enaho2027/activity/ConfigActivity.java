package gob.inei.enaho2027.activity;

import java.io.InputStream;
import java.sql.SQLException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import android.app.Activity;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.util.MensajeException;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dao.MyDatabaseHelper;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.sqlite.SQLiteUtil;
import util.exception.ManejarExcepcion;
import util.patron.command.Command1;

public class ConfigActivity 
extends Activity 
implements ManejarExcepcion
{
	
	
//	private CheckBox chkCuestionarioReentrevista;
	private CheckBox chkDetectarAPK;
//	private Button correccion_up2_12;
	private Button correccion_cv;
	private Button correccion_upgrade;
	private EditText etDesde;
	private EditText etHasta;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);		
		setContentView(R.layout.activity_configuracion);
					
		chkDetectarAPK = (CheckBox) findViewById(R.id.chkDetectarAPK);	
		chkDetectarAPK.setChecked(Preferencias.getDetectarAPK(this));		
		chkDetectarAPK.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean arg1) {
				Preferencias.setDetectarAPK(ConfigActivity.this,arg1);
			}
		});
						
		correccion_cv = (Button) findViewById(R.id.correccion_cv);
		correccion_cv.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
				cerrarVisitas(ConfigActivity.this,ConfigActivity.this);
				mostrarDialog("Realizado");
			}
		});
		
		etDesde = (EditText) findViewById(R.id.etDesde);
		etHasta = (EditText) findViewById(R.id.etHasta);
		
		correccion_upgrade = (Button) findViewById(R.id.correccion_upgrade);
		correccion_upgrade.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {				
				MyDatabaseHelper openHelper = AppContext.getServices().getOpenHelper();				
				try {
					SQLiteUtil.executeTransaccion(openHelper, new Command1<SQLiteDatabase>() {			
						@Override
						public void execute(SQLiteDatabase db) throws Exception {
							String tag = "SQLSTATEMENT";
							
							String sDesde = etDesde.getText().toString();
							int desde;
							if(StringUtil.esVacioONulo(sDesde)) {
								desde = 2;
							}
							else {
								desde = StringUtil.StringtoInt(sDesde);
							}
							
							String sHasta = etHasta.getText().toString();
							int hasta;
							if(StringUtil.esVacioONulo(sHasta)) {
								hasta = MyDatabaseHelper.upgrades.length+1;
							}
							else {
								hasta = StringUtil.StringtoInt(sHasta);
							}
							
							for(int v=desde; v<=hasta; v++) {
								cargarXML(db, MyDatabaseHelper.upgrades[v-2], tag, true);
							}
							mostrarDialog("Realizado");
						}
					});
				} catch (SQLException e) {
					manejarExcepcion(e);
				}
				
				
			}
		});		
				
	}
	
	public static void cerrarVisitas(ManejarExcepcion manejarExcepcion, Context ctx) {		
		try {
			AppContext.getServices().getViviendaService().cerrarVisitasNoCerradas();			
		} catch (Exception e) {
			manejarExcepcion.manejarExcepcion(e);
		}
	}
	
	public void manejarExcepcion(Exception e) {
		Log.e("PageChangeListener", "ERROR PageChangeListener: ", e);
		//e.printStackTrace();
		if(e instanceof MensajeException) {
			mostrarDialog(e.getMessage());			
		}
		else {
			ToastMessage.msgBox(this, "ERROR PageChangeListener: "+e.getMessage(),
					ToastMessage.MESSAGE_ERROR,
					ToastMessage.DURATION_LONG);			
		}
	}
	
	private void mostrarDialog(String mensaje) {
		Respondible r = new Respondible() {
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				
			}
		}; 
		
		DialogComponent dialog= new DialogComponent(this, r,
                TIPO_DIALOGO.NEUTRAL, this.getResources().getString(R.string.app_name),
                mensaje, TIPO_ICONO.ALERT);  
        //dialog.put("marco", vivienda);  
  		dialog.showDialog();
	}
		
	private void cargarXML(SQLiteDatabase db, int xml, String tag, boolean lanzarExcepcion) throws Exception {		
		String sql;
		int i;
		DocumentBuilder dbuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		InputStream in = this.getResources().openRawResource(xml);			
		Document doc = dbuilder.parse(in, null);
		NodeList statements = doc.getElementsByTagName(tag);
		for (i=0; i<statements.getLength(); i++) {
			sql = statements.item(i).getChildNodes().item(0).getNodeValue();
			
			if(!sql.trim().isEmpty())//Ramon
				db.execSQL(sql);
		}
	}
}
