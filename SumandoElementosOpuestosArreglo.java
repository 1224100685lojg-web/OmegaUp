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
public class SumandoElementosOpuestosArreglo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arreglo = new int[N];

        for (int i = 0; i < N; i++) {
            arreglo[i] = sc.nextInt();
        }

        for (int i = 0; i < N / 2; i++) {
            int suma = arreglo[i] + arreglo[N - 1 - i];
            System.out.print(suma + " ");
        }
    }
}
