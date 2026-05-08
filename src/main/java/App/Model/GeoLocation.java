package App.Model;

/**
 * Immutable model representing a resolved geographic location.
 * SRP: only holds location data, no logic.
 */
public class GeoLocation {
    private final String city;
    private final String country;
    private final double latitude;
    private final double longitude;

    public GeoLocation(String city, String country, double latitude, double longitude) {
        this.city      = city;
        this.country   = country;
        this.latitude  = latitude;
        this.longitude = longitude;
    }

    public String getCity()        { return city; }
    public String getCountry()     { return country; }
    public double getLatitude()    { return latitude; }
    public double getLongitude()   { return longitude; }
    public String getDisplayName() { return city + ", " + country; }
}