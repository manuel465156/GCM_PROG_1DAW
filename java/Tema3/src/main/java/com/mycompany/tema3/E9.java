/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tema3;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author usuario
 */
public class E9 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        boolean bandera=true;
        int t[]=new int[5];
        for (int i = 0; i < 5; i++) {
                System.out.println("Dime la puntuacion del programador:");
                t[i]=sr.nextInt();
        }
        while (bandera) {
            System.out.println("Dime la puntuacion de los programadores de exhibicion:");
            System.out.println("(Si no van a participar mas introduzca -1)");
            int res=sr.nextInt();
            if (res==-1) {
                bandera=false;
            }else {
               t=Arrays.copyOf(t, t.length+1);
               t[t.length-1]=res;
            }
        }
        Arrays.sort(t);
        System.out.println(Arrays.toString(t));
    }
}
