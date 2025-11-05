package Equipo1;
import java.util.Scanner; // Importa la clase Scanner que permite leer datos ingresados por el usuario desde el teclado

public class Factorial {

    // Programa para calcular el factorial de un número
    // Código realizado por García Hernández Eliam Emir 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Crea un objeto Scanner para leer entrada del usuario

        System.out.println("Sigue los pasos solicitados para ejecutar de manera correcta el programa.");
        System.out.println("Código realizado por García Hernández Eliam Emir\n");

        System.out.print("Introduce un número: ");
        int n = sc.nextInt();
        sc.nextLine(); // Limpia el buffer

        System.out.println("El factorial de " + n + " es: " + factorial(n));

        // Opción para cerrar el programa
        System.out.print("\nPresiona Enter para cerrar el programa...");
        sc.nextLine(); // Espera a que el usuario presione Enter

        System.out.println("Programa finalizado. ¡Hasta luego!");
        System.exit(0); // Cierra el programa
    }

    public static long factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * factorial(n - 1);
    }
}
