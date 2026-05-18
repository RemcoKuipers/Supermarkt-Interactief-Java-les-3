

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
    superMarkets.put("HalbertEijn", HalbertEijn);
    superMarkets.put("Dumbo", dumbo);
    superMarkets.put("Caldi", Caldi);

    String name = IO.readln("Which product do you want to buy?");
    int amount = Integer.parseInt(IO.readln("How many do you want to buy?"));


    customer.buyItem(name, amount);
    customer.goToSupermarket(superMarket);
    customer.buyItem(name, amount);

//        Dit kan ook
    customer.buyItem("cheese", 2);

//        Deze moeten foutmeldingen geven
    customer.buyItem("fruit", 200);
    customer.buyItem("beer", 24);
}
