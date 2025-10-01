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
public class MainLosCuadradosSemimágicos {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[][] matriz = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        int sumaReferencia = 0;
        for (int j = 0; j < N; j++) {
            sumaReferencia += matriz[0][j];
        }

        boolean esSemimagico = true;

        for (int i = 0; i < N; i++) {
            int sumaFila = 0;
            int sumaColumna = 0;
            for (int j = 0; j < N; j++) {
                sumaFila += matriz[i][j];
                sumaColumna += matriz[j][i];
            }
            if (sumaFila != sumaReferencia || sumaColumna != sumaReferencia) {
                esSemimagico = false;
                break;
            }
        }

        int sumaDiagonalPrincipal = 0;
        int sumaDiagonalSecundaria = 0;
        for (int i = 0; i < N; i++) {
            sumaDiagonalPrincipal += matriz[i][i];
            sumaDiagonalSecundaria += matriz[i][N - 1 - i];
        }

        if (sumaDiagonalPrincipal != sumaReferencia || sumaDiagonalSecundaria != sumaReferencia) {
            esSemimagico = false;
        }

        System.out.println(esSemimagico ? 1 : 0);
    }
}