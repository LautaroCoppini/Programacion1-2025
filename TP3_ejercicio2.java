public class TP3_ejercicio2 {
    public static void main(String[] args) {

        char digito_obtenido = obtenerDigito();
        while (digito_obtenido != '@'){
            System.out.println("el digito obtenido es:" + digito_obtenido);
            esMinuscula(digito_obtenido);
            digito_obtenido=obtenerDigito();
        }
    }
    public static char obtenerDigito() {
        char digito = ' ';
        System.out.println("Ingrese un digito : ");
        digito = Utils.leerChar();
        return digito;
    };

    public static void esMinuscula(char digito_obtenido) {
        if(!(digito_obtenido>='0' && digito_obtenido<='9')) {
            System.out.println("El digito es una letra, que es: " + digito_obtenido);
            if(digito_obtenido == 'a' | digito_obtenido == 'e' | digito_obtenido == 'i' | digito_obtenido == 'o' | digito_obtenido == 'u') {
                System.out.println("El digito es una vocal, que es: " + digito_obtenido);
            } else {
                System.out.println("El digito es una consonante, que es: " + digito_obtenido);
            }
        }
        else{
            System.out.println("el digito obtenido es un numero, que es:" + digito_obtenido);
        }
    }
}
