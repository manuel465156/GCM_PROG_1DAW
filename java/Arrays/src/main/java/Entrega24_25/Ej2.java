/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entrega24_25;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author usuario
 */
public class Ej2 {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);

        int mesas[] = {0, 0, 0, 0, 0};
        boolean ejecutar = true;
        while (ejecutar) {
            System.out.println("\n¿Cuántos son? (Introduzca -1 para salir del programa): ");
            int num = sr.nextInt();
            // Salir del programa
            if (num == -1) {
                System.out.println("Gracias, hasta pronto.");
                ejecutar = false;
            }
            // No se admiten grupos mayores de 4
            else if (num > 4) {
                System.out.println(
                        "Lo siento, no admitimos grupos de más de 4 personas.");
            }
            else {
                boolean sentado = false;
                // Buscar la primera mesa vacía
                for (int i = 0; i < mesas.length && !sentado; i++) {
                    if (mesas[i] == 0) {
                        mesas[i] = num;
                        System.out.println(
                                "Por favor, siéntense en la mesa número "+ (i + 1) + ".");
                        sentado = true;
                    }
                }
                // Si no había ninguna libre, buscar hueco para compartir
                if (!sentado) {
                    for (int i = 0; i < mesas.length && !sentado; i++) {
                        if (mesas[i] + num <= 4) {
                            mesas[i] += num;
                            System.out.println(
                                    "Tendrán que compartir mesa. "+ "Por favor, siéntense en la mesa número "+ (i + 1) + ".");
                            sentado = true;
                        }
                    }
                }
                // Si no se ha podido sentar al grupo
                if (!sentado) {
                    System.out.println(
                            "Lo siento, en estos momentos no queda sitio.");
                }
            }
            // Mostrar estado de las mesas tras cada operación
            System.out.println("Estado actual de las mesas: "
                    + Arrays.toString(mesas));
        }
    }
}