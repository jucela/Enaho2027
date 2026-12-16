package gob.inei.enaho.context;


import util.android.AndroidUtil;
import android.app.Application;
import gob.inei.enaho.diagnostico.DiagnosticoLogger;
import gob.inei.enaho.diagnostico.DiagnosticoManager;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;

public class Aplicacion 
extends Application
{
	private static Aplicacion aplicacion;
	
	protected static AppContext appContext;
	
	
	@Override
    public void onCreate() {
		super.onCreate();
		aplicacion = this;
		// Inicializa el Framework de Diagnóstico
		 DiagnosticoManager.iniciar(this);
		 DiagnosticoLogger.info("APP","Aplicación iniciada");
		
		inicializar(Preferencias.getSubsistema(this));		
	}

	public void inicializar(SubsistemaSistemaEntrevistas tipo) {
		Preferencias.setSubsistema(this, tipo);
		
		appContext = new AppContext();
		try {
			appContext.inicializar(tipo);
		}
		catch(Exception ex) {
			Exception ex1 = new Exception("No se pudo inicializar el contexto",ex);
			
			AndroidUtil.mostrarExcepcionEnToast(this,ex1);
		}
	}
	

	public static Aplicacion getAplicacion() {
		return aplicacion;
	}	
	
}
