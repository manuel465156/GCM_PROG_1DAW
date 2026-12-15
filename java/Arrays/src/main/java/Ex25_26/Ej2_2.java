/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex25_26;

/**
 *
 * @author usuario
 */
public class Ej2_2 {
    public class Ejercicio22 {

    public static String[] combinarCanciones(String[] a,
                                             String[] b) {

        // Array resultado con espacio para todos los elementos
        String[] resultado =
                new String[a.length + b.length];

        // Índice para a
        int i = 0;

        // Índice para b
        int j = 0;

        // Índice para resultado
        int k = 0;

        // Mientras ambos arrays tengan elementos
        while (i < a.length && j < b.length) {

            // Cogemos uno de a
            resultado[k] = a[i];
            i++;
            k++;

            // Cogemos uno de b
            resultado[k] = b[j];
            j++;
            k++;
        }

        // Copiamos lo que sobre de a
        while (i < a.length) {

            resultado[k] = a[i];
            i++;
            k++;
        }

        // Copiamos lo que sobre de b
        while (j < b.length) {

            resultado[k] = b[j];
            j++;
            k++;
        }

        return resultado;
    }

    public static void main(String[] args) {

        String[] a = {
                "Cancion1",
                "Cancion2",
                "Cancion3"
        };

        String[] b = {
                "CancionA",
                "CancionB"
        };

        String[] resultado =
                combinarCanciones(a, b);

        // Mostrar resultado
        for (int i = 0; i < resultado.length; i++) {
            System.out.println(resultado[i]);
        }
    }
}
}
