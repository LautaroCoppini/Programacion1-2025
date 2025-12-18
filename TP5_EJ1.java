public class TP5_EJ1 {
    public static final int MAX=15;
    public static void main(String[] args) {
        int[] arrNum = new int[MAX];
        int numerosACargar = cargarNum();
        cargarNumEnArreglo(numerosACargar , arrNum);
        mostrarArr(arrNum);
    }
    public static int cargarNum() {
        System.out.println("ingresar nuevo numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static void cargarNumEnArreglo(int numerosACargar, int[] arrNum) {
        int pos = 0;

        while (pos < MAX) {
            arrNum[pos] = numerosACargar;
            pos++;
            mostrarArr(arrNum);
            numerosACargar=cargarNum();;
        }
    }
    public static void mostrarArr(int[] arrenteros){
        for (int pos = 0; pos < MAX; pos++){
            System.out.println("arrenteros["+pos+"] -> "+arrenteros[pos]);
        }
    }
}


