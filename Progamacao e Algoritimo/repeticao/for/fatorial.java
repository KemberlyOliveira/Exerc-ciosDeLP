package com.exercicios.DoWhileFor;
import java.util.Scanner;

public class fatorial {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double n;

        System.out.println("DEigite o valor de N: ");
        n = ler.nextDouble();
        
        long fatorial = 1; // Usar long para evitar estouro com números maiores

        for (int i = 1; i <= n; i++) {
            fatorial = fatorial * i;
        }

        System.out.println("O fatorial de " + n + " é: " + fatorial);
    }
}
