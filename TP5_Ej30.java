public class TP5_Ej30 {
    static final int MAX = 10;
    static final int MAXP = 2;
    static final int SEPARADOR = 0;
public static void main(String[] args) {
    int[] arrA = {0, 2, 3, 0, 2, 5, 0, 2, 3, 0};
    int[] arrP = {2, 3};
    int[] arrR = {8, 9};
    mostrarArr(arrA);
    procesar(arrA, arrP, arrR);
    System.out.println("");
    mostrarArr(arrA);
    //devolver cantidad de secuencias que reemplace
}

    public static void procesar(int[] arrA, int[] arrP, int[] arrR) {
    int inicio = 0, fin = 0;

    while (inicio < MAX-1) {
        inicio=buscarIni(arrA,inicio);
        if(inicio < MAX-1){
            fin=buscarFin(arrA,inicio);
            //hacer dentro del if de fin la condicion
            int tamanio = fin-inicio+1;
                if(tamanio == MAXP){
                    compararSecuencia(arrA,inicio,fin,arrP,tamanio, arrR);
                }
            }
                inicio=fin+1;
        }

    }

    public static void mostrarArr(int [] arreglo){
        for (int pos = 0; pos < MAX; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }

    public static void compararSecuencia(int[] arrA, int inicio, int fin, int[] arrP, int tamanio, int[] arrR) {
        int iniDeP = 0;
        int contadorP = 0;
        int inicioAux = inicio;

        while (inicio <= fin) {
            if (arrA[inicio] == arrP[iniDeP]) {
                iniDeP++;
                contadorP++;
            }
            inicio++;
        }
        if (contadorP == tamanio) {
            reemplazarSecEnA(inicioAux, fin,arrA, arrR);
        }

    }

    public static void reemplazarSecEnA(int inicio, int fin, int[] arrA, int[] arrR) {
        int inicioR = 0;

        while (inicio <= fin) {
            arrA[inicio] = arrR[inicioR];
            inicioR++;
            inicio++;
        }
    }

    public static int buscarIni(int[] arreglo, int pos) {
        while( pos < MAX && arreglo[pos] == SEPARADOR ){
            pos++;
        }
        return pos;
    }

    public static int buscarFin(int[] arreglo, int inicio) {

        while(inicio < MAX && arreglo[inicio] != SEPARADOR){
            inicio++;
        }
        return inicio-1;

    }
}
