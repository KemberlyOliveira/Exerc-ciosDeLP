import java.util.Scanner;
public class sincao {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int somaPares = 0,i,num;

        for (i = 0; i <= 4; i++) {

            System.out.println("Digite o " + (i+1) + "º número: ");
            num = ler.nextInt();
            
            if (num % 2 == 0) {
                somaPares = somaPares + num;
            }
        }
    }
}
