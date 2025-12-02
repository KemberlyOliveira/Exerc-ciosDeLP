import java.util.Scanner;
public class lanchonet {
  

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        int opicao; 
        double soma = 0;           

        System.out.println("****************************************");
        System.out.println("Lanchoneti  da brabuleta");
        System.out.println("****************************************");
        System.out.println("Selecione uma opição do  menu abaixo");
        System.out.println("-----------------------------------------");
        System.out.println("1- X-Salada (R$ 15,00)");
        System.out.println("2- X-Baicon (R$ 18,00)");
        System.out.println("3- Refrigerante (R$ 6,00)");
        System.out.println("4- Suco (R$ 8,00)");
        System.out.println("****************************************");
        System.out.println("digite 0 para finalizar o pedido");
        opicao = ler.nextInt();

        
        while(opicao != 0){
            
            
            switch (opicao) {
                case 1:
                soma += 15.00;
                case 2:
                soma += 18.00;
                case 3:
                soma += 6.00;
                case 4:
                soma += 8.00;
            }
            System.out.println("digite o numero da opição");
            opicao = ler.nextInt(); 
        }
        System.out.println(" valor final:"+ soma);
        
    }
}