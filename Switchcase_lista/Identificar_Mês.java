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
public class Identificar_Mês {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int resposta;
        do {
            System.out.println("===============================");
            System.out.println("                               ");
            System.out.println("           CALENDÁRIO          ");
            System.out.println("                               ");
            System.out.println("===============================");

            System.out.println("DIGITE UM NÚMERO DE 1 A 12 PARA EXIBIR O MÊS, DIGITE 0 PARA SAIR ");
            resposta = sc.nextInt();
            Thread.sleep (1000); 
            switch (resposta) {

                case 1:{
                    System.out.println("JANEIRO");
                    break;}
                case 2:{
                    System.out.println("FEVEREIRO");
                    break;}
                case 3:{
                    System.out.println("MARÇO");
                    break;}
                case 4:{
                    System.out.println("ABRIU");
                    break;}
                case 5:{
                    System.out.println("MAIO");
                    break;}
                case 6:{
                    System.out.println("JUNHO");
                    break;}
                case 7:{
                    System.out.println("JULHO");
                    break;}
                case 8:{
                    System.out.println("AGOSTO");
                    break;}
                case 9:{
                    System.out.println("SETEMBRO");
                    break;}
                case 10:{
                    System.out.println("OUTUBRO");
                    break;}
                case 11:{
                    System.out.println("NOVEMBRO");
                    break;}
                case 12:{
                    System.out.println("DESEMBRO");
                    break;}

                default:{
                    System.out.println("Exeistem apenas 12 mêses em um ano!!! ");
                    break;}
            }

        } while (resposta != 0);
        
        System.out.println("VOÇÊ ESCOLHEU SAIR ");
    }
}
