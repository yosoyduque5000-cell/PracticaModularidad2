/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio4;

/**
 *
 * @author Usuario
 */
public class Reporte {
    public void mostrarDatos(String nombre, double promedioAntes, boolean verificarAntes, double promedioDespues, boolean verificarDespues){
        System.out.println("===== REPORTE =====");
        System.out.println("Estudiante: " + nombre);
        System.out.println("Promedio antes del ajuste: " + promedioAntes);
        System.out.println("Estado: " + (verificarAntes ? "mayor a 10": "menor a 10"));
        System.out.println("Promedio despues del ajuste: " + promedioDespues);
        System.out.println("Estado despues del ajuste: " + (verificarDespues ? "mayor a 10": "menor a 10"));
    }
}
