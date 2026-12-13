/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex25_26;

/**
 *
 * @author usuario
 */
public class Ej2 {
    public class Ejercicio21 {

    // Convierte en mayúscula la primera letra de cada palabra
    public static String transformarMayusculas(String frase) {

        // Divide la frase en palabras
        String[] palabras = frase.split(" ");

        String resultado = "";

        // Recorremos cada palabra
        for (int i = 0; i < palabras.length; i++) {

            // Primera letra en mayúscula
            resultado += Character.toUpperCase(
                    palabras[i].charAt(0));

            // Añadimos el resto de la palabra
            resultado += palabras[i].substring(1);

            // Espacio entre palabras
            resultado += " ";
        }

        // Eliminamos el espacio final
        return resultado.trim();
    }

    public static void main(String[] args) {

        String[] canciones = {
                "Jesucristo Garcia",
                "Estoy muy bien",
                "Quemando tus recuerdos",
                "Ama ama ama y ensancha el alma",
                "Sucede",
                "Si te vas"
        };

        // Recorremos el array
        for (int i = 0; i < canciones.length; i++) {

            // Solo si tiene más de 10 caracteres
            if (canciones[i].length() > 10) {

                canciones[i] =
                        transformarMayusculas(canciones[i]);
            }
        }

        // Mostrar resultado
        for (int i = 0; i < canciones.length; i++) {
            System.out.println(canciones[i]);
        }
    }
}
}
