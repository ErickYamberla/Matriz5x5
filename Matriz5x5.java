/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.semana11;
import java.util.Scanner;
/**
 *
 * @author ASUS-PC
 */
public class Matriz5x5 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // NOMBRE: ERICK YAMBERLA
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        // Ingreso de datos
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese un número para la posición [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        // Mostrar matriz
        System.out.println("\nMatriz ingresada:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        sc.close();
    }    
}
