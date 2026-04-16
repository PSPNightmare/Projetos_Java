/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Switchcase_lista;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Sistema_de_Notas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===========================");
        System.out.println("          CAGATROM         ");
        System.out.println("===========================");

        System.out.println("DIGITE SUA NOTA: ");
        char resp = sc.next().toLowerCase().charAt(0);

        switch (resp) {

            case 'A':
                System.out.println(" Excelente! Você está aprovado com distinção!");
                break;
            case 'B':
                System.out.println("Muito bom! Você está aprovado");
                break;
            case 'C':
                System.out.println("Bom. Você está aprovado");
                break;
            case 'D':
                System.out.println("Regular. Você está aprovado, mas precisa melhorar");
                break;
            case 'F':
                System.out.println("Reprovado. Estude mais da próxima vez.");
                break;

            default:
                System.out.println("Nota inválida! Digite apenas A, B, C, D ou F.");
                break;
        }

        if (resp != 'f') {

            System.out.println("Voçê já fez a recuperação?(S ou N) ");
            resp = sc.next().toLowerCase().charAt(0);
            if (resp == 's') {
                System.out.println("Então vamos recalcular sua nota e entraremos em contato");
                return;
            } else if (resp == 'n') {
                System.out.println("Então voçê foi reprovado mesmo");
                return;
            }

        }

    }
}
