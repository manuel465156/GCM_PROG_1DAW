/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.string;
import java.util.Scanner;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej3 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        System.out.println("Introduce la contraseña:");
        String contrasena=sr.nextLine();
        version1(contrasena);
        //version2(contrasena);
    }
    public static void version1(String contrasena){
        Scanner sr=new Scanner (System.in);
        boolean acierto=true;
        while (acierto) {
            System.out.println("Adivina la contraseña");
            String intento=sr.next();
            if (contrasena.length()>intento.length()) {
                System.out.println("La contraseña es más larga");
            } else if (contrasena.length()>intento.length()) {
                System.out.println("La contraseña es más corta");
            } else {
                System.out.println("Enrorabuena");   
            }
        }
        
    }
    public static void version2(String contrasena){
        
    }
}
