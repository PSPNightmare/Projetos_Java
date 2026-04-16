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
public class nome_e_salario {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("escreva seu nome: ");
        String  nome1 = teclado.nextLine(); // quando usar String botar next.Line
        
        System.out.println("Agora, bote o valor de seu salário: ");
        double salario1 = teclado.nextDouble();
        
        System.out.println("O seu nome é " +nome1+ " e seu salario é de : " +salario1);
       
        
    }
}
