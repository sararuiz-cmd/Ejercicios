import javax.swing.*;

public class SumaElementos {
    public static void main(String[] args) {
        /*
        * 1. Suma de elementos
            Crea un arreglo de números y escribe un programa que calcule la suma total de todos sus elementos.

            Ejemplo:
            Arreglo: [5, 10, 15, 20]
            Resultado esperado: 50*/
        int[] numeros=new int[4];
        numeros[0]=5;
        numeros[1]=10;
        numeros[2]=15;
        numeros[3]=20;
        int suma=0;
        for (int i = 0; i <numeros.length ; i++) {
            suma+=numeros[i];
        }
        JOptionPane.showMessageDialog(null,suma);

    }
}
