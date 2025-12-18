public class Ejercicio1Parcial {
    static final int MAX = 20;
    static final int SEPARADOR = 0;
    static final int X = 3;

    public static void main(String[] args) {
        int[] arr = {0, 67, 67, 67, 67, 67, 67, 67, 67, 0, 14, 0, 33, 33, 33, 33, 0, 5, 98, 0};
        procesar(arr);
        mostrarArr(arr);
    }

    public static void procesar(int[] arr) {
        int ini = 0;
        int fin = -1;
        int pos = 0;

        while (ini < MAX) {
            ini = buscarIni(arr, ini);
            if (ini < MAX) {
                fin = buscarFin(arr, ini);
                if (fin - ini + 1 > X) {
                    boolean esValida = puedeHacerse(arr, ini, fin);
                    if (esValida) {
                        int tamanio = fin - ini + 1;
                        pos = ini + 2;
                        llamarCorrimiento(arr, pos, fin);
                        arr[ini] = tamanio * (-1);
                        ini = pos;
                    }
                }
                else {
                    ini = fin+1;
                }
            }
        }
    }

    public static void llamarCorrimiento(int[] arr, int pos, int fin) {
        for (int i = pos; i <= fin; i++) {
            corrimientoIzq(arr, pos);
        }
    }

    public static void corrimientoIzq(int[] arr, int pos) {
        for (int i = pos; i < MAX - 1; i++) {
            arr[i] = arr[i + 1];
        }
    }

    private static boolean puedeHacerse(int[] arr, int ini, int fin) {
        int tamanio = fin - ini + 1;
        while (ini < fin && arr[ini] == arr[ini + 1]) {
            ini++;
        }
        return ini == fin;
    }

    public static int buscarIni(int[] arr, int posicion) {
        while (posicion < MAX && arr[posicion] == SEPARADOR) {
            posicion++;
        }
        return posicion;
    }

    public static int buscarFin(int[] arr, int inicio) {
        while (inicio < MAX && arr[inicio] != SEPARADOR) {
            inicio++;
        }
        return inicio - 1;
    }

    public static void mostrarArr(int[] arreglo) {
        for (int i = 0; i < MAX; ++i) {
            System.out.print("|" + arreglo[i] + "|");
        }
    }

}