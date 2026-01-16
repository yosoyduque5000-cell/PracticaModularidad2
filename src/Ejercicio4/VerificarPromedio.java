/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio4;

/**
 *
 * @author Usuario
 */
public class VerificarPromedio implements IVerificarPromedio{

    @Override
    public boolean verificarPromedio(double promedio) {
        return (promedio >= 10);
    }
    
}
