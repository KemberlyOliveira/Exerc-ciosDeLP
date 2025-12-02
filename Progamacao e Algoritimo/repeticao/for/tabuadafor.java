package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class tabuadafor {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n, i, tab;

        System.out.println("Digite um numero: ");
        n = ler.nextInt();

        for (i=1; i <= 10; i++){
            tab = i * n;
            System.out.println(n + " x " + i + " = " + tab);
        }
    }
}
