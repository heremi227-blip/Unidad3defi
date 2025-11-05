package Equipo2;
import java.util.Scanner;

/**
 * Implementación del Algoritmo de las 8 Reinas
 * utilizando el esquema de Vuelta Atrás (Backtracking)
 * proporcionado por el usuario.
 */

public class ochoReynas {

    private static final int N = 8;
    private int[] reinas;
    private boolean solucion;

    public ochoReynas() {
        reinas = new int[N + 1];
        solucion = false;
    }

    public boolean solucionReinas() {
        solucion = false;
        ponerReina(1);
        return solucion;
    }

    private void ponerReina(int i) {
        int j = 0;
        do {
            j++;
            reinas[i] = j;
            if (valido(i)) {
                if (i < N) {
                    ponerReina(i + 1);
                    if (!solucion) {
                        reinas[i] = 0;
                    }
                } else {
                    solucion = true;
                }
            }
        } while (!solucion && (j < N));
    }

    private boolean valido(int i) {
        int r;
        boolean libre = true;
        for (r = 1; r <= i - 1; r++) {
            libre = libre && (reinas[i] != reinas[r]);
            libre = libre && ((i + reinas[i]) != (r + reinas[r]));
            libre = libre && ((i - reinas[i]) != (r - reinas[r]));
        }
        return libre;
    }

    public void mostrarTablero() {
        if (!solucion) {
            System.out.println("No se ha encontrado solución.");
            return;
        }
        System.out.println("Solución para las 8 Reinas:");
        for (int f = 1; f <= N; f++) {
            for (int c = 1; c <= N; c++) {
                if (reinas[c] == f) {
                    System.out.print(" R ");
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        ochoReynas problema = new ochoReynas();

        System.out.println("Buscando una solución al problema de las 8 Reinas...");

        if (problema.solucionReinas()) {
            problema.mostrarTablero();
        } else {
            System.out.println("No se encontró ninguna solución.");
        }

        System.out.println("\nCódigo Hecho Por García Hernández Eliam Emir");

        // Opción para cerrar el programa
        System.out.print("\nPresiona Enter para cerrar el programa...");
        new Scanner(System.in).nextLine();

        System.out.println("Programa finalizado. ¡Hasta luego!");
        System.exit(0);
    }
}
