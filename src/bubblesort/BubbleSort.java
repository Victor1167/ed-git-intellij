package bubblesort;

/**
 * Ordena arrays de enteros con el algoritmo Bubble Sort y muestra
 * por pantalla cada intercambio que se realiza.
 *
 * @author Vcitor hugo Peixoto
 * @version 1.0
 */
public class BubbleSort {

    /**
     * Ordena el array de menor a mayor comparando pares de elementos
     * adyacentes e intercambiándolos si están desordenados.
     *
     * @param a array de enteros que se ordena (se modifica)
     */

    /**
     * Ordena el array de mayor a menor comparando pares de elementos
     * adyacentes e intercambiándolos si están desordenados.
     *
     * @param a array de enteros que se ordena (se modifica)
     */
    public static void bubbleSortDesc(int[] a) {
        int n = a.length - 1;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                if (a[j - 1] < a[j]) {
                    swap(a, j - 1, j);
                }
            }
        }
    }
    public static void bubbleSort(int[] a) {
        int n = a.length - 1;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                if (a[j - 1] > a[j]) {
                    swap(a, j - 1, j);
                }
            }
        }
    }

    /**
     * Intercambia los valores de dos posiciones de un array.
     *
     * @param a array que contiene los valores
     * @param pos1 primera posición
     * @param pos2 segunda posición
     */
    private static void swap(int[] a, int pos1, int pos2) {
        int tmp = a[pos1];
        a[pos1] = a[pos2];
        a[pos2] = tmp;
    }

    /**
     * Muestra en una línea todos los elementos del array separados por espacios.
     *
     * @param a array que se muestra
     */
    private static void print(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    /**
     * Punto de entrada: ordena un array de ejemplo y muestra el resultado.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        int[] array = {7, 5, 1, 2, 3, 6, 4};
        System.out.print("Unsorted Array: ");
        print(array);

        bubbleSort(array);
        System.out.print("Final Output Bubble Sort: ");
        print(array);

        bubbleSortDesc(array);
        System.out.print("Final Output Bubble Sort Desc: ");
        print(array);
    }
}

