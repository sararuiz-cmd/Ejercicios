import javax.swing.*;

public class NumeroMayor {
    public static void main(String[] args) {
        /*
        * 2. Número mayor
        Dado un arreglo de números, encuentra el valor más grande dentro del arreglo sin usar funciones predefinidas.

        Ejemplo:
        Arreglo: [3, 8, 2, 15, 7]
        Resultado esperado: 15*/
        int[] numeros=new int[5];
        int valor=0;
        for (int i = 0; i <numeros.length ; i++) {
            valor=Integer.parseInt(JOptionPane.showInputDialog("valor "+(i+1)));
            numeros[i]=valor;
        }
        int mayor=numeros[0];
        for (int i = 0; i <numeros.length ; i++) {
            if (numeros[i]>mayor){
                mayor=numeros[i];
            }
        }
        JOptionPane.showMessageDialog(null,mayor);

    }
}
