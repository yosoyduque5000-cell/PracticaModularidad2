/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio7;

/**
 *
 * @author Usuario
 */
public class Recuperacion {
 
    // --------------------------------------------------
    // Método que verifica si necesita recuperación
    // Paso por valor: recibe un promedio (double)
    // Principio SOLID aplicado: SRP
    // --------------------------------------------------
    public static boolean necesitaRecuperacion(double promedio) {
        return promedio < 14;
    }
   
}
