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
public class Maior_valor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;

        System.out.println("Digite a quantidade de valores dentro da lista");
        int quant = sc.nextInt();

        int[] lista = new int[quant];

        for (int i = 0; i < quant; i++) {

            System.out.println("Digite o " + (i + 1) + "° valor");
            lista[i] = sc.nextInt();

        }

        for (int lista2 : lista) {

            if (lista2 > contador) {
                contador += lista2;
            }
            System.out.println(lista2);
        }

        System.out.println("O maior número desta lista é :" + contador);

    }
}
