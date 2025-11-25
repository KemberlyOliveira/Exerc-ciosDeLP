import java.util.Scanner;

public class dwscobtoProTipoCliente {
   public static void main(String[] args) {

    Scanner ler = new Scanner(System.in);
    double compra;
    int tipoCliente;

    System.out.println("Me de o valor de sua compra");
    compra= ler.nextDouble();

    System.out.println("Me fale seu tipo de  cliente para aplocarmos um desconto");
    System.out.println("1-Cliente Comum");
    System.out.println("2-Cliente Vip");
    System.out.println("3-Funcionario");
    tipoCliente = ler.nextInt();

    switch(tipoCliente){
        case 1:
        compra= compra-(compra * 0.05) ;
        System.out.println("O seu desconto sera de 5%");
        System.out.println("O preco com desconto é:"+ compra);
        break;
        case 2:
        compra= compra-(compra * 0.1) ;
        System.out.println("O seu desconto sera de 10%");
        System.out.println("O preco com desconto é:"+ compra);
        break;
        case 3:
        compra= compra-(compra * 0.2) ;
        System.out.println("O seu desconto sera de 20%");
        System.out.println("O preco com desconto é:"+ compra);
        break;
        default:
        System.out.println("Erro!!!!!!!!!!");
     }
    } 
}
