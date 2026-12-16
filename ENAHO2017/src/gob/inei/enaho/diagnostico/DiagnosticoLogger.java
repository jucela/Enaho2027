package gob.inei.enaho.diagnostico;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import android.content.Context;
import gob.inei.enaho.context.Configuracion;


/**
 * Logger de diagnóstico para ENAHO.
 *
 * Características:
 * - Compatible con Java 6.
 * - Thread Safe.
 * - Crea automáticamente la carpeta LOGS.
 * - Genera un archivo por día.
 * - Elimina logs antiguos.
 * - Nunca lanza excepciones a la aplicación.
 *
 * @author Julio / ChatGPT
 */
public final class DiagnosticoLogger {

    /** Bloqueo para evitar escrituras simultáneas */
    private static final Object LOCK = new Object();

    /** Contexto de la aplicación */
    private static Context appContext;

    /** Carpeta LOGS */
    private static File directorioLogs;

    /** Formato del nombre del archivo */
    private static final SimpleDateFormat FORMATO_ARCHIVO =
            new SimpleDateFormat("yyyyMMdd", Locale.US);

    /** Formato de fecha y hora */
    private static final SimpleDateFormat FORMATO_FECHA =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    
    private static final String SEPARADOR =
    		"================================================================================";

    /**
     * Niveles del log.
     */
    private enum Nivel {

        INFO,

        WARNING,

        ERROR,

        ANR

    }

    /**
     * Constructor privado.
     */
    private DiagnosticoLogger() {

    }

    /**
     * Inicializa el logger.
     */
    public static void init(Context ctx) {

        if (!DiagnosticoConfig.ENABLED)
            return;

        if (ctx == null)
            return;

        synchronized (LOCK) {

            if (appContext != null)
                return;

            appContext = ctx.getApplicationContext();

            crearDirectorioLogs();

            eliminarLogsAntiguos();

        }

    }

    /**
     * Crea la carpeta LOGS si no existe.
     */
    private static void crearDirectorioLogs() {

        try {

            directorioLogs = new File(
                    Configuracion.RUTA_BASE,
                    "LOGS");

            if (!directorioLogs.exists()) {

                directorioLogs.mkdirs();

            }

        } catch (Exception e) {

            // Nunca afectar la aplicación.

        }

    }

    /**
     * Devuelve el archivo correspondiente al día actual.
     */
    private static File getArchivoActual() {

        String nombre =

                "diagnostico_"

                        + FORMATO_ARCHIVO.format(new Date())

                        + ".log";

        return new File(directorioLogs, nombre);

    }

    /**
     * Devuelve la fecha actual con formato.
     */
    private static String getFechaActual() {

        return FORMATO_FECHA.format(new Date());

    }

    /**
     * Elimina logs más antiguos que MAX_LOG_DAYS.
     */
    private static void eliminarLogsAntiguos() {

        try {

            if (directorioLogs == null)
                return;

            File[] archivos = directorioLogs.listFiles();

            if (archivos == null)
                return;

            Calendar limite = Calendar.getInstance();

            limite.add(Calendar.DAY_OF_YEAR,
                    -DiagnosticoConfig.MAX_LOG_DAYS);

            long fechaLimite = limite.getTimeInMillis();

            for (int i = 0; i < archivos.length; i++) {

                File f = archivos[i];

                if (f.lastModified() < fechaLimite) {

                    try {

                        f.delete();

                    } catch (Exception e) {

                    }

                }

            }

        } catch (Exception e) {

        }

    }

    /**
     * Verifica si el archivo del día existe.
     */
    private static boolean existeArchivoActual() {

        try {

            return getArchivoActual().exists();

        } catch (Exception e) {

            return false;

        }

    }
    
    /**
     * Escribe un mensaje de información.
     */
    public static void info(String origen, String mensaje) {

        write(Nivel.INFO, origen, mensaje);

    }

    /**
     * Escribe una advertencia.
     */
    public static void warning(String origen, String mensaje) {

        write(Nivel.WARNING, origen, mensaje);

    }

    /**
     * Escribe un error.
     */
    public static void error(String origen, String mensaje) {

        write(Nivel.ERROR, origen, mensaje);

    }

    /**
     * Escribe un ANR.
     */
    public static void anr(String origen, String mensaje) {

        write(Nivel.ANR, origen, mensaje);

    }
    
    private static void write(
            Nivel nivel,
            String origen,
            String mensaje) {

        if (!DiagnosticoConfig.ENABLED)
            return;

        synchronized (LOCK) {

            java.io.BufferedWriter writer = null;

            try {

                File archivo = getArchivoActual();

                boolean nuevoArchivo = !archivo.exists();

                writer = new java.io.BufferedWriter(

                        new java.io.OutputStreamWriter(

                                new java.io.FileOutputStream(
                                        archivo,
                                        true),

                                "UTF-8"));

                if (nuevoArchivo) {

                    escribirCabecera(writer);

                }

                StringBuilder sb = new StringBuilder(256);

                sb.append(getFechaActual());

                sb.append(" | ");

                agregarNivel(sb,nivel);

                sb.append(" | ");

                agregarThread(sb);

                sb.append(" | ");

                agregarTexto(sb,DiagnosticoEstado.getPantalla(),25);
                
                sb.append(" | ");

                agregarTexto(sb,DiagnosticoEstado.getServicio(),18);
                
                sb.append(" | ");

                agregarTexto(sb,DiagnosticoEstado.getEvento(),25);

                sb.append(" | ");               
                

                agregarTexto(sb,origen,25);

                sb.append(" | ");

                sb.append(mensaje);

                writer.write(sb.toString());

                writer.newLine();

                writer.flush();

            } catch (Exception e) {

                // Nunca afectar la aplicación.

            } finally {

                cerrar(writer);

            }

        }

    }
    
    private static void cerrar(java.io.BufferedWriter writer) {

        if (writer == null)
            return;

        try {

            writer.close();

        } catch (IOException e) {

        }

    }
    
    private static void escribirCabecera(
            java.io.BufferedWriter writer)
            throws IOException {

        writer.write(SEPARADOR);
        writer.newLine();

        writer.write("ENAHO - DIAGNOSTICO");
        writer.newLine();

        writer.write("Fecha : " + getFechaActual());
        writer.newLine();

        writer.write(SEPARADOR);
        writer.newLine();
        writer.newLine();

    }
    
    private static void agregarThread(
            StringBuilder sb) {

        agregarTexto(
                sb,
                Thread.currentThread().getName(),
                12);

    }
    
    private static void agregarNivel(
            StringBuilder sb,
            Nivel nivel) {

        agregarTexto(
                sb,
                nivel.name(),
                8);

    }
    
    private static void agregarTexto(
            StringBuilder sb,
            String texto,
            int ancho) {

        if (texto == null)
            texto = "";

        sb.append(texto);

        for (int i = texto.length();
                i < ancho;
                i++) {

            sb.append(' ');

        }

    }
    
//    if (DiagnosticoConfig.LOGCAT_ENABLED) {
//        Log.i("EDF", origen + " -> " + mensaje);
//    }
//
//    if (DiagnosticoConfig.FILE_ENABLED) {
//        write(Level.INFO, origen, mensaje);
//    }
    

}
