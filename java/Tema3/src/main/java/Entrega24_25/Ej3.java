/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entrega24_25;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][5];
        // Introducir los números
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Introduce un número: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        int sumaTotal = 0;
        // Mostrar matriz y sumas de filas
        for (int i = 0; i < matriz.length; i++) {
            int sumaFila = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%4d", matriz[i][j]);
                sumaFila += matriz[i][j];
            }
            sumaTotal += sumaFila;
            System.out.printf(" | %4d", sumaFila);
            System.out.println();
        }
        // Línea separadora
        System.out.println("--------------------------------");
        // Sumas de columnas
        for (int j = 0; j < matriz[0].length; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < matriz.length; i++) {
                sumaColumna += matriz[i][j];
            }
            System.out.printf("%4d", sumaColumna);
        }
        System.out.printf(" | %4d", sumaTotal);
    }
}
