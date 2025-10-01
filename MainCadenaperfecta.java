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
public class MainCadenaperfecta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) { 
        
        
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().trim(); 
        scanner.close();
        

        char[] c = s.toCharArray();
        

        Arrays.sort(c);
        
        StringBuilder sb = new StringBuilder();
        int cnt = 1;
        
        for (int i = 1; i < c.length; i++) {
            if (c[i] == c[i - 1]) {
                cnt++;
            } else {
                sb.append(cnt).append(c[i - 1]);
                cnt = 1;
            }
        }
        
        if (c.length > 0) {
            sb.append(cnt).append(c[c.length - 1]);
        }
        
        System.out.println(sb);
    }
}