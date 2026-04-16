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
public class Verificador_de_Dia_da_Semana {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Digite um dia da semana: ");
        
        String dia = sc.nextLine().toLowerCase();

        if (dia.equals("sabado") || dia.equals("domingo")) {
            System.out.println("É fim de semana.");
        } else if (dia.equals("segunda") || dia.equals("terca") || dia.equals("quarta")
                || dia.equals("quinta") || dia.equals("sexta")) {
            System.out.println("É dia útil.");
        } else {
            System.out.println("Dia inválido.");
        }

        sc.close();
    }
}
