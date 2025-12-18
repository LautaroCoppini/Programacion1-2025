public class TP3_ejercicio11 {
    public static void main(String[] args) {
        int numMayor=1;
        int cantNumIngresados = 0;
        int numeroAComparar = 0;

        while (cantNumIngresados <= 20) {
            numeroAComparar = obtenerNumero();
            numMayor = retornarMayor2numeros(numeroAComparar, numMayor);
            System.out.println("El numero mayor es: " + numMayor);
            cantNumIngresados++;
        }
    }

    public static int obtenerNumero() {
        System.out.println("ingresar nuevo numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static int retornarMayor2numeros(int numeroAComparar, int numMayor) {
        if (numeroAComparar < numMayor) {
            return numMayor;
        } else if (numeroAComparar > numMayor) {
            return numeroAComparar;
        } else {
            return numeroAComparar;
        }
    }

}
