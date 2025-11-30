package Tema4;
//Equipo 8 - Búsqueda Secuencial
//Integrantes:
//- LUIS ANGEL POPOCA ORTEGA
//- RIVERA BENITEZ HERNAN
//- CASTILLO GODINEZ JOHANA VIANEY
//- CRUZ PALACIOS GOVANNI

import java.util.Scanner;

public class E8 {

    // Método que busca un número en un arreglo mostrando procedimiento
    public static int busquedaSecuencial(int[] arreglo, int numeroBuscado) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Comparando posición " + i + " → valor = " + arreglo[i]);
            if (arreglo[i] == numeroBuscado) {
                System.out.println("✔ Elemento encontrado en la posición " + i);
                return i;
            }
        }
        System.out.println("✘ Elemento no encontrado en el arreglo");
        return -1;
    }

    // main: método principal que ejecuta Java
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Mostrar información del equipo
        System.out.println("EQUIPO 8 - Búsqueda Secuencial código modificado por Eliam Emir");
        
        // Crear arreglo con números de ejemplo
        int[] datos = {15, 3, 8, 22, 9, 17, 4, 11};
        
        // Mostrar el arreglo completo
        System.out.print("Arreglo: ");
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
        
        // Número que vamos a buscar
        int objetivo = 9;
        System.out.println("Buscando: " + objetivo);
        
        // Llamar al método de búsqueda mostrando procedimiento
        int resultado = busquedaSecuencial(datos, objetivo);
        
        // Mostrar resultado final
        System.out.println("\nMétodo aplicado: Búsqueda Secuencial");
        if (resultado == -1) {
            System.out.println("Resultado: No encontrado");
        } else {
            System.out.println("Resultado: Encontrado en posición " + resultado);
        }

        System.out.println("\nPresiona ENTER para salir...");
        sc.nextLine(); // espera ENTER
        sc.close();
    }
}
