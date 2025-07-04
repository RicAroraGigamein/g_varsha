// Product Discount Calculator
// 🔍 Objective:
// Build a system that calculates discounted prices for a list of products using Java multithreading and stream processing for better performance and clean data handling.

// 📦 Real-World Use Case:
// Imagine an e-commerce platform during a flash sale. Thousands of products need real-time discount calculation. Doing this sequentially will slow down the system. This scenario demonstrates how we can:

// Speed up the discounting process using multithreading (ExecutorService).

// Use Java Streams to collect, sort, and aggregate the results elegantly.


import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return name + " - Rs." + price;
    }
}

public class ProductDiscountCalculator {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Sample product list
        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000),
            new Product("Smartphone", 55000),
            new Product("Tablet", 30000),
            new Product("Headphones", 15000),
            new Product("Smartwatch", 20000)
        );

        // Multithreading setup
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit each product to calculate discount concurrently
        List<Future<Product>> discountedFutures = products.stream()
            .map(product -> executor.submit(() -> applyDiscount(product)))
            .collect(Collectors.toList());

        // Collect discounted products from futures
        List<Product> discountedProducts = discountedFutures.stream()
            .map(future -> {
                try {
                    return future.get();
                } catch (Exception e) {
                    return new Product("Unknown", 0);
                }
            })
            .collect(Collectors.toList());

        // Print sorted discounted products
        System.out.println("--- Discounted Product Prices (10% Off) ---");
        discountedProducts.stream()
            .sorted(Comparator.comparingDouble(p -> p.price))
            .forEach(System.out::println);

        // Calculate total discounted price using streams
        double total = discountedProducts.stream()
            .mapToDouble(p -> p.price)
            .sum();

        System.out.println("\nTotal Price After Discount: Rs." + total);
        executor.shutdown();
    }

    static Product applyDiscount(Product product) {
        try { Thread.sleep(200); } catch (Exception ignored) {}
        return new Product(product.name, product.price * 0.9); // 10% discount
    }
}
