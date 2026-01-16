/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 *
 * @author Usuario
 */
public class Reporte {
       public void mostrar(String nombre, double porcentaje, boolean estado) {
        System.out.println("\n--- REPORTE DE ASISTENCIA ---");
        System.out.println("Estudiante: " + nombre);
        System.out.println("Porcentaje: " + porcentaje + "%");
        System.out.println("Estado: " + (estado ? "APROBADO" : "REPROBADO"));
    }
}
