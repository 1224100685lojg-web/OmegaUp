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
public class MainEncuentraTesoro {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        boolean tesoro = true;

        for (int i = 0; i < 3; i++) {
            if (matriz[i][i] != matriz[i][2 - i]) {
                tesoro = false;
                break;
            }
        }

        if (tesoro) {
            System.out.println("Tesoro encontrado");
        } else {
            System.out.println("Sigue buscando");
        }
    }
}
