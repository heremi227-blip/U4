package Tema4;

import java.util.Scanner;

public class E7 {

    // Objetivo: Buscar un número dentro de un arreglo ordenado usando el método de búsqueda binaria
    public static int busquedaBinaria(int[] arreglo, int objetivo) {
        int inicio = 0;
        int fin = arreglo.length - 1;
        int paso = 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            // Mostrar el estado actual de la búsqueda
            System.out.println("\nPaso " + paso + ":");
            System.out.println("  Intervalo actual: [" + inicio + ", " + fin + "]");
            System.out.println("  Posición media: " + medio + " → valor = " + arreglo[medio]);

            if (arreglo[medio] == objetivo) {
                System.out.println("  ✔ Elemento encontrado en la posición " + medio);
                return medio;
            }

            if (arreglo[medio] < objetivo) {
                System.out.println("  El valor " + arreglo[medio] + " es menor que " + objetivo + " → buscar en la derecha");
                inicio = medio + 1;
            } else {
                System.out.println("  El valor " + arreglo[medio] + " es mayor que " + objetivo + " → buscar en la izquierda");
                fin = medio - 1;
            }

            paso++;
        }

        System.out.println("  ✘ Elemento no encontrado en el arreglo");
        return -1;
    }

    public static void main(String[] args) {
        // Arreglo ordenado de menor a mayor
        int[] numeros = {0, 3, 8, 15, 23, 33, 42, 56, 67, 72, 79, 91, 101};

        int objetivo = 91;

        // Mostrar el arreglo original
        System.out.println("Arreglo original:");
        for (int x : numeros) {
            System.out.print(x + " ");
        }
        System.out.println(); // salto de línea

        // Aplicar búsqueda binaria mostrando procedimiento
        int resultado = busquedaBinaria(numeros, objetivo);

        System.out.println("\nMétodo aplicado: Búsqueda Binaria");
        if (resultado != -1) {
            System.out.println("Elemento " + objetivo + " encontrado en la posición: " + resultado);
        } else {
            System.out.println("Elemento " + objetivo + " NO encontrado");
        }

        System.out.println("\nCódigo modificado por Eliam Emir");
        System.out.println("Presiona ENTER para salir...");
        new Scanner(System.in).nextLine();
    }
}
