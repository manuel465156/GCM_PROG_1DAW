/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entrega24_25;
import java.util.Scanner;
/**
 *
 * @author usuario
 */
public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] letras = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D','X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L','C', 'K', 'E'};
        System.out.print("Introduce el número del DNI: ");
        int dni = sc.nextInt();
        int resto = dni % 23;
        char letra = letras[resto];

        System.out.println("La letra del DNI es: " + letra);
    }
}
