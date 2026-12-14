/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Examen;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author 1DAW-mgoncor1301
 */
public class Ej1 {
    static double calcularMediaOjoIzquierdo (double[] dioptrias){
        double acumulador=0;
        for (int i = 0; i < dioptrias.length/2; i++) {
            acumulador+=dioptrias[i*2];
        }
        acumulador/=(dioptrias.length/2);
        return acumulador; 
    }
    static int calcularVisitasConOjoIzquiedoPeor (double [] dioptrias){
        int contador=0;
        for (int i = 0; i < dioptrias.length/2; i++) {
            double numtemp1=dioptrias[i*2];
            double numtemp2=dioptrias[i*2+1];
            if (numtemp1>numtemp2) {
                contador++;
            }
        }
        return contador;
    }
    static boolean buscarMismaDioptria(double [] dioptrias){
        boolean encontrado=true, noencontrado=false;
        while (encontrado) {
            for (int i = 0; i < dioptrias.length/2; i++) {
            double numtemp1=dioptrias[i*2];
            double numtemp2=dioptrias[i*2+1];
                if (numtemp1==numtemp2) {
                    encontrado=false;
                }
            }
            if (encontrado) {
                encontrado=false;
                noencontrado=true;
            }
        }
        if (noencontrado) {
            encontrado=true;
        }
        return encontrado;
    }
    static void mostrarClienteConMayorDioptriaOjoDerecho(double [] dioptrias, String [] clientes){
        double mayortemp=Double.MIN_VALUE;
        String mayor="";
        for (int i = 0; i < clientes.length; i++) {
            double numtemp1=dioptrias[i*2];
            double numtemp2=dioptrias[i*2+1];
            if (numtemp1<numtemp2 && numtemp2>mayortemp) {
                mayortemp=numtemp2;
                mayor=clientes[i];
            }
        }
        System.out.println("4. Cliente con mayor dioptría en ojo derecho: "+mayor);
    }
    static double obtenerDioptriaMasRepetida(double [] dioptrias){
        int mayortemp=Integer.MIN_VALUE;
        double mayor=0;
        for (int i = 0; i < dioptrias.length; i++) {
            int contador=0;
            for(double elemento:dioptrias){
                if (dioptrias[i]==elemento) {
                contador++;
                }
            }
            if (contador>mayortemp) {
                mayortemp=contador;
                mayor=dioptrias[i];
            }
        }
        return mayor;
    }
    static String [] registrarCliente(String nombre, String [] clientes){
        String t[]= Arrays.copyOf(clientes, clientes.length+1);
        int contador=clientes.length;
        t[contador]=nombre;
        return t;
    }
    static double [] registrarDioptrias(double ojoIzquierdo, double ojoDerecho, double [] dioptrias){
        double t[]=Arrays.copyOf(dioptrias, dioptrias.length+2);
        int contador=dioptrias.length+1;
        t[contador-1]=ojoIzquierdo;
        t[contador]=ojoDerecho;
        return t;
    }
    public static void main(String[] args) {
        Scanner sr=new Scanner (System.in);
        boolean visitas=true;
        String clientes[]=new String [0];
        int contador=0;
        while (visitas) {
            System.out.println("Introduce el nombre de los clientes:");
            System.out.println("(Para dejar de introducir pon 'no')");
            String nombre=sr.next();
            if (nombre.equalsIgnoreCase("no")) {
                visitas=false;
            }else{
                clientes=Arrays.copyOf(clientes, clientes.length+1);
                clientes[contador]=nombre;
                contador++;
            }
        }
        double dioptrias[]= new double[clientes.length*2];
        for (int i = 0; i < dioptrias.length; i++) {
            if (i%2==0) {
                System.out.println("--Siguiente cliente--");
            }
            System.out.println("Introduce la dioptria del cliente:");
            System.out.println("(Primero el ojo izquierdo)");
            dioptrias[i]=sr.nextDouble();
        }
        System.out.println("=== ESTADO INICIAL (MODELO B) ===");
        System.out.println("Array clientes: "+Arrays.toString(clientes));
        System.out.println("Array clientes: "+Arrays.toString(dioptrias));
        System.out.println("");
        System.out.println("--- Resultados antes de nuevas visitas ---");
        System.out.println("1. Media ojo izquierdo: "+calcularMediaOjoIzquierdo(dioptrias));
        System.out.println("2. Visitas con ojo izquierdo peor que derecho: "+calcularVisitasConOjoIzquiedoPeor(dioptrias));
        System.out.println("3. ¿Alguna visita con misma dioptría en ambos ojos?: "+!(buscarMismaDioptria(dioptrias)));
        mostrarClienteConMayorDioptriaOjoDerecho(dioptrias, clientes);
        System.out.println("5. Dioptría más repetida: "+obtenerDioptriaMasRepetida(dioptrias));
        System.out.println("");
        System.out.println("--- Registrando 2 nuevas visitas ---");
        System.out.println("");
        System.out.println("=== ESTADO TRAS REGISTRAR 2 VISITAS (MODELO B) ===");
        clientes=registrarCliente("Marta", clientes);
        clientes=registrarCliente("Luis", clientes);
        System.out.println("Array clientes: "+Arrays.toString(clientes));
        dioptrias=registrarDioptrias(2.0, 1.5, dioptrias);
        dioptrias=registrarDioptrias(3.25, 3.25, dioptrias);
        System.out.println("Array dioptrias: "+Arrays.toString(dioptrias));
    }
}
