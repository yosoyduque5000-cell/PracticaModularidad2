/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio5;

/**
 *
 * @author Usuario
 */
public class EvaluadorAprobacion implements IEvaluadorEstado {

    @Override
    public boolean aprobado(double promedioFinal) {
      
        return promedioFinal >= 14;  
    }
    
}
