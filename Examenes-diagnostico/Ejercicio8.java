/*
### Ejercicio 8: Suma hasta que el usuario diga “no”

 🎯 Objetivo: Uso de bucle while y condiciones lógicas.

El programa debe pedir números y sumarlos hasta que el usuario escriba “no” para terminar.
💡 Extra: Muestra cuántos números ingresó el usuario.
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int contador = 0;

        while (true) {
            System.out.print("Ingresa un número o escribe 'no' para salir: ");
            String input = sc.next();

            if (input.equalsIgnoreCase("no")) {
                break;
            }

            int numero = Integer.parseInt(input);
            suma += numero;
            contador++;
        }

        System.out.println("Suma total: " + suma);
        System.out.println("Cantidad de números ingresados: " + contador);

    }
}
