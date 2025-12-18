public class TP5_Ej23 {
    public static final int MAX = 10;
    public static final int SEPARADOR = 0;
    public static void main(String[] args) {
        int[] arreglo = {1,2,3,0,6,6,0,8,9,12};
        System.out.println("Arranca funcion");
        int inicio = buscarIni(arreglo);
        System.out.println("El inicio es: " + inicio);
        int fin = buscarFin(arreglo, inicio);
        System.out.println("El fin es: " + fin);
    }

    public static int buscarIni(int[] arreglo) {
        int pos = 0;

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
