public class TP5_Ej15 {
    public static final int MAX = 10;
    public static void main(String[] args) {
        int[]arr = {1,2,3,4,5,6,7,8,9,10};
        int pos = solicitarPosicion();
        mostrarArreglo(arr);
        corrimientoADerechaAPartirDePos(arr,pos);
        mostrarArreglo(arr);
    }
    public static int solicitarPosicion() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static void corrimientoADerechaAPartirDePos(int[] arr, int pos) {
        for (int i = MAX-1; i > pos; i--) {
            arr[i] = arr[i-1];
        }
    }

    public static void mostrarArreglo(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
