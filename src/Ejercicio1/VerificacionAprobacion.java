/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author Usuario
 */
public class VerificacionAprobacion implements IVerificarAprobado{

    @Override
    public boolean aprobado(double promedio) {
        return (promedio >= 14);
    }
    
}
