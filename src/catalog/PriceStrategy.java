package catalog;

public interface PriceStrategy {
    double apply(double price);
}

class DiscountStrategy implements PriceStrategy {
    public double apply(double price) {
        return price * 0.9;
    }
}

