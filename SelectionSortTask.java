public class SelectionSortTask extends SortTask {

    // Llama al constructor de SortTask y registra el nombre del algoritmo
    public SelectionSortTask(long endTimeNs) { 
        super("SelectionSort", endTimeNs); 
    }

    @Override
    protected void sortArray(int[] a) {

        int n = a.length; // Tamaño del arreglo

        // Recorre cada posición donde se debe colocar el siguiente mínimo
        for (int i = 0; i < n - 1; i++) {

            int min = i; // Índice del valor mínimo encontrado hasta ahora

            // Busca el mínimo en el resto del arreglo
            for (int j = i + 1; j < n; j++) 
                if (a[j] < a[min]) 
                    min = j;

            // Intercambia el mínimo encontrado con la posición actual
            int t = a[i]; 
            a[i] = a[min]; 
            a[min] = t;
        }
    }
}
