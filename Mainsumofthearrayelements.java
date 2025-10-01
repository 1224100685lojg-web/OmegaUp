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
public class Mainsumofthearrayelements {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        
        int n = scanner.nextInt();
        
        long sum = 0;
        
        
        for (int i = 0; i < n; i++) {

            sum += scanner.nextInt();
        }
        
        System.out.println(sum);
        
    
        scanner.close();
    }
}
