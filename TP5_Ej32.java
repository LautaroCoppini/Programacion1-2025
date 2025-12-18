public class TP5_Ej32 {
    static final int MAX = 20;
    static final int SEPARADOR = 0;
    public static void main(String[] args) {
        int[] arreglo = {0,1,0,2,0,3,0,4,0,5,0,6,0,7,0,8,0,9,0,0};
        int posicion=ingresarPos();
        procesar(arreglo, posicion);
    }
    public static int ingresarPos() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static void procesar(int[] arreglo, int posicion) {
        int inicio = 0;
        int fin = -1;

        while(posicion < MAX){
            if(arreglo[posicion] != SEPARADOR) {
                inicio = buscarIni(arreglo, posicion);
                if (inicio < MAX) {
                    fin = buscarFin(arreglo, inicio);
                }
                System.out.println("El inicio es:" + inicio + " y el fin es:" + fin);
                posicion=MAX;
               }
            else{
                    System.out.println("No se encontro la posicion, vuelva a intentarlo");
                    posicion=ingresarPos();
                }

        }
    }
    public static int buscarIni(int[] arreglo, int posicion) {
        while(posicion < MAX && arreglo[posicion] == SEPARADOR) {
            posicion++;
        }
        return posicion;
    }
    public static int buscarFin(int[] arreglo, int inicio) {
        while(inicio < MAX && arreglo[inicio] != SEPARADOR) {
            inicio++;
        }
        return inicio-1;
    }
}
