package gob.inei.enaho.context;

import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.PersonalEntity;

import java.io.File;

import android.content.Context;

public class AppContext {

	private static PersonalEntity USUARIO_LOGUEADO = null;
//	private static ModoLogueoSistemaEntrevistas MODO_LOGUEO = null;
//	private static SubsistemaSistemaEntrevistas SUSBSISTEMA = null;
	private static String PIN = null;
	
	//private final ControllerContext controllerContext = new ControllerContext();
	private final ModelContext modelContext = new ModelContext();
		
	//public static ControllerContext getControllers() {
	//	return Aplicacion.appContext.controllerContext;		
	//}
	
	public static ModelContext getServices() {
		return Aplicacion.appContext.modelContext;		
	}
	
	public static String getNombreBaseDatos() {
		return Aplicacion.appContext.modelContext.getOpenHelper().getDatabaseName();
	}
	
	public void inicializar(SubsistemaSistemaEntrevistas tipo) {
		modelContext.inicializar(tipo);	
		//controllerContext.inicializar(modelContext);
		
		//Context context = Aplicacion.getAplicacion();
		//manager = (LocationManager)context.getSystemService(Context.LOCATION_SERVICE);
		
	}
		
	public static String crearCarpeta(String nombreCarpeta) {	
		String ruta = Configuracion.RUTA_BASE+"/"+nombreCarpeta;
		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}
		return ruta;
	}

	public static void setUsuarioLogueado(PersonalEntity usuario) {
		USUARIO_LOGUEADO = usuario;
		
		if (usuario != null && usuario.usuario != null && !usuario.usuario.trim().isEmpty()) {
			Preferencias.setUser(Aplicacion.getAplicacion(),usuario.usuario.trim());
			Preferencias.setDocument(Aplicacion.getAplicacion(),usuario.dni.trim());
		}
	}
	
	public static String getDniUsuarioLogueado() {
		//return USUARIO_LOGUEADO!=null && USUARIO_LOGUEADO.dni!=null ? USUARIO_LOGUEADO.dni.trim() : null;
		return USUARIO_LOGUEADO!=null && USUARIO_LOGUEADO.dni!=null ? USUARIO_LOGUEADO.dni.trim() : getDocumentPreferences();
		
	}
	
	public static String getNombreUsuarioLogueado() {
		//return USUARIO_LOGUEADO!=null && USUARIO_LOGUEADO.usuario!=null ? USUARIO_LOGUEADO.usuario.trim() : null;
        //return USUARIO_LOGUEADO!=null && USUARIO_LOGUEADO.usuario!=null ? USUARIO_LOGUEADO.usuario.trim() : "NDF";
        return USUARIO_LOGUEADO!=null && USUARIO_LOGUEADO.usuario!=null ? USUARIO_LOGUEADO.usuario.trim() : getUserPreferences();
	}
	
	public static String getPIN() {
		return PIN;
	}
	
	public static void setPIN(String pin) {
		PIN = pin;
	}
	
	public static void setModoLogueo(Context context, ModoLogueoSistemaEntrevistas modo) {
		//MODO_LOGUEO = modo;
		Preferencias.setModoLogueo(context, modo);
	}
	
	public static ModoLogueoSistemaEntrevistas geModoLogueo(Context context) {
		//return MODO_LOGUEO;
		return Preferencias.getModoLogueo(context);
	}
	
	public static void setSubsistema(Context context, SubsistemaSistemaEntrevistas base) {
		Preferencias.setSubsistema(context, base);
	}
	
	public static SubsistemaSistemaEntrevistas getSubsistema(Context context) {
		return Preferencias.getSubsistema(context);
	}
	
    public static boolean hayUsuarioLogueado() {
        return USUARIO_LOGUEADO != null;
    }
    
    public static String getUserPreferences() {
      	return Preferencias.getUser(Aplicacion.getAplicacion());
    	
    }
    
    public static String getDocumentPreferences() {
      	return Preferencias.getDocument(Aplicacion.getAplicacion());
    	
    }
	
}
