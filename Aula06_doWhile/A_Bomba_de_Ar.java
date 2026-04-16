/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula06_doWhile;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class A_Bomba_de_Ar {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        int pneu = 100;
        int contador = 10;
        String resp;

        do {

            System.out.println("Seu pneu está murcho e você precisa encher ele, gostaria de encher? ( s/n )");
            resp = sc.nextLine();

//            while (!resp.equalsIgnoreCase("s") || !resp.equalsIgnoreCase("n")) {
//                System.out.println("sim ou não");
//                
//            }

            if (resp.equalsIgnoreCase("s")) {
                while (contador <= pneu) {
                    System.out.println("Você está enchendo o pneu.....");
                    Thread.sleep(1000);

                    contador += contador;

                    System.out.println("Quase lá !!!");

                }
            } else if (resp.equalsIgnoreCase("n")) {
                System.out.println(" então fica com o pneu furado");
                return;
            }else { 
                System.out.println("");
            }

        } while (contador == 100);

        System.out.println("Voçê encheu o pneu, eba!!!");

    }
}
