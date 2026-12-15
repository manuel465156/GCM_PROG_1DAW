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
public class Ej6 {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        int apuesta[]=new int[6];
        for (int i = 1; i <= 6; i++) {
            System.out.println("Introduce el "+ i +"º numero de la primitiva");
            apuesta[i-1]=sr.nextInt();
        }
        
        
        int ganadora[]={1, 3, 4, 13, 59, 88};
        contarAciertos(apuesta, ganadora);
    }
    public static void contarAciertos(int apuesta[], int ganadora[]){
        int contador=0;
        for (int valor: ganadora){
            for (int numero: apuesta){
                if (valor==numero) {
                   contador++;
                }
            }
        }
        System.out.println("Has acertado: " + contador);
    }
}
