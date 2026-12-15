/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.string;
import java.util.Scanner;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej1 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        System.out.println("Introduce la primera cadena de texto");
        String cad1=sr.next();
        System.out.println("Introduce la segunda cadena de texto");
        String cad2=sr.next();
        if (cad1.compareTo(cad2)==0){
            System.out.println("La cadena es igual a la otra");
        }else{
            System.out.println("La cadena no es igual a la otra");
        }
    }
}
