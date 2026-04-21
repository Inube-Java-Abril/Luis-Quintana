/*
### Ejercicio 6: Tabla de multiplicar

🎯 Objetivo: Bucles y formato de salida.

Pide un número y muestra su tabla de multiplicar del 1 al 10.
💡 Extra: Permite al usuario elegir hasta qué número mostrar la tabla.

*/
import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int num= sc.nextInt();

        System.out.println("\nTeclea 's' si quieres parar en algún número la tabla, 'n' si no.");
        String condicion= sc.next();

        if(condicion.equalsIgnoreCase("S"))
        {
            System.out.print("\nIngresa hasta que número quieres deternerlo: ");
            int nStop= sc.nextInt();

            for(int i=1; i <= nStop; i++)
            {
                int multiplicacion = i * num;
                System.out.print("\n" + num + " * " + i + " = " + multiplicacion);
            }
        }
        else if(condicion.equalsIgnoreCase("N"))
        {
            for(int i= 1; i<= 10; i++)
            {
                int multiplicacion = i * num;
                System.out.print("\n" + num + " * " + i + " = " + multiplicacion);

            }
        }
        else
        {
            System.out.println("Opción inválida.");
        }


    }
}
