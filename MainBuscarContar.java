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
public class MainBuscarContar {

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

        int B = sc.nextInt();
        int contador = 0;

        for (int i = 0; i < N; i++) {
            if (arreglo[i] == B) {
                contador++;
            }
        }

        System.out.println(contador);
    }
}