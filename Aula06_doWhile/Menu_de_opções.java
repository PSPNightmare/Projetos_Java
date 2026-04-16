/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula06_doWhile;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Menu_de_opções {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("==================================\n");
        System.out.println("1. Cadastrar");
        System.out.println("2. Consultar");
        System.out.println("3. Sair \n");
        System.out.println("==================================");
        
        System.out.println("Digite e uma opção");
        int res = sc.nextInt();
        
        do {
            
            if (res == 1) {
                System.out.println("legal");
                return;
            }else if(res == 2) { 
                System.out.println("Legal 2");
                return;
            }
            
            
        } while (res != 3);
        
        System.out.println("Você saiu! ");
        
    }
}
