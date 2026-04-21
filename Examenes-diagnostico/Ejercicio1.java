/*
Ejercicio 1: Hola, programador

🎯 Objetivo: Aprender a usar System.out.println y leer datos con Scanner.

   Crea un programa que pida tu nombre y edad por consola, y luego imprima un mensaje como

>"Hola, Carlos. Tienes 25 años. ¡Bienvenido a Java!"
>

💡 Extra: Calcula en qué año de nacimiento y muéstralo también.

>"Hola, Carlos. Tienes 25 años. ¡Bienvenido a Java!, naciste en el año 2000" */


import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuál es tu nombre?: ");
        String nombre = sc.nextLine();

        System.out.print("Cuántos años tienes?");
        int edad = sc.nextInt();

        int nacimiento= 2026 - edad;

        System.out.println("Hola " + nombre + ". Tienes "+ edad + " años. ¡Bienvenido a Java!, naciste en el año "+ nacimiento);
    }
}