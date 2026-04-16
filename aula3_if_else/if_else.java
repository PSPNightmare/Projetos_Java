/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula3_if_else;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class if_else {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Primeira nota: ");
        double n1 = sc.nextDouble();
        System.out.println("Segunda nora: ");
        double n2 = sc.nextDouble();
        double media = (n1 + n2) /2 ;
        System.out.printf("A média do aluno é: %.2fn" ,media);
        
        if (media >=6){
            System.out.println("\nAluno Aprovado");
            
        }else if (media >= 5) {
            System.out.println( "\n Aluno em recuperação");
            
        }else {
            System.out.println("\n Aluno em recuperação");
        }
        
        
        
    }
   
}
