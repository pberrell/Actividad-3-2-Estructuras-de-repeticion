/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ciclo4dowhile;
import java.util.Scanner;

/**
 *
 * @author paola
 */
public class Ciclo4dowhile {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ciclo Do While");
        int i =4;
        do {
            i+=5;
            System.out.println(i);
        } while (i<100);
    }
}
