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
public class calculo_media_aluno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//------------------------------------METODO SEM WHILE---------------------------------------------    
//        System.out.println("Digite a quantidade de alunos na sua Turma: ");
//        int quantidade = sc.nextInt();
//        int conta = 0;
//        
//        for (int i = 1; i <= quantidade; i++) {
//            
//            System.out.println("A idade da pessoa " +i+ " é: ");
//            int idade = sc.nextInt();
//            
//            conta += idade ;
//            
//        }
//        
//        int media = conta / quantidade ;
//        
//        System.out.println("A média das pessoas é: " +media );
//---------------------------------------------------------------------------------------------------

//----------------------------------------METODO COM WHILE--------------------------------------------
    
        
        
        int idade = 1;  // valor pre determinado para ja entrar no while 
        int soma = 0;
        int div = 0;
        
        while (idade >= 1) { 
            System.out.println("Digite a idade dos alunos ");
            idade = sc.nextInt();
        
            soma += idade;
            
            div++;  // soma +1 e adiciona na vairavel div, podendo assim fazer a media depois
            
            
        }
        
        int media = soma / div ;
        
        System.out.println(media );
        
        


    }
}
