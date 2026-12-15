/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
import java.util.Scanner;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej2 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        int array[]= new int [5];
        for (int i = 0; i < 5; i++) {
            System.out.println("Dime un numero");
            array[i]=sr.nextInt();
        }
        for (int valor : array){
            System.out.print(valor);
        }
    }
}
