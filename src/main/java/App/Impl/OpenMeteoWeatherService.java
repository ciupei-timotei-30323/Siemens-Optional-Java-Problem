package App.Impl;

import App.Model.GeoLocation;
import App.Model.WeatherData;
import org.json.JSONObject;
import App.Service.WeatherService;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * SRP: Only responsible for fetching and parsing weather data from Open-Meteo.
 * LSP: Fully substitutable wherever WeatherService is expected.
 */
public class OpenMeteoWeatherService implements WeatherService {

    private static final String BASE_URL = "https://api.open-meteo.com/v1/forecast";
    private final HttpClient httpClient;

    public OpenMeteoWeatherService(HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    @Override
    public WeatherData getWeather(GeoLocation location) throws Exception {
        String url = String.format(
                BASE_URL +
                        "?latitude=%.4f&longitude=%.4f" +
                        "&current_weather=true" +
                        "&daily=temperature_2m_max,temperature_2m_min,precipitation_sum,weathercode" +
                        "&timezone=auto&forecast_days=1",
                location.getLatitude(), location.getLongitude()
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());

        JSONObject current = json.getJSONObject("current_weather");
        JSONObject daily   = json.getJSONObject("daily");

        return new WeatherData(
                (int) Math.round(current.getDouble("temperature")),
                (int) Math.round(daily.getJSONArray("temperature_2m_max").getDouble(0)),
                (int) Math.round(daily.getJSONArray("temperature_2m_min").getDouble(0)),
                daily.getJSONArray("precipitation_sum").getDouble(0),
                describeCode(current.getInt("weathercode"))
        );
    }

    // WMO weather interpretation codes → human label
    private String describeCode(int code) {
        if (code == 0)  return "Clear sky";
        if (code <= 2)  return "Partly cloudy";
        if (code == 3)  return "Overcast";
        if (code <= 49) return "Foggy";
        if (code <= 59) return "Drizzle";
        if (code <= 69) return "Rain";
        if (code <= 79) return "Snow";
        if (code <= 84) return "Rain showers";
        if (code <= 94) return "Thunderstorm";
        return "Severe storm";
    }
}