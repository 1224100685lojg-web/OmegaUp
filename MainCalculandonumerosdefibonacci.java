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
public class MainCalculandonumerosdefibonacci {

    /**
     * @param args the command line arguments
     */

    static final int MOD = 2017;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        
        
        System.out.println(fib(n)[0]);
        
        scanner.close();
    }
    
    static int[] fib(long n) {
        if (n == 0) return new int[]{0, 1};
        int[] p = fib(n >> 1);
        long a = p[0];
        long b = p[1];
        
        
        long c = (a * ((2 * b % MOD - a + MOD) % MOD)) % MOD;
        
        
        long d = (a * a + b * b) % MOD;
        
        if ((n & 1) == 0) return new int[]{(int) c, (int) d}; 
        else return new int[]{(int) d, (int) ((c + d) % MOD)}; 
    }
}
