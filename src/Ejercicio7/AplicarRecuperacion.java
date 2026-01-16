/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio7;

/**
 *
 * @author Usuario
 */
public class AplicarRecuperacion {
  // --------------------------------------------------
    // Método que ajusta las notas menores a 14
    // Paso por referencia: modifica el vector
    // Principio SOLID aplicado: SRP
    // --------------------------------------------------
    public static void aplicarRecuperacion(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 14) {
                notas[i] += 1;
            }
        }
    }   
}

