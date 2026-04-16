/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java2026;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class antecessor_e_sucessor {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("informe um numero: ");
        int numero1 = teclado.nextInt();
        
        int sucessor1 = numero1 +1;
        int antecessor = numero1 -1;
        
        System.out.println("o sucessor do " +numero1+ " é " +sucessor1 );
        System.out.println("o antecessor do " +numero1+ " é " +antecessor );
         
    }
}
