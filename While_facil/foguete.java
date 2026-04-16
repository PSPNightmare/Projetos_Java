/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package While_facil;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class foguete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("FOGUETE PRONTO PARA POUSAR");
        
        System.out.println("A POUSAGEM DELE SERÁ EM 10 SEGUNDOS ");
        
        int tempo = 10;
        int pousagem = 10;
        
        while (pousagem <= 10 ) {
            System.out.println("Pousagem em andamento, o foguete pousará em "  +tempo+ " segundos.");
            
            tempo -=2 ;
            
            if ( tempo == 0 ) {
                
                System.out.println("O FOGUETE POUSOU COM SUCESSO!!!");
                
                return;
            }
            
        }
        
        
        
        
    }
}
