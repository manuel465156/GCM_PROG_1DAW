/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex24_25;

/**
 *
 * @author usuario
 */
public class Ej3 {
    public static int[][] matrizNumeros(int num){
        int contador=0, divisores=num;
        while(divisores!=0){
            contador++;
            divisores=divisores/10;
        }
        int matriz[][]=new int [(contador+4)/5][5];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if (contador==0) {
                    matriz[i][j]=0;
                } else {
                    contador--;
                    int numtemmp=num/((int)Math.pow(10, contador));
                    matriz[i][j]=numtemmp;
                    num=num%((int)Math.pow(10, contador));
                }
            }
        }
        return matriz;
    }
    public static void main(String[] args) {
        int num=456789123;
        int m[][]=matrizNumeros(num);
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
