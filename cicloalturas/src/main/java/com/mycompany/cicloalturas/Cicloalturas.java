/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cicloalturas;
import java.util.Scanner;

/**
 *
 * @author paola
 */
public class Cicloalturas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        int i;
        double altura;
        double suma_alturas = 0.0;
        double promedio;
        System.out.println("Ingrese la cantidad de personas (n):");
        n = scanner.nextInt();
        for (i = 1; i <= n; i++) {
            System.out.print("Ingrese la altura de la persona " + i + ": ");
            altura = scanner.nextDouble();
            suma_alturas = suma_alturas + altura;
        } 
        if (n > 0) {
            promedio = suma_alturas / n;
            System.out.println("La altura promedio de las personas es: " + promedio);
            
        } else {
            System.out.println("No se ingresó ninguna persona. El promedio no se puede calcular.");
        }
    }
}
