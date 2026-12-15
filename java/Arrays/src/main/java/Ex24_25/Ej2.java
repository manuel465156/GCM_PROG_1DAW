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
        System.out.println("===Matriz multiplicada===");
    // Tendrá las mismas filas que A
    // y las mismas columnas que B.
    int res[][] = new int[a.length][b[0].length];

    // Recorremos todas las filas de la matriz A.
    for (int i = 0; i < a.length; i++) {

        // Recorremos todas las columnas de la matriz B.
        for (int j = 0; j < b[0].length; j++) {

            // Recorremos la fila i de A y la columna j de B
            // para calcular el valor de res[i][j].
            for (int k = 0; k < a[0].length; k++) {

                // Multiplicamos cada elemento de la fila i de A
                // por el elemento correspondiente de la columna j de B
                // y lo acumulamos en la posición [i][j].
                res[i][j] += a[i][k] * b[k][j];
            }
        }
    }

    return res;
}
    public static void main(String[] args) {
        int t[][]={
          {2, 0, 1},
          {3, 0, 0},
          {5, 1, 1},
        };
        int t2[][]={
          {1, 0, 1},
          {1, 2, 1},
          {1, 1, 0},
        };
        imprimirMatriz(t);
        imprimirMatriz(transponerMatriz(t));
        imprimirMatriz(multiplicarMatrices(t, t2));
    }
}
//He tenido mal
// Soy gil y en transponer se me ha olvidado intercambiar i - t
//y solo lo estaba copiando
//multiplicar matriz entero