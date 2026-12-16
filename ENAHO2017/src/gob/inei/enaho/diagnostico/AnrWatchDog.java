package gob.inei.enaho.diagnostico;

import android.os.Handler;
import android.os.Looper;

public class AnrWatchDog extends Thread {

    private final Handler uiHandler;

    /** Tiempo de espera (ms) */
    private final long timeout;

    /** Último heartbeat recibido del Main Thread */
    private volatile long ultimoHeartbeat;

    /** Control del hilo */
    private volatile boolean running = true;

    /** Evita reportar el mismo ANR varias veces */
    private volatile boolean anrReportado = false;

    public AnrWatchDog(long timeout) {

        this.timeout = timeout;

        this.uiHandler = new Handler(Looper.getMainLooper());

        setName("ENAHO-ANR-WATCHDOG");

    }

    @Override
    public void run() {

        while (running) {

            final long token = System.currentTimeMillis();

            uiHandler.post(new Runnable() {

                @Override
                public void run() {

                    ultimoHeartbeat = token;

                }

            });

            try {

                Thread.sleep(timeout);

            } catch (InterruptedException e) {

            }

            if (ultimoHeartbeat != token) {

                // esperamos nuevamente

                try {

                    Thread.sleep(timeout);

                } catch (InterruptedException e) {

                }

                if (ultimoHeartbeat != token) {

                    if (!anrReportado) {

                        anrReportado = true;

                        DiagnosticoManager.onAnrDetected();

                    }

                }

            } else {

                anrReportado = false;

            }

        }

    }

    public void shutdown() {

        running = false;

        interrupt();

    }

}
