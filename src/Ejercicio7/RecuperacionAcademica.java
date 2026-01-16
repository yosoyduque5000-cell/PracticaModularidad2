/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio7;

/**
 *
 * @author Usuario
 */
public class RecuperacionAcademica {
 
// --------------------------------------------------
    // Método para calcular el promedio
    // Paso por referencia: recibe el vector de notas
    // Principio SOLID aplicado: SRP
    // --------------------------------------------------
    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
        
            
        }
}
