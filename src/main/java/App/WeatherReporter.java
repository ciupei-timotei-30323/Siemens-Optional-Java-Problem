package App;

import App.Model.GeoLocation;
import App.Model.WeatherData;
import App.Service.GeocodingService;
import App.Service.NaturalLanguageService;
import App.Service.WeatherDisplay;
import App.Service.WeatherService;

/**
 * SRP: Only orchestrates the full weather report flow — nothing else.
 * DIP: Depends entirely on interfaces injected via constructor, never on concrete classes.
 *
 * This class doesn't know or care whether it's talking to Open-Meteo, Groq,
 * a mock, or anything else. That's the power of dependency injection.
 */
public class WeatherReporter {

    private final GeocodingService    geocodingService;
    private final WeatherService      weatherService;
    private final WeatherDisplay      display;

    public WeatherReporter(
            GeocodingService geocodingService,
            WeatherService weatherService,
            WeatherDisplay display) {

        this.geocodingService = geocodingService;
        this.weatherService   = weatherService;
        this.display          = display;
    }

    public void report(String cityName) throws Exception {
        System.out.println("[1/2] Resolving location for: " + cityName);
        GeoLocation location = geocodingService.geocode(cityName);

        System.out.println("[2/2] Fetching weather data...");
        WeatherData weather = weatherService.getWeather(location);

        display.show(location, weather);
    }
}