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
public class medidas {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("informe uma distância: ");
        double metros = teclado.nextDouble();

        double quilometros = metros / 1000;
        System.out.println("a medida em quilometros é: " + quilometros);
       
        double centimetros = metros * 100;
        System.out.println("A medida em centimetros é: " + centimetros);
        

    }
}
