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
public class Soma_dos_Numeros {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um Numero: ");
        int n1 = teclado.nextInt();

        System.out.println("Digite outro Numero: ");
        int n2 = teclado.nextInt();
        // System.out.println("A soma dos numeros é" + (n1 + n2));

        double resultadomedia = (n1 + n2) /2 ;
        int resultadosoma = (n1 + n2);
        int resultadodimi = (n1 - n2); 
        System.out.println("e a soma deles é " +resultadosoma);
        System.out.println("e a média deles é " +resultadomedia);
        System.out.println("e a subtraçao deles é " +resultadodimi);
        

    }

}
