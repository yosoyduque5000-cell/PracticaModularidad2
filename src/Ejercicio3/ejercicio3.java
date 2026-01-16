/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio3;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
    
    System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        int[] asistencias = new int[5];
        System.out.println("Ingrese asistencias (1 = asistió, 0 = faltó):");

        for (int i = 0; i < asistencias.length; i++) {
            System.out.print("Día " + (i + 1) + ": ");
            asistencias[i] = sc.nextInt();
        }

       CalculadoraAsustencia calculadora = new CalculadoraAsustencia();
        Verificador70 verificador = new Verificador70();
        Reporte reporte = new Reporte();

        double porcentaje = calculadora.calcular(asistencias);
        boolean estado = verificador.cumple(porcentaje);

        reporte.mostrar(nombre, porcentaje, estado);
    }
    
}
