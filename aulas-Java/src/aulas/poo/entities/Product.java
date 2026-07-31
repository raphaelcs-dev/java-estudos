package aulas.poo.entities;

public class Product {
    public String name;
    public double price;
    public int quantity;

    public double totalValueInStock(){
        return price * quantity;
    }
    public void addProduct(int quantity){
        this.quantity += quantity;
    }
    public void removeProduct(int quantity){
        this.quantity -= quantity;
    }
    public String toString(){
        return name
                +", $"
                + String.format("%.2f", price) // Vai definir que será usado 2 casas decimais e mostrar o preço.
                +", "
                + quantity
                +" unitys, Total: $ "
                + String.format("%.2f",totalValueInStock());
    }
}
