public class TP5_Ej25 {
    public static final int MAX = 10;
    public static final int SEPARADOR = 0;
    public static void main(String[] args) {
        int[] arreglo = {0, 2, 3, 9, 0, 36, 0, 8, 9, 0};
        int inicio = MAX;
        int fin = 1;
        int pos = 0;
        int contadorSecuencias = 0;
        int anteultima = 2;

        while (0 < inicio) {
            inicio = buscarIniSecAnterior(arreglo, inicio - 1);
            if (fin > 0) {
                fin = buscarFinSecAnterior(arreglo, inicio);
                contadorSecuencias++;
            }
            if(contadorSecuencias == anteultima){
                System.out.println("En la anteultima secuencia el inicio es: " + inicio + ", y el fin es:" + fin);
            }
            inicio = fin - 1;
        }
    }

    public static int buscarIniSecAnterior(int []arreglo, int pos){
        while(pos >= 0 && arreglo[pos] != SEPARADOR){
            pos--;
        }return pos;
    }

    public static int buscarFinSecAnterior(int []arreglo, int inicio){
        while(inicio >= 0 && arreglo[inicio] == SEPARADOR){
            inicio--;
        }
        return inicio+1;
    }

}
