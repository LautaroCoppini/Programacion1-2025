public class Tp5_Ej26 {
    static final int MAX = 10;
    static final int SEPARADOR = 0;
    public static void main(String[] args) {
        int[] arreglo = {0, 2, 3, 9, 0, 36, 6, 8, 9, 0};
        int inicio = 0;
        int fin = -1;
        int iniMayor = 0;
        int finMayor = 0;
        int tamanio = 0;
        int tamanioMayor = 0;

        while (inicio < MAX-1) {
            inicio = buscarIni(arreglo,inicio);
            if (inicio < MAX-1) {
                fin = buscarFin(arreglo,inicio);
            }
            tamanio = fin - inicio +1;

            if (tamanio >= tamanioMayor ) {
                tamanioMayor = tamanio;
                iniMayor = inicio;
                finMayor = fin;
            }
            inicio = fin+1;
        }
        System.out.println("El mayor tamanio es:"+tamanioMayor+","+ "con inicio en:"+iniMayor+","+ "con fin en:"+finMayor);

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
