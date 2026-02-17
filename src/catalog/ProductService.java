package catalog;

public class ProductService {

    private final ProductRepository repo;
    private final PriceStrategy strategy;

    public ProductService(ProductRepository repo, PriceStrategy strategy) {
        this.repo = repo;
        this.strategy = strategy;
    }

    public void add(String name, double price) {
        repo.save(new Product(name, strategy.apply(price)));
    }

    public void printAll() {
        repo.findAll().forEach(p ->
                System.out.println(p.name + " " + p.price));
    }
}

