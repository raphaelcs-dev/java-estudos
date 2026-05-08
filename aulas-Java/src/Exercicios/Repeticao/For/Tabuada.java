package Exercicios.Repeticao.For;
import java.util.Scanner;
public class Tabuada {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número para saber a tabuada: ");
        int num = sc.nextInt();
        int valor = 0;

        for (int i = 1; i <= 10; i++){
           valor = num * i;
           System.out.println(num + " x " + i + " = " + valor);
        }

        sc.close();
    }
}
