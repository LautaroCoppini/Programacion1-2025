public class Ejercicio6Parcial {
    static final int MAXP = 28;
    static final int MAXR = 2;
    static final int SEP = 0;
    public static void main(String[] args) {
        int[] arrP={0,0, 9, 12, 18, 0, 1, 5, 43, 73, 88, 0, 8, 9, 52, 0, 1, 10, 90, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int[] arrR={44, 6};
        procesar(arrP,arrR);
        mostrarArr(arrP);
    }

    public static void procesar(int[] arrP, int[] arrR){
        int inicio = 0; int fin = -1; int pedido = 0;

        while(inicio<MAXP){
            inicio=buscarIni(arrP, fin+1);
            if(inicio<MAXP){
                fin=buscarFin(arrP,inicio);
                agregarRegalo(arrP,inicio,fin,arrR);
                pedido++;
            }
            fin=fin+2;
        }


        System.out.println("El resultado de regalos es: "+(pedido * MAXR));
    }

    public static void agregarRegalo(int[] arrP, int inicio, int fin, int[] arrR){
        int pos = 0; int iniAux = inicio;

        while(pos<MAXR){
            while(inicio<=fin && arrP[inicio]<arrR[pos]) {
                inicio++;
            }
                if(inicio>=pos){
                    corrDerConPos(arrP, inicio, arrR, pos);
                }
                inicio=iniAux;
                fin=fin+1;
                pos++;
        }
    }

    public static void corrDerConPos(int[] arrP, int inicio, int[] arrR, int pos){
        for(int i=MAXP-1;i>inicio;--i){
            arrP[i]=arrP[i-1];
        }
        arrP[inicio]=arrR[pos];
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
