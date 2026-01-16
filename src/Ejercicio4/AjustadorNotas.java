/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio4;

/**
 *
 * @author Usuario
 */
public class AjustadorNotas implements IAjustadorNotas{

    @Override
    public void aumentarNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 10) {
                notas[i] = (notas[i] * 0) + 10;
            }
        }
    }
    
}
