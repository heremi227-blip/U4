package Tema4;
import java.util.Scanner;

public class E5 {
    // Función principal (Main) donde inicia el programa
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definimos un arreglo desordenado de ejemplo
        int[] arreglo = {40, 21, 8, 17, 51, 33};

        System.out.println("Arreglo Original:");
        imprimirArreglo(arreglo);

        // Llamamos a la función de ordenamiento Quicksort
        quickSort(arreglo, 0, arreglo.length - 1);

        System.out.println("\nArreglo Ordenado con Quicksort:");
        imprimirArreglo(arreglo);

        // --- SECCIÓN DE AUTORÍA ---
        System.out.println("\n=========================================================================");
        System.out.println("Código Modificado por Garcia Hernandez Eliam Emir");
        System.out.println("=========================================================================");

        // 👇 Botón de salida en consola
        System.out.println("Presiona Enter para salir...");
        sc.nextLine();
        System.out.println("Programa finalizado.");
        sc.close();
    }

    /**
     * Método recursivo QuickSort
     */
    public static void quickSort(int[] arreglo, int bajo, int alto) {
        if (bajo < alto) {
            int pi = particion(arreglo, bajo, alto);

            System.out.println("\nPartición realizada con pivote en posición " + pi + ":");
            imprimirArreglo(arreglo);

            // Ordenamos recursivamente los elementos antes de la partición
            quickSort(arreglo, bajo, pi - 1);

            // Ordenamos recursivamente los elementos después de la partición
            quickSort(arreglo, pi + 1, alto);
        }
    }

    /**
     * Función Partición: Toma el último elemento como pivote
     */
    public static int particion(int[] arreglo, int bajo, int alto) {
        int pivote = arreglo[alto];
        System.out.println("\n→ Nuevo pivote elegido: " + pivote);

        int i = (bajo - 1);

        for (int j = bajo; j < alto; j++) {
            System.out.println("Comparando " + arreglo[j] + " con pivote " + pivote);
            if (arreglo[j] <= pivote) {
                i++;
                int temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
                System.out.println("  Intercambio realizado → ");
                imprimirArreglo(arreglo);
            }
        }

        int temp = arreglo[i + 1];
        arreglo[i + 1] = arreglo[alto];
        arreglo[alto] = temp;

        System.out.println("Colocando pivote en posición final:");
        imprimirArreglo(arreglo);

        return i + 1;
    }

    // Método auxiliar para imprimir el arreglo en consola
    public static void imprimirArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }
        System.out.println();
    }
}