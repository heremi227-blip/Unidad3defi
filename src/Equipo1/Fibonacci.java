package Equipo1;
import java.util.Scanner; // Importa la clase Scanner para poder leer datos desde el teclado

public class Fibonacci {

    public static void main(String[] args) {
        System.out.println("Sigue los pasos solicitados para ejecutar de manera correcta el programa.");
        System.out.println("Código realizado por García Hernández Eliam Emir\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el número de términos: ");
        int n = sc.nextInt();
        sc.nextLine(); // Limpia el buffer

        System.out.println("Serie de Fibonacci:");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        // Opción para cerrar el programa
        System.out.print("\n\nPresiona Enter para cerrar el programa...");
        sc.nextLine();

        System.out.println("Programa finalizado. ¡Hasta luego!");
        System.exit(0);
    }

    public static int fibonacci(int n) {
        if (n <= 1)
            return n;
        else
            return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
