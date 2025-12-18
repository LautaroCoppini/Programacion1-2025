public class TP5_Ej31 {
    static int MAX = 10;
    static int SEPARADOR = 0;
    public static void main(String[] args) {
        int[] arreglo = {0,1,2,3,0,0,0,7,8,0};
        imprimir(arreglo);
        procesar(arreglo);
        System.out.println("");
        imprimir(arreglo);
    }

    public static void procesar(int[] arreglo){
        int inicio = 0;
        int fin = -1;
        int tamanio = inicio - fin + 1;

        while(inicio >= fin){
            inicio = buscarIni(arreglo);
            if(inicio >= fin){
                fin = buscarFin(arreglo, inicio);
                invertirSecuencia(arreglo,inicio,fin,tamanio);
            }inicio=-1;
        }
    }

    public static void invertirSecuencia(int[] arreglo, int inicio, int fin, int tamanio){
        int contador = 1;
        int aux = 0;

        while(inicio >= fin && contador <= tamanio){
            aux = arreglo[inicio];
            arreglo[inicio]=arreglo[fin];
            arreglo[fin]=aux;
            contador++;
            inicio--;
            fin++;
        }
    }

    public static int buscarIni(int[] arreglo){
        int pos = MAX-1;

        while(pos < MAX && arreglo[pos] == SEPARADOR){
            pos--;
        }
        return pos;
    }

    public static int buscarFin(int[] arreglo, int inicio){
        while(inicio < MAX && arreglo[inicio] != SEPARADOR){
            inicio--;
        }
        return inicio+1;
    }

    public static void imprimir(int[] arreglo){
        int pos =0;
        for (int i = arreglo[pos]; i < MAX ; i++) {
            System.out.print("|" + arreglo[i] + "|");
        }
    }
}
