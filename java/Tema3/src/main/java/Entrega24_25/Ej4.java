/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entrega24_25;

/**
 *
 * @author usuario
 */
public class Ej4 {
    public static int[] filtraCon7(int[] x) {
        int contador = 0;
        // Contar cuántos números contienen un 7
        for (int i = 0; i < x.length; i++) {
            if (contiene7(x[i])) {
                contador++;
            }
        }
        // Si no hay ninguno, devolver {-1}
        if (contador == 0) {
            return new int[] { -1 };
        }
        // Crear array resultado del tamaño exacto
        int[] resultado = new int[contador];
        int pos = 0;
        // Copiar los números que contienen un 7
        for (int i = 0; i < x.length; i++) {
            if (contiene7(x[i])) {
                resultado[pos] = x[i];
                pos++;
            }
        }
        return resultado;
    }
    // Comprueba si un número contiene el dígito 7
    public static boolean contiene7(int n) {
        n = Math.abs(n); // Por si es negativo
        if (n == 0) {
            return false;
        }
        while (n > 0) {
            if (n % 10 == 7) {
                return true;
            }
            n /= 10;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] numeros = {7, 12, 27, 45, 782, 875, 13, 875};
        int[] resultado = filtraCon7(numeros);
        System.out.println("Array filtrado:");
        for (int i = 0; i < resultado.length; i++) {
            System.out.print(resultado[i] + " ");
        }
    }
}
