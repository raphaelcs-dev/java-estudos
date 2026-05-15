package Exercicios.repeticao.While;

import java.util.Scanner;
import java.util.Locale;

public class NumMaior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);


        System.out.println("Digite um numero: ");
        double num = sc.nextDouble();
        double maior = 0;

        while (num != 0){
            if (num > maior){
                maior = num;
            }
            num = sc.nextDouble();
        }
        System.out.println("O maior número digitado foi " + maior);
    }
}
