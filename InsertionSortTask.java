public class InsertionSortTask extends SortTask {

    // Registra el algoritmo como "InsertionSort"
    public InsertionSortTask(long endTimeNs) { 
        super("InsertionSort", endTimeNs); 
    }

    @Override
    protected void sortArray(int[] a) {

        // Recorre desde el segundo elemento hasta el final
        for (int i = 1; i < a.length; i++) {

            int key = a[i];       // Elemento que se va a insertar ordenadamente
            int j = i - 1;        // Índice para comparar hacia atrás

            // Desplaza elementos mayores que 'key' una posición a la derecha
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }

            // Inserta 'key' en la posición correcta
            a[j + 1] = key;
        }
    }
}
