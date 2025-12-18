public class TP5_Ej19 {
    public static final int MAX = 10;
    public static void main(String[] args) {
        int[] arreglo = {0,2,3,5,5,5,7,8,9,12};
        int numero = solicitarNumero();
        mostrarArr(arreglo);
        System.out.println();
        eliminarOcurrencia(arreglo, numero);
        mostrarArr(arreglo);

    }

    public static void eliminarOcurrencia(int[] arreglo, int numero) {
        int pos = 0;
        while( pos < MAX) {
            if(arreglo[pos] == numero){
                corrimientoIzq(arreglo, pos);
                pos--;
            }
            pos++;
        }
    }

    public static void corrimientoIzq(int[] arreglo, int numero) {
        for(int i = numero; i < MAX-1; i++) {
            arreglo[i] = arreglo[i+1];
        }if(numero==MAX-1){arreglo[numero] = 0;}
    }

    public static int solicitarNumero() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static void mostrarArr(int [] arreglo){
        for (int pos = 0; pos < MAX; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }
}

