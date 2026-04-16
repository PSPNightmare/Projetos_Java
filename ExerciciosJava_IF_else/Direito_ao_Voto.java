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
public class Direito_ao_Voto {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Informe sua idade: ");
        int idade = sc.nextInt();
        
        if (idade < 16) {
            System.out.println("Você nao tem idade suficiente para votar");
            
        } else { 
            System.out.println("Você pode votar");
        }
        
        
    }
    
    
}
