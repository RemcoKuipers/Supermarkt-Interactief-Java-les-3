import java.util.Scanner;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;


void main() {
    Product bread = new Product("Bread", 4, 1.0);
    Product cheese = new Product("Cheese", 4, 3.0);
    Product fruit = new Product("Fruit", 4, 2.0);
    Product toiletPaper = new Product("Toilet paper", 4, 2.5);
    Product wine = new Product("Wine", 4, 6.50);
    Product wodka = new Product("Wodka", 4, 10.95);
    Product whiskey = new Product("whiskey", 4, 12.95);
    Product beer = new Product("Beer", 4, 0.65);
    Product pizzaMargarita = new Product("Pizza margarita", 4, 3.95);
    Product pizzaBolognese = new Product("Pizza bolognese", 4, 4.65);
    Product pizzaTuna = new Product("Pizza tuna", 4, 4.95);
    Product pizzaMozzarella = new Product("Pizza mozzarella", 4, 3.50);
    Customer customer = new Customer("Customer");
    Scanner scanner = new Scanner(System.in);

    List<Product> productsHalbertEijn = new ArrayList<>(
            List.of(bread, cheese, fruit, toiletPaper));

    List<Product> productsDumbo = new ArrayList<>(
            List.of(wine, wodka, whiskey, beer)
    );

    List<Product> productsCaldi = new ArrayList<>(
            List.of(pizzaMargarita, pizzaBolognese, pizzaTuna, pizzaMozzarella)
    );

    SuperMarket HalbertEijn = new SuperMarket("Halbert Eijn", productsHalbertEijn);

    SuperMarket dumbo = new SuperMarket("Dumbo", productsDumbo);

    SuperMarket Caldi = new SuperMarket("Caldi", productsCaldi);


    HashMap<String, SuperMarket> superMarkets = new HashMap<>();
    superMarkets.put("halbert eijn", HalbertEijn);
    superMarkets.put("dumbo", dumbo);
    superMarkets.put("caldi", Caldi);

    while (true) {
        System.out.println("\nWhat do you want to do?");
        System.out.println("1 - Pick a supermarket");
        System.out.println("2 - buy a product");
        System.out.println("3 - restock a product");
        System.out.println("4 - exit");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Which supermarket do you want to go?");
                System.out.println("Pick one of the following:");
                System.out.println("- Halbert Eijn");
                System.out.println("- Dumbo");
                System.out.println("- Caldi");

                String superMarketChoice = scanner.nextLine().toLowerCase();

                SuperMarket chosenSuperMarket = superMarkets.get(superMarketChoice);

                customer.goToSupermarket(chosenSuperMarket);
                break;

            case 2:
                if (customer.superMarket == null) {
                    System.out.println("Pick a supermarket first.");
                    break;
                }
                System.out.println("Which product do you want to buy from " + customer.superMarket.name + "?");
                String productName = scanner.nextLine();
                System.out.println("How many do you want to buy?");
                int amount = scanner.nextInt();
                scanner.nextLine();
                customer.buyItem(productName, amount);
                break;

            case 3:
                System.out.println("Which supermarket do you want to restock?");
                System.out.println("Pick one of the following:");
                System.out.println("- Halber Eijn");
                System.out.println("- Dumbo");
                System.out.println("- Caldi");

                superMarketChoice = scanner.nextLine().toLowerCase();

                SuperMarket restockSuperMarket = superMarkets.get(superMarketChoice);
                System.out.println("Which product do you want to restock in " + restockSuperMarket.name + "?");

                String restockProducts = scanner.nextLine();

                System.out.println("How many do you want to add?");

                int restockAmount = scanner.nextInt();
                scanner.nextLine();

                restockSuperMarket.restockItem(restockProducts, restockAmount);
                break;

            case 4:
                System.out.println("See you next time!");
                return;

            default:
                System.out.println("Invalid input.");
                break;
        }
    }
}

