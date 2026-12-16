package gob.inei.enaho.context;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import android.os.Environment;
import gob.inei.enaho2027.R;

public class Configuracion {
	
	public static final List<String> CARGOS_SUBSISTEMA_SUPERVISION;
	
	static {
		List<String> lista = new ArrayList<String>();
		lista.add("01");//Supervisor(a) Nacional de Encuestas
		lista.add("02");//Coordinador(a) Departamental de Proyectos
		lista.add("03");//Supervisor(a) Local de Operadores de Aplicador de Encuestas
		lista.add("08");//Analista programador de sistemas
		lista.add("06");//Analista de Consistencia
		lista.add("08");//Analista Programador de Sistemas
		lista.add("09");//Metodológo(a)
		lista.add("10");//Jefe(a) Operación de Campo Nacional
		lista.add("12");//Analista Senior de Consistencia
		lista.add("13");//Jefe(a) del Proyecto
		lista.add("16");//Jefe(a) de Consistencia
		lista.add("19");//Jefe(a) de Monitoreo
		lista.add("20");//Analista de Monitoreo
		lista.add("22");//asistente informatico
		lista.add("23");//Analista de Monitoreo Asistente
		CARGOS_SUBSISTEMA_SUPERVISION = lista;
	}
	
	public static final String INCENTIVO_EXPORTADO = "INCENTIVO_EXPORTADO";
	
	///////////////////////////////////////////////////////////////
	//CONFIGURACION QUE SI CAMBIA AÑO TRAS AÑO
	
	//AÑO DE LA ENCUESTA
	public static final int nANHO = 2027;
//	public static final String yearPanel = "2016";
	
	
	//El Mes que se realiza la Evaluación Censal de Estudiantes (ECE) lo decide el Ministerio de Educación
	//Para 2019: 2018
	//Para 2020: 2019
	public static boolean FUNCIONALIDAD_ECE = false;//2022,2024
	public static String ECE_ANHO = "2019";
	public static String ECE_MES1 = "Octubre";
	public static String ECE_MES2 = "Noviembre";
	
	/////////////////////////////////////////////////////////////////
	//CONFIGURACION QUE NO CAMBIA
	
	public static int COLOR_SUPERVISION = R.color.beige1;
	
	
	public static boolean FUNCIONALIDAD_SUPERVISION_OBSERVACION_PARAMETROSEVALUACION = false;
	public static boolean FUNCIONALIDAD_INSEGURIDAD_ALIMENTARIA_P130 = true;
	public static boolean FUNCIONALIDAD_SUPERVISION_OBSERVACIONES = true;
	
	public static boolean FUNCIONALIDAD_IMPORTAR_CARGA_COMPARTIDA = false;
	public static boolean FUNCIONALIDAD_SERVIDOR_ENVIAR_BACKUP = true;
	public static boolean FUNCIONALIDAD_SERVIDOR_DESCARGA_BACKUP = true;
	public static boolean FUNCIONALIDAD_CONGLOMERADO_PRUEBA = false;
	
	public static final boolean FUNCIONALIDAD_MODO_SUPERVISION = true;
	public static final boolean FUNCIONALIDAD_CIIU_CAP500 = false;//ACTIVADO PARA YAMILE
	
	public static final boolean FUNCIONALIDAD_LUGAR_ENTREVISTA = true;
	public static final boolean FUNCIONALIDAD_REPORTES_INGRESOS = true;// se comentó fragmento BALANCEINGRESOS_CARATULA
	public static final boolean FUNCIONALIDAD_REPORTES_OTROS_CONSUMO = true;//Percapita
	public static final boolean FUNCIONALIDAD_REPORTES_OTROS_PRECIOS = true;//Precio Extremo
	public static final boolean FUNCIONALIDAD_REPORTES_OTROS_BALANCE = true;//Balance del Hogar
	public static final boolean FUNCIONALIDAD_SINO_601 = false;//Columnas SI y NO del capitulo 601	
	public static final boolean FUNCIONALIDAD_601REC_TABLA_PRODUCTOS = true;
	public static final boolean FUNCIONALIDAD_AGUA = false;
	public static final boolean FUNCIONALIDAD_GPSDATOS = false;
	public static final boolean CAP900 = true;
	public static final boolean CAP_PERCEPCION_FUNCIONARIO_CAMPO = false;
	
	@SuppressWarnings("unused")
	private static final String URL_SERVIDOR_WEB_DESARROLLO = "http://192.168.193.39:8080";//PC Gino Maquera
	@SuppressWarnings("unused")
	private static final String URL_SERVIDOR_WEB_DESARROLLO_RDC = "http://192.168.192.121:8084";//PC Ramon De la Cruz

	//public static final String URL_SERVIDOR_WEB_PRODUCCION =  URL_SERVIDOR_WEB_DESARROLLO_RDC;
	//public static final String URL_SERVIDOR_WEB_PRODUCCION = "https://systems.inei.gob.pe";//URL desde 18/04/2024 (Tomcat 8.5)
	//public static final String URL_SERVIDOR_WEB_PRODUCCION = "https://webapp.inei.gob.pe:8443";//URL desde 16/09/2022 hasta 18/04/2024 (Tomcat 7)
	//public static final String URL_SERVIDOR_WEB_PRODUCCION = "http://webapp.inei.gob.pe:8080";//URL hasta 15/09/2022 (ANTIGUA URL) (Tomcat 7)
	//public static final String URL_SERVIDOR_WEB_PRODUCCION = "http://webinei.inei.gob.pe:8080";//URL hasta julio 2018 aproximadamente (Tomcat 6)

	/**ENDPOINTS 2024*/
	//PRODUCCION
	public static final String URL_SERVIDOR_WEB_PRODUCCION = "https://webapp.inei.gob.pe:8443";//URL desde 16/09/2022 hasta 18/04/2024 (Tomcat 7)
	//DESARROLLO
	public static final String URL_SERVIDOR_WEB_DEVELOP = "http://development.inei.gob.pe:8080";
	
	
	public static final String USUARIO_SIS = "SIS";
	public static final String CLAVE_SIS = "123";
	
	public static final String RUTA_BASE = Environment.getExternalStorageDirectory().getPath() + "/ENAHO"+nANHO+"/";
	public static final File DIRECTORIO_COPIABD = new File(RUTA_BASE,"BASES");
	
	//public static final String PATRON_FECHA_REFERENCIA = "dd/MM/yyyy hh:mm:ss a";
	public static final String PATRON_FECHA_CAPITULO = "dd/MM/yyyy HH:mm:ss";
	
	public static final String MSJ_CAP600_MENORES_14 = "Debe tener miembros del hogar menores a 14 años para esta opción";
	public static final int anhoPrimariaAnhosGrados = 1966;
	public static final int MINUTOS_PARA_CIERRE_VISITA = 30;
	
//	public static final String getRutaFTP_APK() {
//		String anho = Configuracion.nANHO+"";		    
//		return "DescargasEnaho"+anho+"/Tablet/Instalador";
//	}

}
