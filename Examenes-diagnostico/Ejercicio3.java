/*
### Ejercicio 3: Número par o impar

🎯 Objetivo: Uso de if y operadores lógicos.

Pide al usuario un número entero y muestra si es par o impar.

💡 Extra: Indica también si es positivo, negativo o cero.
*/
import java.util.Scanner;
public class Ejercicio3{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int x = sc.nextInt();

        // Logica par o impar
        if (x % 2 == 0)
        {
            System.out.println("El número " + x + " es par");
        }
        else
        {
            System.out.println("El número " + x + " es impar");
        }

        // Logica + / -
        if (x > 0)
        {
            System.out.println("Y es un número positivo.");
        }
        else if (x < 0)
        {
            System.out.println("Y es un número negativo.");
        }
        else
        {
            System.out.println("Y el número es 0");
        }


    }
}
