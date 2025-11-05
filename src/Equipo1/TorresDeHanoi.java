package Equipo1;
import java.util.Scanner; // Importa Scanner para esperar entrada antes de cerrar

//Programa para resolver las Torres de Hanoi
//Código realizado por García Hernández Eliam Emir

public class TorresDeHanoi {

 /**
  * Resuelve el rompecabezas de las Torres de Hanoi de forma recursiva.
  *
  * @param n        El número de discos a mover.
  * @param origen   La torre de origen.
  * @param destino  La torre de destino.
  * @param auxiliar La torre auxiliar.
  */
 public static void hanoi(int n, char origen, char destino, char auxiliar) {
     if (n == 1) {
         System.out.println("Mover disco 1 de " + origen + " a " + destino);
         return;
     }

     hanoi(n - 1, origen, auxiliar, destino);
     System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
     hanoi(n - 1, auxiliar, destino, origen);
 }

 public static void main(String[] args) {
     System.out.println("Sigue los pasos solicitados para ejecutar de manera correcta el programa.");
     System.out.println("Código realizado por García Hernández Eliam Emir\n");

     int numeroDeDiscos = 3;
     hanoi(numeroDeDiscos, 'A', 'C', 'B');

     // Opción para cerrar el programa
     System.out.print("\nPresiona Enter para cerrar el programa...");
     new Scanner(System.in).nextLine();

     System.out.println("Programa finalizado. ¡Hasta luego!");
     System.exit(0);
 }
}
