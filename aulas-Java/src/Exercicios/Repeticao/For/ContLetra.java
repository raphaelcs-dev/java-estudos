package Exercicios.Repeticao.For;

import java.util.Scanner;

public class ContLetra {
    public static void main (String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma palavra: ");
        String palavra = sc.nextLine();

        int letras = 0;

        for (int i = 0 ; i < palavra.length() ; i++) {
            char letra = palavra.charAt(i);

            if (letra == 'a'){
                letras++;
            }
        }

        System.out.println("Quantidade de letra 'a' : " + letras);

    }
}
