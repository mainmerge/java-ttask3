package aggregator.client;

import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.logging.Logger;

public class HttpClientService {

    private final HttpClient client;
    private static final Logger log = Logger.getLogger(HttpClientService.class.getName());

    public HttpClientService(HttpClient client) {
        this.client = client;
    }

    public int getStatus(String url) throws Exception {

        log.info("Start request: " + url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        HttpResponse<Void> response =
                client.send(request, HttpResponse.BodyHandlers.discarding());

        log.info("Finished: " + url + " status=" + response.statusCode());

        return response.statusCode();
    }
}
