public class QuickSortTask extends SortTask {

    // Registra este hilo como QuickSort
    public QuickSortTask(long endTimeNs) { 
        super("QuickSort", endTimeNs); 
    }

    @Override
    protected void sortArray(int[] a) { 
        quickSort(a, 0, a.length - 1);  // Llama al QuickSort clásico
    }

    private void quickSort(int[] a, int l, int r) {
        if (l < r) {                    // Caso base: segmento válido
            int p = partition(a, l, r); // Obtiene la posición final del pivote

            // Ordena recursivamente la parte izquierda y derecha
            quickSort(a, l, p - 1);
            quickSort(a, p + 1, r);
        }
    }

    private int partition(int[] a, int l, int r) {

        int pivot = a[r];               // Se usa el último elemento como pivote
        int i = l - 1;                  // Índice del "bloque" de menores

        // Recorre y coloca a la izquierda todos los valores menores o iguales al pivote
        for (int j = l; j < r; j++) {
            if (a[j] <= pivot) {
                i++;
                int t = a[i]; a[i] = a[j]; a[j] = t; // Intercambio
            }
        }

        // Coloca el pivote en su lugar final (posición i+1)
        int t = a[i + 1]; 
        a[i + 1] = a[r]; 
        a[r] = t;

        return i + 1;                   // Devuelve índice donde quedó el pivote
    }
}
