public class Programa1_Busqueda2D {
    public static void main(String[] args) {
        int[][] matriz = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

        int valorBuscado = 50;
        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] == -1 && posicion[1] == -1) {
            System.out.println("Valor no encontrado en la matriz.");
        } else {
            System.out.println("Valor encontrado en la posición: [" + posicion[0] + ", " + posicion[1] + "]");
        }
    }

    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == valor) {
                    return new int[] {fila, col};
                }
            }
        }
        return new int[] {-1, -1};
    }
}
