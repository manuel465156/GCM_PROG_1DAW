/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
import java.util.Arrays;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej7 {
    public static void main(String[] args) {
        int t[]={5,89,6,775,6,5,357,48,357}; //9
        System.out.println(Arrays.toString(sinRepetidos(t))); 
   }
    public static int[] sinRepetidos(int t[]){
        int[] temp = new int[t.length];   // tamaño máximo posible
        int contador = 0;

        for (int elemento : t) {
            boolean repetido = false;
            for (int i = 0; i < contador; i++) {   // mirar solo lo ya copiado
                if (elemento == temp[i]) {
                    repetido = true;
                }
            }
            if (!repetido) {
                temp[contador] = elemento;
                contador++;
            }
        }

        // recortar al número real de elementos únicos
        return Arrays.copyOf(temp, contador);
    }
}