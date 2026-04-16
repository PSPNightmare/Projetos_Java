/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lista_de_exercicioswhile05;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Validação_de_senha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite uma senha : ");
        int senha = sc.nextInt();
            
        int senhav = 1234 ;
        int tentativas = 5;
       
       
        while ( tentativas > 0 ) {
            
            if (senha == senhav) {
                
                System.out.println("Senha correta");
                return;
                
            } else { 
                
            System.out.println("Senha incorreta");
                
            System.out.println("Você tem " +tentativas+ " restantes ");
            senha =sc.nextInt();
            }
            
            tentativas --;
            
            
        }
            System.out.println("Suas tentativas acabaram!!!!");
           
    }
}
