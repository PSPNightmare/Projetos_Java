/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExerciciosJava_IF_else;

import javax.swing.JOptionPane;

import java.util.Scanner;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Inversor_de_Palavra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva uma palavra : ");
        String texto = sc.nextLine ();
        String  inverso = new StringBuilder(texto).reverse().toString();
        System.out.println("Ao contrário fica: " +inverso );
        
    }
}
