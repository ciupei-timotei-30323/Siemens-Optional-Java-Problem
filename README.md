# Weather Console App

A Java console application that fetches real-time weather data and displays it in a user-friendly format.

## How It Works

1. User enters a city name
2. **Open-Meteo Geocoding API** resolves it to coordinates
3. **Open-Meteo Forecast API** fetches current weather data

```
Enter city name: Cluj-Napoca

[1/2] Resolving location...
[2/2] Fetching weather data...

==========================================
  📍 Cluj-Napoca, Romania
  🌡  Current : 9°C
  🔼 High     : 13°C
  🔽 Low      : 5°C
  💧 Rain     : 3.2mm
  ☁  Condition: Overcast
==========================================
```

## Project Structure

```
src/
 ├── model/         GeoLocation.java        — Location data model
 │                  WeatherData.java        — Weather data model
 ├── service/       GeocodingService.java   — Geocoding interface
 │                  WeatherService.java     — Weather fetching interface
 │                  WeatherDisplay.java     — Output interface
 ├── impl/          OpenMeteoGeocodingService.java
 │                  OpenMeteoWeatherService.java
 │                  ConsoleWeatherDisplay.java
 ├── WeatherReporter.java    — Orchestrates the full flow
 └── Main.java               — Entry point, wires dependencies
```

## Setup

**1. Dependency** — add to `pom.xml`:
```xml
<dependency>
    <groupId>org.json</groupId>
    <artifactId>json</artifactId>
    <version>20231013</version>
</dependency>
```

**2. Run** `Main.java`

## APIs Used

| API | Purpose | Cost |
|-----|---------|------|
| [Open-Meteo Geocoding](https://open-meteo.com) | City → coordinates | Free, no key |
| [Open-Meteo Forecast](https://open-meteo.com) | Weather data | Free, no key |

## Design

Built with OOP and SOLID principles. Each provider (Open-Meteo) implements a dedicated interface, making them easy to swap without changing any other class. `Main.java` is the only file that references concrete implementations — all other classes depend on abstractions.