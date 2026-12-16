package gob.inei.enaho.background;


import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.database.SQLException;
import android.os.AsyncTask;
import android.util.Log;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

public class Inicializacion extends AsyncTask<String, String, String> implements
		Respondible {
	private Activity activity;
	private ProgressDialog pDialog;
	//private UsuarioService usuarioService;

	//private static final String ns = null;
	private String msg;
	private String titulo;
//	private UsuarioEntity usuarioLogueado;
	private String usuario, clave;
	private ModoLogueoSistemaEntrevistas modo;
	private SubsistemaSistemaEntrevistas tipo;
	private String pin;
	
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	
//	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	private boolean validado;

	public Inicializacion(Activity activity) {
		super();
		this.activity = activity;
		this.titulo = activity.getResources().getString(R.string.app_name);
		this.validado = false;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}
	
	public void setModoLogueo(ModoLogueoSistemaEntrevistas modo) {
		this.modo = modo;
	}
	
	public void setTipoBaseDatos(SubsistemaSistemaEntrevistas tipo) {
		this.tipo = tipo;
	}
	
	public void setPin(String pin) {
		this.pin = pin;
	}

	protected void onPreExecute() {
		super.onPreExecute();
		pDialog = new ProgressDialog(this.activity);
		pDialog.setMessage("Iniciando aplicación. Por favor espere...");
		pDialog.setIndeterminate(false);
		pDialog.setCancelable(false);
		pDialog.show();
	}

	protected String doInBackground(String... args) {
		try {
			loguear();			
		} catch (NullPointerException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			msg = "Error de ausencia de datos.";
		} catch (SQLException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			msg = e.getMessage();
		} catch (Exception e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			msg = e.getMessage();
		} finally {
		}
		return null;
	}

	private void loguear() throws Exception {
		EnahoUtil.verificarGpsActivado(activity);		
		
		PersonalEntity usuarioLogueado = personalService.findByUsuarioClave(usuario,clave);		
//		PersonalEntity usuarioLogueado = personalService.findByUsuarioClave("MZEA","190674");		
		//AppContext.setUsuarioLogueado(usuarioLogueado);		
		AppContext.setModoLogueo(activity,modo);
		AppContext.setSubsistema(activity,tipo);
		AppContext.setPIN(pin);		
		Configuracion.FUNCIONALIDAD_CONGLOMERADO_PRUEBA = false;
		
		if (usuarioLogueado == null) {
			throw new Exception("Usuario o clave no existe.");
		}
		else {
			
			if(EnahoUtil.esCargoParaSupervision(usuarioLogueado.cargo)) {
				usuarioLogueado.movil = "1";
				usuarioLogueado.reentrevista = "1";
			}
			
			if(!"1".equals(usuarioLogueado.reentrevista) && !"1".equals(usuarioLogueado.movil))
				usuarioLogueado.movil = "1";			
			
			if(EnahoUtil.aplicarSubsistemaReentrevista(activity)) {
				if(!"1".equals(usuarioLogueado.reentrevista))
					throw new Exception("Usuario no tiene permisos para Reentrevista.");
			}
			else {
				if(!"1".equals(usuarioLogueado.movil)) {//no es modo encuestador
					//throw new Exception("Usuario no tiene permisos para Entrevista.");
					Configuracion.FUNCIONALIDAD_CONGLOMERADO_PRUEBA = true;
				}
			}
			
			if(tipo==SubsistemaSistemaEntrevistas.SUPERVISION && !usuarioLogueado.usuario.equals(Configuracion.USUARIO_SIS)) {		
				if(!Configuracion.CARGOS_SUBSISTEMA_SUPERVISION.contains(usuarioLogueado.cargo)) {
					throw new Exception("Usuario no permitido para la base de supervisión.");
				}
			}
			
			TareasBackground i = new TareasBackground();
			i.execute();
		}
		AppContext.setUsuarioLogueado(usuarioLogueado);		
		
		msg = "Bienvenido " + AppContext.getNombreUsuarioLogueado() + ".\nModo "+AppContext.geModoLogueo(activity)+"\nSubsistema "+AppContext.getSubsistema(activity);	
		validado = true;
	}

	protected void onPostExecute(String file_url) {
		pDialog.dismiss();
		this.activity.runOnUiThread(new Runnable() {
			public void run() {
				DialogComponent dlg = new DialogComponent(activity,
						Inicializacion.this,
						DialogComponent.TIPO_DIALOGO.NEUTRAL, titulo, msg);
				dlg.showDialog();
			}
		});
	}

//	private UsuarioService getUsuarioService() {		
//		return AppContext.getServices().getUsuarioService();
//	}

	@Override
	public void onCancel() {
		// TODO Auto-generated method stub

	}

	@Override
	public void onAccept() {
//		if (App.getInstance().getUsuario() == null) {
//			return;
//		}
		
		if(validado) {
			Intent intent = null;
			intent = new Intent(activity, CuestionarioFragmentActivity.class);
			activity.startActivity(intent);
			activity.finish();
		}
	}
	
	
}
