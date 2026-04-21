/* Ejercicio 5: Contador de números
Objetivo: Uso de bucles for y contadores
Pide un número N y muestra todos los números del 1 al N

Extra: Muestra también la suma total de esos números.
*/

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args)
    {
        int sum =0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n1 = sc.nextInt();

        for(int i= 1; i<=n1; i ++)
        {
            sum = sum + i;
            System.out.print(i + " ");
        }

        //Extra: Muestra la suma total de esos números
        System.out.println("\nLa suma de los números es: " + sum);
    }
}
