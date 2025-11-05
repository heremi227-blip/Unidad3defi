package Equipo1;
import java.util.Scanner;

public class Divideyvenceras {
    // Programa que aplica la técnica Divide y Vencerás para encontrar el valor máximo en un arreglo
    // Código realizado por García Hernández Eliam Emir

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Para leer entrada del usuario

        System.out.println("Sigue los pasos solicitados para ejecutar de manera correcta el programa.");
        System.out.println("García Hernández Eliam Emir\n");

        int[] arreglo = { 5, 9, 3 }; // Declara e inicializa un arreglo con valores enteros

        // Verifica que el arreglo no esté vacío antes de procesarlo
        if (arreglo.length == 0) {
            System.out.println("El arreglo está vacío. No se puede calcular un valor máximo.");
            return;
        }

        // Llama al método recursivo 'maximo' para obtener el valor máximo del arreglo
        int max = maximo(arreglo, 0, arreglo.length - 1);

        // Muestra en pantalla el resultado final obtenido
        System.out.println("El valor máximo en el arreglo es: " + max);

        // Opción para cerrar el programa
        System.out.println("\n¿Deseas cerrar el programa? (s/n): ");
        String respuesta = scanner.nextLine();

        if (respuesta.equalsIgnoreCase("s")) {
            System.out.println("Programa finalizado. ¡Hasta luego!");
            System.exit(0); // Cierra el programa
        } else {
            System.out.println("El programa continuará ejecutándose...");
            // Aquí podrías agregar más lógica si deseas continuar con otras operaciones
        }

        scanner.close();
    }

    /**
     * Método recursivo que implementa la técnica "Divide y Vencerás"
     * para encontrar el máximo valor dentro de un arreglo.
     */
    public static int maximo(int[] arr, int inicio, int fin) {
        if (inicio == fin) {
            return arr[inicio];
        }

        int medio = (inicio + fin) / 2;
        int maxIzq = maximo(arr, inicio, medio);
        int maxDer = maximo(arr, medio + 1, fin);

        return Math.max(maxIzq, maxDer);
    }
}
