package gob.inei.enaho.diagnostico;

import java.util.Map;

import android.content.Context;

public final class DiagnosticoManager {
	
	private static boolean iniciado = false;
	
	private static AnrWatchDog watchDog;

    private DiagnosticoManager() {

    }
    
    public static synchronized void iniciar(Context context){
    	
        if (iniciado)
            return;

        iniciado = true;

        DiagnosticoLogger.init(context);

        if(watchDog==null){

            watchDog=new AnrWatchDog(2000);

            watchDog.start();
            DiagnosticoLogger.info(
                    "DiagnosticoManager",
                    "Framework inicializado");

        }

    }
    
    public static synchronized void detener() {

        if (watchDog != null) {

            watchDog.shutdown();

            watchDog = null;

        }

        iniciado = false;

    }

    public static void onAnrDetected() {

        StringBuilder sb =
                new StringBuilder(8000);

        sb.append("\n");
        sb.append("=========================================\n");
        sb.append("ANR DETECTADO\n");
        sb.append("=========================================\n\n");

        sb.append(DiagnosticoEstado.getResumenEstado());

        sb.append("\n");

        agregarMainThread(sb);

        sb.append("\n");

        agregarOtrosThreads(sb);

        DiagnosticoLogger.anr(
                "WatchDog",
                sb.toString());

    }
    
    private static void agregarMainThread(
            StringBuilder sb) {

        Map<Thread, StackTraceElement[]> mapa =
                Thread.getAllStackTraces();

        for (Thread t : mapa.keySet()) {

            if ("main".equals(t.getName())) {

                sb.append("MAIN THREAD\n");
                sb.append("--------------------------\n");

                StackTraceElement[] stack =
                        mapa.get(t);

                //for (int i = 0;i < stack.length;i++) {
                int limite = Math.min(stack.length,20);

                for(int i=0;i<limite;i++)
                    sb.append(stack[i].toString());
                    sb.append('\n');
                }

                break;

            }

        }

    
    
    private static void agregarOtrosThreads(
            StringBuilder sb) {

        Map<Thread, StackTraceElement[]> mapa =
                Thread.getAllStackTraces();

        sb.append("\n");
        sb.append("OTROS THREADS\n");
        sb.append("--------------------------\n");

        for (Thread t : mapa.keySet()) {

            if ("main".equals(t.getName()))
                continue;

            sb.append(t.getName());

            sb.append('\n');

        }

    }
    

    
} 
