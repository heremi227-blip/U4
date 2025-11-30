package Tema4;

import java.util.Vector;
import java.util.Scanner;

//---------------------------------------------------------
// Interfaz Comparador
//---------------------------------------------------------
interface Comparador {
    boolean igualQue(Object op2);
    boolean menorQue(Object op2);
    boolean menorIgualQue(Object op2);
    boolean mayorQue(Object op2);
    boolean mayorIgualQue(Object op2);
}

//---------------------------------------------------------
// Clase Racional
//---------------------------------------------------------
class Racional implements Comparador {

    private int numerador, denominador;

    public Racional(int n, int d) throws Exception {
        if (d == 0)
            throw new Exception("Denominador == 0");
        numerador = n;
        denominador = d;
    }

    private double valorDecimal() {
        return (double) numerador / denominador;
    }

    public boolean igualQue(Object op2) {
        Racional r = (Racional) op2;
        return valorDecimal() == r.valorDecimal();
    }

    public boolean menorQue(Object op2) {
        Racional r = (Racional) op2;
        return valorDecimal() < r.valorDecimal();
    }

    public boolean menorIgualQue(Object op2) {
        Racional r = (Racional) op2;
        return valorDecimal() <= r.valorDecimal();
    }

    public boolean mayorQue(Object op2) {
        Racional r = (Racional) op2;
        return valorDecimal() > r.valorDecimal();
    }

    public boolean mayorIgualQue(Object op2) {
        Racional r = (Racional) op2;
        return valorDecimal() >= r.valorDecimal();
    }

    public String toString() {
        return numerador + "/" + denominador;
    }
}

//---------------------------------------------------------
// Clase E6 con burbuja
//---------------------------------------------------------
public class E6 {

    public static void ordVector(Vector<Racional> v) {
        boolean interruptor = true;
        int n = v.size();

        for (int pasada = 0; pasada < n - 1 && interruptor; pasada++) {
            interruptor = false;

            System.out.println("\n→ Pasada " + (pasada + 1));

            for (int j = 0; j < n - pasada - 1; j++) {
                Racional actual = v.elementAt(j);
                Racional siguiente = v.elementAt(j + 1);

                System.out.println("Comparando " + actual + " con " + siguiente);

                if (actual.mayorQue(siguiente)) {
                    System.out.println("  Intercambio: " + actual + " ↔ " + siguiente);
                    interruptor = true;
                    intercambiar(v, j, j + 1);
                    mostrarVector(v);
                }
            }
            System.out.println("Estado del vector tras pasada " + (pasada + 1) + ":");
            mostrarVector(v);
            System.out.println("-----------------------------------");
        }
    }

    private static void intercambiar(Vector<Racional> v, int i, int j) {
        Racional aux = v.elementAt(i);
        v.setElementAt(v.elementAt(j), i);
        v.setElementAt(aux, j);
    }

    private static void mostrarVector(Vector<Racional> v) {
        for (Racional r : v) {
            System.out.print(r + " ");
        }
        System.out.println();
    }

    //-----------------------------------------------------
    // MAIN
    //-----------------------------------------------------
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Vector<Racional> v = new Vector<Racional>(10);

        System.out.println("Introduce 10 racionales:");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nRacional " + (i + 1));
            System.out.print(" Numerador: ");
            int num = sc.nextInt();
            System.out.print(" Denominador: ");
            int den = sc.nextInt();
            v.addElement(new Racional(num, den));
        }

        System.out.println("\nVector sin ordenar:");
        mostrarVector(v);

        ordVector(v);

        System.out.println("\nVector ordenado:");
        mostrarVector(v);

        System.out.println("\nCódigo modificado por Eliam Emir");
        System.out.println("Presiona ENTER para cerrar...");
        sc.nextLine(); // limpia buffer
        sc.nextLine(); // espera ENTER
        sc.close();
    }
}


