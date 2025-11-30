package Tema4;
import java.util.Scanner;

//Objetivo: Ordenar un arreglo de números enteros usando el método de ordenamiento por intercambio
public class E1 {

 public static void main(String[] args) {
     int[] datos = {6, 3, 10, 2, 4}; // se crea un arreglo de tipo entero con 5 elementos

     // Mostrar el arreglo original
     System.out.println("Arreglo original:");
     imprimirArreglo(datos);
     System.out.println(); // salto de línea

     // Algoritmo de ordenamiento por intercambio
     for (int i = 0; i < datos.length - 1; i++) {
         for (int j = i + 1; j < datos.length; j++) {
             System.out.println("Comparando " + datos[i] + " con " + datos[j]);
             if (datos[i] > datos[j]) {
                 int temp = datos[i];
                 datos[i] = datos[j];
                 datos[j] = temp;

                 // Mostrar el arreglo después de cada intercambio
                 System.out.print("Intercambio realizado → ");
                 imprimirArreglo(datos);
             }
         }
         System.out.println("Estado del arreglo después de la iteración " + (i + 1) + ":");
         imprimirArreglo(datos);
         System.out.println("-----------------------------------");
     }

     // Mostrar el arreglo ya ordenado
     System.out.println("Arreglo ordenado con el método de intercambio:");
     imprimirArreglo(datos);

     System.out.println("\nCódigo modificado por Eliam Emir");

     // Botón de salida en consola
     System.out.println("Presiona Enter para salir...");
     new Scanner(System.in).nextLine();
 }

 // Método auxiliar para imprimir el arreglo
 public static void imprimirArreglo(int[] arr) {
     for (int x : arr) {
         System.out.print(x + " ");
     }
     System.out.println();
 }
}