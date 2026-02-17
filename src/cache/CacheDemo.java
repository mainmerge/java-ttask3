package cache;

public class CacheDemo {
    public static void main(String[] args) throws Exception {
        Calculator calc = new Calculator();
        CacheProxy proxy = new CacheProxy(calc);

        System.out.println(proxy.invoke("slowSquare", 5));
        System.out.println(proxy.invoke("slowSquare", 5)); // из кеша
    }
}

