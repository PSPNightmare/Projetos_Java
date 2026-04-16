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
public class repetir_caracter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um caractere e um numero: ");
        
        char c = sc.next().charAt(0);
        int n = sc.nextInt();
        
        for (int i = 1; i <= n; i++) {
            
            System.out.println(c);    
        }
        
        
        
        
    }
}
