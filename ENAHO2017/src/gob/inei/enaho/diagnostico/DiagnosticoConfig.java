package gob.inei.enaho.diagnostico;

public class DiagnosticoConfig {
    /** Activa o desactiva completamente el diagnóstico */
    public static final boolean ENABLED = true;

    /** Carpeta donde se guardarán los logs */
    public static final String LOG_FOLDER = "diagnostico";

    /** Cantidad de días que se conservarán los logs */
    public static final int MAX_LOG_DAYS = 15;
    
    public static final boolean LOGCAT_ENABLED = true;

    public static final boolean FILE_ENABLED = true;

    private DiagnosticoConfig() {
    }

}
