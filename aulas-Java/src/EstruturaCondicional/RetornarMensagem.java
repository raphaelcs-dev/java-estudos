package EstruturaCondicional;
import  java.util.Scanner;

public class RetornarMensagem {
    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);
        System.out.println("Que horas são?");
        int horas = ler.nextInt();

        if (horas<12){
            System.out.println("Bom dia!!");
        }
        else
            if (horas > 12 && horas < 18) {
                System.out.println("Boa tarde");
            }
            else{
                System.out.println("Boa noite!!");
                }
        }
    }

