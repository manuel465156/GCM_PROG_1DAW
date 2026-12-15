/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej8 {
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        boolean bandera=true;
        int t[] = new int [100];
        int miArray1[] = new int [0];
        int contador=0;
        while (bandera) {
            System.out.println("Dime un numero: ");
            t[contador]=sr.nextInt();
            contador++;
            System.out.println("¿Quieres introducir más numeros? s/n");
            String res=sr.next();
            if (res.equalsIgnoreCase("n")) {
                bandera=false;
            }
            miArray1=Arrays.copyOf(t, contador);
        }
        int arrayPares [] = new int [0];
        int arrayImpares [] = new int [0];
        int indicePares, indiceImpares;
        
        indiceImpares=0;
        indicePares=0;
        
        for(int i=0; i<miArray1.length ;i++){
            int numTemp = miArray1[i];
            if(numTemp%2==0){
                arrayPares = Arrays.copyOf(arrayPares, arrayPares.length+1);
                arrayPares[indicePares]=numTemp;
                indicePares++;
                //Guardar en la posición correspondiente en arrayPares
            }else{
                //Guardar en la posición correspondiente en arrayImares
                arrayImpares = Arrays.copyOf(arrayImpares, arrayImpares.length+1);
                arrayImpares[indiceImpares]=numTemp;
                indiceImpares++;
            }
        }
        
        Arrays.sort(arrayImpares);
        Arrays.sort(arrayPares);
        
        
        System.out.println("Array original: " + Arrays.toString(miArray1));
        System.out.println("Array de numeros pares: " + Arrays.toString(arrayPares));
        System.out.println("Array de numeros impares: " + Arrays.toString(arrayImpares));

    }
}
