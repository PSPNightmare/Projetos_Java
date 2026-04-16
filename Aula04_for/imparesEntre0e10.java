/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula04_for;

// programa que mostre quanto valores digitandos estao entre 0 e 10 após 6 digitos e soma-los.

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class imparesEntre0e10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int contador = 0;
        int somaimpares = 0;
        
        for (int i = 0; i < 6; i++) {
            System.out.println("Digite um valor: ");
            int valor = sc.nextInt();
            
            if(valor >= 0 && valor <= 10){ //o valor só vai entrar aqui se estiver entre 0 e 10
                contador++; //Comando que conta os numeros que estao entre 0 e 10
                
                if(valor % 2 == 1) { // mostrar se o numeor é impar
                    somaimpares += valor; // somaImpares = somaImpares + valor;
                }
                
                
                
            }
            
            
            
            
        }
            System.out.println("Dentro de 0 e 10 aparecem: " +contador );
    }
   
}
