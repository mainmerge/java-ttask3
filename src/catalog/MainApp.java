package catalog;

public class MainApp {
    public static void main(String[] args) {

        ProductRepository repo = new ProductRepository();
        PriceStrategy strategy = new DiscountStrategy();

        ProductService service = new ProductService(repo, strategy);

        service.add("Phone", 1000);
        service.add("Laptop", 2000);

        service.printAll();
    }
}

