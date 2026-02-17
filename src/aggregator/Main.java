package aggregator;

import aggregator.client.HttpClientService;
import aggregator.service.AggregatorService;
import aggregator.model.Result;

import java.net.http.HttpClient;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        List<String> urls = List.of(
                "https://example.com",
                "https://google.com",
                "https://invalid.url"
        );

        HttpClientService clientService =
                new HttpClientService(HttpClient.newHttpClient());

        AggregatorService aggregator =
                new AggregatorService(3, clientService);

        Result result = aggregator.aggregate(urls);

        System.out.println(result);
    }
}
