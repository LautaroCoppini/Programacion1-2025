
public class TP5_Ej24 {
    public static final int MAX = 10;
    public static final int SEPARADOR = 0;
    public static void main(String[] args) {
        int[] arreglo = {0, 2, 3, 9, 0, 36, 0, 8, 9, 0};
        int inicio = 0;
        int fin = -1;
        int iniMayor = 0;
        int finMayor = 0;
        int secuenciaMayor = 0;
        int pos = 0;

        while (inicio < MAX) {
            pos = inicio;
            inicio = buscarIni(arreglo,pos);
            if (inicio < MAX) {
                fin = buscarFin(arreglo, inicio);
            }
            int SumaDeSecuenciaAComparar = SumaDeSecuencias(arreglo, inicio, fin);
                if(SumaDeSecuenciaAComparar > secuenciaMayor) {
                    secuenciaMayor = SumaDeSecuenciaAComparar;
                    iniMayor = inicio;
                    finMayor = fin;
                }
            inicio=fin+1;
            fin=inicio;
        }
        System.out.println("La secuencia mayor es: " + secuenciaMayor + "," + " con inicio en: " + iniMayor + "," + " fin en: " + finMayor);
   }

    public static int SumaDeSecuencias(int[] arreglo, int inicio, int fin) {
        int suma = 0;

            while (inicio <= fin) {
                suma += arreglo[inicio];
                inicio++;
            }

        return suma;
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




