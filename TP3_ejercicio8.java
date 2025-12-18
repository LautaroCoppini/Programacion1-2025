public class TP3_ejercicio8 {
    public static void main(String[] args) {
        int numero_entero1 = obtenerNumero();
        int numero_entero2 = obtenerNumero();
        char caracter = obtenerChar();

        int resultado=realizarCuenta(numero_entero1, numero_entero2, caracter);
            if(caracter == 'a'| caracter == 'b'| caracter == 'c' | caracter == 'd') {
            System.out.println("El resultado es: " + resultado);
            }
            else   {System.out.println("Error de tipeo");}
    }

    public static int obtenerNumero() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static char obtenerChar() {
        System.out.println("ingresar caracter");
        char caracter = Utils.leerChar();
        return caracter;
    }

    public static int realizarCuenta(int numero_entero1, int numero_entero2, char caracter) {
        if (caracter == 'a') {
            int suma = numero_entero1 + numero_entero2;
            return suma;
        } else if (caracter == 'b') {
            int resta = numero_entero1 - numero_entero2;
            return resta;
        } else if (caracter == 'c') {
            int multiplicacion = numero_entero1 * numero_entero2;
            return multiplicacion;
        } else if (caracter == 'd') {
            int division = numero_entero1 / numero_entero2;
            return division;
        } else return caracter;
    }
}
