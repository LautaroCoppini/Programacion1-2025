public class Ejercicio2Parcial {
    static final int MAXM=20;
    static final int MAXA=3;
    static final int SEPARADOR=0;

    public static void main(String[] args) {
        int[]arrM = {0,0,34,2,12,25,0,32,55,12,3,88,14,0,0,17,36,19,0,0};
        int[]arrA = {2,3,6};
        procesar(arrM,arrA);
    }

    public static void procesar(int[] arrM, int[] arrA) {
        int inicio = 0;
        int fin = 0;
        int tamanioSecM = 0;
        int materia = 0;

            while(inicio < MAXM){
                inicio=buscarIni(arrM,inicio);
                if(inicio < MAXM){
                    fin=buscarFin(arrM,inicio);
                    tamanioSecM = fin-inicio +1;
                    int aulasDisponibles = buscarAulaDisponible(tamanioSecM, arrA);
                        if(aulasDisponibles>=0){
                            arrA[aulasDisponibles]=(-1) * arrA[aulasDisponibles];
                            corrimientoIzq(arrM,inicio,fin);
                            fin=inicio+1;
                            materia++;
                            System.out.println("La materia "+ materia + "se asigno al aula " + aulasDisponibles);
                        }
                        else {
                            materia++;
                            System.out.println("La materia "+ materia + "no pudo asignarse");
                            inicio=fin+1;
                        }

                }
            }
    }

    public static int buscarAulaDisponible(int tamanioSecM, int[] arrA){
        int pos = 0;

            while(pos < MAXA && arrA[pos]<tamanioSecM){
                pos++;
            }
            if (pos>=MAXA){
                pos=-1;
            }
            return pos;
    }

    public static int buscarIni(int[] arr, int posicion) {
        while (posicion < MAXM && arr[posicion] == SEPARADOR) {
            posicion++;
        }
        return posicion;
    }

    public static int buscarFin(int[] arr, int inicio) {
        while (inicio < MAXM && arr[inicio] != SEPARADOR) {
            inicio++;
        }
        return inicio - 1;
    }
    public static void corrimientoIzq(int[] arr, int pos, int fin) {
        for (int i = pos; i <= fin; i++) {
            llamarCorrimiento(arr, pos);
        }
    }

    public static void llamarCorrimiento(int[] arr, int pos) {
        for (int i = pos; i < MAXM - 1; i++) {
            arr[i] = arr[i + 1];
        }
    }
}
