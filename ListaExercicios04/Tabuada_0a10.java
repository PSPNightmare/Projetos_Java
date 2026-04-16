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
public class Tabuada_0a10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
       
             
        System.out.println("Escolha uma tabuada: ");
        
        int numero = sc.nextInt();
         
        for (int i = 0; i <= 10; i++) {

            System.out.println(numero + " X " +i+ "=" +(numero * i));
            
            
        }
        
        
        
        
    }
}
