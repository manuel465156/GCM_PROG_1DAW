package com.mycompany.tema3;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author usuario
 */
public class E15 {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        int t[][]= new int [5][4];
        int grupo1=0;
        int grupo2=0;
        int grupo3=0;
        for (int i = 0; i < t.length; i++) {
            System.out.println("Alumno " + i);
            int alumno=0;
            for (int j = 0; j < t[i].length-1; j++) {
                System.out.println("Introduce la nota del trimestre:");
                t[i][j]=sr.nextInt();
                alumno=alumno+t[i][j];
            }
            t[i][3]=alumno/3;
        }
        for (int i = 0; i < t.length; i++) {
            grupo1=grupo1+t[i][0];
            grupo2=grupo1+t[i][1];
            grupo3=grupo1+t[i][2];
        }
        grupo1=grupo1/5;
        grupo2=grupo2/5;
        grupo3=grupo3/5;
        System.out.println("Media del grupo en el primer trimestre " + grupo1);
        System.out.println("Media del grupo en el segundo trimestre " + grupo2);
        System.out.println("Media del grupo en el tercer trimestre " + grupo3);
        System.out.println("Dime el alumno del que quieres ver la media:");
        System.out.println("El alumno tiene una media de " + t[sr.nextInt()][3]);
    }
}
