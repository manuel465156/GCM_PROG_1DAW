/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juegos;
import java.util.Scanner;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class HundirBarcos {
    static Scanner sr = new Scanner(System.in);
    public static void main(String[] args) {
        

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
        colocarFlota(barcos1);

        // Colocar barcos usuario2
        System.out.println("---JUGADOR 2: vamos a colocar los barcos---");
        System.out.println("Tienes estos barcos:");
        System.out.println("1 Acorazado de tamano 4");
        System.out.println("2 Cruceros de tamano 3");
        System.out.println("3 Destructores de tamano 2");
        System.out.println("4 Submarinos de tamano 1");
        colocarFlota(barcos2);
        
        
        
    }
    // Pide los 10 barcos y los coloca en el tablero.
    public static void colocarFlota(boolean[][] barcos) {
        int[] tamanos = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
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

                //Comprobacion basicas
               boolean dentro = true;
            }
        }
    }
}
