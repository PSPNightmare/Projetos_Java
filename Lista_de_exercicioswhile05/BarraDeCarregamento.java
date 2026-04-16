package Lista_de_exercicioswhile05;

 
public class BarraDeCarregamento {
    public static void main(String[] args) throws InterruptedException {
        
        int progresso = 0;
        String barraVisual = "";
        
        System.out.println("Iniciando o download do jogo ...");
        
        while(progresso <= 100){
            
            //Thread.sleep(2000);
            
            System.out.print("\rCarregando: ["+barraVisual+"]"+progresso+"%");
            barraVisual = barraVisual + "∎";
            
           // System.out.println("Carregando "+progresso+" % ∎");
            progresso = progresso + 10;
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                //
            }
        }
        System.out.println("\nDownload concluído! Pronto para jogar.");
    }
}