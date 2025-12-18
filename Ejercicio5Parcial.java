public class Ejercicio5Parcial {
    static final int MAXE = 16;
    public static void main(String[] args) {
        int[] arrE = {-1,5,5,7,7,-6,4,9,10,-4,1,1,2,7,-9,-8};
        procesar(arrE);
    }
    public static void procesar(int[] arrE){
        int pedido=0;
        int pedidoIngresado=3;
        int empanadaAAgregar=6;
        int inicio =0;
        int fin= -1;

            while(inicio < MAXE && pedido <= pedidoIngresado){
                inicio = buscarInicio(arrE,fin+1);
                if(inicio<MAXE){
                    fin=buscarFin(arrE,inicio);
                    pedido++;
                    if(pedido==pedidoIngresado){
                        int pos = posParaInsertarPedido(arrE,inicio,fin,empanadaAAgregar);
                        corrimientoDerecha(arrE,pos,empanadaAAgregar);
                    }
                    else{
                        inicio=fin;
                    }
                }
            }

            mostrarArr(arrE);
    }

    public static int buscarInicio(int[] arrE, int pos){
        while(pos < MAXE && arrE[pos] < 0){
            pos++;
        }
        return pos;
    }

    public static int buscarFin(int[] arrE, int inicio){
        while(inicio < MAXE && arrE[inicio] > 0){
            inicio++;
        }
        return inicio-1;
    }

    public static int posParaInsertarPedido(int[] arrE, int inicio, int fin, int empanadaAAgregar){
        while(inicio <= fin &&  arrE[inicio] < empanadaAAgregar){
            inicio++;
        }
        return inicio;
    }

    public static void corrimientoDerecha(int[] arrE, int pos, int empanadaAAgregar){
        for (int i = MAXE-1; i > pos ; i--) {
            arrE[i]=arrE[i-1];

        }
        arrE[pos]=empanadaAAgregar;
    }

    public static void mostrarArr(int [] arreglo){
        for (int pos = 0; pos < MAXE; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }
}
