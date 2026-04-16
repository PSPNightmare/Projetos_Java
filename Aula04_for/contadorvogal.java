/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula04_for;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class contadorvogal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite uma palavra: ");
        String palavra = sc.nextLine();
        
        
        String vogais = "aeiou";
        
        
        int contador = 0 ;
        
                
        

        for (int i = 0; i < palavra.length(); i++) {
            char c = palavra.charAt(i);
            if (vogais.contains (String.valueOf(c))) {

                contador++;

                System.out.println("letra " + (i + 1) + " é: " + c);

            }
        }
            System.out.println("Numero de vogais: " + contador);
        }


    }

//        String palavra = "programacao";
//        int contador = 0;
//
//        for (int i = 0; i < palavra.length(); i++) {
//            char c = palavra.charAt(i);
//            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
//
//                contador++;
//
//                System.out.println("letra " + (i + 1) + " é: " + c);
//
//            }
//        }
//            System.out.println("Numero de vogais: " + contador);
//        }
//
//    }
