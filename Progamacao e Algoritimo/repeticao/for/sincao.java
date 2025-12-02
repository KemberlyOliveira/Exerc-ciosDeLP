package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class sincao {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int i, num, somaPares = 0;

        for ( i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número: ");
            num = ler.nextInt();

            if (num % 2 == 0) {
                somaPares += num;
            }
        }

        System.out.println("Soma dos números pares digitados: " + somaPares);

    }
}

