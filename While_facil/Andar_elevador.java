/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package While_facil;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Andar_elevador {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;

        System.out.println("Você se encontra no terrreo, você deseja subir? (sim/não)");
        String resposta = sc.nextLine();

        while (!resposta.equalsIgnoreCase("sim")) {

            System.out.println("Então ta bom");
            return;
        }

        System.out.println("Você deseja subir para qual andar? ");
        int n = sc.nextInt();
        sc.nextLine(); // corrige a duplicação da mesma mensagem

            soma += n;
            
        while (soma < 11) {
            System.out.println("Você subiu para o " + soma + "° andares, deseja subir mais ?");
            resposta = sc.nextLine();
            
            
            if (resposta.equalsIgnoreCase("sim")) {

                System.out.println("quantos andares você deseja subir mais? (max.10) ");
                n = sc.nextInt();
                sc.nextLine();

               soma += n;
               
            } else if (resposta.equalsIgnoreCase("nao")) {
                System.out.println(" Você parou! ");
                return;

            }

        }
        System.out.println("Você chegou na terraço, este predio tem apenas 10");

    }
}
