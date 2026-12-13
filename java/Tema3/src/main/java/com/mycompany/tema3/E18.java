/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tema3;
import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author usuario
 */
public class E18 {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        int matriz[][]= new int [4][4];
        System.out.println("Vamos a rellenar una matriz de 4 por 4");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce un numero:");
                matriz[i][j]=sr.nextInt();
            }
            System.out.println("---Siguiente fila---");
        }
     // Suma de la primera fila (valor de referencia)
        int sumaReferencia = 0;
        for (int j = 0; j < matriz[0].length; j++) {
            sumaReferencia += matriz[0][j];
        }
        boolean esMagica = true;
        
        
        // Comprobar filas
        for (int i = 1; i < matriz.length; i++) {
            int sumaFila = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                sumaFila += matriz[i][j];
            }
            if (sumaFila != sumaReferencia) {
                esMagica = false;
            }
        }
        
        
        // Comprobar columnas
        for (int j = 0; j < matriz[0].length; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < matriz.length; i++) {
                sumaColumna += matriz[i][j];
            }
            if (sumaColumna != sumaReferencia) {
                esMagica = false;
            }
        }
        if (esMagica) {
            System.out.println("La matriz es mágica.");
        } else {
            System.out.println("La matriz no es mágica.");
        }
    }
}
