package Exercicios.repeticao.For;

import java.util.Scanner;

public class MultiAcumulada {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int resultado = 1;
        System.out.println("Digite 5 números, e esses cinco números serão multiplicados: ");

        for (int i = 1; i <= 5 ; i++) {
            System.out.println("Digite o número: ");
            num = sc.nextInt();
            resultado *= num;

        }
        System.out.println("O Resultado da multiplicação dos 5 números é igual a " + resultado);
        sc.close();
    }
}
