/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ListaExercicios04;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class maiormenornumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um número: ");
        double num = sc.nextDouble();
        double maoir = num;
        double menor = num;
        
        for (int i = 2; i <= 7; i++) {
            
            System.out.println("Digite o numero" + i + " :");
            num =sc.nextDouble();
            
            if (num>maoir) {
                maoir = num;
                
            }else if (num < menor) {
                menor = num;
                
            }
            
            
            
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        }
        
        
}

