package aulas.repeticao.While;
import java.util.Scanner;
public class While {
    public static void main(String[] args) {
        int soma = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int n1 = sc.nextInt();

        while (n1 != 0){
            soma += n1;
            n1 = sc.nextInt();
        }

        System.out.println("A soma de todos os números é de " + soma);
    }
}
