import javax.swing.*;

public class EliminarDuplicados {
    public static void main(String[] args) {

        int[] repetido = new int[7];
        int contador = 0;
        int valor;

        for (int i = 0; i < repetido.length; i++) {
            valor = Integer.parseInt(JOptionPane.showInputDialog(null, "valor " + (i + 1)));
            repetido[i] = valor;
        }

        int[] unico = new int[repetido.length];

        for (int i : repetido) {

            boolean existe = false;
            for (int j = 0; j < contador; j++) {
                if (i == unico[j]) {
                    existe = true;
                    break;
                }
            }

            // Si no existe, lo agregamos
            if (!existe) {
                unico[contador] = i;
                contador++;
            }
        }

        // Mostrar resultado
        String resultado = "Elementos únicos:\n";
        for (int i = 0; i < contador; i++) {
            resultado += unico[i] + " ";
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}