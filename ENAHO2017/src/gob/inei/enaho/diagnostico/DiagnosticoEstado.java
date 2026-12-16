package gob.inei.enaho.diagnostico;

public final class DiagnosticoEstado {
	private static final Object LOCK = new Object();

    /** Pantalla visible */
    private static String pantallaActual = "";

    /** Fragment actual */
    private static String fragmentActual = "";

    /** Último servicio HTTP */
    private static String ultimoServicio = "";

    /** Hora de inicio del servicio */
    private static long inicioServicio = 0;

    /** Último evento importante */
    private static String ultimoEvento = "";

    /** Hora del último evento */
    private static long horaUltimoEvento = 0;

    /** Último botón presionado */
    private static String ultimoBoton = "";

    /** Última consulta SQLite */
    private static String ultimaOperacionBD = "";
    
    private static long ultimoHeartbeat;

    private DiagnosticoEstado() {
    }

    public static void setPantalla(String pantalla) {

        synchronized (LOCK) {

            pantallaActual = pantalla;

        }

    }
    
    public static void heartbeat(){

        ultimoHeartbeat = System.currentTimeMillis();

    }

    public static String getPantalla() {

        synchronized (LOCK) {

            return pantallaActual;

        }

    }

    public static void setFragment(String fragment) {

        synchronized (LOCK) {

            fragmentActual = fragment;

        }

    }

    public static String getFragment() {

        synchronized (LOCK) {

            return fragmentActual;

        }

    }

    public static void iniciarServicio(String servicio) {

        synchronized (LOCK) {

            ultimoServicio = servicio;
            inicioServicio = System.currentTimeMillis();
            ultimoEvento="Servicio iniciado";

        }

    }

    public static void finalizarServicio() {

        synchronized (LOCK) {
        	ultimoEvento="Servicio finalizado";
            inicioServicio = 0;

        }

    }

    public static String getServicio() {

        synchronized (LOCK) {

            return ultimoServicio;

        }

    }

    public static long getTiempoServicio() {

        synchronized (LOCK) {

            if (inicioServicio == 0)
                return 0;

            return System.currentTimeMillis() - inicioServicio;

        }

    }

    public static void setEvento(String evento) {

        synchronized (LOCK) {

            ultimoEvento = evento;

            horaUltimoEvento = System.currentTimeMillis();

        }

    }

    public static String getEvento() {

        synchronized (LOCK) {

            return ultimoEvento;

        }

    }

    public static void setBoton(String boton) {

        synchronized (LOCK) {

            ultimoBoton = boton;

        }

    }

    public static String getBoton() {

        synchronized (LOCK) {

            return ultimoBoton;

        }

    }

    public static void setOperacionBD(String operacion) {

        synchronized (LOCK) {

            ultimaOperacionBD = operacion;

        }

    }

    public static String getOperacionBD() {

        synchronized (LOCK) {

            return ultimaOperacionBD;

        }

    }
    
    public static String getResumenEstado() {

        synchronized (LOCK) {

            StringBuilder sb = new StringBuilder();

            sb.append("\n");
            sb.append("Pantalla........: ").append(pantallaActual).append("\n");
            sb.append("Fragment........: ").append(fragmentActual).append("\n");
            sb.append("Servicio........: ").append(ultimoServicio).append("\n");
            sb.append("Tiempo Servicio.: ").append(getTiempoServicio()).append(" ms\n");
            sb.append("Evento..........: ").append(ultimoEvento).append("\n");
            sb.append("Botón...........: ").append(ultimoBoton).append("\n");
            sb.append("SQLite..........: ").append(ultimaOperacionBD).append("\n");

            return sb.toString();

        }

    }
    


}
