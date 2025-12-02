import java.util.Random;
import java.util.Arrays;

public class DataGenerator {

    private static final Random RAND = new Random(); 
        
    // --------------------------------------------------------------
    // Genera un arreglo de tamaño n con números aleatorios "grandes".
    // Este método sirve para probar los algoritmos con datos variados.
    // --------------------------------------------------------------
    public static int[] generateRandomArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = RAND.nextInt(); // Entero aleatorio completo
        return a;
    }

    // ----------------------------------------------------------------------
    // Genera un arreglo de tamaño n donde cada valor está entre [min, max].
    // Se usa principalmente para probar algoritmos con valores repetidos
    // (por ejemplo 1..5), lo cual cambia el comportamiento de QuickSort.
    // ----------------------------------------------------------------------
    public static int[] generateBoundedArray(int n, int minInclusive, int maxInclusive) {
        int[] a = new int[n];
        int range = maxInclusive - minInclusive + 1;
        for (int i = 0; i < n; i++) a[i] = RAND.nextInt(range) + minInclusive;
        return a;
    }

    // ----------------------------------------------------------------------
    // Crea una copia del arreglo original.
    // Se utiliza para que cada algoritmo ordene SU PROPIA copia y no modifique
    // los datos base que comparten todos los hilos.
    // ----------------------------------------------------------------------
    public static int[] copyOf(int[] src) {
        return Arrays.copyOf(src, src.length); 
    }
}
