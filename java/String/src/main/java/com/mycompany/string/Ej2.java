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
public class Ej2 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        System.out.println("Introduce la primera cadena de texto");
        String cad1=sr.nextLine();
        System.out.println("Introduce la segunda cadena de texto");
        String cad2=sr.nextLine();
        if (cad1.length()>cad2.length()) {
            System.out.println("La cadena dos es mas corta");
        } else if (cad1.length()>cad2.length()) {
            System.out.println("La cadena uno es mas corta");
        } else {
            System.out.println("Las dos cadenas son iguales");   
        }
    }
}
