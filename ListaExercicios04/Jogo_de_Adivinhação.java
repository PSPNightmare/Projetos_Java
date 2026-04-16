/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ListaExercicios04;

import java.util.Random;
import java.util.Scanner;


/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Jogo_de_Adivinhação {
    public static void main(String[] args) {
        
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int numeroSecreto = random.nextInt(100) + 1; // gera numero aleatorio entre 1 e 100
        int tentativa;

        System.out.println("Tente adivinhar o número entre 1 e 100!");
        System.out.println("Você tem  7 tentativas.");

        for (int i = 1; i <= 7; i++) {
            System.out.print("Tentativa " + i + ": ");
            tentativa = sc.nextInt();

            if (tentativa == numeroSecreto) {
                System.out.println("Parabéns! Você acertou o número!");
                break; // sai do laço se acertar o numero
            } else if (tentativa < numeroSecreto) {
                System.out.println("O número secreto é MAIOR.");
            } else {
                System.out.println("O número secreto é MENOR.");
            }
            
        }

    }
}
        
        
     
