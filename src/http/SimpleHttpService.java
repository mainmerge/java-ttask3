package http;

import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.util.logging.Logger;

public class SimpleHttpService {

    private final HttpClient client;
    private static final Logger log = Logger.getLogger(SimpleHttpService.class.getName());

    public SimpleHttpService(HttpClient client) {
        this.client = client;
    }

    public String get(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        log.info("HTTP status: " + response.statusCode());

        return response.body();
    }
}

