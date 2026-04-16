/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula06_doWhile;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Somar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int soma = 0;
        int n;
        do {

            System.out.println("Digite um numero para somar ele ");
            n = sc.nextInt();

            soma += n;
            System.out.println("O soma do numero é " + soma);

        } while (n != 0);

    }

}
