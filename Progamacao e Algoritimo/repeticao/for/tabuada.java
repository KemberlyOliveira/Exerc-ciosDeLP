package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n, i;

        while (true) {
            System.out.println("Qual tabuada entre 2 e 10 deseja visualizar? ");
            System.out.println("Caso digitar 0 o programa sera finalizado.");
            n = ler.nextInt();

            if (n == 0) {
                System.out.println("Programa finalizado.");
                ler.close();
                System.exit(0);
            }

            if (n >= 2 && n <= 10) {
                for (i = 1; i <= 10; i++) {
                    System.out.println(n + " x " + i + " = " + (n * i));
                }
            } else {
                System.out.println("Número inválido.");
            }
        }

    }

}
