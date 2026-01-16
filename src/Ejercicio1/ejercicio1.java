/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio1;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese el numero de notas a ingresar: ");
        int n = sc.nextInt();
        
        double[] notas = new double[n]; 
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }
        Estudiante estudiante = new Estudiante(nombre, notas);
        CalculoAcademico calculo = new CalculoAcademico();
        PuntoExtra extra = new PuntoExtra();
        VerificacionAprobacion aprueba = new VerificacionAprobacion();
        
        double promedio = calculo.calculoPromedio(notas);
        double Pextra = extra.puntoExtra(promedio);
        
        System.out.print("Desea aplicar el punto extra: ");
        int op = sc.nextInt();
        if (op == 1) {
            boolean aprobado = aprueba.aprobado(Pextra);
            Reporte.mostrarReporte(estudiante, Pextra, aprobado);
        }else {
            boolean aprobado = aprueba.aprobado(promedio);
            Reporte.mostrarReporte(estudiante, promedio, aprobado);
        }
    }
    
}
