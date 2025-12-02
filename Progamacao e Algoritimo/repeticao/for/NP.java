package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class NP {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double N, P, resul;

        while (true) {
            System.out.println("Digite um valor para o N: ");
            N = ler.nextDouble();
            System.out.println("Digite um valor para o P (expoente): ");
            P = ler.nextDouble();

            if (N == 0) {
                System.out.println("Programa finalizado.");
                ler.close();
                System.exit(0);
            } else {
                resul = Math.pow(N, P);
                System.out.println("O valor final da conta sera: " + resul);
            }
        }

    }
}
