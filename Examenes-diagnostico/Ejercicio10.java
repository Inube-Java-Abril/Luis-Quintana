/*
Ejercicio 10: Menú interactivo

🎯 Objetivo: Combinar while, switch y Scanner.

Crea un menú que muestre opciones como:
    1️⃣ Sumar dos números
    2️⃣ Restar
    3️⃣ Multiplicar
    4️⃣ Salir
El programa se repite hasta que el usuario elija salir.

💡 Extra: Usa un do-while para hacerlo más natural.

 */

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenú");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Primer número: ");
                int a = sc.nextInt();

                System.out.print("Segundo número: ");
                int b = sc.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("Resultado: " + (a + b));
                        break;
                    case 2:
                        System.out.println("Resultado: " + (a - b));
                        break;
                    case 3:
                        System.out.println("Resultado: " + (a * b));
                        break;
                }
            } else if (opcion == 4) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción inválida");
            }

        } while (opcion != 4);

    }
}
