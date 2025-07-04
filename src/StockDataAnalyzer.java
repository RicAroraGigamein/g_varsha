import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class Stock {
    private String symbol;
    private String sector;
    private double price;
    private long volume;
    private double dailyChange;

    public Stock(String symbol, String sector, double price, long volume, double dailyChange) {
        this.symbol = symbol;
        this.sector = sector;
        this.price = price;
        this.volume = volume;
        this.dailyChange = dailyChange;
    }

    public String getSymbol() { return symbol; }
    public String getSector() { return sector; }
    public double getPrice() { return price; }
    public long getVolume() { return volume; }
    public double getDailyChange() { return dailyChange; }

    public boolean isValid() {
        return price > 0 && volume > 0;
    }

    public String toString() {
        return symbol + " | Sector: " + sector + " | Price: " + price + " | Volume: " + volume + " | Change: " + dailyChange;
    }
}

public class StockDataAnalyzer {
    public static void main(String[] args) throws Exception {
        List<String> urls = Arrays.asList("API1", "API2", "API3");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Step 1: Simulate API fetching using Callable
        List<Future<List<Stock>>> stockFutures = urls.stream()
            .map(url -> executor.submit(() -> fetchStockDataFromAPI(url)))
            .collect(Collectors.toList());

        // Step 2: Combine all stock data into a single list
        List<Stock> allStocks = stockFutures.stream()
            .map(future -> {
                try {
                    return future.get();
                } catch (Exception e) {
                    e.printStackTrace();
                    return new ArrayList<Stock>();
                }
            })
            .flatMap(List::stream)
            .collect(Collectors.toList());

        // Step 3: Filter and transform
        List<Stock> validStocks = allStocks.stream()
            .filter(Stock::isValid)
            .collect(Collectors.toList());

        // Step 4: Analytics
        double averagePrice = validStocks.stream()
            .mapToDouble(Stock::getPrice)
            .average()
            .orElse(0.0);

        Optional<Stock> topGainer = validStocks.stream()
            .max(Comparator.comparingDouble(Stock::getDailyChange));

        Map<String, Long> volumeBySector = validStocks.stream()
            .collect(Collectors.groupingBy(
                Stock::getSector,
                Collectors.summingLong(Stock::getVolume)
            ));

        // Step 5: Output results
        System.out.println("--- Average Price ---");
        System.out.println(averagePrice);

        System.out.println("\n--- Top Gainer ---");
        topGainer.ifPresent(System.out::println);

        System.out.println("\n--- Volume by Sector ---");
        volumeBySector.forEach((sector, volume) -> 
            System.out.println(sector + ": " + volume));

        executor.shutdown();
    }

    // Simulated API fetching
    public static List<Stock> fetchStockDataFromAPI(String apiName) {
        try {
            Thread.sleep(500); // simulate network delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return Arrays.asList(
            new Stock("TCS", "IT", 3400.0, 1500, 1.2),
            new Stock("INFY", "IT", 1300.0, 1800, 2.1),
            new Stock("RELIANCE", "Energy", 2500.0, 2000, 0.5),
            new Stock("HDFCBANK", "Finance", 1600.0, 1700, 0.9)
        );
    }
}
