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
public class maior_de_dois_números {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        
        System.out.println("Digite um numero: ");
        int numero = sc.nextInt();
        
        System.out.println("Digite outro: ");
        int numero2 = sc.nextInt();
        
        if(numero > numero2) {
            System.out.println(numero+ " é maior que " +numero2);
            
        }else {
            
            System.out.println("o numero" +numero2+ " é maior que " +numero);
            
            
        } 
        
    }
   
}
