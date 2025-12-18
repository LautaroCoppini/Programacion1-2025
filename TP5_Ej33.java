public class TP5_Ej33 {
    static final int MAX = 10;
    static final int SEPARADOR = 0;
    public static void main(String[] args) {
        int [] arreglo = {0,1,2,3,0,5,6,7,0,0};
        int [] arrCargar ={0,0,0,0,0,0,0,0,0,0};
        mostrarArr(arrCargar);
        int numero = solicitarNum();
        procesar(arreglo,arrCargar,numero);
        mostrarArr(arrCargar);
    }

    public static void procesar(int[] arreglo,int[] arrCargar,int numero){
        int inicio=0;
        int fin=-1;

        while(inicio < MAX){
            inicio=buscarIni(arreglo, inicio);
            if(inicio < MAX){
                fin=buscarFin(arreglo,inicio);
                int tamanio = fin - inicio+1;
                if(tamanio==numero){
                    cambiarValoresEnArr(arreglo,arrCargar,inicio,fin);
                }
            }
            inicio=fin+1;
            fin=inicio;
        }
    }

    public static void cambiarValoresEnArr(int[] arreglo,int[] arrCargar,int inicio,int fin){
        int pos = 0;

        while (pos < MAX && arrCargar[pos] != SEPARADOR) {
            pos++;
        }

        while(inicio <= fin){
            if(arrCargar[pos]==SEPARADOR){
                arrCargar[pos]=arreglo[inicio];
                pos++;
                inicio++;
            }
            else{
                System.out.println("Error");
            }
        }
    }

    public static int solicitarNum() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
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

    public static void mostrarArr(int[] arreglo){
        for (int i = 0; i < MAX ; i++) {
            System.out.print("|" + arreglo[i] + "|");
        }
    }
}
