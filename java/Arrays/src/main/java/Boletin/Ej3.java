/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej3 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        System.out.println("¿Cuantos numeros quieres introducir");
        int longitud=sr.nextInt();
        int array[]= new int [longitud];
        for (int i = 0; i < array.length; i++) {
            System.out.println("Dime un numero");
            array[i]=sr.nextInt();
        }
        for (int i = array.length-1; i >=0 ; i--) {
            System.out.print(array[i]);
        }
    }
}
