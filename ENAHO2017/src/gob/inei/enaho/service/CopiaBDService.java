package gob.inei.enaho.service;

import gob.inei.dnce.util.Util;
import gob.inei.enaho.background.CopiaBDAutomatica;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dao.MyDatabaseHelper;
import gob.inei.enaho.dao.MyDatabaseHelperReentrevista;
import gob.inei.enaho.dao.MyDatabaseHelperSupervision;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import util.date.DateUtil;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

public class CopiaBDService {
	
	public String crearNombreCopiaBDAutomatica(Context context) {
		return crearPrefijoNombreCopiaBD(context) + DateUtil.DateToString(new Date(), DateUtil.dateFormatSufijoFechaYYYYMMDDHora)+".db";
	}
	
	public String crearNombreCopiaBDManual(Context context, String odei, String mes) {
		return crearPrefijoNombreCopiaBD(context) + odei+mes+".db";
	}
	
	private String crearPrefijoNombreCopiaBD(Context context) {		
		switch(Preferencias.getSubsistema(context)) {
			case CAMPO:
				return "ENAHO"+Configuracion.nANHO+"_C_";
			case REENTREVISTA:
				return "ENAHO"+Configuracion.nANHO+"_R_";
			case SUPERVISION:
				return "ENAHO"+Configuracion.nANHO+"_S_";
		}
		return null;
	}	

	public void generarEnSDExterna(Activity activity) {
		String serial = EnahoUtil.getSerial(activity);
		CopiaBDAutomatica i = new CopiaBDAutomatica(activity,crearPrefijoNombreCopiaBD(activity)+serial+".db");
		i.execute();
	}
	
	public void generarEnSDExterna(Activity activity, String archivo) {
		CopiaBDAutomatica i = new CopiaBDAutomatica(activity,archivo);
		i.execute();
	}
	
	public void generarEnMemoriaInterna(Context context) throws IOException {
		String archivo = null;
		switch(Preferencias.getSubsistema(context)) {
			case CAMPO:
				archivo = MyDatabaseHelper.DATABASE_NAME;
				break;
			case REENTREVISTA:
				archivo = MyDatabaseHelperReentrevista.DATABASE_NAME;
				break;
			case SUPERVISION:
				archivo = MyDatabaseHelperSupervision.DATABASE_NAME;
				break;
		}
		generarEnMemoriaInterna(context,archivo);
	}
	
	public void generarEnMemoriaInterna(Context context, String archivo) throws IOException {
		File dst = new File(Configuracion.DIRECTORIO_COPIABD,archivo);		
		generarEnMemoriaInterna(context,dst);
	}
	
	public void generarEnMemoriaInterna(Context context, File archivoBD) throws IOException {
		File f = archivoBD.getParentFile();
		
		if (!f.exists()) {
			f.mkdirs();
		}
		try {
			if (archivoBD.exists()) {
				archivoBD.delete();
			}
			archivoBD.createNewFile();
		} catch (IOException e) {
			Log.e("IOException", "exception en el metodo createNewFile()");
		}
		String nombrebd = null;
		switch(Preferencias.getSubsistema(context)) {
			case CAMPO:
				nombrebd = MyDatabaseHelper.DATABASE_NAME;
				break;
			case REENTREVISTA:
				nombrebd = MyDatabaseHelperReentrevista.DATABASE_NAME;
				break;
			case SUPERVISION:
				nombrebd = MyDatabaseHelperSupervision.DATABASE_NAME;
				break;
		}
			
		String rutaBD = context.getDatabasePath(nombrebd).getAbsolutePath();
		
		Log.e("Backup", rutaBD);
		Util.copyZip(new File(rutaBD), archivoBD);
	}
}
