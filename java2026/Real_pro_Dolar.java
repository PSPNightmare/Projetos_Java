/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java2026;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Real_pro_Dolar {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Quantos reais você tem no momento: ");
        double real = teclado.nextDouble();
        double dolar = real / 5.45 ;
        
        System.out.println("O valor de " +real+ " foi convertido para dolar em: " + dolar);
        
        
    }
}
