/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tema3;
/**
 *
 * @author usuario
 */
public class E12 {
    public static void main(String[] args) {
        int t[][]=new int [5][5];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j]=10*i+j;
            }
        }
        for (int fila[]:t){
            for (int columna:fila){
                System.out.print(columna + " ");
            }
            System.out.println("");
        }
    }
}
