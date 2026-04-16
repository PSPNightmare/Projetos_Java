/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula06_doWhile;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Escolher_numero {

    public static void main(String[] args) {
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);

        int n;
        int contador = 0;
        int random = rd.nextInt(100) + 1;
        do {

            System.out.println("Tentativa" + (contador + 1));

            System.out.println("Escolha seu numero ");
            n = sc.nextInt();

            if (n > random) {
                System.out.println("O numero é maior ");
            } else if (n < random) {
                System.out.println("O numero é menor");
            }

        }
        
        while (n != random);
            
            System.out.println("Você ac-ertou ");
        }
}
