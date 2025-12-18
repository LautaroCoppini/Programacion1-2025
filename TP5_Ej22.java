public class TP5_Ej22 {
    public static final int MAX = 10;
    public static void main(String[] args) {
        int[] arreglo = {0,2,3,5,6,6,7,8,9,12};
        mostrarArr(arreglo);
        eliminarParesDelArr(arreglo);
        System.out.println("");
        mostrarArr(arreglo);
    }

    public static void eliminarParesDelArr(int[] arreglo) {
        int pos = 0;
        int contador = 0;

        while (pos < MAX && contador != MAX) {
            if (arreglo[pos] % 2 == 0) {
                corrimientoIzq(arreglo, pos);
            }
            else{
                pos++;

            }
            contador++;

        }
    }

    public static void mostrarArr(int [] arreglo){
        for (int pos = 0; pos < MAX; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }

    public static void corrimientoIzq(int[] arreglo, int numero) {
        for(int i = numero; i < MAX-1; i++) {
            arreglo[i] = arreglo[i+1];
        }if(numero==MAX-1){arreglo[numero] = 0;}
    }
}
