import javax.swing.*;

public class ElementosPares {
    public static void main(String[] args) {
        /*
        * 3. Contar elementos pares
Escribe un programa que recorra un arreglo y cuente cuántos números pares contiene.

Ejemplo:
Arreglo: [1, 2, 3, 4, 5, 6]
Resultado esperado: 3*/
        int[] numeros=new int[6];
        int contador=0;
        int valor=0;
        for (int i = 0; i < numeros.length; i++) {
            valor=Integer.parseInt(JOptionPane.showInputDialog("Numero "+(i+1)));
            numeros[i]=valor;
        }
        for (int i : numeros) {
            if (i%2==0){
                contador++;
            }
        }
        JOptionPane.showMessageDialog(null,"Cantidad de pares "+contador);
    }
}
