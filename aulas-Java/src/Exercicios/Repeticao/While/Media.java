package Exercicios.Repeticao.While;
import java.util.Scanner;
public class Media {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        double num = sc.nextDouble();
        double soma = 0;
        double media = 0;
        int contador = 0;

        while (num != -1){
           soma += num;
           num = sc.nextDouble();
           contador += 1;
           media = soma / contador;

        }

        System.out.println("A media dos números é " + media);

    }
}
