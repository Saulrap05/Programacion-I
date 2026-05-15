/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlacceso;

/**
 *
 * @author gentechn
 */


import java.util.Scanner;

public class ControlAcceso {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Ingrese la edad de la persona: ");
        int edad = input.nextInt();
        
        System.out.print("¿Cuenta con autorización? (true / false): ");
        boolean tieneAutorizacion = input.nextBoolean();
        
        // Etapa 1 y 2: Verificación básica de mayoría de edad
        System.out.println("\n--- Evaluación Etapa 1 y 2 ---");
        if (edad >= 18) {
            System.out.println("Acceso Permitido (Mayor de edad)");
        } else {
            System.out.println("Acceso Restringido (Menor de edad)");
        }
        
        // Etapa 3: Evaluación detallada
        System.out.println("\n--- Evaluación Etapa 3 (Detallada) ---");
        if (edad < 18) {
            System.out.println("Acceso Denegado.");
        } else if (edad >= 18 && tieneAutorizacion == true) {
            System.out.println("Acceso Permitido.");
        } else if (edad >= 18 && tieneAutorizacion == false) {
            System.out.println("Acceso Denegado por falta de permiso.");
        }
    }
}