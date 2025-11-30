package Tema4;

import java.util.Scanner;

public class E3 {

    // Objetivo: Ordenar un arreglo de números enteros usando el método de ordenación por inserción
    public static void OrdInsercion(int[] a) {
        int i, j;
        int aux;

        for (i = 1; i < a.length; i++) {
            j = i;
            aux = a[i];
            System.out.println("\nIteración " + i + ": Insertar " + aux);

            // Se localiza la posición correcta desplazando elementos hacia arriba
            while (j > 0 && aux < a[j - 1]) {
                System.out.println("  Comparando " + aux + " con " + a[j - 1] + " → se desplaza " + a[j - 1]);
                a[j] = a[j - 1];
                j--;
                imprimirArreglo(a);
            }

            // Insertar el elemento en su lugar
            a[j] = aux;
            System.out.println("  Se inserta " + aux + " en la posición " + j);
            imprimirArreglo(a);
            System.out.println("-----------------------------------");
        }
    }

    // Método auxiliar para imprimir el arreglo
    public static void imprimirArreglo(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    // Método para probarlo
    public static void main(String[] args) {
        int[] lista = { 8, 7, 1, 2, 10 };

        // Mostrar el arreglo original
        System.out.println("Arreglo original:");
        imprimirArreglo(lista);

        // Ordenar con el método de inserción mostrando procedimiento
        OrdInsercion(lista);

        // Mostrar el arreglo ya ordenado
        System.out.println("\nArreglo final ordenado con el método de inserción:");
        imprimirArreglo(lista);

        System.out.print("\nCódigo modificado por Eliam Emir");
        System.out.println();

      
        System.out.println("Presiona Enter para salir...");
        new Scanner(System.in).nextLine();
    }
}