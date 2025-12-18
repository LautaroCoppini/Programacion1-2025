public class Ejercicio4Parcial {
    static final int MAXP=25;
    static final int MAXT=2;
    static final int SEP=0;

    public static void main(String[] args) {
        int[]arrP = {0,0,12,9,18,0,15,5,4,7,10,0,8,9,12,0,19,10,9,0,0,0,0,0,0};
        int[]arrT={8,9};
        procesar(arrP,arrT);
        mostrarArr(arrP);
    }

    public static void procesar(int[]arrP,int[]arrT){
        int inicio=0;int fin=-1;
        int C=2;
        int R=22;

        while(inicio<MAXP && C > 0){
            inicio = buscarIni(arrP,fin+1);
            if(inicio<MAXP){
                fin=buscarFin(arrP,inicio);
                if(estaEnArrT(arrP,inicio,fin,arrT)){
                    insertarEnSec(arrP,fin,R);
                    fin=fin+1;
                    C--;
                }else {
                    fin=inicio;
                }
            }
        }
        if(C==0){
        System.out.println("Se asignaron todos los regalos");}
        else{
            System.out.println("Faltan asignar " + C);
        }
    }

    public static boolean estaEnArrT(int[]arrP,int inicio,int fin,int[]arrT){
        int pos = 0;
        boolean apareceEnArrT=false;
        int iniAux=0;
        int finAux=0;

            iniAux=inicio;
            finAux=fin;
            while(pos<MAXT && apareceEnArrT==false){
                while(inicio<=fin && arrP[inicio]!=arrT[pos]){
                    inicio++;
                }
                if(inicio>fin){
                    pos++;
                    inicio=iniAux;
                    fin=finAux;
                }
                else if (arrT[pos]==arrP[inicio]) {
                    apareceEnArrT=true;
                }
            }
            return apareceEnArrT;
    }

    public static void  insertarEnSec(int[]arrP,int fin,int R){
        for (int i = MAXP-1; i > fin ; i--) {
            arrP[i]=arrP[i-1];
        }
        arrP[fin+1]=R;
    }

    public static int buscarIni(int[] arreglo, int pos) {
        while( pos < MAXP && arreglo[pos] == SEP ){
            pos++;
        }
        return pos;
    }

    public static int buscarFin(int[] arreglo, int inicio) {

        while(inicio < MAXP && arreglo[inicio] != SEP){
            inicio++;
        }
        return inicio-1;

    }
    public static void mostrarArr(int [] arreglo){
        for (int pos = 0; pos < MAXP; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }
}
