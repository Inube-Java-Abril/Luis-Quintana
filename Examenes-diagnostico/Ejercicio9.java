/*

### Ejercicio 9: Adivina el número

🎯 Objetivo: Bucles, operadores relacionales y aleatorios.

Genera un número aleatorio entre 1 y 50. El usuario debe adivinarlo. Después de cada intento, muestra si el número es mayor o menor.

💡 Extra: Cuenta el número de intentos usados.

 */

import java.util.Scanner;
import java.util.Random;

public class Ejercicio9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(50) + 1;
        int intento;
        int contador = 0;

        do {
            System.out.print("Adivina el número (1-50): ");
            intento = sc.nextInt();
            contador++;

            if (intento < numeroSecreto) {
                System.out.println("El número es mayor");
            } else if (intento > numeroSecreto) {
                System.out.println("El número es menor");
            } else {
                System.out.println("Correcto");
            }

        } while (intento != numeroSecreto);

        System.out.println("Intentos usados: " + contador);

    }
}
