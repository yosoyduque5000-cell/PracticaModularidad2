/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio5;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejercicio5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la cantidad de notas: ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Inversión de dependencias
        CalculadoraPromedioSimple calculadora = new CalculadoraPromedioSimple();
        PenalizacionMenosUno penalizacion = new PenalizacionMenosUno();
        EvaluadorAprobacion evaluador = new EvaluadorAprobacion();
        ReporteCalificaciones reporte = new ReporteCalificaciones();

        double promedioOriginal = calculadora.calcular(notas);
        double promedioPenalizado = penalizacion.aplicar(promedioOriginal);
        boolean estado = evaluador.aprobado(promedioPenalizado);

        reporte.mostrar(nombre, promedioOriginal, promedioPenalizado, estado);
    }
    
}
