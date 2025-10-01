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
public class MainCuadroMágico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[][] a = new int[3][3];
        
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                
                a[i][j] = scanner.nextInt();
            }
        }
        
        
        scanner.close();

        
        int s = a[0][0] + a[0][1] + a[0][2];
        boolean ok = true;
        
        
        for (int i = 1; i < 3; i++) {
            if (a[i][0] + a[i][1] + a[i][2] != s) ok = false;
        }
        
        
        for (int j = 0; j < 3; j++) {
            if (a[0][j] + a[1][j] + a[2][j] != s) ok = false;
        }
        
        
        if (a[0][0] + a[1][1] + a[2][2] != s) ok = false;
        
   
        if (a[0][2] + a[1][1] + a[2][0] != s) ok = false;
        
        System.out.println(ok ? "SI" : "NO");
    }
}
