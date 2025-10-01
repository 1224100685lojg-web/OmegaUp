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

public class MainImprimiendoEnterosPorParidad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arreglo = new int[N];

        for (int i = 0; i < N; i++) {
            arreglo[i] = sc.nextInt();
        }

        int P = sc.nextInt();

        for (int i = 0; i < N; i++) {
            if (P == 0 && arreglo[i] % 2 == 0) {
                System.out.print(arreglo[i] + " ");
            }
            if (P == 1 && arreglo[i] % 2 != 0) {
                System.out.print(arreglo[i] + " ");
            }
        }
    }
}