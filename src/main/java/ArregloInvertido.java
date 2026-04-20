import javax.swing.*;

public class ArregloInvertido {
    public static void main(String[] args) {
        /*
        * 4. Invertir un arreglo
Crea un programa que invierta el orden de los elementos de un arreglo sin usar métodos ya existentes.

Ejemplo:
Arreglo: [1, 2, 3, 4]
Resultado esperado: [4, 3, 2, 1]*/
        StringBuilder formato=new StringBuilder();
        int[] numeros=new int[4];
        int valor;
        for (int i = 0; i <numeros.length ; i++) {
            valor=Integer.parseInt(JOptionPane.showInputDialog(null,"Ingrese numero "+(i+1)));
            numeros[i]=valor;
        }
        for (int i = numeros.length;i>0 ; i--) {
            formato.append(i).append("\n");
        }
        JOptionPane.showMessageDialog(null,formato);
    }
}
