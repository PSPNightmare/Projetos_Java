/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lista_exercicios_ARRAY;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class ordem_alfabética {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Qauntas palavras você quer ordenar?");
        int qtd = sc.nextInt();
        sc.nextLine();
        
        String[]palavra = new String[qtd];
        
        for (int i = 0; i < qtd; i++) {
            System.out.println("Digite a palavra " +(i+1)+ " : ");
            palavra[i] = sc.nextLine();
        }
        
        //pega as palavras e as organizar em ordem alfabetica automaticamente
        Arrays.sort(palavra); 
        // formata a lista de palavras [item 1,item2...]
        System.out.println("Array ordenado em ordem alfábetica: " +Arrays.toString(palavra));
        
    }
}
