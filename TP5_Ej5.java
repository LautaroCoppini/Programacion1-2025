public class TP5_Ej5 {
    public static final int MAX1 = 3;
    public static final int MAX2 = 6;
    public static void main (String [] args){
        //char[] arrChar = {'a','b','c','d','e','f','g','h' , 'i','j'};
        char[] arrChar = {'b','c','d'};
        char[] arrChar2 = {'a','b','e','b', 'c', 'd'};
        System.out.println(compararArray(arrChar, arrChar2));
        //mostrarArr(arrChar);
        //System.out.println(" ");
        //invertirOrden(arrChar);
        //mostrarArr(arrChar);

    }

    public static boolean compararArray(char[] arr1, char[] arr2){
        int posArr1 = 0, posArr2 = 0, cantOcurrencias = 0;

        while (posArr2 < MAX2 && cantOcurrencias != MAX1){
            if (arr1[posArr1] == arr2[posArr2]){
                cantOcurrencias++;
                posArr1++;
            }else {cantOcurrencias = 0;
                    posArr1=0;}
            posArr2++;
        }if (cantOcurrencias == MAX1){return true;}
        else{return false;}

        //return cantOcurrencias == MAX2;//esto seria lo que da de v o f la expresion

    }

//    //public static void invertirOrden(char[] arrChar){
//        int pos = 0;int mitad=MAX/2;char aux = 'a'; int fin = MAX;
//
//        while(pos < mitad){
//            aux = arrChar[pos];
//            arrChar[pos] = arrChar[fin-1];
//            arrChar[fin-1] = aux;
//            pos++;
//            --fin;
//        }
//    }

//    public static void mostrarArr(char[] arrenteros){
//        for (int pos = 0; pos < MAX2; pos++){
//            System.out.print(arrenteros[pos] + " ");
//        }
//    }
}
