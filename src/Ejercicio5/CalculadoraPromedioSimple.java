/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio5;

/**
 *
 * @author Usuario
 */
public class CalculadoraPromedioSimple implements ICalculoPromedio {

    @Override
    public double calcular(double[] notas) {
    
      double sum = 0;
      
        for (double n : notas){
           sum += n; 
        }
        return sum / notas.length;
    }
    
}

