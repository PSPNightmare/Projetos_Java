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
public class dobro_e_terçaparte {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("escreva um numero: ");
        double numero1 = teclado.nextInt();
        
        double dobro = numero1 *2;
        
        double terca = numero1 / 3;
        
        System.out.println("o dobro é: " +dobro+ "\n A terca parte é " +String.format("%.4f",terca)); //String.format é um tipo de String a "%" significa que 
        //tem um numero antes da vírgula e a quantidade depois da virgula nós escolhemos como por ex : "4f ou 7f".
        // e  variavel vai depois 
        
        
        
    }
}
