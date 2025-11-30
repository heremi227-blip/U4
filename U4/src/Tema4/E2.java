package Tema4;
import java.util.Scanner;

public class E2 {

    // Método que realiza el algoritmo Selection Sort DESCENDENTE
    public static void selectionSortDescendente(int[] arr) {

        System.out.println(); 
        System.out.print("Lista original: "); 
        imprimirArreglo(arr); 
        System.out.println("-----------------------------------");

        // Ciclo principal: recorre cada posición del arreglo
        for (int i = 0; i < arr.length; i++) {

            int maxIndex = i; // Ahora buscamos el MÁXIMO

            // Segundo ciclo: busca el valor MÁXIMO en el resto del arreglo
            for (int j = i + 1; j < arr.length; j++) {
                System.out.println("Comparando " + arr[j] + " con " + arr[maxIndex]);
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                    System.out.println("  Nuevo máximo encontrado: " + arr[maxIndex] + " en posición " + maxIndex);
                }
            }

            // Intercambio entre el valor actual (i) y el MÁXIMO encontrado
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;

            // Muestra el progreso del algoritmo después de cada iteración
            System.out.println("Iteración " + (i + 1) + ": máximo colocado = " + arr[i]);
            System.out.print("Estado actual del arreglo: ");
            imprimirArreglo(arr);
            System.out.println("-----------------------------------");
        }
    }

    // Método auxiliar que imprime el contenido de un arreglo
    public static void imprimirArreglo(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Método principal
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = {9, 0, 4, 5, 4, 7, 1}; // Arreglo de prueba sin ordenar

        selectionSortDescendente(numeros);

        System.out.print("Arreglo final ordenado DESCENDENTE: ");
        imprimirArreglo(numeros);

        System.out.println();
        System.out.print("Código modificado por García Hernandez");
        System.out.println();

        // 👇 Botón de salida en consola
        System.out.println("Presiona Enter para salir...");
        sc.nextLine();

        System.out.println("Programa finalizado.");
        sc.close();
    }
}

//Línea 8: int maxIndex = i; (antes minIndex)

//Línea 14: if (arr[j] > arr[maxIndex]) (antes < y minIndex)

//Línea 25: System.out.println("Iteración " + (i + 1) + ": máximo = " + arr[i]);

//Línea 48: selectionSortDescendente(numeros); y texto actualizado