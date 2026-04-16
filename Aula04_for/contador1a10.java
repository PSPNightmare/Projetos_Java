/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula04_for;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class contador1a10 {
    public static void main(String[] args) {
//        for(int i = 1;i<=10;i++){
//            System.out.println(i);
//        }

        Scanner sc = new Scanner(System.in);
        
//        int soma = 0;
//        
//        for (int i = 1; i<=5;i++) {
//            System.out.println("Digite um numero: ");
//            int num = sc.nextInt();
//            soma += num;
//            
//            
//    }
//        System.out.println("A soma dos valores é: " +soma);
//    }

        System.out.println("Digite um numero: ");
        int num = sc.nextInt();
        
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " X " +i+ " = " +(num *i));
        
    }
            
        }
}
