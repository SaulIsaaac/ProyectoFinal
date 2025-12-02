public class BubbleSortTask extends SortTask {

    // Constructor: solo pasa el nombre del algoritmo y el tiempo límite a SortTask
    public BubbleSortTask(long endTimeNs) {
        super("BubbleSort", endTimeNs);
    }

    @Override
    protected void sortArray(int[] a) {
        int n = a.length;
        boolean swapped;

        // Bucle externo: cada pasada coloca el elemento más grande al final
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            // Bucle interno: compara pares consecutivos y los intercambia si están desordenados
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                    swapped = true; // Se hizo un intercambio
                }
            }

            // Si en una pasada no hubo intercambios, el array ya está ordenado → terminar antes
            if (!swapped) break;
        }
    }
}
