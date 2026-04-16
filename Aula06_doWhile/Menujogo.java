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
public class Menujogo {
    public static void main(String[] args) {
        
        
        Scanner sc = new Scanner(System.in);
        
        int opEscolhida;
                
        System.out.println("++Bem-vindo ao sistema do jogo ++ ");
        
        //Inicio do ciclo do (Faça)
        
        do {
            System.out.println("\n == MENU PRINCIPAL ==");
            System.out.println("1. Iniciar Nova Partida");
            System.out.println("2. Ver recordes");
            System.out.println("0. Sair do jogo");
            System.out.println("Escolha uma opção: ");
            
            opEscolhida = sc.nextInt();
            
            if(opEscolhida == 1) {
                System.out.println("Carregamento a fase 1 ...");
            }else if ( opEscolhida == 2 ) {
                System.out.println("Seu Recorde: 999999 pontos");
            }
        //A condição WHILE (ENQUANTO) fica no final
        //Repetir tudo ENQUANTO a opção for DIFERENTE de 0
        }while (opEscolhida != 0 ); //
        System.out.println("Até mais.");
        
    }
}
