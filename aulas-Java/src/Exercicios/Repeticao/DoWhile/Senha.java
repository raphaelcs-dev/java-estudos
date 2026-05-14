package Exercicios.Repeticao.DoWhile;

import java.util.Scanner;

public class Senha {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Crie uma senha: ");
        String senha = sc.nextLine();
        String senhaDigitada;

        int tentativas = 0;

        do {
            System.out.println("Digite seu senha: ");
            senhaDigitada = sc.nextLine();

            tentativas++;

            if (!senhaDigitada.equals(senha)) {
                System.out.println("Senha incorreta");
            }  else {
                System.out.println("Senha Valida!");

            }
        } while (!senhaDigitada.equals(senha) && tentativas < 3);

        if (tentativas >= 3 && !senhaDigitada.equals(senha)) {
            System.out.println("Voce tentou mais de 3 vezes, tente novamente mais tarde!");
        }

        sc.close();


    }

}
