package Exercicios.funcoes;

import java.util.Scanner;

public class LerNum {
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int higher = max(a,b,c);
        showResult(higher);


        sc.close();

    }
    public static int max(int x, int y, int z){ // Declarando a função max

        int aux; // Variável local da função, só existe durante a execução da função

        if (x > y && x > z){
            aux = x;
        }
        else if (y > z){
            aux = y;
        }
        else {
            aux = z;
        }
        return aux;
    }

    public static void showResult(int value) { // Declarando função showResult
        System.out.println("Higher = " + value);
    }
}
