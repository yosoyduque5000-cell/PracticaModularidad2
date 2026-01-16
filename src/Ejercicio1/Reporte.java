/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author Usuario
 */
public class Reporte {
    public static void mostrarReporte(Estudiante e, double promedio, boolean aprobado) {
        System.out.println("===== REPORTE =====");
        System.out.println("Estudiante: " + e.getNombre());
        System.out.println("Promedio: " + promedio);
        System.out.println("Estado: " + (aprobado ? "aprobado": "reprobado"));
    }
}
