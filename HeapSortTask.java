public class HeapSortTask extends SortTask {

    // Registra este hilo como HeapSort
    public HeapSortTask(long endTimeNs) { 
        super("HeapSort", endTimeNs); 
    }

    @Override
    protected void sortArray(int[] a) {
        int n = a.length;

        // Construye el Max-Heap (los nodos desde n/2 hacia atrás son los internos)
        for (int i = n/2 - 1; i >= 0; i--) 
            heapify(a, n, i);

        // Extrae elementos del heap (máximo al frente) y los coloca al final
        for (int i = n - 1; i > 0; i--) {
            // Intercambia el máximo (a[0]) con la posición final sin ordenar
            int t = a[0]; 
            a[0] = a[i]; 
            a[i] = t;

            // Restaura la propiedad de heap para el nuevo tamaño reducido
            heapify(a, i, 0);
        }
    }

    private void heapify(int[] a, int n, int i) {

        int largest = i;               // Asume que el nodo actual es el mayor
        int l = 2*i + 1,               // Hijo izquierdo
            r = 2*i + 2;               // Hijo derecho

        // Si el hijo izquierdo es mayor que el actual
        if (l < n && a[l] > a[largest]) 
            largest = l;

        // Si el hijo derecho es mayor que el mayor actual
        if (r < n && a[r] > a[largest]) 
            largest = r;

        // Si el mayor no era el nodo raíz, intercambia
        if (largest != i) {
            int t = a[i]; 
            a[i] = a[largest]; 
            a[largest] = t;

            // Sigue restaurando el heap recursivamente
            heapify(a, n, largest);
        }
    }
}
