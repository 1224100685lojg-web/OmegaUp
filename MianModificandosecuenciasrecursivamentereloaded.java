/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.omegaup;
import java.util.Scanner;
import java.util.Arrays; 
/**
 *
 * @author Owen_04
 */
public class MianModificandosecuenciasrecursivamentereloaded {

    /**
     * @param args the command line arguments
     */
    static int[] a;
    
    public static void main(String[] args) { 
        
        Scanner scanner = new Scanner(System.in);
        
        // Read N
        int N = scanner.nextInt();
        a = new int[N];
        
     
        for (int i = 0; i < N; i++) {
            a[i] = scanner.nextInt();
        }
        
        scanner.close();
        
   
        f(0, N - 1);
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            if (i > 0) sb.append(" ");
            sb.append(a[i]);
        }
        System.out.println(sb);
    }

    static void f(int l, int r) {
        if (r - l + 1 < 2) return;
        
        
        if (a[l] % 2 == 0) {
            Arrays.sort(a, l, r); 
            f(l, r - 1);
        }
        
        if (a[r] % 2 == 0) {
            reverse(l + 1, r);
            f(l + 1, r);
        }
    }

    static void reverse(int i, int j) {
        while (i < j) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
            i++;
            j--;
        }
    }
}
