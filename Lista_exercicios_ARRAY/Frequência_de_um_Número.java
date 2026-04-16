/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lista_exercicios_ARRAY;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Frequência_de_um_Número {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int [] numero = new int [5];
        int contador = 0;
        
        System.out.println("Digite um número para guardar na lista:");
        
        for (int i = 0; i < numero.length; i++) {
            System.out.println("Digite o " +(i+1)+ "° numero");
            numero[i] = sc.nextInt();
            
        }
        
        
        System.out.println("Qual número você que verificar se repete? ");
        int resp = sc.nextInt();
        
       
        for (int lista : numero ){
        
        if (resp == lista){
            contador ++;
        
        }
        }
        System.out.println("o numero aparece " +contador);
        
        
        
    }
}
