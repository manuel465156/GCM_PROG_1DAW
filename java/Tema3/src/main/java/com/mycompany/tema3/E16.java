/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tema3;

/**
 *
 * @author usuario
 */
public class E16 {
    public static boolean viajar(String[][] mapa, int origen, int destino, boolean[] visitado) {

        // CASO BASE
        // Si el lugar actual es el destino, hemos llegado.
        if (origen == destino) {
            return true;
        }

        // Marcamos el lugar actual para no volver a visitarlo.
        // Esto evita bucles infinitos como:
        // 1 -> 2 -> 1 -> 2 -> 1...
        visitado[origen] = true;

        // Recorremos todas las columnas de la fila "origen"
        for (int i = 0; i < mapa[origen].length; i++) {

            // Comprobamos si existe un camino desde origen hasta i
            // y además que todavía no lo hayamos visitado.
            if (mapa[origen][i].equals("V") && !visitado[i]) {

                // Preguntamos recursivamente:
                // "¿Se puede llegar desde i hasta el destino?"
                if (viajar(mapa, i, destino, visitado)) {

                    // Si la respuesta es sí,
                    // propagamos el true hacia arriba.
                    return true;
                }
            }
        }

        // Si hemos probado todos los caminos posibles
        // y ninguno ha llegado al destino,
        // devolvemos false.
        return false;
    }

    public static void main(String[] args) {

        String[][] t = {
            {"F", "F", "V", "F"},
            {"F", "F", "V", "F"},
            {"F", "V", "F", "F"},
            {"V", "F", "F", "F"}
        };

        // Array para recordar qué lugares ya hemos visitado.
        boolean[] visitado = new boolean[t.length];

        // ¿Se puede ir desde el lugar 3 al lugar 1?
        System.out.println(viajar(t, 3, 1, visitado));
    }
}
