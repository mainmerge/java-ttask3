package catalog;

import java.util.*;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();

    public void save(Product p) { products.add(p); }
    public List<Product> findAll() { return products; }
}

