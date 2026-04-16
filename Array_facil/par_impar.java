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
public class par_impar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contadorpar = 0;
        int contadorimp = 0;
        System.out.println("Digite a quantidade de valores dentro da lista");
        int quant = sc.nextInt();

        int[] lista = new int[quant];

        for (int i = 0; i < quant; i++) {

            System.out.println("Digite o " + (i + 1) + "° valor");
            lista[i] = sc.nextInt();

        }

        for (int lista2 : lista) {

            if (lista2 % 2 == 0) { // o % é utilizao para pegar o resto da divisão
                contadorpar++;

            } else {
                contadorimp ++;
            }

        }

        System.out.println("Tem " + contadorpar + " numeros pares ");
        System.out.println("Tem " + contadorimp + " numeros impares ");
    }
}
