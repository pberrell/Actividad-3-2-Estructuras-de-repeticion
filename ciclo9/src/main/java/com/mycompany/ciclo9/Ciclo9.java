/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ciclo9;
import java.util.Scanner;

/**
 *
 * @author paola
 */
public class Ciclo9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, numero;
        int pares = 0;
        int impares = 0;
        System.out.println("Ingrese la cantidad de numeros a evaluar (n):");
        n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            numero = scanner.nextInt();
            if (numero % 2 == 0) {
                pares++; 
                
            } else {
                impares++;
            }
        }
        System.out.println("Cantidad de numeros pares: " + pares);
        System.out.println("Cantidad de numeros impares: " + impares);
    }
}
