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
public class Primeiro_projeto {

    public static void main(String[] args) {
//        String nome = "bernardo";
//        System.out.println("ola," + nome + " seu lindo");
//        Scanner teclado = new Scanner(System.in);  dar a permisao de digitar por cara
//       
        Scanner teclado = new Scanner(System.in);
        
        
        System.out.println("Digite seu nome: ");
        String nome = teclado.nextLine();
        System.out.println("Digite sua idade: ");
        int idade = teclado.nextInt();
        System.out.println("Muito prazer " +nome);
        System.out.println("voce tem " +idade+ " de idade!!!");
        
        
    }
}
