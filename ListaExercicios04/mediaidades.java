/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ListaExercicios04;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class mediaidades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int num = 0;
        
        for (int i = 1; i <= 5; i++) {
            
            System.out.println("Digite a idades das pessoas: ");
            
            int idades = sc.nextInt();

        num += idades;
            
            
        }
        int media = num /5;
        
        
        System.out.println("A media deles é: " +media);
        
    }
}
