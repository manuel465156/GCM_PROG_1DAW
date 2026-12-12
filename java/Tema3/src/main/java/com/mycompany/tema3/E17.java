package com.mycompany.tema3;
import java.util.Arrays;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author usuario
 */
public class E17 {
    public static void main(String[] args) {
        int t[]={10, 1, 5, 8, 9, 2};
        int numElementos=3;
        int v[]=suma(t, numElementos);
        System.out.println(Arrays.toString(v));
    }
    public static int[] suma(int t[], int numElementos){
        int[] resultado = new int[t.length - numElementos + 1];

        for (int i = 0; i <= t.length - numElementos; i++) {

            int suma = 0;

            for (int j = i; j < i + numElementos; j++) {
                suma += t[j];
            }

            resultado[i] = suma;
        }

        return resultado;
    }
}
