package gob.inei.enaho.context;

import android.content.Context;
import android.content.SharedPreferences;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;

public class Preferencias {	
	private static final String NOMBRE = "configuracion";
	
	
	public static final String USER = "user";
	public static final String DOCUMENT = "document";
	public static final String ODEI = "odei";
	public static final String ANHO = "anho";
	public static final String MES = "mes";
	public static final String PERIODO = "periodo";
	public static final String CONGLOMERADO = "conglomerado";
	public static final String VIVIENDA = "vivienda";
	public static final String HOGAR = "hogar";
	public static final String SOLO_ACTIVOS = "activos";
	
	public static final String CUESTIONARIO = "cuestionario";
	public static final String SECCION = "seccion";
	
	private static final String MODO = "MODO";
	private static final String SUBSISTEMA = "SUBSISTEMA";
	private static final String DETECTAR_APK = "DETECTAR_APK";
	private static final String VISITAS_CERRADAS = "VISITAS_CERRADAS";
	
	private static final String SUPERVISION_PERSONA_ELEGIDA = "SUP_PER_ELEGIDA";
	
	public static SharedPreferences leerPreferencias(Context context) {
		return context.getSharedPreferences(NOMBRE,Context.MODE_PRIVATE);
	}
	
//	public static boolean existeCuestionarioReentrevista(Context context) {
//		SharedPreferences sp = leerPreferencias(context);
//		return sp.contains(CUESTIONARIO_REENTREVISTA);
//	}
	
	
	/**INICIO NUEVO USER*/
	//USUARIO
	public static void setUser(Context context, String usuario) {
	    final SharedPreferences sp = leerPreferencias(context);
	    SharedPreferences.Editor editor = sp.edit();
	    editor.putString(USER, usuario);
	    editor.commit();
	}

	public static String getUser(Context context) {
	    SharedPreferences sp = leerPreferencias(context);
	    return sp.getString(USER, "NDF1");
	}
	
	//DNI
	public static void setDocument(Context context, String documento) {
	    final SharedPreferences sp = leerPreferencias(context);
	    SharedPreferences.Editor editor = sp.edit();
	    editor.putString(DOCUMENT, documento);
	    editor.commit();
	}

	public static String getDocument(Context context) {
	    SharedPreferences sp = leerPreferencias(context);
	    return sp.getString(DOCUMENT, "NDF2");
	}
	/**FIN NUEVO USER*/
	
	public static ModoLogueoSistemaEntrevistas getModoLogueo(Context context) {
		SharedPreferences sp = leerPreferencias(context);
		return ModoLogueoSistemaEntrevistas.values()[sp.getInt(MODO, 0)];
	}
	
	public static void setModoLogueo(Context context, ModoLogueoSistemaEntrevistas modo) {
		final SharedPreferences sp = leerPreferencias(context);
		SharedPreferences.Editor editor = sp.edit();						
		editor.putInt(MODO, modo.ordinal());
		editor.commit();
	}
	
	public static SubsistemaSistemaEntrevistas getSubsistema(Context context) {
		SharedPreferences sp = leerPreferencias(context);
		return SubsistemaSistemaEntrevistas.values()[sp.getInt(SUBSISTEMA, 0)];
	}
	
	protected static void setSubsistema(Context context, SubsistemaSistemaEntrevistas tipo) {
//		String usuario = AppContext.getNombreUsuarioLogueado();
		final SharedPreferences sp = leerPreferencias(context);
		SharedPreferences.Editor editor = sp.edit();						
		editor.putInt(SUBSISTEMA, tipo.ordinal());
		editor.commit();
	}
	
//	public static boolean configCuestionarioReducido(Context context) {
//		SharedPreferences sp = leerPreferencias(context);
//		return sp.getBoolean(CUESTIONARIO_REDUCIDO, true);
//	}
	
	public static boolean getDetectarAPK(Context context) {
		SharedPreferences sp = leerPreferencias(context);
		return sp.getBoolean(DETECTAR_APK, true);
	}
	
	public static void setDetectarAPK(Context context, boolean valor) {
		final SharedPreferences sp = leerPreferencias(context);
		SharedPreferences.Editor editor = sp.edit();						
		editor.putBoolean(Preferencias.DETECTAR_APK, valor);
		editor.commit();
	}
	
	public static boolean getVisitasCerradas(Context context) {
		SharedPreferences sp = leerPreferencias(context);
		return sp.getBoolean(VISITAS_CERRADAS, false);
	}
	
	public static void setVisitasCerradas(Context context, boolean valor) {
		final SharedPreferences sp = leerPreferencias(context);
		SharedPreferences.Editor editor = sp.edit();						
		editor.putBoolean(Preferencias.VISITAS_CERRADAS, valor);
		editor.commit();
	}
	
	public static void setSupervisionPersonaElegida(Context context, String conglomerado, String vivienda, String hogar, String p201) {
		final SharedPreferences sp = leerPreferencias(context);
		SharedPreferences.Editor editor = sp.edit();						
		editor.putString(Preferencias.SUPERVISION_PERSONA_ELEGIDA+"_"+conglomerado+vivienda+hogar, p201);
		editor.commit();
	}
	
	public static String getSupervisionPersonaElegida(Context context, String conglomerado, String vivienda, String hogar) {
		SharedPreferences sp = leerPreferencias(context);
		return sp.getString(Preferencias.SUPERVISION_PERSONA_ELEGIDA+"_"+conglomerado+vivienda+hogar, null);
	}
}
