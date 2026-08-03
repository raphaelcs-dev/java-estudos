package Exercicios.entities;

public class Aluno {
    public String nome;
    public double notas;
    public double media;



    public double media(double soma){
        media = soma / 4;
        return media;
    }
    public double aprovacao(){

       if (media >= 5){
           System.out.println(nome.toUpperCase() + ":");
           System.out.println("Sua média: " + String.format("%.1f", media));
           System.out.println("Situação: " + "aprovado");
       }
       else {
           System.out.println(nome.toUpperCase() + ":");
           System.out.println("Sua média: " + String.format("%.1f", media));
           System.out.println("Situação: " + "Reprovado");
       }
       return media;
    }
}
