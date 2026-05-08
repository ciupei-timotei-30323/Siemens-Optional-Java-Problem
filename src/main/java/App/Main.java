package App;

import App.Impl.ConsoleWeatherDisplay;
import App.Impl.OpenMeteoGeocodingService;
import App.Impl.OpenMeteoWeatherService;

import java.net.http.HttpClient;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        // --- Shared HTTP client (one instance, reused across services) ---
        HttpClient httpClient = HttpClient.newHttpClient();

        // --- Wire up dependencies ---
        WeatherReporter reporter = new WeatherReporter(
                new OpenMeteoGeocodingService(httpClient),
                new OpenMeteoWeatherService(httpClient),
                new ConsoleWeatherDisplay()
        );

        // --- Run ---
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter city name: ");
        String city = scanner.nextLine().trim();

        reporter.report(city);
    }
}