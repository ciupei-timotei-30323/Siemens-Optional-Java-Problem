package App.Service;

import App.Model.GeoLocation;

/**
 * DIP: High-level modules depend on this abstraction, not on a specific geocoding provider.
 * OCP: Swap OpenMeteo for Google Maps by creating a new impl — no existing code changes.
 */
public interface GeocodingService {
    GeoLocation geocode(String cityName) throws Exception;
}