/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex25_26;

/**
 *
 * @author usuario
 */
public class Ej1 {
    public class Ejercicio11 {

    // Busca la puntuación más alta de toda la matriz
    public static void mostrarPuntuacionMasAlta(int[][] puntos,
                                                String[] jugadores,
                                                String[] rivales) {

        // Tomamos el primer valor como máximo inicial
        int max = puntos[0][0];

        // Guardará la fila donde está el máximo
        int jugadorMax = 0;

        // Guardará la columna donde está el máximo
        int rivalMax = 0;

        // Recorremos todos los jugadores (filas)
        for (int i = 0; i < puntos.length; i++) {

            // Recorremos todos los partidos (columnas)
            for (int j = 0; j < puntos[i].length; j++) {

                // Si encontramos una puntuación mayor
                if (puntos[i][j] > max) {

                    // Actualizamos el máximo
                    max = puntos[i][j];

                    // Guardamos dónde está
                    jugadorMax = i;
                    rivalMax = j;
                }
            }
        }

        // Mostramos el resultado
        System.out.println("Maxima anotacion en un partido:");
        System.out.println(jugadores[jugadorMax]
                + " - "
                + max
                + " pts contra "
                + rivales[rivalMax]);
    }

    // Busca qué jugador ha sumado más puntos en total
    public static void calcularMaximoAnotadorEquipo(int[][] puntos,
                                                    String[] jugadores) {

        int maxPuntos = 0;
        int jugadorMax = 0;

        // Recorremos cada jugador
        for (int i = 0; i < puntos.length; i++) {

            // Acumulará los puntos de ese jugador
            int suma = 0;

            // Sumamos todos sus partidos
            for (int j = 0; j < puntos[i].length; j++) {
                suma += puntos[i][j];
            }

            // Si su suma es la mayor hasta ahora
            if (suma > maxPuntos) {
                maxPuntos = suma;
                jugadorMax = i;
            }
        }

        System.out.println("Maximo anotador del torneo:");
        System.out.println(jugadores[jugadorMax]
                + " - "
                + maxPuntos
                + " pts");
    }

    public static void main(String[] args) {

        String[] jugadores = {
                "Calderon",
                "Rudy",
                "Navarro",
                "Gasol",
                "Reyes"
        };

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

        mostrarPuntuacionMasAlta(puntos, jugadores, rivales);
        calcularMaximoAnotadorEquipo(puntos, jugadores);
    }
}
}
