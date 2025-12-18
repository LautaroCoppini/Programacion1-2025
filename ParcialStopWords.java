public class ParcialStopWords {
    static final int MAX_A = 41;
    static final int MAX_S = 20;

    public static void main(String[] args) {
        char[]arrA={ ' ','l', 'a', ' ', 'c', 'a', 's', 'a', ' ', 'r', 'o', 'j', 'a', ',', ' ', 'a', ' ', 'l', 'a', ' ', 'v', 'u', 'e', 'l', 't', 'a', ' ', 'd', 'e', ' ', 'l', 'a', ' ', 'e', 's', 'q', 'u', 'i', 'n','a','.' };
        char[]arrS={ ' ', 'a', ' ', 'l', 'o', ' ', 'l', 'o', 's', ' ', 'd', 'e', ' ', 'l', 'a', ' ','l', 'a', 's', ' '};
        procesar(arrA,arrS);
        mostrarArr(arrA);

    }

    public static void procesar(char[]arrA,char[]arrS){
        int inicio=0;int fin=-1;

        while(inicio<MAX_A){
            inicio=buscarInicio(arrA,fin+1,MAX_A);
            if(inicio<MAX_A){
                fin=buscarFin(arrA,inicio,MAX_A);
                int tamanioA=fin-inicio+1;
                if(esStopWord(arrA, inicio, fin, tamanioA, arrS)){
                    eliminarSecuencia(arrA,inicio,fin);
                    fin=inicio;
                }
                else{inicio=fin;}
            }
        }
    }

    public static boolean esStopWord(char[]arrA,int inicio,int fin,int tamanioA,char[]arrS){
        boolean esStopWord=false;int inicioS=0;int finS=-1; int iniAux=inicio; int finAux=fin;

        while(inicioS<MAX_S && esStopWord==false){
            inicioS=buscarInicio(arrS,finS+1,MAX_S);
            if(inicioS<MAX_S){
                finS=buscarFin(arrS,inicioS,MAX_S);
                int tamanioS=finS-inicioS+1;
                if(tamanioA==tamanioS){
                    while(inicio<=fin && arrS[inicioS]==arrA[inicio]){
                        inicio++;
                        inicioS++;
                    }
                    if(inicio>fin){
                        esStopWord=true;
                    }

                    else{inicioS=finS;inicio=iniAux;fin=finAux;
                    }
                }
            }
        }
        return esStopWord;
    }

    public static int buscarInicio(char[]arr,int pos,int limite){
        while(pos<limite && (arr[pos]== ' '|| arr[pos]==','||arr[pos]=='.' ) ){
            pos++;
        }
        return pos;
    }

    public static int buscarFin(char[]arr,int pos,int limite){
        while(pos<limite && arr[pos] != ' ' && arr[pos] != ',' && arr[pos] != '.') {
            pos++;
        }
        return pos-1;
    }

    public static void eliminarSecuencia(char[]arrA,int inicio,int fin){
        for (int i = inicio; i <=fin ; i++) {
            corrimientoIzq(arrA, inicio);
        }
    }
    public static void corrimientoIzq(char[]arrA,int inicio){
        for (int i = inicio; i < MAX_A-1 ; i++) {
            arrA[i]=arrA[i+1];
        }
        arrA[MAX_A-1]=' ';
    }

    public static void mostrarArr(char [] arreglo){
        for (int pos = 0; pos < MAX_A; pos++){
            System.out.print( " |" + arreglo[pos] + " |");
        }
    }
}
