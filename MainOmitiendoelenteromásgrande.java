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
public class MainOmitiendoelenteromásgrande {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] a = new int[N];
        int max = 0;
        for (int i = 0; i < N; i++) {
            a[i] = sc.nextInt();
            if (a[i] > max) {
                max = a[i];
            }
        }
        int M = 0;
        for (int i = 0; i < N; i++) {
            if (a[i] != max) {
                M++;
            }
        }
        System.out.print(M);
        for (int i = 0; i < N; i++) {
            if (a[i] != max) {
                System.out.print(" " + a[i]);
            }
        }
        System.out.println();
    }
}
