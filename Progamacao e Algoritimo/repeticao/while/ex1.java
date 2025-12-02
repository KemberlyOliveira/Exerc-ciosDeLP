import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int num, soma = 0;

        System.out.println(" digite um numero para somar ou zero para sair");
        num = ler.nextInt();

        while (num != 0) {
            soma += num; // soma os numeros
            System.out.println(" digite um numero para somar ou zero para sair");
            num = ler.nextInt();
        }
        System.out.println("A soma dos numeros foi: "+ soma);
    }
}
