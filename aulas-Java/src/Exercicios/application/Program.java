package Exercicios.application;

import java.util.Locale;
import java.util.Scanner;
import Exercicios.entities.Retangulo;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        Retangulo retangulo = new Retangulo();

        System.out.print("Digite o comprimento do retangulo: ");
        retangulo.width = sc.nextDouble();

        System.out.print("Digite a altura do retangulo: ");
        retangulo.height = sc.nextDouble();

        System.out.println("Area do retangulo: " + retangulo.area());
        System.out.println("Perimetro do retangulo: " + retangulo.perimetro());
        System.out.println("Diagonal do retangulo: " + retangulo.diagonal());

        sc.close();

    }
}
