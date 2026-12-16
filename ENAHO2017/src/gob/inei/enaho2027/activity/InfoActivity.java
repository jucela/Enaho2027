package gob.inei.enaho2027.activity;

import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.util.MensajeException;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.OnLeerArchivoListener;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.http.ConsultaInfoListener;
import gob.inei.enaho.http.ConsultaSubidosListener;
import gob.inei.enaho.http.EnahoHttpClient;
import gob.inei.enaho.model.domain.info.ConsultaInfo;
import gob.inei.enaho.model.domain.reporte.Archivo;
import gob.inei.enaho.model.domain.reporte.ReporteSubidosDialog;
import gob.inei.enaho.model.domain.reporte.ReporteSubidosListener;
import gob.inei.enaho.model.entity.CargoEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;

import java.io.IOException;
import java.net.SocketException;
import java.util.List;

import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.android.window.ScrollDialog;
import util.exception.ManejarExcepcion;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TableRow;
import android.widget.TextView;

public class InfoActivity 
extends Activity 
implements ReporteSubidosListener, ManejarExcepcion
{

	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	private SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();

	private TextView txtCorreo; 
	private Button   btnCorreo;	
	private Button   btnBuzon;	
	private TextView txtUsuarioMonitoreo;
	private Button 	 btnMonitoreo;	
	private TextView txtUsuarioIntegrado;
	private Button   btnIntegrado;	
	private Button   btnConsultaExportacion;	
	private Button   btnPlanRecorridos;	
	private Button   btnIdentificar;
	private Button   btnAplicaciones;
	private String   urlAPK;
	private TextView txtDescargar;
	private Button   btnDescargaApp;
	private ConsultaInfo informante;
	
	private EnahoHttpClient httpClient;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);		
		setContentView(R.layout.activity_info);
		
		txtCorreo 				= (TextView)findViewById(R.id.txtCorreoInformatica);		
		btnCorreo 				= (Button) findViewById(R.id.btnCorreoInformatica);
		txtUsuarioMonitoreo 	= (TextView)findViewById(R.id.txtUsuarioMonitoreo);	
		btnMonitoreo 			= (Button) findViewById(R.id.btnAbrirSistemaMonitoreo);
		txtUsuarioIntegrado 	= (TextView)findViewById(R.id.txtUsuarioIntegrado);
		btnIntegrado 			= (Button) findViewById(R.id.btnAbrirSistemaIntegrado);
		btnBuzon 				= (Button) findViewById(R.id.btnBuzon);
		btnConsultaExportacion 	= (Button) findViewById(R.id.btnConsultaExportacion);
		btnPlanRecorridos 		= (Button) findViewById(R.id.btnPlanRecorrido);
		btnIdentificar    		= (Button) findViewById(R.id.btnIdentificar);
		btnAplicaciones         = (Button) findViewById(R.id.btnAplicaciones);
		txtDescargar            = (TextView) findViewById(R.id.txtDescargar);
		btnDescargaApp    		= (Button) findViewById(R.id.btnDescargar);
		
		setSoloLectura(txtCorreo);
		setSoloLectura(txtUsuarioMonitoreo);
		setSoloLectura(txtUsuarioIntegrado);
		
		httpClient = new EnahoHttpClient();
		
		try {
		
			//final ConsultaInfo info = enahoWebService.invokeConsultaInfo(this, AppContext.getDniUsuarioLogueado());			
			enahoWebService.invokeConsultaInfo(httpClient,this, AppContext.getDniUsuarioLogueado(),new ConsultaInfoListener() {
	            @Override
	            public void onSuccess(ConsultaInfo info) {
	                Log.e("SUCCES_INFO",info.getCorreoInformatica());	                
	                informante = info;
	                txtCorreo.setText(info.getCorreoInformatica());
	                txtUsuarioIntegrado.setText(info.getUsuarioSistemaIntegrado());
	                txtUsuarioMonitoreo.setText(info.getUsuarioSistemaMonitoreo());
	            }
	            @Override
	            public void onFailure(Exception e) {
	            	//Log.e("ONFAILURE_INFO", "ERROR", e);
					//AlertDialog alertDialog = dialogMensaje(InfoActivity.this,"aviso","Hubo un error, revise su conexion o intente en unos instantes1");
			        //alertDialog.show();
	                
	            }
	        });				
			
			btnCorreo.setOnClickListener(new View.OnClickListener() {			
				@Override
				public void onClick(View arg0) {
					try {
						String correo = txtCorreo.getText().toString();
						if(!StringUtil.esVacioONulo(correo)) {
							final PersonalEntity p = personalService.findByUsuario(AppContext.getNombreUsuarioLogueado());						
							Intent intent = new Intent(Intent.ACTION_SEND);
							intent.setType("text/email");
							
							intent.putExtra(Intent.EXTRA_EMAIL, new String[] {correo});
							intent.putExtra(Intent.EXTRA_SUBJECT, "");//Asunto						
																	  
							Spanned sp;
							if(p!=null) {
								final OdeiEntity o = segmentacionService.getOdei(p.odei);
								final CargoEntity c = personalService.findCargo(p.cargo);
								sp = Html.fromHtml(new StringBuilder()									
							    .append("<html>")
							    .append("Equipo de Informática").append("<br/>")
							    .append("<br/>")
							    .append("<br/>")
							    .append("<br/>")
							    .append("Atentamente").append("<br/>")
							    .append(p.nombre+" "+p.apepaterno).append("<br/>")
							    .append("Cargo: ").append(c.nomcargo).append("<br/>")
							    .append("ODEI: ").append(o.toString()).append("<br/>")
							    .append("</html>").toString());
							}
							else {
								sp = Html.fromHtml(new StringBuilder()									
							    .append("<html>")
							    .append("Equipo de Informática").append("<br/>")
							    .append("<br/>")
							    .append("<br/>")
							    .append("<br/>")
							    .append("Atentamente").append("<br/>")
							    .append("</html>").toString());
							}
							intent.putExtra(Intent.EXTRA_TEXT,sp);//Cuerpo del mensaje
							
							startActivity(Intent.createChooser(intent, "Enviar correo"));
						}	
					}
					catch(Exception e) {
						manejarExcepcion(e);
					}
				}
			});
			
			btnIntegrado.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					Log.e("URL_ INTEGRADO:","xxx");
					String url = "https://webapp.inei.gob.pe:8443/EnahoWeb/dispatcher?controller=usuario&action=welcome";
					if(informante != null && !StringUtil.esVacioONulo(informante.getUrlSistemaIntegrado())) {
						url= informante.getUrlSistemaIntegrado();
					}
					Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
					startActivity(browserIntent);
				}
			});
			
			btnMonitoreo.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					String url = "https://webapi.inei.gob.pe/enaho/";
					if(informante != null && !StringUtil.esVacioONulo(informante.getUrlSistemaMonitoreo())) {
						url= informante.getUrlSistemaMonitoreo();
					}
					Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
					startActivity(browserIntent);
				}
			});
			
			btnBuzon.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					Intent i = new Intent(InfoActivity.this, MensajesFragmentActivity.class);
					startActivity(i);					
				}
			});
			
			btnConsultaExportacion.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					String usuario = AppContext.getNombreUsuarioLogueado();	
			      	final ProgressDialog prgDialog = new ProgressDialog(getActivity());
					prgDialog.setMessage("Consultando archivos subidos al servidor,Por favor espere...");
					prgDialog.setIndeterminate(false);
					prgDialog.setCancelable(false);
			        prgDialog.show();
			        try {
						enahoWebService.invokeConsultaUploadExportacion(InfoActivity.this,usuario,new ConsultaSubidosListener() {						
							@Override
							public void onSuccess(List<Archivo> lista) {
								prgDialog.dismiss();
								abrirDialog(lista);
							}							
							@Override
							public void onFailure(Exception e) {
								prgDialog.dismiss();
		                        AlertDialog alertDialog = dialogMensaje(InfoActivity.this,"Aviso","Hubo un error, revise su conexion o intente en unos instantes2");
		                        alertDialog.show();								
							}
						} );
					} catch (Exception e) {
						e.printStackTrace();
					}				
				}
			});
			
			btnPlanRecorridos.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					Intent i = new Intent(InfoActivity.this, PlanRutaFragmentActivity.class);
					startActivity(i);
				}
			});
			
			btnIdentificar.setOnClickListener(new View.OnClickListener() {				
				@SuppressLint("SetJavaScriptEnabled") @Override
				public void onClick(View arg0) {
					String url = "https://www.inei.gob.pe/estadisticas/encuestas/";
					if(informante != null && !StringUtil.esVacioONulo(informante.getUrlIdentificarEncuestador())){
						url = informante.getUrlIdentificarEncuestador();
					}					
					Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
					startActivity(browserIntent);					
				}
			});
			
			
			btnAplicaciones.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					Intent i = new Intent(InfoActivity.this, VerificarAplicacionesActivity.class);
					startActivity(i);
				}
			});
			
			consultarApkFTP();

			btnDescargaApp.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View arg0) {
					try {
						EnahoUtil.descargarAPK(InfoActivity.this, urlAPK);
					} catch (SocketException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			});
			
			if(!Configuracion.FUNCIONALIDAD_SERVIDOR_ENVIAR_BACKUP) {
				((TableRow)btnConsultaExportacion.getParent()).setVisibility(View.GONE);
			}
			
			
		} catch(Exception e) {
			manejarExcepcion(e);
		}
	}
	
	private void setSoloLectura(TextView tv) {
		tv.setTypeface(null, Typeface.BOLD);
		tv.setTextColor(getResources().getColor(R.color.blue));
		tv.setCursorVisible(false);
		tv.setFocusable(false);
		tv.setFocusableInTouchMode(false);
	}

	@Override
	public Context getActivity() {
		return this;
	}

	@Override
	public void abrirDialog(List<Archivo> lista) {
		ReporteSubidosDialog diag = new ReporteSubidosDialog(this,lista);
		diag.setTitle("Reporte de backups subidos al servidor");
		diag.show();
	}	
		
	public void manejarExcepcion(Exception e) {
		if(e instanceof MensajeException) {
			mostrarDialogo(e.getMessage(),null);
		}else {
			ToastMessage.msgBox(this, "ERROR: "+e.getMessage(),
					ToastMessage.MESSAGE_ERROR,
					ToastMessage.DURATION_LONG);	
			Log.e("CuestionarioActivity", "ERROR: ", e);
			//e.printStackTrace();
		}
	}
	
	public final void mostrarDialogo(String mensaje, OnAceptarCancelarListener listener) {
		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(this,this);
		d.setTitle("Advertencia");
		d.setMensaje(mensaje);
		d.setOnAceptarCancelarListener(listener);
		d.show();
	}
	
	public void consultarApkFTP(){
        new Thread(new Runnable() {
            @Override
            public void run() {
              try {
      			EnahoUtil.leerUltimoAPK(new OnLeerArchivoListener() {				
    				@Override
    				public void onLeerArchivo(String ruta,final String archivo) {
    					urlAPK = ruta+"/"+archivo;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                            	txtDescargar.setText(txtDescargar.getText()+":\n"+archivo);
                            }
                        });
    				}
    			});
                } catch (final Exception e) {
                    Log.e("FTP", "Error leyendo APK", e);
                }
            }
        }).start();
	}
	
	private AlertDialog dialogMensaje(Context context,String titulo,String mensaje) {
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
	
	public void consultarBackupSubidos(){
      	final ProgressDialog prgDialog = new ProgressDialog(this);
		prgDialog.setMessage("Consultando archivos subidos al servidor,Por favor espere...");
		prgDialog.setIndeterminate(false);
		prgDialog.setCancelable(false);
        prgDialog.show();
	}
	
	@Override
	protected void onStop() {
		super.onStop();
	    if (httpClient != null) {
	        httpClient.cancel();
	    }
	}
}
