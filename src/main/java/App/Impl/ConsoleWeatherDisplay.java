package App.Impl;

import App.Model.GeoLocation;
import App.Model.WeatherData;
import App.Service.WeatherDisplay;

public class ConsoleWeatherDisplay implements WeatherDisplay {

    @Override
    public void show(GeoLocation location, WeatherData weather) {
        System.out.println();
        System.out.println("==========================================");
        System.out.printf("  📍 %s%n", location.getDisplayName());
        System.out.printf("  🌡  Current : %d°C%n", weather.getCurrentTemp());
        System.out.printf("  🔼 High     : %d°C%n", weather.getMaxTemp());
        System.out.printf("  🔽 Low      : %d°C%n", weather.getMinTemp());
        System.out.printf("  💧 Rain     : %.1fmm%n", weather.getRain());
        System.out.printf("  ☁  Condition: %s%n", weather.getCondition());
        System.out.println("==========================================");
        System.out.println();
    }
}
