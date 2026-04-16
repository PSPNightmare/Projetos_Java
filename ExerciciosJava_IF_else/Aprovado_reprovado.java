/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExerciciosJava_IF_else;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Aprovado_reprovado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite seu nome e sua notas : ");
        String nome = sc.nextLine();
        double nota = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double media = (nota+nota) /2 ;
        
        if (media >=7) {
            System.out.println("Você passou");
            
        }else { 
            System.out.println("Você reprovou");
        }
        
        
        
        
    }
}
