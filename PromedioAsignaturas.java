/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promedioasignaturas;

/**
 *
 * @author gentechn
 */

import java.util.Scanner;

public class PromedioAsignaturas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Variables para Asignatura 1
        System.out.print("Ingrese el nombre de la asignatura 1: ");
        String clase1 = input.nextLine();
        System.out.print("Nota acumulativa de " + clase1 + ": ");
        double ac_clase1 = input.nextDouble();
        System.out.print("Nota examen de " + clase1 + ": ");
        double ex_clase1 = input.nextDouble();
        double nota_clase1 = ac_clase1 + ex_clase1;
        input.nextLine(); // Limpiar buffer
        
        // Variables para Asignatura 2
        System.out.print("Ingrese el nombre de la asignatura 2: ");
        String clase2 = input.nextLine();
        System.out.print("Nota acumulativa de " + clase2 + ": ");
        double ac_clase2 = input.nextDouble();
        System.out.print("Nota examen de " + clase2 + ": ");
        double ex_clase2 = input.nextDouble();
        double nota_clase2 = ac_clase2 + ex_clase2;
        input.nextLine(); // Limpiar buffer
        
        // Variables para Asignatura 3
        System.out.print("Ingrese el nombre de la asignatura 3: ");
        String clase3 = input.nextLine();
        System.out.print("Nota acumulativa de " + clase3 + ": ");
        double ac_clase3 = input.nextDouble();
        System.out.print("Nota examen de " + clase3 + ": ");
        double ex_clase3 = input.nextDouble();
        double nota_clase3 = ac_clase3 + ex_clase3;
        
        // Mostrar estados individuales (pasan con 65)
        System.out.println("\n--- ESTADO POR ASIGNATURA ---");
        if (nota_clase1 >= 65) {
            System.out.println(clase1 + ": " + nota_clase1 + " - APROBADO");
        } else {
            System.out.println(clase1 + ": " + nota_clase1 + " - REPROBADO");
        }
        
        if (nota_clase2 >= 65) {
            System.out.println(clase2 + ": " + nota_clase2 + " - APROBADO");
        } else {
            System.out.println(clase2 + ": " + nota_clase2 + " - REPROBADO");
        }
        
        if (nota_clase3 >= 65) {
            System.out.println(clase3 + ": " + nota_clase3 + " - APROBADO");
        } else {
            System.out.println(clase3 + ": " + nota_clase3 + " - REPROBADO");
        }
        
        // Promedio general
        double promedioGeneral = (nota_clase1 + nota_clase2 + nota_clase3) / 3;
        System.out.println("\nPromedio General del Periodo: " + promedioGeneral);
        
        // Distinciones honoríficas
        if (promedioGeneral > 95) {
            System.out.println("Distinción: Suma CumLaude");
        } else if (promedioGeneral > 90) {
            System.out.println("Distinción: Magna Cum Laude");
        } else if (promedioGeneral > 85) {
            System.out.println("Distinción: CumLaude");
        }
    }
}