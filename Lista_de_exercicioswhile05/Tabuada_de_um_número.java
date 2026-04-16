/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lista_de_exercicioswhile05;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Tabuada_de_um_número {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um numero para pedir a tabuada dele: ");
        int n = sc.nextInt();
        int contador = 1;
        
       while (n < 0) {
           System.out.println("Numero invalido,\ntente novamente!");
           n = sc.nextInt();
       }
       
       while ( contador <= 10) {
            
            int tabuada = n * contador;
            
            System.out.println(n+ " X " +contador+ " = " +tabuada);
            
            contador++;
            
            }
        
        
        
        
        
        
    }
}
