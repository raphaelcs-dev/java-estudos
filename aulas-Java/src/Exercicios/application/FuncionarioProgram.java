package Exercicios.application;

import java.util.Locale;
import java.util.Scanner;
import Exercicios.entities.Funcionario;

public class FuncionarioProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        Funcionario funcionario = new Funcionario();

        System.out.print("Nome do funcionario: ");
        funcionario.nome = sc.nextLine();
        System.out.print("Salario Bruto:");
        funcionario.salarioBruto = sc.nextDouble();
        System.out.print("Imposto: ");
        funcionario.imposto = sc.nextDouble();

        System.out.println();

        System.out.println("Informações: " + funcionario);

        System.out.print("Digite a porcentagem de acréscimo salarial: ");
        double porcentagem = sc.nextDouble();
        funcionario.salarioAcrescentado(porcentagem);



        System.out.println("Informações atualizadas: " + funcionario);


        sc.close();
    }
}
