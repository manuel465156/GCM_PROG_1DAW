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
public class E11 {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        System.out.println("¿Cual es la longitud de la combinacion?");
        int longitud=sr.nextInt();
        int t[]= new int[longitud];
        for (int i = 0; i < t.length; i++) {
            t[i]=(int)(Math.random()*5+1);
        }
        System.out.println("Combinacion creada ahora te toca resolver");
        int fallos=0;
        for (int i = 0; i < t.length; i++) {
            boolean acierto=true;
            while (acierto){
                System.out.println("Dime el digito "+i+":");
                int numtemp=sr.nextInt();
                if (numtemp==t[i]) {
                    System.out.println("Enhorabuena");
                    acierto=false;
                    } else {
                    fallos++;
                    if (numtemp<t[i]) {
                        System.out.println("El numero es mayor");
                    } else {
                        System.out.println("El numero es menor");
                    }
                }
            }
        }
        System.out.println("La combinacion era " + Arrays.toString(t));
        System.out.println("Has fallado " + fallos + " veces");
    }
}
