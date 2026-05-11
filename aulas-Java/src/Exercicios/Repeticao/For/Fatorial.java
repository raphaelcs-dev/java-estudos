package Exercicios.Repeticao.For;

import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero para calculamos o fatorial dele: ");

        int num = input.nextInt();
        int fatorial = 1;

        for (int i = num; i >= 1 ; i--){
            fatorial *= i;
            if (i > 1) {
                System.out.print(i + " x ");
            } else {
                System.out.print(i);
            }
        }

        System.out.println(" = " + fatorial);


    }
}
