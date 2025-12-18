public class TP5_Ej8 {
    public static final int MAX = 9;
    public static void main(String[] args) {
        int [] arr = {0,2,0,33,34,4,6,7,8,9};
        boolean esAscendente = estaEnOrdenAscendente(arr);
        if(esAscendente == true){
            System.out.println("Orden ascendente");
        }else{
            System.out.println("No es ascendente");
        }}

        public static boolean estaEnOrdenAscendente (int[] arr){
            int pos = 0; int posAComparar = 1; boolean esAsc = true;

            while(pos < MAX && esAsc == true){
                if(arr[pos] <= arr[posAComparar]){
                    pos++;
                    posAComparar++;
                }
                else{esAsc = false;}
            }
            return esAsc;
        }

    }

