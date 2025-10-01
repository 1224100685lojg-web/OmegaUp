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
public class MainDivisiondefactorial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Use Scanner for simple input reading
        Scanner scanner = new Scanner(System.in);
        
        // Read two integers (a and b) from the input stream
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        
        // Close the scanner
        scanner.close();
        
        long result = 1L;
        
        // Calculate the product from b + 1 to a
        for (int i = b + 1; i <= a; i++) {
            result *= i;
        }
        
        System.out.println(result);
    }
}