/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio2;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejemplo2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese el numero de notas: ");
        int n = sc.nextInt();

        double[] notas = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        Estudiante estudiante = new Estudiante(nombre, notas);
        CalcularPromedio calculadora = new CalcularPromedio();
        AjustadorNotas ajustador = new AjustadorNotas();
        Reporte reporte = new Reporte();

        double promedioAntes = calculadora.calcularPromedio(estudiante.getNotas());
        ajustador.aumentarNotas(estudiante.getNotas());
        double promedioDespues = calculadora.calcularPromedio(estudiante.getNotas());
        reporte.mostrarReporte(estudiante.getNombre(), promedioAntes, promedioDespues);
    }
    
}
