public class TP3_ejercicio10 {
    public static void main(String[] args) {
        int numero = obtenerNumero();

        while (numero >=  1 && numero <= 10) {
            realizarOperacion(numero);
            numero=obtenerNumero();
        }
    }
    public static void realizarOperacion(int numero) {
        int numero_obtenido = numero;
        char caracter = '@';

        if( numero_obtenido % 3 == 0) {
            caracter = obtenerCaracter();
            if (caracter >= 'a' && caracter <= 'z') {
                System.out.println("El caracter es minuscula");
            } else if (caracter >= 'A' && caracter <= 'Z') {
                System.out.println("El caracter es mayuscula");
            } else if (caracter >= '0' && caracter <= '9') {
                System.out.println("El caracter es numero");
            }
            else {
                System.out.println("El caracter no es valido");
            }
        }
       else if( numero_obtenido % 5 == 0){
            impimirTablaDel5();
            }
       else{
            System.out.println("El numero no es valido");
            }
    }
    public static char obtenerCaracter() {
        System.out.println("ingresar caracter");
        char caracter = Utils.leerChar();
        return caracter;
    }

    public static int obtenerNumero() {
        System.out.println("ingresar numero");
        int numero = Utils.leerInt();
        return numero;
    }

    public static void impimirTablaDel5() {
        int j = 5;
        for (int i = 0; i <= 10 ; i++) {
            System.out.print(i + "*" + j + "=" + i * j);
        }
    }
}
