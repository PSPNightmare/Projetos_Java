/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExerciciosJava_IF_else;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Verificador_de_vogais {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite uma palavra: ");
        String palavra = sc.nextLine();
        
        if (palavra.equals("a") || palavra.equals("e") || palavra.equals("i") || palavra.equals("o") || palavra.equals("u")) { 
            System.out.println("Esta palavra tem pelo menos uma vogal ");
        }else {
            System.out.println("Essa palavra não tem vogais");
        }
        
        
        
        
    }
}
