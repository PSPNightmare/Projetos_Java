/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package while_aula;
//temos um personagem de um jogo que tem 5 poçoes de vida
//enquanto (while) o numero de poçoes for maoir que 0, o personagem pode se curar, quando chegar a 0 a repetição a 0 o personagem nao tera mais vida
/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class PersonagemCura {
    public static void main(String[] args) {
        //1 - inicializar o numero de porçoes de vida 
        
        int pocoesdevida= 5;

       
        System.out.println("O personagem tem" +pocoesdevida+ " poçoes de vida");
        
        
        while(pocoesdevida > 0){
            
            System.out.println("Você está utilizando uma poção para se curar");
            
            pocoesdevida --;
            
            System.out.println("Voce tem " +pocoesdevida+ "poções de vida restante");
            System.out.println("-------------------------------------------");
        }
        
        System.out.println("Suas poções acabaram!!!");
        
        
        
  
        
    }
}
