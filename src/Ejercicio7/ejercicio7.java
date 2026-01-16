/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio7;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejercicio7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);
            RecuperacionAcademica ca = new RecuperacionAcademica();
Recuperacion re= new Recuperacion();
AplicarRecuperacion ar = new AplicarRecuperacion();
   // 1. Ingresar nombre del estudiante
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        // 2. Ingresar cantidad de notas
        System.out.print("Ingrese la cantidad de notas: ");
        int n = sc.nextInt();

        double[] notas = new double[n];

        // Ingreso de notas
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // 3. Promedio inicial
        double promedioInicial = ca.calcularPromedio(notas);

        // 4. Verificar recuperación
        
        boolean recupera = re.necesitaRecuperacion(promedioInicial);

        // 5. Aplicar recuperación si es necesario
        if (recupera) {
            ar.aplicarRecuperacion(notas);
        }

        // 6. Promedio final
        double promedioFinal = ca.calcularPromedio(notas);

        // 7. Mostrar resultados
        System.out.println("\nEstudiante: " + nombre);
        System.out.println("Promedio inicial: " + promedioInicial);
        System.out.println("Promedio final: " + promedioFinal);
        System.out.println(promedioFinal >= 14 ? "Estado: APRUEBA" : "Estado: REPRUEBA");
    
     
    }
    
}
