package Equipo2;
import java.util.Scanner;

/**
 * Resuelve el problema del "Salto del Caballo" en un tablero de N x N
 * usando un algoritmo de backtracking.
 */

public class CaballoSaltador {

    static final int N = 8;
    static final int n = (N + 1); 
    
    private int[][] tablero = new int[n][n];
    private boolean exito;
    private int[][] SALTO = {{2, 1}, {1, 2}, {-1, 2}, {-2, 1},
                             {-2, -1}, {-1, -2}, {1, -2}, {2, -1}};
    
    private int x0, y0;

    public CaballoSaltador(int x, int y) throws Exception {
        if ((x < 1) || (x > N) || (y < 1) || (y > N)) {
            throw new Exception("Coordenadas fuera de rango (deben ser de 1 a " + N + ")");
        }
        x0 = x;
        y0 = y;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                tablero[i][j] = 0;
            }
        }

        tablero[x0][y0] = 1;
        exito = false;
    }

    public boolean resolverProblema() {
        saltoCaballo(x0, y0, 2);
        return exito;
    }

    private void saltoCaballo(int x, int y, int i) {
        int nx, ny;
        int k = 0;

        do {
            k++;
            nx = x + SALTO[k - 1][0];
            ny = y + SALTO[k - 1][1];

            if ((nx >= 1 && nx <= N) && (ny >= 1 && ny <= N) && (tablero[nx][ny] == 0)) {
                tablero[nx][ny] = i;

                if (i < N * N) {
                    saltoCaballo(nx, ny, i + 1);
                    if (!exito) {
                        tablero[nx][ny] = 0;
                    }
                } else {
                    exito = true;
                }
            }
        } while (k < 8 && !exito);
    }

    public void mostrarTablero() {
        System.out.println("Tablero de la solución:");
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                System.out.printf("%2d ", tablero[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CaballoSaltador caballo = null;

        try {
            System.out.println("--- Solución al Problema del Salto del Caballo (8x8) ---");
            System.out.print("Introduce la coordenada X inicial (1-8): ");
            int x = sc.nextInt();
            System.out.print("Introduce la coordenada Y inicial (1-8): ");
            int y = sc.nextInt();
            sc.nextLine(); // Limpia el buffer

            caballo = new CaballoSaltador(x, y);
            System.out.println("\nCalculando solución desde (" + x + ", " + y + ")...");
            long tiempoInicio = System.currentTimeMillis();

            if (caballo.resolverProblema()) {
                long tiempoFin = System.currentTimeMillis();
                System.out.println("¡Solución encontrada! (Tiempo: " + (tiempoFin - tiempoInicio) + " ms)");
                System.out.println("---------------------------------");
                caballo.mostrarTablero();
            } else {
                System.out.println("No se encontró una solución partiendo desde (" + x + ", " + y + ").");
            }

        } catch (java.util.InputMismatchException e) {
            System.err.println("Error: Debes introducir números enteros.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nCódigo Hecho Por García Hernández Eliam Emir");

            // Opción para cerrar el programa
            System.out.print("\nPresiona Enter para cerrar el programa...");
            new Scanner(System.in).nextLine();

            System.out.println("Programa finalizado. ¡Hasta luego!");
            System.exit(0);
        }
    }
}
