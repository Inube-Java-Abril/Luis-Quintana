/*
### Ejercicio 4: Mayor de tres números

🎯 Objetivo: Uso de condicionales anidados o Math.max.

Pide tres números e imprime cuál es el mayor.

💡 Extra: Indica si hay números iguales entre ellos.

*/
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa 3 números: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        int mayor = Math.max(n1, Math.max(n2, n3));

        System.out.println("mayor = " + mayor);

        if (n1 == n2 && n2 == n3)
        {
            System.out.println("Los tres números son iguales.");
        } else if (n1 == n2 || n1 == n3 || n2 == n3) {
            System.out.println("Hay al menos dos números iguales.");
        } else {
            System.out.println("Todos los números son diferentes.");
        }

    }
}
