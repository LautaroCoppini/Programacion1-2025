public class TP5_Ej16 {
    public static final int MAX = 10;
    public static void main(String[] args) {
        int[]arr = {1,2,3,4,5,6,7,8,9,10};
        int pos = solicitarPosicion();
        mostrarArreglo(arr);
        corrimientoAIzquierdaAPartirDePos(arr,pos);
        mostrarArreglo(arr);
    }
    public static int solicitarPosicion() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static void corrimientoAIzquierdaAPartirDePos(int[] arr, int pos) {
        for (int i = pos; i < MAX - 1; i++) {
            arr[i] = arr[i + 1];
        }
}

    public static void mostrarArreglo(int [] arreglo){
        for (int pos = 0; pos < MAX; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }
}
