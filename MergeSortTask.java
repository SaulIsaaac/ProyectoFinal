public class MergeSortTask extends SortTask {

    // Registra el algoritmo como "MergeSort"
    public MergeSortTask(long endTimeNs) { 
        super("MergeSort", endTimeNs); 
    }

    @Override
    protected void sortArray(int[] a) { 
        mergeSort(a, 0, a.length - 1);  // Llama al mergesort clásico
    }

    private void mergeSort(int[] a, int l, int r) {
        if (l >= r) return;             // Caso base: subarreglo de 1 elemento

        int m = (l + r) >>> 1;          // Divide a la mitad usando desplazamiento (más eficiente)

        mergeSort(a, l, m);             // Ordena la mitad izquierda
        mergeSort(a, m + 1, r);         // Ordena la mitad derecha

        merge(a, l, m, r);              // Combina ambas mitades ordenadas
    }

    private void merge(int[] a, int l, int m, int r) {

        // Tamaños de los subarreglos
        int n1 = m - l + 1;
        int n2 = r - m;

        // Copia las mitades en arreglos temporales
        int[] L = java.util.Arrays.copyOfRange(a, l, m + 1);
        int[] R = java.util.Arrays.copyOfRange(a, m + 1, r + 1);

        int i = 0, j = 0, k = l;

        // Mezcla ambos subarreglos en orden
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) a[k++] = L[i++];
            else              a[k++] = R[j++];
        }

        // Copia cualquier sobrante del lado izquierdo
        while (i < n1) a[k++] = L[i++];

        // Copia cualquier sobrante del lado derecho
        while (j < n2) a[k++] = R[j++];
    }
}
