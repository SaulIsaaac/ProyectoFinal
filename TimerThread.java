public class TimerThread extends Thread {

    private final long endTimeNs;  
    // Momento exacto en que deben detenerse todos los hilos

    public TimerThread(long endTimeNs) {
        this.endTimeNs = endTimeNs;

        setDaemon(true);  
    }

    @Override
    public void run() {
        long remaining;

        // Bucle que se ejecuta mientras falte tiempo para que termine el experimento
        while ((remaining = endTimeNs - System.nanoTime()) > 0) {

            // Convierte el tiempo restante de nanosegundos a segundos
            int seg = (int)(remaining / 1_000_000_000L);

            // ---------------------------------------------
            // Muestra una cuenta regresiva en una sola linea
            // "\r" regresa el cursor al inicio sin hacer salto
            // ---------------------------------------------
            System.out.print("\rTiempo restante: " + seg + " segundos ");

            try {
                Thread.sleep(200);  
                // Pequeña pausa para refrescar la cuenta regresiva sin saturar la terminal
            } catch (InterruptedException e) {
                return;  // Si es interrumpido, el hilo termina inmediatamente
            }
        }

        // Cuando el tiempo llega a cero, imprime la línea final limpia
        System.out.print("\rTiempo restante: 0 segundos \n");
    }
}
