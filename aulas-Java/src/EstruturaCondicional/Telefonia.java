package EstruturaCondicional;
import java.util.Scanner;
import java.util.Locale;

public class Telefonia {
    public static void main(String[]args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Cobramos R$ 50,00 no plano de telefone para 100 minutos de chamada," + " mas se passar disso cobramos R$ 2,00 por cada minuto passado.");
        System.out.println("Digite quanto tempo você passou no telefone esse mês: ");
        int minutos = sc.nextInt();
        double conta = 50.0;
        if(minutos > 100) {
            conta = conta + (minutos - 100) * 2;
        }

        System.out.printf("O valor total da conta deu: R$ %.2f%n",conta);
    }
}
