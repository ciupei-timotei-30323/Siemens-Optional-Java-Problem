package App.Model;

/**
 * Immutable model representing a weather snapshot for a location.
 * SRP: only holds weather data, no logic.
 */
public class WeatherData {
    private final int currentTemp;
    private final int maxTemp;
    private final int minTemp;
    private final double rain;
    private final String condition;

    public WeatherData(int currentTemp, int maxTemp, int minTemp, double rain, String condition) {
        this.currentTemp = currentTemp;
        this.maxTemp     = maxTemp;
        this.minTemp     = minTemp;
        this.rain        = rain;
        this.condition   = condition;
    }

    public int    getCurrentTemp() { return currentTemp; }
    public int    getMaxTemp()     { return maxTemp; }
    public int    getMinTemp()     { return minTemp; }
    public double getRain()        { return rain; }
    public String getCondition()   { return condition; }
}