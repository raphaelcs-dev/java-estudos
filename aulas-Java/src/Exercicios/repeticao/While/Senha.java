package Exercicios.repeticao.While;
import java.util.Scanner;
public class Senha {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a senha: ");
        String senha = sc.nextLine();

        while (!senha.equals("1234")){ /* O != não serve para Strings, então utilizamos
        o metodo .equals(), para comparar o valor de Strings */

            System.out.println("Acesso negado, digite novamente: ");
            senha = sc.nextLine();
        }
        System.out.println("Acesso permitido");

    }
}
