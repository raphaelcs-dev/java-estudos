package Exercicios.Repeticao.DoWhile;
import java.util.Scanner;

public class Soma {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        double num;
        double soma = 0;
        do {
            System.out.println("Digite um numero: ");
            num = sc.nextDouble();
            soma += num;

        } while (num != 0);

        System.out.println("A soma de todos os números digitados: " + soma);

        sc.close();

    }

}
