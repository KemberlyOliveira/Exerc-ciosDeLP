package com.exercicios.DoWhileFor;

import java.util.Scanner;

public class ZeroaCem {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        int n=0, i;
        
        for(i=0; i<=100; i++){
            if(i % 2 != 0){
                n+=i;
            }
        }
        System.out.println("O resultado da soma dos numeros impares de 0 a 100 é: " + n);

    }
}
