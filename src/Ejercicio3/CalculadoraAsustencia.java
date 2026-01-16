/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 *
 * @author Usuario
 */
public class CalculadoraAsustencia implements IMetodosAsistencia{

    @Override
    public double calcular(int[] asistencias) {
   
        int total = asistencias.length;
        int asistio = 0;
        
       for(int a : asistencias){
           
           asistio += a;
       } 
        return (asistio * 100.0)/total;
    }
    
}