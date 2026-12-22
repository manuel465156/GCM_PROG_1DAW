/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.juegos;
import java.util.Scanner;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Juegos {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);

        boolean barcos1[][] = new boolean[10][10];
        boolean barcos2[][] = new boolean[10][10];
        boolean disparos1[][] = new boolean[10][10];
        boolean disparos2[][] = new boolean[10][10];

        // Colocar barcos usuario1
        System.out.println("---JUGADOR 1: vamos a colocar los barcos---");
        System.out.println("Tienes estos barcos:");
        System.out.println("1 Acorazado de tamano 4");
        System.out.println("2 Cruceros de tamano 3");
        System.out.println("3 Destructores de tamano 2");
        System.out.println("4 Submarinos de tamano 1");
        colocarFlota(sr, barcos1);

        // Colocar barcos usuario2
        System.out.println("---JUGADOR 2: vamos a colocar los barcos---");
        System.out.println("Tienes estos barcos:");
        System.out.println("1 Acorazado de tamano 4");
        System.out.println("2 Cruceros de tamano 3");
        System.out.println("3 Destructores de tamano 2");
        System.out.println("4 Submarinos de tamano 1");
        colocarFlota(sr, barcos2);

        jugar(sr, barcos1, barcos2, disparos1, disparos2);
    }

    // Pide los 10 barcos y los coloca en el tablero.
    public static void colocarFlota(Scanner sr, boolean[][] barcos) {
        int[] tamanos = {4, 3};

        for (int i = 0; i < tamanos.length; i++) {
            boolean puesto = false;
            while (!puesto) {
                System.out.println("Barco " + (i + 1) + " de tamano " + tamanos[i]);
                System.out.println("¿Donde empieza? (fila columna)");
                int filIni = sr.nextInt();
                int colIni = sr.nextInt();
                System.out.println("¿Donde termina? (fila columna)");
                int filFin = sr.nextInt();
                int colFin = sr.nextInt();

                // comprobaciones basicas
                boolean dentro = true;
                if (filIni < 0 || filIni > 9 || colIni < 0 || colIni > 9) {
                    dentro = false;
                }
                if (filFin < 0 || filFin > 9 || colFin < 0 || colFin > 9) {
                    dentro = false;
                }
                boolean recta = false;
                if (filIni == filFin || colIni == colFin) {
                    recta = true;
                }

                // cuantas casillas mide el barco
                int largo = 0;
                if (filIni == filFin) {
                    largo = Math.abs(colFin - colIni) + 1;
                } else {
                    largo = Math.abs(filFin - filIni) + 1;
                }

                boolean libre = !ocupado(barcos, filIni, colIni, filFin, colFin);

                if (dentro && recta && largo == tamanos[i] && libre) {
                    // marcar las casillas del barco
                    int filaMenor, filaMayor, colMenor, colMayor;
                    if (filIni < filFin) {
                        filaMenor = filIni;
                        filaMayor = filFin;
                    } else {
                        filaMenor = filFin;
                        filaMayor = filIni;
                    }
                    if (colIni < colFin) {
                        colMenor = colIni;
                        colMayor = colFin;
                    } else {
                        colMenor = colFin;
                        colMayor = colIni;
                    }
                    for (int f = filaMenor; f <= filaMayor; f++) {
                        for (int c = colMenor; c <= colMayor; c++) {
                            barcos[f][c] = true;
                        }
                    }
                    puesto = true;
                } else {
                    System.out.println("Valores incorrectos o casilla ocupada, prueba otra vez.");
                }
            }
        }
        dibujarTablero(barcos);
    }

    // Dice si hay algun barco entre las casillas de inicio y fin.
    
    public static boolean ocupado(boolean[][] barcos, int filIni, int colIni, int filFin, int colFin) {
        boolean hayBarco = false;
        int filaMenor = Math.min(filIni, filFin);
        int filaMayor = Math.max(filIni, filFin);
        int colMenor = Math.min(colIni, colFin);
        int colMayor = Math.max(colIni, colFin);
        for (int f = filaMenor; f <= filaMayor; f++) {
            for (int c = colMenor; c <= colMayor; c++) {
                if (barcos[f][c]) {
                    hayBarco = true;
                }
            }
        }
        return hayBarco;
    }

     // Turnos alternos de disparo hasta que una flota se hunde.
    public static void jugar(Scanner sr, boolean[][] barcos1, boolean[][] barcos2, boolean[][] disparos1, boolean[][] disparos2) {
        boolean turnoJ1 = true;
        boolean fin = false;
        while (!fin) {

            // segun el turno, elegimos contra quien disparamos
            boolean[][] barcosRival;
            boolean[][] disparos;
            int numeroJugador;
            if (turnoJ1) {
                barcosRival = barcos2;
                disparos = disparos1;
                numeroJugador = 1;
            } else {
                barcosRival = barcos1;
                disparos = disparos2;
                numeroJugador = 2;
            }
            System.out.println("---Turno del JUGADOR " + numeroJugador + "---");

            // pedir el disparo hasta que sea valido
            boolean disparoValido = false;
            while (!disparoValido) {
                System.out.println("¿A donde disparas? (fila columna)");
                int f = sr.nextInt();
                int c = sr.nextInt();
                if (f < 0 || f > 9 || c < 0 || c > 9) {
                    System.out.println("Casilla fuera del tablero.");
                } else if (disparos[f][c]) {
                    System.out.println("Ya habias disparado ahi.");
                } else {
                    disparos[f][c] = true;
                    if (barcosRival[f][c]) {
                        System.out.println("¡TOCADO!");
                    } else {
                        System.out.println("AGUA.");
                    }
                    disparoValido = true;
                }
            }

            // comprobar si quedan barcos sin hundir
            boolean quedanBarcos = false;
            for (int f = 0; f < 10; f++) {
                for (int c = 0; c < 10; c++) {
                    if (barcosRival[f][c] && !disparos[f][c]) {
                        quedanBarcos = true;
                    }
                }
            }
            if (!quedanBarcos) {
                fin = true;
                System.out.println("¡JUGADOR " + numeroJugador + " GANA!");
            }

            turnoJ1 = !turnoJ1;
        }
    }

    // Dibuja el tablero con X (barco) y . (agua).
    public static void dibujarTablero(boolean[][] tablero) {
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (tablero[f][c]) {
                    System.out.print("X ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
