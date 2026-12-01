package src;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest;



public class Api {
    private final String SEARCH_URL =
            "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch=";

    private final HttpClient client = HttpClient.newHttpClient();

    public String sendSearchQuery(String rawQuery) throws Exception {
        String encodedQuery = URLEncoder.encode(rawQuery, StandardCharsets.UTF_8);
        String fullUrl = SEARCH_URL + encodedQuery;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(fullUrl))
                .header("User-Agent", "LETIWikiSearchJava/1.0 (student project)")
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Сервер вернул код ошибки: " + response.statusCode());
        }

        return response.body();
    }
}