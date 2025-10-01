/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.omegaup;
import java.util.Scanner;
/**
 *
 * @author Owen_04
 */
public class MainFormulaRecursivaUno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        // Usamos long para asegurar que el resultado 5^27 no desborde
        long[] f = new long[n + 1];
        
        for (int i = 1; i <= n; i++) {
            if (i <= 5) {
                f[i] = 1L;
            } else {
                // f[i] = f[i-2] * 5
                f[i] = f[i - 2] * 5;
            }
        }
        
        System.out.println(f[n]);
    }
}