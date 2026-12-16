package gob.inei.enaho.diagnostico;

import android.os.Looper;

public final class HttpDiagnostic {
	
    /** Más de 5 segundos se considera lento */
    private static final long HTTP_LENTO = 5000;

    private HttpDiagnostic() {
    }

    
    public static void inicio(String metodo, String url) {

        // ¿Está ejecutándose en el Main Thread?
        if (Looper.myLooper() == Looper.getMainLooper()) {

            DiagnosticoLogger.error(
                    "HTTP",
                    "***** LLAMADA HTTP EN MAIN THREAD *****\n"
                    + metodo + " " + url);
            
            StackTraceElement[] stack =
                    Thread.currentThread().getStackTrace();

//            for (int i = 0; i < stack.length; i++) {
//
//                DiagnosticoLogger.error(
//                        "STACK",
//                        stack[i].toString());
//
//            }
            
            DiagnosticoLogger.error(
                    "STACK",
                    "============== INICIO STACK TRACE ==============");
            
            for (StackTraceElement e : stack) {

                String clase = e.getClassName();

                if (clase.startsWith("gob.inei")) {

                    DiagnosticoLogger.error(
                            "STACK",
                            e.toString());

                }
            }
            
            DiagnosticoLogger.error(
                    "STACK",
                    "============ FIN STACK TRACE ============");

        }

        DiagnosticoEstado.iniciarServicio(url);

        DiagnosticoLogger.info(
                "HTTP",
                metodo + " " + obtenerEndpoint(url));

    }

    public static void fin(String metodo,
                           String url,
                           int status,
                           long tiempo) {

        DiagnosticoEstado.finalizarServicio();

        String mensaje =
                metodo +
                " " +
                status +
                " (" +
                tiempo +
                " ms)";

        if (tiempo >= HTTP_LENTO) {

            DiagnosticoLogger.warning(
                    "HTTP",
                    "SERVICIO LENTO -> " + mensaje);

        } else {

            DiagnosticoLogger.info(
                    "HTTP",
                    mensaje);

        }

    }

    public static void error(String metodo,
                             String url,
                             Exception e,
                             long tiempo) {

        DiagnosticoEstado.finalizarServicio();

        DiagnosticoLogger.error(
                "HTTP",
                metodo +
                " " +
                obtenerEndpoint(url) +
                "\nTiempo : " +
                tiempo +
                " ms\nError : " +
                e.toString());

    }
    
    private static String obtenerEndpoint(String url) {

        int pos = url.lastIndexOf('/');

        if (pos == -1)
            return url;

        return url.substring(pos + 1);

    }

}