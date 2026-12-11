/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tema3;
import java.util.Arrays;
/**
 *
 * @author usuario
 */
public class E10 {
    public static void main(String[] args) {
        int valor=5;
        int v[]=new int [5];
        v[0]=1;
        v[1]=6;
        v[2]=8;
        v[3]=4;
        v[4]=9;
        int t[]=eliminarMayores(v, valor);
        System.out.println(Arrays.toString(t));
    }
    public static int[] eliminarMayores(int t[], int valor){
        int t2[]=new int [0];
        int indicet2=0;
        for (int i = 0; i < t.length; i++) {
            int numtemp=t[i];
            if (numtemp<valor) {
                t2=Arrays.copyOf(t2, t2.length+1);
                t2[indicet2]=numtemp;
                indicet2++;
            }
        }
        return t2;
    }
}
