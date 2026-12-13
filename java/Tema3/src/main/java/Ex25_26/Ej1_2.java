package Ex25_26;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author usuario
 */
public class Ej1_2 {
    public class Ejercicio12 {

    // Añade un rival al final del array
    public static String[] anadirRival(String[] rivales,
                                       String rival) {

        // Creamos un array una posición más grande
        String[] nuevo = new String[rivales.length + 1];

        // Copiamos los rivales antiguos
        for (int i = 0; i < rivales.length; i++) {
            nuevo[i] = rivales[i];
        }

        // Insertamos el nuevo rival en la última posición
        nuevo[nuevo.length - 1] = rival;

        return nuevo;
    }

    // Añade una nueva columna a la matriz
    public static int[][] anadirPuntos(int[][] puntosOriginales,
                                       int[] puntosPartido) {

        // Misma cantidad de filas y una columna más
        int[][] nueva =
                new int[puntosOriginales.length]
                       [puntosOriginales[0].length + 1];

        // Recorremos la matriz original
        for (int i = 0; i < puntosOriginales.length; i++) {

            // Copiamos las columnas antiguas
            for (int j = 0; j < puntosOriginales[i].length; j++) {

                nueva[i][j] = puntosOriginales[i][j];
            }

            // Añadimos los puntos del nuevo partido
            nueva[i][nueva[i].length - 1] = puntosPartido[i];
        }

        return nueva;
    }

    public static void main(String[] args) {

        String[] rivales = {
                "Croacia",
                "Lituania"
        };

        int[][] puntos = {
                {5,7},
                {22,8},
                {12,10},
                {20,19},
                {6,12}
        };

        // Añadimos un nuevo rival
        rivales = anadirRival(rivales, "Estados Unidos");

        // Puntos obtenidos en el nuevo partido
        int[] nuevoPartido = {
                10,15,12,21,31
        };

        // Añadimos la nueva columna
        puntos = anadirPuntos(puntos, nuevoPartido);

        // Mostrar la matriz resultante
        for (int i = 0; i < puntos.length; i++) {

            for (int j = 0; j < puntos[i].length; j++) {

                System.out.print(puntos[i][j] + "\t");
            }

            System.out.println();
        }
    }
}
}
