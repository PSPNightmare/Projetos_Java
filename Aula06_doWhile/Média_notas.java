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
public class Média_notas {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        int nota = 0;
        int conta = 0;
        int soma = 0;
        do {
                System.out.println("Digite suas notas aqui ");
                nota = sc.nextInt();
                soma += nota;
                
                conta ++;
            
        } while ( conta != 4);
    
        int media = soma /4 ;
        System.out.println("As notas foram calculadas e a média delas é: " +media );
    
    }
    
}