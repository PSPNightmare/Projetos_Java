/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula06_doWhile;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class contagem_regresiva {
    public static void main(String[] args) throws InterruptedException {
        
        int contagem = 10;
      
        do {
            
            System.out.println("A contagem vai comecar!!!");
            Thread.sleep(1000);
            
            
            contagem --;
            
            System.out.println("O foguete pousará em " +contagem);
            
        } while (contagem != 1);
        System.out.println("O foguete pousou!!!");
        
        
        
    }
}
