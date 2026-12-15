/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej4 {
    public static void main(String[] args) {
        int t[]={1,2,3,4,90,6,7};
        System.out.println(maximo(t));
    }
    public static int maximo(int t[]){
        int maxTemp=Integer.MIN_VALUE;
        for (int elemento: t) {
            if (elemento>maxTemp) {
                maxTemp=elemento;
            }
        }
        return  maxTemp;
    }
}
