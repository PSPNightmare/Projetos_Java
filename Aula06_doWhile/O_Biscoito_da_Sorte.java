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
public class O_Biscoito_da_Sorte {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        String resp;
            
        do {

            System.out.println("Voce quer abrir o biscoito da sorte ???");
            resp = sc.nextLine();

            System.out.println("a sua mensagem é: \n A vida trará coisas boas se tiver paciência.");
            Thread.sleep (2000);
            
            System.out.println("Você quer abrir outro??");
            resp = sc.nextLine();
            
           if ( resp.equalsIgnoreCase("sim") ){
               System.out.println("sua mesagem é : \n Demonstre amor e alegria em todas as oportunidades e verá que a paz nasce dentro de si.");
               return;
           } 
                

        } while (!resp.equalsIgnoreCase("sim"));

        System.out.println("Você não fez nada!");
    }

}
