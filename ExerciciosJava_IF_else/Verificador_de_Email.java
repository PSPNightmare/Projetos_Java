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
public class Verificador_de_Email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite seu email : ");
        String  email = sc.nextLine();
        
       if  (email.contains("@") || email.contains(".com")){
           
           System.out.println("Email verificado");
       } else {
           System.out.println("Tente novamente");
       }
        
        
    }
}
