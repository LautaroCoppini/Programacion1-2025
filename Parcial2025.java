public class Parcial2025 {
    static final int MAXT=25;
    static final int minEnHoras=60;
    static final int minLecturas=3;

    public static void main(String[]args){
        int[]arrT={-6, -8, 23, 21, 20, 19, 15, -1, 15, 14, 13, 16, -8, -10,30, 28, 22, 16, 12, -3, 56, 52, 54, 60, -5};
        procesar(arrT);
        mostrarArr(arrT);
    }

    public static void procesar(int[] arreglo){
        int inicio=0;
        int fin=-1;
        int estudiante=0;

            while(inicio<MAXT){
                inicio=buscarInicio(arreglo, fin+1);
                if(inicio<MAXT){
                    fin=buscarFin(arreglo,inicio);
                    int tamanio=fin-inicio+1;estudiante++;
                    if(tamanio>=minLecturas){
                        if(!estaDesconcentrado(arreglo,inicio,fin)){
                            int suma=hacerSuma(arreglo,inicio,fin);
                            int horas=(suma/minEnHoras);
                            int resto= (suma%minEnHoras);

                            eliminarSecuencia(arreglo,inicio,fin);
                            arreglo[inicio]=horas;
                            arreglo[inicio+1]=resto;
                            fin=inicio+1;
                        }else{
                            System.out.println("El alumno" + " "+ estudiante + " "+ "esta desconcentrado");
                        inicio=fin;}
                    }
                    else{
                        System.out.println("no es valida la cantidad");inicio=fin;}
                }
            }
    }



    public static int buscarInicio(int[] arreglo, int pos){
        while(pos<MAXT && arreglo[pos]<0){
            pos++;
        }
        return pos;
    }

    public static int buscarFin(int[] arreglo, int pos){
        while(pos<MAXT && arreglo[pos]>0){
            pos++;
        }
        return pos-1;
    }

    public static boolean estaDesconcentrado(int[] arreglo, int inicio, int fin){
        boolean estaDesconcentrado=true;
        while(inicio<fin && arreglo[inicio]>=arreglo[inicio+1]){
            inicio++;
        }
        if(inicio>=fin){
            estaDesconcentrado=true;
        }
        else if (arreglo[inicio]<arreglo[inicio+1]) {
            estaDesconcentrado=false;
        }
        return estaDesconcentrado;
    }

    public static int hacerSuma(int [] arreglo, int inicio, int fin){
        int suma=0;

        while(inicio<=fin){
            suma+=arreglo[inicio];
            inicio++;
        }return suma;
    }
    public static void eliminarSecuencia(int []arr, int inicio, int fin){
        int nuevoIni=inicio+2;

        for (int i = nuevoIni; i <=fin ; i++) {
            corrimientoIzq(arr,nuevoIni);
        }
    }

    public static void corrimientoIzq(int []arr, int nuevoIni){
        for (int i = nuevoIni; i < MAXT-1 ; i++) {
            arr[i]=arr[i+1];
        }
    }

    public static void mostrarArr(int [] arreglo){
        for (int pos = 0; pos < MAXT; pos++){
            System.out.print( arreglo[pos] + " ");
        }
    }
}
