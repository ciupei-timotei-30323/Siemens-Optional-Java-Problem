package App.Impl;

import App.Model.GeoLocation;
import org.json.JSONArray;
import org.json.JSONObject;
import App.Service.GeocodingService;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class OpenMeteoGeocodingService implements GeocodingService {

    private static final String BASE_URL = "https://geocoding-api.open-meteo.com/v1/search";
    private final HttpClient httpClient;

    public OpenMeteoGeocodingService(HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    @Override
    public GeoLocation geocode(String cityName) throws Exception {
        String url = BASE_URL + "?name=" + cityName.replace(" ", "+") + "&count=1";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        JSONArray results = json.optJSONArray("results");

        if (results == null || results.isEmpty())
            throw new RuntimeException("City not found: \"" + cityName + "\"");

        JSONObject loc = results.getJSONObject(0);
        return new GeoLocation(
                loc.getString("name"),
                loc.optString("country", "Unknown"),
                loc.getDouble("latitude"),
                loc.getDouble("longitude")
        );
    }
}