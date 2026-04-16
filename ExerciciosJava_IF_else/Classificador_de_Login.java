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
public class Classificador_de_Login {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o login: ");
        String login = sc.nextLine();

        if (login.length() >= 6 && !login.contains(" ")) {
            System.out.println("Login válido");
        } else {
            System.out.println("Login inválido");
        }

    }
}
