/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio6;

/**
 *
 * @author Usuario
 */
public class Reporte {
        public void mostrarDatos(String nombre, double promedioAntes, double promedioDespues, double[] notas){
        System.out.println("===== REPORTE =====");
        System.out.println("Estudiante: " + nombre);
        System.out.println("Promedio antes del ajuste: " + promedioAntes);
        System.out.println("Promedio despues del ajuste: " + promedioDespues);
        System.out.println("Notas despues del ajuste: ");
            for (int i = 0; i < notas.length; i++) {
                System.out.println("Nota " + (i+1) + ": " + notas[i]);
            }
    }
}