public class BonusTrack1 {
    static final int MAX = 20;
    static final int N = 1;
    static final double M = 2.0;
    static final double SEPARADOR = 0;
    public static void main (String[] args) {
        double[] arr = {0.0, 2.1, 1.5, 4.1, 0.0, 3.4, 0.0, 2.5, 3.0, 0.0, 1.8, 0.0, 2.7, 2.7, 3.9, 2.5, 0.0, 4.2, 2.0, 0.0};
        procesar(arr);
    }

    public static void procesar (double[] arr) {
        int ini = 0;
        int fin = -1;
        double sumaPromedio= 0.0;
        double promedioGeneral = 0.0;
        int divisorPromedio = 0 ;

        while(ini < MAX){
            ini = buscarIni(arr,fin+1);
            if(ini<MAX){
                fin = buscarFin(arr, ini);
                boolean puedeHacerse = sePuedeHacerPromedio(arr,ini,fin);
                if(puedeHacerse){
                    sumaPromedio += realizarPromedioSec(arr,ini,fin);
                    divisorPromedio++;
                }
                ini=fin;
            }
        }
        promedioGeneral = sumaPromedio/(double)divisorPromedio;
        System.out.println("El promedio es:" + promedioGeneral);
    }

    public static boolean sePuedeHacerPromedio (double[] arr, int ini, int fin){
        boolean puedeHacerse = false;
        int cantMagnitudes = 0;

        while(ini<=fin && arr[ini] >= M){
                ini++;
                cantMagnitudes++;
                puedeHacerse = true;
            }
        if (cantMagnitudes>N){
            puedeHacerse = true;
        }
        else {
            puedeHacerse = false;
        }
        return puedeHacerse;
    }

    public static double realizarPromedioSec (double[] arr, int ini, int fin){
        int divisor = 0;
        double sumaPromedio = 0;
        double promedio = 0.0;

            while(ini<=fin){
                sumaPromedio+=arr[ini];
                ini++;
                divisor++;
            }
            promedio = sumaPromedio/(double)divisor;
            return promedio;
    }

    public static int buscarIni(double[] arr, int posicion) {
        while(posicion < MAX && arr[posicion] == SEPARADOR) {
            posicion++;
        }

        return posicion;
    }

    public static int buscarFin(double[] arr, int inicio) {
        while(inicio < MAX && arr[inicio] != SEPARADOR) {
            inicio++;
        }

        return inicio - 1;
    }
}



