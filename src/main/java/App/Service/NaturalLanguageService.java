package App.Service;



import App.Model.GeoLocation;
import App.Model.WeatherData;

/**
 * DIP: The reporter depends on this interface, not on Groq specifically.
 * OCP: Swap Groq for Gemini or a template engine with a new impl — zero other changes.
 */
public interface NaturalLanguageService {
    String generateSummary(GeoLocation location, WeatherData weather) throws Exception;
}
