/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author Usuario
 */
public class AjustadorNotas implements IAjustadorNotas{
    
    // Este método modifica el vector original
    @Override
    public void aumentarNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            notas[i] = notas[i] + 0.5;
        }
    }
}
