public class Ejercicio7Parcial {
    static final int MAXA = 25;
    static final char SEPARADOR = ' ';

    public static void main(String[] args) {
        char[] arrI = {' ','A', 'A', '1', '2', '3', 'Z', 'Z',  ' ', 'P', 'R', 'G', '0', '1', '0', ' ', 'A', 'B', '9', '8', '7', 'E', 'X', ' ', ' '};
        char[] arrE = {' ',' ', 'A', 'B', '9', '8', '7', 'E', 'X', ' ', 'A', 'A', '1', '2', '3', 'Z', 'Z', ' ','F', 'O', 'R', '0', '0', '1', ' '};

        char[]arrNoE = compararArreglos(arrI,arrE);
        char[]arrNoI = compararArreglos(arrE,arrI);
        mostrarArr(arrNoE);
        System.out.println(' ');
        mostrarArr(arrNoI);
    }

    public static char[] compararArreglos(char[] arrPatentes, char[] arrPatentesAComparar){
        char[]arrResultado = new char[MAXA];
        int ini = 0;
        int fin = -1;int posACargar = 0;

            while(ini<MAXA){
                ini=buscarInicio(arrPatentes, fin+1);
                if(ini<MAXA){
                    fin=buscarFin(arrPatentes,ini);
                }
                if(apareceEnElArreglo(arrPatentes,ini,fin,arrPatentesAComparar)){
                    ini=fin;
                }else {
                    while(ini<=fin && posACargar<MAXA){
                        arrResultado[posACargar] = arrPatentes[ini];
                        ini++;
                        posACargar++;
                    }

                    if(posACargar<MAXA-1){
                        posACargar++;
                        arrResultado[posACargar]= ' ';
                        ini=fin;
                    }

                }
            }
            return arrResultado;
    }

    public static boolean apareceEnElArreglo(char[] arrPatentes, int ini, int fin, char[] arrPatentesAComparar) {
        int iniOriginal=0;
        int finOriginal=0;
        int ini2 = 0;
        int fin2 = -1;
        boolean aparece = false;

        while (ini2 < MAXA && !aparece) {
            ini2 = buscarInicio(arrPatentesAComparar, fin2 + 1);
            if (ini2 < MAXA) {
                fin2 = buscarFin(arrPatentesAComparar, ini2);
                int tamanioSec1=fin-ini+1;
                int tamanioSec2=fin2-ini2+1;
                iniOriginal=ini;
                finOriginal=fin;
                if(tamanioSec1==tamanioSec2){
                    while (ini <= fin && arrPatentes[ini] == arrPatentesAComparar[ini2]) {
                        ini2++;
                        ini++;
                    }
                    if(ini > fin){
                        aparece=true;
                    }
                    else{
                        ini=iniOriginal;
                          fin=finOriginal;
                          ini2=fin2;
                    };

                }

                if(ini2>=MAXA){
                    aparece=false;
                }

            }
        }
        return aparece;
    }

            public static int buscarInicio( char[] arr1,int pos){
                while (pos < MAXA && arr1[pos] == SEPARADOR) {
                    pos++;
                }
                return pos;
            }

            public static int buscarFin ( char[] arr1, int inicio){
                while (inicio < MAXA && arr1[inicio] != SEPARADOR) {
                    inicio++;
                }
                return inicio - 1;
            }
            public static void mostrarArr ( char[] arreglo){
                for (int pos = 0; pos < MAXA; pos++) {
                    System.out.print(arreglo[pos] + "|");
                }
            }

        }

