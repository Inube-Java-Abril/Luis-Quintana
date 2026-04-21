/*
Ejercicio 2: Calculadora simple

🎯 Objetivo: Operadores aritméticos y lectura de datos.

Solicita dos números y muestra:

* La suma

* La resta

* La multiplicación

* La división (manejando el caso de división entre 0)

💡 Extra: Permite al usuario elegir la operación mediante un menú (switch).
*/
import  java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Qué operación quieres hacer?");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.print("Elige una opción (1-4): ");
        int opcion = sc.nextInt();

        System.out.print("número 1: ");
        float num1= sc.nextFloat();

        System.out.print("Número 2: ");
        float num2= sc.nextFloat();

        switch (opcion)
        {
            case 1:
                System.out.println("Resultado: " + (num1+num2));
                break;
            case 2:
                System.out.println("Resultado: " + (num1 - num2));
                break;
            case 3:
                System.out.println("Resultado: " + (num1 * num2));
                break;
            case 4:
                if (num2!= 0)
                {
                    System.out.println("Resultado " + (num1/ num2));
                }
                else
                {
                    System.out.println("No se puede dividir entre 0");
                }
                break;
        }
    }
}
