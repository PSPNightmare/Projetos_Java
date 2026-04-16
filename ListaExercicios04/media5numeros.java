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
public class media5numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int soma = 0;
                
        for (int i = 0; i < 6; i++) {
            System.out.println("Digite seus numeros: ");
            int n1 = sc.nextInt();
            
            soma += n1 ;
        
        }
        
        int divisao =  soma / 5 ; 
    
        System.out.println("A média deles é: " +divisao);
        
        
    }
}
