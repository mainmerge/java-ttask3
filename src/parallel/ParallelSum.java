package parallel;

import java.util.*;
import java.util.concurrent.*;

public class ParallelSum {

    public static void main(String[] args) throws Exception {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12);

        int N = 3; // количество частей (потоков)

        ExecutorService executor = Executors.newFixedThreadPool(N);

        List<Future<Integer>> futures = new ArrayList<>();

        int chunkSize = (int) Math.ceil(numbers.size() / (double) N);

        for (int i = 0; i < N; i++) {
            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, numbers.size());

            if (start >= end) break;

            List<Integer> part = numbers.subList(start, end);

            Callable<Integer> task = () -> {
                int sum = 0;
                for (int num : part) {
                    sum += num;
                }
                System.out.println(Thread.currentThread().getName() + " sum = " + sum);
                return sum;
            };

            futures.add(executor.submit(task));
        }

        int totalSum = 0;
        for (Future<Integer> future : futures) {
            totalSum += future.get(); // ждём результат каждого потока
        }

        executor.shutdown();

        System.out.println("Total sum = " + totalSum);
    }
}
