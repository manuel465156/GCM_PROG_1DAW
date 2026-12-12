/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex24_25;
import java.util.Arrays;
/**
 *
 * @author usuario
 */
public class Ej2 {
    public static void imprimirMatriz(int [][] matrix){
        System.out.println("=Elementos de la matriz=");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[1].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println("");
        }
    }
    public static int [][] transponerMatriz(int [][] a){
        System.out.println("===Matriz transpuesta===");
        int AT[][]= new int [a[0].length][a.length];
        for (int j = 0; j < a[0].length; j++) {
            for (int i = 0; i < a.length; i++) {
                AT[j][i]=a[i][j];
            }
        }
        return AT;
        
    }
    public static int[][] multiplicarMatrices(int[][] a, int[][] b){
        
        return null;
        
    }
    public static void main(String[] args) {
        int t[][]={
          {1, 2, 3},
          {4, 5, 6},
          //{7, 8, 9},
        };
        imprimirMatriz(t);
        imprimirMatriz(transponerMatriz(t));
    }
}
//He tenido mal
// Soy gil y en transponer se me ha olvidado intercambiar i - t
//y solo lo estaba copiando