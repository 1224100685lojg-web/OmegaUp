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
public class MainSumasCuadradas {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        int N = scanner.nextInt();
        int K = scanner.nextInt();
        

        scanner.close();

        long[][] dp = new long[K + 1][N + 1];
        dp[0][0] = 1;

        int maxRoot = (int) Math.sqrt(N);
        for (int i = 1; i <= maxRoot; i++) {
            int sq = i * i;
            for (int k = 1; k <= K; k++) {
                for (int s = sq; s <= N; s++) {
                    dp[k][s] += dp[k - 1][s - sq];
                }
            }
        }

        System.out.println(dp[K][N]);
    }
}
