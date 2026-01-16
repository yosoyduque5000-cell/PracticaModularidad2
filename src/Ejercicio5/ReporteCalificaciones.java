/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio5;

/**
 *
 * @author Usuario
 */
public class ReporteCalificaciones {
    
 public void mostrar(String nombre, double original, double penalizado, boolean estado) {
        System.out.println("\n--- REPORTE FINAL ---");
        System.out.println("Estudiante: " + nombre);
        System.out.println("Promedio original: " + original);
        System.out.println("Promedio penalizado: " + penalizado);
        System.out.println("Estado: " + (estado ? "APROBADO" : "REPROBADO"));
    }
}
