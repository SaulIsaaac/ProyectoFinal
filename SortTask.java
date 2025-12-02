import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class SortTask extends Thread {

    protected final String nameAlg;       // Nombre del algoritmo (Bubble, Merge, etc.)
    protected final long endTimeNs;       // Momento exacto en que el hilo debe dejar de trabajar

    // Métricas *thread-safe* usando Atomic
    protected final AtomicInteger totalCollections = new AtomicInteger(0); // Cuántas colecciones ordenó
    protected final AtomicLong totalTimeNs = new AtomicLong(0);            // Tiempo total acumulado

    public SortTask(String nameAlg, long endTimeNs) {
        this.nameAlg = nameAlg;
        this.endTimeNs = endTimeNs;

        setName("Sort-" + nameAlg);  // Nombre descriptivo del hilo
    }

    // Cada subclase implementará su propio algoritmo de ordenamiento
    protected abstract void sortArray(int[] a);

    @Override
    public void run() {
        try {
            int[][] bases = Main.BASES;  // Usa las 4 colecciones base generadas por Main
            int idx = 0;                 // Permite rotar entre las bases

            // Ejecuta mientras aún quede tiempo disponible
            while (System.nanoTime() < endTimeNs) {

                // Selecciona cuál de las 4 colecciones usar (100, 50k, 100k, 100k acotada)
                int type = idx % bases.length;
                int[] original = bases[type];

                long t0 = System.nanoTime(); // Marca inicio de la operación

                // --------------------------------------------------------
                // Alterna entre usar array directo o simular entrada tipo lista
                // (Esto aumenta variedad de pruebas sin romper consistencia)
                // --------------------------------------------------------
                if ((idx & 1) == 0) {
                    // Caso 1: copiar directamente el array
                    int[] work = DataGenerator.copyOf(original);
                    sortArray(work);
                } else {
                    // Caso 2: convertir a lista y de vuelta a array
                    ArrayList<Integer> list = new ArrayList<>(original.length);
                    for (int v : original) list.add(v);

                    int[] work = new int[list.size()];
                    for (int i = 0; i < list.size(); i++) work[i] = list.get(i);

                    sortArray(work);
                }

                long t1 = System.nanoTime(); // Marca fin de la ordenación

                // ----------------------------
                // Actualiza métricas seguras
                // ----------------------------
                totalCollections.incrementAndGet();
                totalTimeNs.addAndGet(t1 - t0);

                idx++; // siguiente tipo de colección

                Thread.yield(); // Cede CPU para favorecer ejecución justa entre hilos
            }

        } catch (StackOverflowError e) {
            // Evita spam en pantalla cuando un algoritmo recursivo se desborda
        } catch (OutOfMemoryError oom) {
            // Si el heap se queda sin memoria, terminamos silenciosamente
        } catch (Exception e) {
            // Captura única de errores inesperados
            System.out.println(nameAlg + " error: " + e.getMessage());
        }
    }

    // === Getters para Main ===
    public int getTotalCollections() { return totalCollections.get(); }

    public long getTotalTimeNs() { return totalTimeNs.get(); }

    // Promedio en milisegundos por colección
    public double getAvgMs() {
        int c = totalCollections.get();
        return c == 0 ? Double.POSITIVE_INFINITY :
                (totalTimeNs.get() / 1_000_000.0) / c;
    }

    // Cada ronda son 4 colecciones completadas (una de cada tipo)
    public int getRoundsCompleted() {
        int c = totalCollections.get();
        return c / 4;
    }
}
