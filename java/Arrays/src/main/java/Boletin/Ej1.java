/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej1 {
    public static void main(String[] args) {
        int arrayNumeros [] = new int[10];
        for (int i = 0; i < arrayNumeros.length; i++) {
            arrayNumeros[i]=(int) (Math.random()*100+1);
        }
        int suma=0;
        for(int valor : arrayNumeros){
            suma+=valor;
        }
        System.out.println("La suma de numeros aleatorios es: "+suma);
    }
}
