public class TP5_Ej2 {
    public static final int MAX=10;
        public static void main (String [] args){
            int[] arrNum = {0,2,2,3,4,5,6,7,8,9};
            double promedioTotal = calcularPromedioArr(arrNum);
            System.out.println("El promedio es: " + promedioTotal);
        }

        public static double calcularPromedioArr(int[] arrNum){
            double promedio = 0;int pos = 0; double suma = 0; double divisor = 1;

            while( pos < MAX ){
                suma +=  arrNum[pos];
                promedio = (suma / divisor);
                divisor++;
                pos++;
            }
            return promedio;
        }
    }

