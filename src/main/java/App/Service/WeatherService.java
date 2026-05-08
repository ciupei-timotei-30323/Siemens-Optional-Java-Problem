package App.Service;

import App.Model.GeoLocation;
import App.Model.WeatherData;

/**
 * DIP: Depend on this abstraction, not on Open-Meteo directly.
 * OCP: Can add a WeatherApiService, OpenWeatherMapService, etc. without touching consumers.
 */
public interface WeatherService {
    WeatherData getWeather(GeoLocation location) throws Exception;
}
