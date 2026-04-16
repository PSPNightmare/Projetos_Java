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
public class Desconto_dia_mulher {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Escolha seu genêro\n 1) Masculino\n 2) Feminino\n 3 ) Outros ");
        int sexo = sc.nextInt();

        System.out.println("Agora digite o valor da compra: ");
        double valor = sc.nextDouble();
        double descontoF =  valor * ((double) 13 / 100);
        double descontoM =  valor * ((double) 5 / 100);
        double descontoE =  valor * ((double) 5/100);

        if (sexo == 1) {

            System.out.println("Estamos com um desconto hoje de 5% para clientes gerais, aproveite 😁 ");

            System.out.println("o desconto que seu produto receberá é de : " + descontoM);

        } else if (sexo == 2) {

            System.out.println("Hoje estamos com um desconto especial de 13% de desconto por conta do dia da mulher 💕");     

            System.out.println("o desconto que seu produto receberá é de :" + descontoF);

        } else if (sexo == 3) {
            System.out.println("Estamos com desconto hoje de 5% para clientes gerais, aproveite 😁");

            System.out.println("o desconto que seu produto receberá é de : " +descontoE);
                  
        }else {
            System.out.println("Faça de novo 😒😒 ");
        }
            
        }
}
