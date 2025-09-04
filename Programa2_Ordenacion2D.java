import java.util.Arrays;

public class Programa2_Ordenacion2D {
    public static void main(String[] args) {
        int[][] matriz = {
                {9, 2, 4},
                {7, 5, 6},
                {1, 8, 3}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        // Ordenar la fila 1 (segunda fila) en orden ascendente
        int filaAOrdenar = 1;
        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz después de ordenar la fila " + filaAOrdenar + ":");
        imprimirMatriz(matriz);
    }

    public static void ordenarFila(int[][] matriz, int fila) {
        // Usamos Arrays.sort para ordenar la fila
        Arrays.sort(matriz[fila]);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int elem : fila) {
                System.out.print(elem + " ");
            }
            System.out.println();
        }
    }
}
