import java.util.*;
import java.util.function.Predicate;


class Product {
    private String name;
    private double price;
    private boolean inStock;


    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

  
    public double getPrice() {
        return price;
    }

    public boolean isInStock() {
        return inStock;
    }

   
    @Override
    public String toString() {
        return name + " ($" + price + ") - " + (inStock ? "In stock" : "Out of stock");
    }
}


public class Main {
    public static void main(String[] args) {

        
        List<Product> products = new ArrayList<>();

       
        products.add(new Product("Laptop", 999.99, true));
        products.add(new Product("Mouse", 25.50, true));
        products.add(new Product("Keyboard", 45.00, false));
        products.add(new Product("USB Cable", 10.00, true));
        products.add(new Product("Monitor", 150.00, true));

        
        Predicate<Product> isAffordable =
                p -> p.getPrice() < 50 && p.isInStock();

        
        products.removeIf(isAffordable.negate());

      
        products.forEach(System.out::println);
    }
}