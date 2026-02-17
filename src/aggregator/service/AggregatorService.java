package aggregator.service;

import aggregator.client.HttpClientService;
import aggregator.model.Result;

import java.util.*;
import java.util.concurrent.*;
import java.util.logging.Logger;

public class AggregatorService {

    private final ExecutorService executor;
    private final HttpClientService httpService;
    private static final Logger log = Logger.getLogger(AggregatorService.class.getName());

    public AggregatorService(int threads, HttpClientService httpService) {
        this.executor = Executors.newFixedThreadPool(threads);
        this.httpService = httpService;
    }

    public Result aggregate(List<String> urls) throws Exception {

        Result result = new Result();
        List<Future<?>> futures = new ArrayList<>();

        for (String url : urls) {

            Callable<Void> task = () -> {
                long start = System.currentTimeMillis();

                try {
                    int status = httpService.getStatus(url);

                    long time = System.currentTimeMillis() - start;

                    if (status == 200) result.addSuccess(time);
                    else result.addError(time);

                } catch (Exception e) {
                    log.warning("Error: " + url);
                    long time = System.currentTimeMillis() - start;
                    result.addError(time);
                }

                return null;
            };

            futures.add(executor.submit(task));
        }

        for (Future<?> f : futures) {
            f.get();
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        return result;
    }
}
