/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ciclocalificaciones;
import java.util.Scanner;

/**
 *
 * @author paola
 */
public class Ciclocalificaciones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1_mayor70 = 0;
        int m2_menor70 = 0;
        int calif;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese la calificacion del alumno " + i + ": ");
            calif = sc.nextInt();
            if (calif >= 70) {
                m1_mayor70++; 
            } else {
                m2_menor70++;
            }
        }
        System.out.println("\n--- Resultados ---");
        System.out.println("Alumnos con calificacion mayor o igual a 70: " + m1_mayor70);
        System.out.println("Alumnos con calificacion menor a 70: " + m2_menor70);
    }
}
