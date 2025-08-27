import java.util.*;
import java.util.stream.*;

class Restaurant {
    String name;
    double rating;
    int deliveryTime; // in minutes
    Map<String, Integer> menu; // Dish -> Price

    public Restaurant(String name, double rating, int deliveryTime, Map<String, Integer> menu) {
        this.name = name;
        this.rating = rating;
        this.deliveryTime = deliveryTime;
        this.menu = menu;
    }

    @Override
    public String toString() {
        return name + " | Rating: " + rating + " | Delivery: " + deliveryTime + " mins";
    }
}

public class FoodDeliveryStreamDemo {
    public static void main(String[] args) {
        // Sample restaurant data
        List<Restaurant> restaurants = Arrays.asList(
            new Restaurant("Pizza Palace", 4.7, 25, Map.of("Pizza", 250, "Garlic Bread", 120)),
            new Restaurant("Burger Town", 4.1, 30, Map.of("Burger", 180, "Pizza", 350)),
            new Restaurant("Italian Express", 4.8, 20, Map.of("Pizza", 280, "Pasta", 200)),
            new Restaurant("Desi Zaika", 4.3, 35, Map.of("Pizza", 270, "Paneer Tikka", 220)),
            new Restaurant("Food Hub", 3.9, 40, Map.of("Pizza", 299, "Fries", 150))
        );

        // 1. Filter restaurants selling Pizza under ₹300
        List<Restaurant> filtered = restaurants.stream()
            .filter(r -> r.menu.containsKey("Pizza") && r.menu.get("Pizza") < 300)
            .collect(Collectors.toList());

        // 2. Sort by rating (high to low)
        List<Restaurant> sorted = filtered.stream()
            .sorted((r1, r2) -> Double.compare(r2.rating, r1.rating))
            .collect(Collectors.toList());

        // 3. Get top 3 restaurants
        List<Restaurant> top3 = sorted.stream()
            .limit(3)
            .collect(Collectors.toList());

        System.out.println("🍕 Top 3 Pizza Restaurants under ₹300:");
        top3.forEach(System.out::println);

        // 4. Summary Stats
        DoubleSummaryStatistics priceStats = filtered.stream()
            .mapToDouble(r -> r.menu.get("Pizza"))
            .summaryStatistics();

        System.out.println("\n📊 Pizza Price Summary:");
        System.out.println("Count: " + priceStats.getCount());
        System.out.println("Average Price: ₹" + priceStats.getAverage());
        System.out.println("Lowest Price: ₹" + priceStats.getMin());
        System.out.println("Highest Price: ₹" + priceStats.getMax());

        // 5. Parallel Stream Example (fast processing for delivery times)
        int fastDeliveryCount = filtered.parallelStream()
            .filter(r -> r.deliveryTime <= 30)
            .toList()
            .size();

        System.out.println("\n🚴 Restaurants delivering Pizza under 30 mins: " + fastDeliveryCount);
    }
}
