/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
import java.util.Arrays;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej5 {
    public static void main(String[] args) {
        int t[]= new int [10];
        int fin=8;
        int [] res = rellenarPares(t, fin);
        System.out.println(Arrays.toString(res));
    }
    public static int[] rellenarPares(int t[], int fin){
        int i=0;
        do {
            int num=(int) (Math.random() * (fin - 2 + 1)) + 2;
            if (num%2==0) {
                t[i]=num;
                i++;
            }
        } while (i<t.length);
        Arrays.sort(t);
        return t ;
    }
}
