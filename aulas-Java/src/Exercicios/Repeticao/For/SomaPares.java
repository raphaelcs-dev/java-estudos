package Exercicios.Repeticao.For;

public class SomaPares {
    public static void main(String[] args){

        int soma = 0;

        for (int i = 2; i <= 100 ; i+=2){
            soma = soma + i;
        }
        System.out.println("A soma de todos os números pares do 2 até o 100 é igual a " + soma );

    }
}
