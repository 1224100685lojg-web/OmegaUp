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
public class MainVectorDominante {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        boolean dominante = true;

        for (int i = 0; i < n; i++) {
            if (a[i] <= b[i]) {
                dominante = false;
                break;
            }
        }

        System.out.println(dominante ? 1 : 0);
    }
}