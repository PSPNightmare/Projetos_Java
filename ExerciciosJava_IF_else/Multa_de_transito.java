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
public class Multa_de_transito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite a velocidade do veiculo: ");
        double velo = sc.nextDouble();
        
       if ( velo > 80 ) {
           
           double multa =  (velo - 80) * 5 ;
           
           System.out.println("Voce está acima da velocidade, sua multa é de : " +multa+ " reias " );
           
       } else { 
           
           System.out.println("Você está liberado");
       }
                    
                
    }
}
