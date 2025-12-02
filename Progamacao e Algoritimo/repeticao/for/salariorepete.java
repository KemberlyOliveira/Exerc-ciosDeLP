package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class salariorepete {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int i, sal;
        double salv, soma=0, media=0;
         
        System.out.println("Digite a quantidade de salarios que quer inserir: ");
        sal = ler.nextInt();

        for ( i = 1; i <= sal; i++) {
            System.out.print("Digite o " + i + "º salario: ");
            salv = ler.nextDouble();

            soma += salv;
            media = soma / i;

        }
        System.out.printf("A média final dos salários é: %.2f\n", media);
    }
}
