/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Examen;

/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej2 {
    static int [][] desplazarElementosAbajo(int [][] m, int veces){
        int m2[][]=new int [m.length][m[0].length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (i+2<=2) {
                    m2[i+2][j]=m[i][j];
                } else {
                    m2[i-1][j]=m[i][j];
                }
            }
        }
        return m2;
        
    }
    static int [][] desplazarElementosIzquierda(int [][] m, int veces){
        int m2[][]=new int [m.length][m[0].length];
        for (int j = 0; j < m[0].length; j++) {
            for (int i = 0; i < m.length; i++) {
                int tope=m[i].length-1;
                if (j-1>=0) {
                    m2[i][j-1]=m[i][j];
                } else {
                    m2[i][tope]=m[i][j];
                }
            }
        }
        return m2;
    }
    public static void main(String[] args) {
    int m[][]={
        {1,2,3,4},
        {5,6,7,8},
        {9,10,11,12}
    };
        System.out.println("=== MATRIZ ORIGINAL (3x4) ===");
        for (int fila[]:m){
            for (int columna:fila){
                System.out.print(columna + " ");
            }
            System.out.println("");
        }
        System.out.println("");
        int desplazamientosAbajo=2;
        System.out.println("=== TRAS "+desplazamientosAbajo+" DESPLAZAMIENTOS HACIA ABAJO ===");
        m=desplazarElementosAbajo(m, desplazamientosAbajo);
        for (int fila[]:m){
            for (int columna:fila){
                System.out.print(columna + " ");
            }
            System.out.println("");
        }
        System.out.println("");
        int desplazamientosIzq=1;
        System.out.println("=== TRAS "+desplazamientosIzq+" DESPLAZAMIENTO HACIA LA IZQUIERDA ===");
        m=desplazarElementosIzquierda(m, desplazamientosIzq);
        for (int fila[]:m){
            for (int columna:fila){
                System.out.print(columna + " ");
            }
            System.out.println("");
        }
    }
}
