/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio4;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese las notas que desea ingresar: ");
        int n = sc.nextInt();
        
        double[] notas = new double[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }
        
        Estudiante estudiante = new Estudiante(nombre, notas);
        CalcularPromedio calculo = new CalcularPromedio();
        VerificarPromedio verificar = new VerificarPromedio();
        AjustadorNotas ajustador = new AjustadorNotas();
        Reporte reporte = new Reporte();
        
        double promedioAntes = calculo.calcularPromedio(notas);
        boolean verificarAntes = verificar.verificarPromedio(promedioAntes);
        ajustador.aumentarNotas(notas);
        double promedioDespues = calculo.calcularPromedio(notas);
        boolean verificarDespues = verificar.verificarPromedio(promedioDespues);
        reporte.mostrarDatos(estudiante.getNombre(), promedioAntes, verificarAntes, promedioDespues, verificarDespues);
    }
    
}
