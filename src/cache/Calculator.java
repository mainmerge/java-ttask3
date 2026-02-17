package cache;

public class Calculator {

    @CacheResult
    public int slowSquare(int x) {
        System.out.println("Calculating...");
        return x * x;
    }
}

