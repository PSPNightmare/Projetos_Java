/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Array_facil;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Inverter_Array {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade da lista");
        int quant = sc.nextInt();

        int[] lista = new int[quant];

        for (int i = 0; i < quant; i++) {

            System.out.println("Digite o " + (i + 1) + "° valor");
            lista[i] = sc.nextInt();

        }

        for (int i = lista.length - 1; i >= 0; i--) {
            System.out.println(lista[i]);
        }

    }

}
