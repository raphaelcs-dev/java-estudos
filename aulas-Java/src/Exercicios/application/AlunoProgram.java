package Exercicios.application;

import java.util.Locale;
import java.util.Scanner;
import Exercicios.entities.Aluno;

public class AlunoProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        Aluno aluno = new Aluno();

        System.out.println("Digite o nome do aluno: ");
        aluno.nome = sc.nextLine();

        double soma = 0;
        int i = 1;
        aluno.notas = 0;

        System.out.println("Digite as notas do aluno:");

        while (i <= 4){
            aluno.notas = sc.nextDouble();
            soma += aluno.notas;
            i+= 1;
        }
        aluno.media(soma);
        aluno.aprovacao();
        sc.close();
    }
}
