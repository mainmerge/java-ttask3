package cache;

import java.lang.reflect.*;
import java.util.*;

public class CacheProxy {

    private final Object target;
    private final Map<String, Object> cache = new HashMap<>();

    public CacheProxy(Object target) {
        this.target = target;
    }

    public Object invoke(String methodName, Object... args) throws Exception {
        for (Method m : target.getClass().getDeclaredMethods()) {

            if (m.getName().equals(methodName)) {

                String key = methodName + Arrays.toString(args);

                if (m.isAnnotationPresent(CacheResult.class)) {
                    if (cache.containsKey(key)) {
                        System.out.println("From cache");
                        return cache.get(key);
                    }

                    Object result = m.invoke(target, args);
                    cache.put(key, result);
                    return result;
                }

                return m.invoke(target, args);
            }
        }
        throw new RuntimeException("Method not found");
    }
}

