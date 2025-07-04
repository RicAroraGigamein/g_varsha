// Problem Statement:
// You are building a Weather Monitoring System for multiple cities. Your application needs to:

// Fetch real-time weather data (temperature and humidity) for each city simultaneously.

// Filter out cities where the temperature is above 25°C.

// Sort the filtered data based on temperature (highest to lowest).

// Calculate the average humidity from the readings.

// Display all results to the console.



import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

// Scenario: Real-Time Weather Data Processor
class WeatherReading {
    String city;
    double temperature;
    int humidity;

    public WeatherReading(String city, double temperature, int humidity) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    public String getCity() { return city; }
    public double getTemperature() { return temperature; }
    public int getHumidity() { return humidity; }

    public String toString() {
        return city + ": Temp = " + temperature + "°C, Humidity = " + humidity + "%";
    }
}

public class WeatherDataProcessor {
    public static void main(String[] args) throws Exception {
        // Step 1: Define cties to monitor
        List<String> cities = Arrays.asList("Delhi", "Mumbai", "Chennai", "Kolkata", "Bangalore");

        // Step 2: Set up a thread pool
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Step 3: Submit concurrent tasks to fetch weather data
        List<Future<WeatherReading>> futures = cities.stream()
            .map(city -> executor.submit(() -> fetchWeatherData(city)))
            .collect(Collectors.toList());

        // Step 4: Collect results
        List<WeatherReading> readings = futures.stream()
            .map(f -> {
                try {
                    return f.get();
                } catch (Exception e) {
                    return new WeatherReading("Unknown", 0.0, 0);
                }
            })
            .collect(Collectors.toList());

        // Step 5: Process data using Streams
        System.out.println("--- Valid Weather Readings (Temp > 25°C) ---");
        readings.stream()
            .filter(r -> r.getTemperature() > 25)
            .sorted(Comparator.comparingDouble(WeatherReading::getTemperature).reversed())
            .forEach(System.out::println);

        // Step 6: Calculate average humidity
        double avgHumidity = readings.stream()
            .mapToInt(WeatherReading::getHumidity)
            .average()
            .orElse(0.0);

        System.out.println("\nAverage Humidity: " + avgHumidity + "%");

        // Step 7: Clean up executor
        executor.shutdown();
    }

    // Simulated weather API fetch
    static WeatherReading fetchWeatherData(String city) {
        try { Thread.sleep(300); } catch (Exception ignored) {}
        Random rand = new Random();
        double temp = 20 + rand.nextDouble() * 15; // 20 to 35
        int humidity = 40 + rand.nextInt(50);     // 40 to 89
        return new WeatherReading(city, temp, humidity);
    }
}
