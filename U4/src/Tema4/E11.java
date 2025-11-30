package Tema4;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class E11 extends JFrame {

    private JTextField inputField;
    private JButton sortButton;
    private JButton exitButton;
    private JButton autorButton; 
    private JTextArea textArea; 

    public E11() {
        setTitle("Fusión Natural");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel label = new JLabel("Ingresa números separados por comas:");
        inputField = new JTextField(25);
        sortButton = new JButton("Ordenar");
        exitButton = new JButton("Salir");
        autorButton = new JButton("Acerca de"); 

        textArea = new JTextArea(15, 40);
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);

        add(label);
        add(inputField);
        add(sortButton);
        add(exitButton);
        add(autorButton); 
        add(scroll);

        sortButton.addActionListener(e -> ordenar());
        exitButton.addActionListener(e -> System.exit(0));
        autorButton.addActionListener(e -> mostrarAutor()); 

        // 👇 Ventana emergente al iniciar el programa
        JOptionPane.showMessageDialog(this, 
            " codigo modificado por García Hernández Eliam Emir");
    }

    private void ordenar() {
        try {
            textArea.setText(""); 

            String[] partes = inputField.getText().split(",");
            int[] numeros = Arrays.stream(partes).map(String::trim).mapToInt(Integer::parseInt).toArray();

            textArea.append("Arreglo inicial: " + Arrays.toString(numeros) + "\n\n");

            int[] resultado = fusionNatural(numeros);

            JOptionPane.showMessageDialog(this, 
                "Ordenado: " + Arrays.toString(resultado));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Entrada inválida. Usa números separados por comas.");
        }
    }

    private int[] fusionNatural(int[] arreglo) {
        ArrayList<ArrayList<Integer>> runs = new ArrayList<>();
        ArrayList<Integer> run = new ArrayList<>();
        run.add(arreglo[0]);

        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i] >= arreglo[i - 1]) {
                run.add(arreglo[i]);
            } else {
                runs.add(run);
                textArea.append("Sublista detectada: " + run + "\n");
                run = new ArrayList<>();
                run.add(arreglo[i]);
            }
        }
        runs.add(run);
        textArea.append("Sublista detectada: " + run + "\n\n");

        textArea.append("Sublistas iniciales: " + runs + "\n\n");

        while (runs.size() > 1) {
            ArrayList<ArrayList<Integer>> nuevas = new ArrayList<>();
            for (int i = 0; i < runs.size(); i += 2) {
                if (i + 1 < runs.size()) {
                    textArea.append("Fusionando " + runs.get(i) + " y " + runs.get(i + 1) + "\n");
                    ArrayList<Integer> fusion = merge(runs.get(i), runs.get(i + 1));
                    nuevas.add(fusion);
                    textArea.append("Resultado de la fusión: " + fusion + "\n\n");
                } else {
                    nuevas.add(runs.get(i));
                }
            }
            runs = nuevas;
            textArea.append("Nueva lista de sublistas: " + runs + "\n\n");
        }

        return runs.get(0).stream().mapToInt(Integer::intValue).toArray();
    }

    private ArrayList<Integer> merge(ArrayList<Integer> a, ArrayList<Integer> b) {
        ArrayList<Integer> resultado = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) {
                resultado.add(a.get(i++));
            } else {
                resultado.add(b.get(j++));
            }
        }

        while (i < a.size()) resultado.add(a.get(i++));
        while (j < b.size()) resultado.add(b.get(j++));

        return resultado;
    }

    private void mostrarAutor() {
        JOptionPane.showMessageDialog(this, 
            "Programa elaborado por el Equipo 11\nCódigo modificado por Eliam Emir");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new E11().setVisible(true));
    }
}