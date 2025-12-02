package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class somaInfinita {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n, soma =0;

        while (true) {
            System.out.println("Digite um valor para o N: ");
            n = ler.nextInt();
            
            if (n == 0) {
                System.out.println("Programa finalizado.");
                ler.close();
                System.exit(0);
            } else {
                soma +=n;
                System.out.println("O valor final da conta sera: " + soma);
            }
        }
    }
}
