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
public class Fatias_pizza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
      System.out.println("");
      
      int fatias = 8;
       
      while ( fatias <=8){
          
          System.out.println("Voce comeu uma fatia!" +fatias+ " restantes ");
          
          fatias -= 1;
          
          if (fatias == 0 ) {
              
              System.out.println(" você comeu tudo ");
              return;
              
          }
      }
      
    }
}
