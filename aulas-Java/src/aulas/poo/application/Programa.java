package aulas.poo.application;

import java.util.Locale;
import java.util.Scanner;
import aulas.poo.entities.Product;

public class Programa {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);

        Product product = new Product();
        System.out.print("Nome do produto: ");
        product.name = input.nextLine();

        System.out.print("Preço do produto: ");
        product.price = input.nextDouble();

        System.out.print("Quantidade no Estoque: ");
        product.quantity = input.nextInt();

        System.out.println("Estoque: " + product);

        System.out.println();

        System.out.print("Digite quantos itens quer adicionar no estoque: ");
        int quantity = input.nextInt();
        product.addProduct(quantity);

        System.out.println("Estoque atualizado: " + product);

        System.out.println();

        System.out.print("Quantos itens quer remover do estoque: ");
        int quantity2 = input.nextInt();
        product.removeProduct(quantity2);

        System.out.println("Estoque atualizado: " + product);
        input.close();
    }
}
