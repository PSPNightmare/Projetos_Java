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
public class atividade07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um número inicial, um número final e um incremento: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        
        for (int i = n1; i <= n2; i-=n3) {
            
            System.out.println(i);
        }
        
        
        
    }
}
