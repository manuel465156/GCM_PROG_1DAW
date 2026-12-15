/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex24_25;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author usuario
 */
public class Ej1 {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        System.out.println("Dime el tamaño del array: ");
        int t[]=new int [sr.nextInt()];
        for (int i = 0; i < t.length; i++) {
            t[i]=(int) (Math.random()*100);
        }
        System.out.println(Arrays.toString((paresImpares(t))));
    }
    public static int[] paresImpares(int t[]){
        int pares[]=new int [0];
        int impares[]=new int [0];
        int indpar=0, indimp=0;
        for (int i = 0; i < t.length; i++) {
            if (t[i]%2==0) {
                pares=Arrays.copyOf(pares, pares.length+1);
                pares[indpar]=t[i];
                indpar++;
            } else {
                impares=Arrays.copyOf(impares, impares.length+1);
                impares[indimp]=t[i];
                indimp++;
            }
        }
        int t2[]=new int [t.length];
        int contador=0;
            for(int valor:pares){
            t2[contador]=valor;
            contador++;
        }
        for(int valor:impares){
            t2[contador]=valor;
            contador++;
        }
        return t2;
    }
}
//He tenido mal:
//linea 37 que no necesitaba el copyof