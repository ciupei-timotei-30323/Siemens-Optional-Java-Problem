package App.Service;

import App.Model.GeoLocation;
import App.Model.WeatherData;

/**
 * ISP: Display is its own focused interface — not bundled into WeatherService.
 * OCP: Could add HtmlWeatherDisplay, JsonWeatherDisplay without changing anything else.
 */
public interface WeatherDisplay {
    void show(GeoLocation location, WeatherData weather);
}