import java.util.ArrayList;
import java.util.List;

public class SuperMarket {
    List<Product> products;
    String name;

    public SuperMarket(String name, List<Product> products) {
        this.name = name;

        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    public void buyItem(Product product, int amount) {
        if (product.amount >= amount) {
            product.amount -= amount;
            System.out.println("You bought " + amount + " " + product.name + " for " + product.price * amount + " euro.");
        } else {
            System.err.println("You cannot buy " + amount + " " + product.name + ", we have only " + product.amount + " " + product.name + " in stock");
        }
    }

    public void restockItem(String productName, int amount) {
        for (Product product : this.products) {
            if (product.name.equalsIgnoreCase(productName)) {

                product.amount += amount;

                System.out.println(product.name + " restocked with " + amount);

                return;
            }
        }
        System.out.println(name + " does not sell " + productName);
    }

}
