/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author Usuario
 */
public class PuntoExtra implements IPuntoExtra{

    @Override
    public double puntoExtra(double promedio) {
        return (promedio + 1);
    }
    
}
